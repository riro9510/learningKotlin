package utils

import models.Task

/// Extension functions for Task class
/// Demonstrates Kotlin's extension function capability
fun Task.getDetailedInfo(): String {
    return """
        📋 $title
        📝 $description
        🗓️  Created: $creationDate
        ⚡ Priority: ${calculatePriority()}
        📊 Status: ${getStatus()}
        📌 ID: ${id.take(8)}...
    """.trimIndent()
}

fun List<Task>.getTitles(): List<String> = this.map { it.title }

fun List<Task>.findByPartialName(partialName: String): List<Task> = 
    this.filter { it.title.contains(partialName, ignoreCase = true) }

fun List<Task>.calculateTotalPriority(): Int = 
    this.sumOf { it.calculatePriority() }