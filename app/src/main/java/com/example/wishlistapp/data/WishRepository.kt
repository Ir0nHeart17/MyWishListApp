package com.example.wishlistapp.data

import kotlinx.coroutines.flow.Flow

class WishRepository (private val wishDao:WishDao){
    suspend fun addAWish(wish:Wish) {
        wishDao.addWish(wish)
    }
    fun getWishes() : Flow<List<Wish>> = wishDao.getAllWish()

    fun getAWishByID(id:Long) : Flow<Wish> {
        return wishDao.getAWishByID(id)
    }

    suspend fun updateWish(wish: Wish) {
        wishDao.updateWish(wish)
    }

    suspend fun deleteAWish(wish: Wish){
        wishDao.deleteWish(wish)
    }
}