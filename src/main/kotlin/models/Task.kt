package models

import java.time.LocalDate
import java.util.UUID
// Creation of base class Task that is abstract.
/// First we declare those properties that all tasks will have in common and will not change, this is using val.
/// Then we declare a property that can change, isCompleted, using val/var and adding a custom setter that the value can only be changed within the class or its subclasses.
/// We also define an abstract method calculatePriority that must be implemented by subclasses, and a method daysSinceCreation to calculate the number of days since the task was created.

abstract class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val creationDate: LocalDate = LocalDate.now()
) {
    abstract var isCompleted: Boolean

    abstract fun calculatePriority(): Int
    
    fun daysSinceCreation(): Long = 
        java.time.temporal.ChronoUnit.DAYS.between(creationDate, LocalDate.now())

    abstract fun getStatus(): String
}