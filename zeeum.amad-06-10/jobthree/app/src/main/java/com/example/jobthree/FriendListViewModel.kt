package com.example.jobthree

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.jobthree.AppUsers
import com.example.jobthree.UserRepository


class FriendListViewModel(private val repo: UserRepository) : ViewModel() {

    val usersList = MutableLiveData<List<AppUsers>>()

    fun fetchUsers() {
        repo.getAllUsers { list ->
            usersList.value = list
        }
    }

    fun logout() {
        repo.logout()
    }
}