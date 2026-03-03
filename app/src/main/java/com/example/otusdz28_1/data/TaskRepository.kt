package com.example.otusdz28_1.data

class TaskRepository(private val dao: TaskDao) {

    fun addTask(task: Task): Long {
        return dao.insert(task)
    }

    fun getTasks(): List<Task> {
        return dao.getAll()
    }

    fun removeTask(id: Long): Boolean {
        return dao.delete(id)
    }
}