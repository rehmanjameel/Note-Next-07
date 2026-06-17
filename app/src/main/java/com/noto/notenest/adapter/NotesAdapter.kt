package com.noto.notenest.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.noto.notenest.databinding.NoteItemBinding
import com.noto.notenest.model.Note
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class NotesAdapter(
    private val onClick: (Note) -> Unit
) : ListAdapter<Note, NotesAdapter.NoteViewHolder>(
    DiffUtilCallback()
) {

    inner class NoteViewHolder(
        private val binding: NoteItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(note: Note) {

            binding.txtTitle.text = note.title
            binding.txtContent.text = note.content
            binding.txtDate.text = formatNoteDate(note.createdAt)

            binding.root.setOnClickListener {
                onClick(note)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {

        val binding = NoteItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    fun formatNoteDate(timeMillis: Long): String {

        val noteDate = Calendar.getInstance().apply {
            timeInMillis = timeMillis
        }

        val today = Calendar.getInstance()

        return if (
            noteDate.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
            noteDate.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)
        ) {
            "TODAY"
        } else {
            SimpleDateFormat(
                "dd MMM",
                Locale.ENGLISH
            ).format(Date(timeMillis))
                .uppercase()
        }
    }
}


class DiffUtilCallback : DiffUtil.ItemCallback<Note>() {

    override fun areItemsTheSame(
        oldItem: Note,
        newItem: Note
    ): Boolean = oldItem.id == newItem.id

    override fun areContentsTheSame(
        oldItem: Note,
        newItem: Note
    ): Boolean = oldItem == newItem
}