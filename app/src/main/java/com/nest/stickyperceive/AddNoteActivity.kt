package com.nest.stickyperceive

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.nest.stickyperceive.databinding.ActivityAddNoteBinding
import com.nest.stickyperceive.db.NoteViewModel
import com.nest.stickyperceive.model.Note
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddNoteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddNoteBinding

    private val viewModel: NoteViewModel by viewModels()

    private var noteId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding =
            ActivityAddNoteBinding.inflate(layoutInflater)

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        noteId = intent.getIntExtra("id", 0)

        if (noteId != 0) {

            binding.delete.visibility = View.VISIBLE
            binding.tvSave.text = "Update"
//            binding.etTitle.text = "Update Note"
            binding.etTitle.setText(
                intent.getStringExtra("title")
            )

            binding.etContent.setText(
                intent.getStringExtra("content")
            )
        }

        binding.datetv.text = getTodayDate()

        binding.tvSave.setOnClickListener {
            if (!binding.etContent.text.toString().isEmpty())
                saveNote()
            else
                binding.etContent.error = "Filed Required!"
        }

        binding.delete.setOnClickListener {
            deleteNote()
        }

        binding.back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    fun getTodayDate(): String {
        val date = SimpleDateFormat(
            "dd MMMM yyyy",
            Locale.getDefault()
        ).format(Date())
        return "Today - $date"
    }

    private fun saveNote() {

        val title =
            binding.etTitle.text.toString().trim()

        val content =
            binding.etContent.text.toString().trim()

        if (title.isEmpty()) {

            Toast.makeText(
                this,
                "Enter title",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        if (noteId == 0) {

            viewModel.insert(
                Note(
                    title = title,
                    content = content
                )
            )

            Toast.makeText(
                this,
                "Note Saved",
                Toast.LENGTH_SHORT
            ).show()

        } else {

            viewModel.update(
                Note(
                    id = noteId,
                    title = title,
                    content = content
                )
            )

            Toast.makeText(
                this,
                "Note Updated",
                Toast.LENGTH_SHORT
            ).show()
        }

        finish()
    }

    private fun deleteNote() {

        if (noteId == 0) {
            finish()
            return
        }

        val title =
            binding.etTitle.text.toString()

        val content =
            binding.etContent.text.toString()

        viewModel.delete(
            Note(
                id = noteId,
                title = title,
                content = content
            )
        )

        Toast.makeText(
            this,
            "Note Deleted",
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }
}