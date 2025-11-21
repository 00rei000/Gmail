package com.example.gmail

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import de.hdodenhof.circleimageview.CircleImageView

class EmailAdapter(private val context: Context, private val emails: ArrayList<Email>) : BaseAdapter() {
    private var isSelectionMode = false
    private var onSelectionModeListener: ((Boolean) -> Unit)? = null
    private val selectedEmails = mutableSetOf<Int>()

    fun setOnSelectionModeListener(listener: (Boolean) -> Unit) {
        onSelectionModeListener = listener
    }

    override fun getCount(): Int = emails.size

    override fun getItem(position: Int): Any = emails[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_layout, parent, false)
        val email = emails[position]

        val imgAvatar = view.findViewById<CircleImageView>(R.id.imgAvatar)
        val tvSender = view.findViewById<TextView>(R.id.tvSender)
        val tvTime = view.findViewById<TextView>(R.id.tvTime)
        val tvSubject = view.findViewById<TextView>(R.id.tvSubject)
        val tvContent = view.findViewById<TextView>(R.id.tvContent)
        val cbStar = view.findViewById<CheckBox>(R.id.cbStar)
        val imgChevron = view.findViewById<ImageView>(R.id.imgChevron)
        val cbSelect = view.findViewById<CheckBox>(R.id.cbSelect)

        // Set data
        imgAvatar.setImageResource(email.icon)
        imgAvatar.circleBackgroundColor = Color.parseColor(email.avatarColor)
        tvSender.text = email.sender
        tvTime.text = email.time
        tvSubject.text = email.subject
        tvContent.text = email.content
        cbStar.isChecked = email.isStarred

        // Hiển thị chevron nếu email có label
        imgChevron.visibility = if (email.hasLabel) View.VISIBLE else View.GONE

        // Xử lý selection mode
        if (isSelectionMode) {
            cbSelect.visibility = View.VISIBLE
            cbSelect.isChecked = selectedEmails.contains(position)
        } else {
            cbSelect.visibility = View.GONE
            selectedEmails.clear()
        }

        // Xử lý click star
        cbStar.setOnCheckedChangeListener(null)
        cbStar.setOnCheckedChangeListener { _, isChecked ->
            email.isStarred = isChecked
        }

        // Xử lý click checkbox select
        cbSelect.setOnCheckedChangeListener(null)
        cbSelect.setOnClickListener {
            if (cbSelect.isChecked) {
                selectedEmails.add(position)
            } else {
                selectedEmails.remove(position)
            }
        }

        // Xử lý long click avatar để vào selection mode
        imgAvatar.setOnLongClickListener {
            if (!isSelectionMode) {
                isSelectionMode = true
                selectedEmails.add(position)
                onSelectionModeListener?.invoke(true)
                notifyDataSetChanged()
            }
            true
        }

        // Xử lý click item trong selection mode
        view.setOnClickListener {
            if (isSelectionMode) {
                if (selectedEmails.contains(position)) {
                    selectedEmails.remove(position)
                    cbSelect.isChecked = false
                } else {
                    selectedEmails.add(position)
                    cbSelect.isChecked = true
                }
            }
        }

        return view
    }

    fun selectAll(select: Boolean) {
        if (select) {
            selectedEmails.addAll(0 until emails.size)
        } else {
            selectedEmails.clear()
        }
        notifyDataSetChanged()
    }

    fun exitSelectionMode() {
        isSelectionMode = false
        selectedEmails.clear()
        notifyDataSetChanged()
    }

    fun getSelectedCount(): Int = selectedEmails.size
}
