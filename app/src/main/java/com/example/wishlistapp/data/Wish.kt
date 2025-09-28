package com.example.wishlistapp.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "wish-table")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "wish-title")
    val title:String = "",
    @ColumnInfo(name = "wish-desc")
    val description:String = ""
)
//object DummyWish{
//    val wishlist =listOf(
//        Wish(title = "Gaming Mouse",
//        description = "A gaming mouse to do work"),
//        Wish(title = "A New PC",
//            description = "To enhace my Work experience"),
//        Wish(title = "A New Watch",
//            description = "coz i don't have any"),
//        Wish(title = "A new Headset",
//            description = "New Headset coz old one broke")
//        )
//}
