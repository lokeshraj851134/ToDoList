package com.example.todolist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import androidx.fragment.app.Fragment;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ToDoListFragment extends Fragment {

    private ArrayList<Task> taskList;
    private TaskAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_todo_list, container, false);

        EditText input = view.findViewById(R.id.input_field);
        Spinner spinner = view.findViewById(R.id.priority_spinner);
        Button addBtn = view.findViewById(R.id.add_button);
        Button clearBtn = view.findViewById(R.id.clear_button);
        ListView listView = view.findViewById(R.id.list_view);

        taskList = new ArrayList<>();
        adapter = new TaskAdapter(requireContext(), taskList);
        listView.setAdapter(adapter);

        addBtn.setOnClickListener(v -> {
            String name = input.getText().toString();
            String priority = spinner.getSelectedItem().toString();

            if (!name.isEmpty()) {
                String time = new SimpleDateFormat(
                        "dd/MM/yyyy HH:mm:ss",
                        Locale.getDefault()
                ).format(new Date());

                taskList.add(new Task(name, time, priority));
                adapter.notifyDataSetChanged();
                input.setText("");
            }
        });

        clearBtn.setOnClickListener(v -> {
            taskList.clear();
            adapter.notifyDataSetChanged();
        });

        return view;
    }
}
