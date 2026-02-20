package com.example.todolist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class TaskAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Task> taskList;

    public TaskAdapter(Context context, ArrayList<Task> taskList) {
        this.context = context;
        this.taskList = taskList;
    }

    @Override
    public int getCount() {
        return taskList.size();
    }

    @Override
    public Object getItem(int position) {
        return taskList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.task_item, parent, false);
        }

        TextView name = convertView.findViewById(R.id.tvTaskName);
        TextView timestamp = convertView.findViewById(R.id.tvTimestamp);
        TextView priority = convertView.findViewById(R.id.tvPriority);
        Button deleteBtn = convertView.findViewById(R.id.btnDelete);

        Task task = taskList.get(position);

        name.setText(task.getName());
        timestamp.setText(task.getTimestamp());
        priority.setText(task.getPriority());

        deleteBtn.setOnClickListener(v -> {
            taskList.remove(position);
            notifyDataSetChanged();
        });

        return convertView;
    }
}
