package com.example.persistance1
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvCounter: TextView
    private lateinit var btnIncrease: Button
    private lateinit var etNote: EditText
    private lateinit var btnSaveNote: Button
    private lateinit var listViewNotes: ListView

    private val viewModel: MainViewModel by viewModels()

    private lateinit var adapter: ArrayAdapter<String>
    private val notesTextList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvCounter = findViewById(R.id.tvCounter)
        btnIncrease = findViewById(R.id.btnIncrease)
        etNote = findViewById(R.id.etNote)
        btnSaveNote = findViewById(R.id.btnSaveNote)
        listViewNotes = findViewById(R.id.listViewNotes)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notesTextList)
        listViewNotes.adapter = adapter

        viewModel.counter.observe(this) { value ->
            tvCounter.text = value.toString()
        }

        viewModel.allNotes.observe(this) { notes ->
            notesTextList.clear()
            notesTextList.addAll(notes.map { it.text })
            adapter.notifyDataSetChanged()
        }

        btnIncrease.setOnClickListener {
            viewModel.increaseCounter()
        }

        btnSaveNote.setOnClickListener {
            val text = etNote.text.toString().trim()
            if (text.isNotEmpty()) {
                viewModel.insertNote(text)
                etNote.text.clear()
            }
        }
    }
}


