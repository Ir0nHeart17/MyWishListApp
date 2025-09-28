package com.example.wishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
@Dao
abstract class WishDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun addWish(wishEntity: Wish)

    //Loads all the wishes at once
    @Query("Select * from `wish-table`")
    abstract fun getAllWish(): Flow<List<(Wish)>>

    //update a wish
    @Update
    abstract suspend fun updateWish(wishEntity: Wish)

    //Delete a wish
    @Delete
    abstract suspend fun deleteWish(wishEntity: Wish)

    //Load only one wish
    @Query("Select * from `wish-table` where (id=:id)")
    abstract fun getAWishByID(id:Long):Flow<Wish>
}