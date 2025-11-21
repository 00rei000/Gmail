package com.example.gmail

import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: EmailAdapter
    private lateinit var notificationBar: LinearLayout
    private lateinit var cbSelectAll: CheckBox
    private lateinit var btnClose: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        notificationBar = findViewById(R.id.notificationBar)
        cbSelectAll = findViewById(R.id.cbSelectAll)
        btnClose = findViewById(R.id.btnClose)

        val emails = ArrayList<Email>()

        emails.add(Email(R.drawable.ic_email1, "Bettie", "Tôi muốn nghỉ việc", "10:00 AM", "Bản hit mới toanh đã sẵn sàng ra mắt!...", avatarColor = "#FF5722"))
        emails.add(Email(R.drawable.ic_emailt, "Teddy", "Đơn xin nghỉ học", "7:00 PM", "Kính gửi thầy Lê Bá Vui! Tên của em là...", avatarColor = "#FF9800"))
        emails.add(Email(R.drawable.ic_emailh, "Harry Kane", "The Ultimate Football Match!", "8:20 AM", "Get ready for an exciting football showdown...", avatarColor = "#9C27B0"))
        emails.add(Email(R.drawable.ic_email1, "Bobby", "Friendly Check-In", "1:00 AM", "Hey there! It's been a while...", avatarColor = "#F44336"))
        emails.add(Email(R.drawable.ic_emailn, "Nelson", "Exclusive Invitation", "6:21 PM", "Dear valued participant, join us...", avatarColor = "#607D8B"))
        emails.add(Email(R.drawable.apple, "Apple", "Giới thiệu Apple Watch Series", "7:09 AM", "Series 10 có màn hình lớn nhất...", avatarColor = "#000000"))
        emails.add(Email(R.drawable.shopee, "Shopee", "Shopee muốn lắng nghe ý kiến", "1:34 PM", "Chào bạn trinhan372, ý kiến của bạn...", avatarColor = "#FF5722"))

        val listView: ListView = findViewById(R.id.listView)
        adapter = EmailAdapter(this, emails)
        listView.adapter = adapter

        cbSelectAll.setOnCheckedChangeListener { _, isChecked ->
            adapter.selectAll(isChecked)
        }

        btnClose.setOnClickListener {
            notificationBar.visibility = View.GONE
            adapter.exitSelectionMode()
            cbSelectAll.isChecked = false
        }

        adapter.setOnSelectionModeListener { isSelectionMode ->
            notificationBar.visibility = if (isSelectionMode) View.VISIBLE else View.GONE
        }
    }
}
