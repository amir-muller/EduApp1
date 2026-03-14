package com.example.eduapp1

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var taskInput: EditText
    private lateinit var addTaskButton: Button
    private lateinit var clearTaskButton: Button
    private lateinit var taskList: ListView

    // Initialize the file helper
    private val fileHelper = FileHelper()

    private var tasks = ArrayList<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //views
        taskInput = findViewById(R.id.taskInput)
        addTaskButton = findViewById(R.id.addTaskButton)
        clearTaskButton = findViewById(R.id.clearTaskButton)
        taskList = findViewById(R.id.tasklist)

        //fill array
        tasks = fileHelper.readData(this)

        //Adapter
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, tasks)
        taskList.adapter = adapter

        //Add task button
        addTaskButton.setOnClickListener {
            val itemEntered = taskInput.text.toString()
            if (itemEntered.isNotEmpty()) {
                tasks.add(itemEntered)
                taskInput.setText("")

                // Save to file and refresh UI
                fileHelper.writeData(tasks, this)
                adapter.notifyDataSetChanged()
            }
        }

        //Clear task button
        clearTaskButton.setOnClickListener {
            tasks.clear()
            fileHelper.writeData(tasks, this)
            adapter.notifyDataSetChanged()
        }
    }
}