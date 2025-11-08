package models

/// Data class to represent task progress statistics
/// Demonstrates data class requirement with automatic equals, hashCode, toString
/// Shows properties with custom getters and expressions
data class TaskProgress(
    val completedTasks: Int,
    val totalTasks: Int,
    val progressPercentage: Double
) {
    var isComplete: Boolean = false
    get() = completedTasks == totalTasks
    
   
    fun getProgressMessage(): String = when {
        isComplete -> "🎉 All tasks completed!"
        progressPercentage > 75 -> "👍 Great progress"
        progressPercentage > 50 -> "✅ Good progress"
        progressPercentage > 25 -> "📝 Making progress"
        else -> "🚀 Getting started..."
    }
}