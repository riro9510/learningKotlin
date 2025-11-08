package models

/// RepetitiveTask represents a task that needs to be repeated multiple times.
/// It extends the abstract Task class and implements specific behavior for repetitive tasks.
/// The task is considered completed when currentRepetition reaches repetitionDays.
/// Demonstrates polymorphism through different implementations of abstract properties and methods.

class RepetitiveTask(
    title: String,
    description: String,
    var repetitionDays: Int = 7,
    var currentRepetition: Int = 0
) : Task(title = title, description = description) {

    /// Custom getter for isCompleted - the task is completed when current repetitions meet or exceed the required days
    /// This demonstrates polymorphism as SimpleTask uses a different implementation (simple boolean with setter)
    override var isCompleted: Boolean = false
        get() = currentRepetition >= repetitionDays
        set(value) { field = value }
    /// Checks if the task should repeat after completion
    /// Returns true if the task is completed but hasn't reached the maximum repetition limit
    fun shouldRepeat(): Boolean {
        return isCompleted && currentRepetition < 5
    }
    
    /// Calculates priority based on repetition parameters
    /// Higher priority for tasks with shorter repetition cycles and more completed repetitions
    /// Expression body function with implicit return
    override fun calculatePriority(): Int = 
        (10 - repetitionDays) + (currentRepetition * 2)
    
    /// Resets the task for the next repetition cycle if conditions are met
    /// Increments currentRepetition and automatically updates isCompleted status via custom getter
    fun resetForNextRepetition() {
        if (shouldRepeat()) {
            currentRepetition++
            println("🔄 Task '$title' have been restarted for new cycle $currentRepetition")
        }
    }
    
    /// Determines the current status of the repetitive task
    /// Overdue calculation uses repetitionDays instead of fixed 7 days (differs from SimpleTask)
    /// Demonstrates polymorphism through different status calculation logic
    override fun getStatus(): String {
        return if (isCompleted) {
            "Completed"
        } else {
            val days = daysSinceCreation()
            if (days > repetitionDays) "Overdue" else "Pending"
        }
    }
}