package com.example.otusdz28_1.data

interface TaskDao {
    fun insert(task: Task): Long
    fun getAll(): List<Task>
    fun delete(id: Long): Boolean
}