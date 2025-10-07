package com.example.proper;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText inputText;
    private Switch switchUrgent;
    private Button buttonAdd;
    private ListView listView;

    private final List<TodoItem> items = new ArrayList<>();
    private TodoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputText = findViewById(R.id.inputText);
        switchUrgent = findViewById(R.id.switchUrgent);
        buttonAdd = findViewById(R.id.buttonAdd);
        listView = findViewById(R.id.listView);

        adapter = new TodoAdapter();
        listView.setAdapter(adapter);

        buttonAdd.setOnClickListener(v -> {
            String text = inputText.getText().toString().trim();
            if (text.isEmpty()) return;

            boolean urgent = switchUrgent.isChecked();
            items.add(new TodoItem(text, urgent));
            adapter.notifyDataSetChanged();
            inputText.setText("");
            switchUrgent.setChecked(false);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> showDeleteDialog(position));

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            showDeleteDialog(position);
            return true;
        });
    }

    private void showDeleteDialog(int position) {
        new AlertDialog.Builder(MainActivity.this)
                .setTitle(getString(R.string.delete_title))
                .setMessage(getString(R.string.delete_message, position))
                .setNegativeButton(getString(R.string.delete_negative), null)
                .setPositiveButton(getString(R.string.delete_positive), (d, w) -> {
                    items.remove(position);
                    adapter.notifyDataSetChanged();
                })
                .show();
    }

    private class TodoAdapter extends BaseAdapter {

        @Override public int getCount() { return items.size(); }
        @Override public Object getItem(int position) { return items.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder;

            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.row_todo, parent, false);
                holder = new ViewHolder();
                holder.textTodo = convertView.findViewById(R.id.textTodo);
                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }

            TodoItem item = items.get(position);
            holder.textTodo.setText(item.getText());

            if (item.isUrgent()) {
                convertView.setBackgroundColor(Color.RED);
                holder.textTodo.setTextColor(Color.WHITE);
            } else {
                convertView.setBackgroundColor(Color.TRANSPARENT);
                holder.textTodo.setTextColor(Color.BLACK);
            }

            return convertView;
        }

        class ViewHolder { TextView textTodo; }
    }
}