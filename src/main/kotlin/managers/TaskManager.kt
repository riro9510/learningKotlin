package managers

import models.Task
import models.TaskProgress

/// Manages a collection of tasks with various operations
/// Demonstrates collections creation and modification
/// Shows different types of loops and conditional expressions
class TaskManager {
    private val tasks = mutableListOf<Task>()
    

    fun addTask(task: Task) {
        tasks.add(task)
        println("📝 Task added: '${task.title}'")
    }
    
    fun listAllTasks() {
        println("\n=== TASK LIST ===")
        if (tasks.isEmpty()) {
            println("No pending tasks")
            return
        }
        
        for ((index, task) in tasks.withIndex()) {
            println("${index + 1}. ${task.title} - ${task.getStatus()}")
        }
    }
    
    fun completeTask(title: String) {
        var found = false
        tasks.forEach { task ->
            if (task.title == title && !task.isCompleted) {
                task.isCompleted = true
                found = true
            }
        }
        
        if (!found) {
            println("❌ Task not found or already completed: $title")
        }
    }
    
    fun getPendingTasks(): List<Task> {
        return tasks.filter { !it.isCompleted }
    }
    
    fun getHighPriorityTasks(): List<Task> {
        return tasks.filter { it.calculatePriority() > 5 }
    }
    
    fun analyzeTask(task: Task): String {
        return when {
            task.isCompleted -> "Task completed"
            task.daysSinceCreation() > 10 -> "Very old task"
            task.calculatePriority() > 5 -> "High priority task"
            else -> "Normal task"
        }
    }

    fun getTaskType(task: Task): String = when (task) {
        is models.SimpleTask -> "Simple Task"
        is models.RepetitiveTask -> "Repetitive Task"
        else -> "Unknown type"
    }
    
    fun getProgress(): TaskProgress {
        val completed = tasks.count { it.isCompleted }
        val total = tasks.size
        val percentage = if (total > 0) (completed.toDouble() / total) * 100 else 0.0
        
        return TaskProgress(
            completedTasks = completed,
            totalTasks = total,
            progressPercentage = percentage
        )
    }

    fun completeAllTasks() {
        var counter = 0
        while (counter < tasks.size) {
            if (!tasks[counter].isCompleted) {
                tasks[counter].isCompleted = true
            }
            counter++
        }
        println("🎉 All tasks completed!")
    }
    
    fun removeTask(taskId: String): Boolean {
        return tasks.removeIf { it.id == taskId }
    }
    
    fun getTasksSortedByPriority(): List<Task> {
        return tasks.sortedByDescending { it.calculatePriority() }
    }
}