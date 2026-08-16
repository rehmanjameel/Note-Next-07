package com.nest.stickyperceive.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nest.stickyperceive.databinding.NoteItemBinding
import com.nest.stickyperceive.model.Note
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import com.nest.stickyperceive.R

class NotesAdapter(
    private val onClick: (Note) -> Unit
) : ListAdapter<Note, NotesAdapter.NoteViewHolder>(
    DiffUtilCallback()
) {
    private val stickyColors = listOf(
        R.color.stickyYellow,
        R.color.stickyPink,
        R.color.stickyBlue,
        R.color.stickyGreen,
        R.color.stickyOrange,
        R.color.stickyPurple
    )
    inner class NoteViewHolder(
        private val binding: NoteItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(note: Note) {

            binding.txtTitle.text = note.title
            binding.txtContent.text = note.content
            binding.txtDate.text = formatNoteDate(note.createdAt)

            val colorRes = stickyColors[
                (note.id % stickyColors.size).toInt()
            ]

            binding.stickyBackground.setColorFilter(
                binding.root.context.getColor(colorRes),
                android.graphics.PorterDuff.Mode.SRC_IN
            )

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