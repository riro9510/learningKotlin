package models

/// Specific Subclass: SimpleTask in one single step
/// A boolean is used to track completion status
/// Priority is a fixed integer value
/// Implements abstract methods from Task
class SimpleTask(
    title: String,
    description: String,
    private val priority: Int = 1
) : Task(title = title, description = description) {
    
    override var isCompleted: Boolean = false
        set(value){
            field = value
            if(value) {
                println("Task '$title' set as completed.");
        }
    }
    

    override fun calculatePriority(): Int {
        return priority * (if (isCompleted) 0 else 1)
    }

    override fun getStatus(): String {
        return if (isCompleted) {
            "Completed"
        } else {
            val days = daysSinceCreation()
            if (days > 7) "Overdue" else "Pending"
        }
    }
    
    fun canBeDeferred(): Boolean {
        return !isCompleted && daysSinceCreation() < 3
    }
}