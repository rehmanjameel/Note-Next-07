package com.noto.notenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.noto.notenest.adapter.NotesAdapter
import com.noto.notenest.databinding.ActivityMainBinding
import com.noto.notenest.db.NoteViewModel
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

//    private val viewModel: NoteViewModel by viewModels()
    private lateinit var viewModel: NoteViewModel

    private lateinit var adapter: NotesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        setupRecyclerView()

        binding.fabAdd.setOnClickListener {
            startActivity(
                Intent(this, AddNoteActivity::class.java)
            )
        }

        viewModel.notes.observe(this) {
            adapter.submitList(it)
        }
    }

    private fun setupRecyclerView() {

        adapter = NotesAdapter(

            onClick = { note ->

                val intent = Intent(
                    this,
                    AddNoteActivity::class.java
                )

                intent.putExtra("id", note.id)
                intent.putExtra("title", note.title)
                intent.putExtra("content", note.content)

                startActivity(intent)
            }
        )

        binding.rvNotes.layoutManager =
            LinearLayoutManager(this)

        binding.rvNotes.adapter = adapter
    }
}