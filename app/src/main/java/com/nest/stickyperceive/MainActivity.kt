package com.nest.stickyperceive

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nest.stickyperceive.adapter.NotesAdapter
import com.nest.stickyperceive.databinding.ActivityMainBinding
import com.nest.stickyperceive.db.NoteViewModel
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

        binding.addPerceive.setOnClickListener {
            startActivity(
                Intent(this, AddNoteActivity::class.java)
            )
        }

        viewModel.notes.observe(this) {
            it?.let {
                adapter.submitList(it)
            }
            if (it.isEmpty()) {
                binding.noContent.visibility = View.VISIBLE
            } else {
                binding.noContent.visibility = View.GONE
            }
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