import models.SimpleTask
import models.RepetitiveTask
import managers.TaskManager
import utils.getDetailedInfo
import utils.getTitles
import utils.findByPartialName
import utils.calculateTotalPriority

fun main() {
    println("🚀 TASK MANAGER - INTERACTIVE DEMO")
    println("===================================")
    
    val manager = TaskManager()
    var running = true
    
    while (running) {
        println("\n📋 MENU:")
        println("1. Create Simple Task")
        println("2. Create Repetitive Task") 
        println("3. List All Tasks")
        println("4. Complete Task")
        println("5. Show Progress")
        println("6. Show Task Analysis")
        println("7. Show High Priority Tasks")
        println("8. Demo All Features")
        println("0. Exit")
        print("Choose option: ")
        
        when (readLine()?.toIntOrNull()) {
            1 -> createSimpleTask(manager)
            2 -> createRepetitiveTask(manager)
            3 -> manager.listAllTasks()
            4 -> completeTaskInteractive(manager)
            5 -> showProgress(manager)
            6 -> showTaskAnalysis(manager)
            7 -> showHighPriorityTasks(manager)
            8 -> demoAllFeatures(manager)
            0 -> {
                running = false
                println("👋 Goodbye!")
            }
            else -> println("❌ Invalid option")
        }
    }
}

fun createSimpleTask(manager: TaskManager) {
    println("\n📝 CREATE SIMPLE TASK")
    print("Title: ")
    val title = readLine() ?: "Untitled"
    print("Description: ")
    val description = readLine() ?: "No description"
    print("Priority (1-5): ")
    val priority = readLine()?.toIntOrNull() ?: 1
    
    val task = SimpleTask(title, description, priority)
    manager.addTask(task)
    println("✅ Simple task created!")
}

fun createRepetitiveTask(manager: TaskManager) {
    println("\n🔄 CREATE REPETITIVE TASK")
    print("Title: ")
    val title = readLine() ?: "Untitled"
    print("Description: ")
    val description = readLine() ?: "No description"
    print("Repetition days: ")
    val days = readLine()?.toIntOrNull() ?: 7
    print("Current repetition: ")
    val current = readLine()?.toIntOrNull() ?: 0
    
    val task = RepetitiveTask(title, description, days, current)
    manager.addTask(task)
    println("✅ Repetitive task created!")
}

fun completeTaskInteractive(manager: TaskManager) {
    println("\n✅ COMPLETE TASK")
    manager.listAllTasks()
    print("Enter task title to complete: ")
    val title = readLine()
    if (!title.isNullOrEmpty()) {
        manager.completeTask(title)
    }
}

fun showProgress(manager: TaskManager) {
    println("\n📊 PROGRESS OVERVIEW")
    val progress = manager.getProgress()
    println("Completed: ${progress.completedTasks}/${progress.totalTasks}")
    println("Progress: ${"%.1f".format(progress.progressPercentage)}%")
    println("Status: ${progress.getProgressMessage()}")
}

fun showTaskAnalysis(manager: TaskManager) {
    println("\n🔍 TASK ANALYSIS")
    val pendingTasks = manager.getPendingTasks()
    if (pendingTasks.isEmpty()) {
        println("No tasks to analyze")
        return
    }
    pendingTasks.forEach { task ->
        println("${task.title}: ${manager.analyzeTask(task)}")
    }
}

fun showHighPriorityTasks(manager: TaskManager) {
    println("\n🔥 HIGH PRIORITY TASKS")
    val highPriority = manager.getHighPriorityTasks()
    if (highPriority.isEmpty()) {
        println("No high priority tasks")
        return
    }
    highPriority.forEach { task ->
        println("⭐ ${task.title} - Priority: ${task.calculatePriority()}")
    }
}

fun demoAllFeatures(manager: TaskManager) {
    println("\n🎯 DEMONSTRATING ALL KOTLIN FEATURES")
    println("====================================")
    
    // Create demo tasks if empty
    if (manager.getPendingTasks().isEmpty()) {
        println("\n📝 Creating demo tasks...")
        val demoTasks = listOf(
            SimpleTask("Learn Kotlin", "Study language features", 5),
            SimpleTask("Code Review", "Review team code", 2),
            RepetitiveTask("Team Meeting", "Weekly sync", 7, 1),
            RepetitiveTask("Project Demo", "Monthly presentation", 30, 0)
        )
        demoTasks.forEach { manager.addTask(it) }
    }
    
    // 1. Show initial state
    println("\n1. 📋 INITIAL TASK LIST:")
    manager.listAllTasks()
    
    // 2. Demonstrate conditionals and loops
    println("\n2. 🔄 COMPLETING TASKS:")
    manager.completeTask("Learn Kotlin")
    manager.completeTask("Non-existent Task") // Shows error handling
    
    // 3. Show collections and data class
    println("\n3. 📊 PROGRESS WITH DATA CLASS:")
    showProgress(manager)
    
    // 4. Demonstrate WHEN expressions
    println("\n4. 🔍 TASK ANALYSIS WITH WHEN:")
    showTaskAnalysis(manager)
    
    // 5. Show extension functions
    println("\n5. 🛠️ EXTENSION FUNCTIONS:")
    manager.getPendingTasks().take(2).forEach { 
        println(it.getDetailedInfo())
        println("---")
    }
    
    // 6. Show polymorphism
    println("\n6. 🎭 POLYMORPHISM DEMO:")
    manager.getPendingTasks().forEach { task ->
        println("${task.title}: ${manager.getTaskType(task)} - Priority: ${task.calculatePriority()}")
    }
    
    println("\n🎉 DEMONSTRATION COMPLETED!")
}