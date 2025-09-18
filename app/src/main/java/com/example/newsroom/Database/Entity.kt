package com.example.newsroom.Database

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "saved card")
data class postEntity (
    val body: String,
    @PrimaryKey val id: Int,
    val title: String,
    val userId: String,
)
