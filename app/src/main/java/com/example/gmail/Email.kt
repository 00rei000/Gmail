package com.example.gmail

data class Email(
    val icon: Int,
    val sender: String,
    val subject: String,
    val time: String,
    val content: String,
    var isStarred: Boolean = false,
    val hasLabel: Boolean = false,
    val avatarColor: String = "#FF5722"  // Màu nền cho avatar
)