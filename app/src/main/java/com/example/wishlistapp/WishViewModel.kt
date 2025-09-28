package com.example.wishlistapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wishlistapp.data.Wish
import com.example.wishlistapp.data.WishRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WishViewModel(
    private val wishRepository: WishRepository = Graph.wishRepository
):ViewModel() {
    var wishTitleState by mutableStateOf("")
    var wishDescriptionState by mutableStateOf("")

    fun onWishTitleChange(newString:String){
        wishTitleState = newString
    }

    fun onWishDescriptionChange(newString:String){
        wishDescriptionState = newString
    }

    lateinit var getAllWishes: Flow<List<Wish>>

    init{
        viewModelScope.launch{
        getAllWishes = wishRepository.getWishes()}
    }


        fun addWish(wish: Wish){
            viewModelScope.launch {
                wishRepository.addAWish(wish = wish)
            }
        }

        fun updateWish(wish: Wish){
            viewModelScope.launch {
                wishRepository.updateWish(wish = wish)
            }
        }

        fun getAWishByID(id:Long):Flow<Wish>{
            return wishRepository.getAWishByID(id)
        }

        fun deleteWish(wish: Wish){
            viewModelScope.launch {
                wishRepository.deleteAWish(wish = wish)
            }
        }




}