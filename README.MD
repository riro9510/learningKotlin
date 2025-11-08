Overview
As a software developer expanding my mobile development expertise, I wanted to dive deeper into Kotlin's modern language features beyond basic syntax. While I have experience with Flutter and React Native, understanding Kotlin's unique approach to object-oriented programming and functional concepts is crucial for building robust Android applications and exploring Kotlin Multiplatform.

I developed a Task Manager application that demonstrates Kotlin's powerful language features through a practical, real-world scenario. The application models different types of tasks (simple and repetitive) using abstraction and polymorphism, allowing each task type to define its own completion logic and priority calculation while maintaining a consistent interface.

My primary goal was to master Kotlin's distinctive features like data classes, extension functions, when expressions, and property delegates while building a foundation for future mobile app development. The project showcases how Kotlin combines object-oriented and functional programming paradigms to create concise, safe, and expressive code.

https://www.loom.com/share/fdefcbe4528e40d394cca7a5fba4291c


Development Environment
I used Visual Studio Code with the Kotlin Language extension for development, which provided excellent syntax highlighting and basic code completion. For compilation and execution, I'm just runnning from the terminal with
kotlinc src/main/kotlin/Main.kt          src/main/kotlin/managers/*.kt          src/main/kotlin/models/*.kt          src/main/kotlin/utils/*.kt          -include-runtime -d app.jar && java -jar app.jar because for some reason that I still don't understand ./gradlew run no me fue util


The project was written entirely in Kotlin without external libraries, focusing on language fundamentals. Key Kotlin features leveraged include:

Kotlin Standard Library for collections and utility functions

Java Time API for date manipulation (through Kotlin interoperability)

Gradle for project management and dependency handling

Useful Websites
https://kotlinlang.org/docs/home.html - Official language reference and guides

https://play.kotlinlang.org/byExample/overview  - Interactive code examples

https://kotlinlang.org/docs/coding-conventions.html - Official coding conventions

https://www.baeldung.com/kotlin/ - Practical tutorials and examples

https://github.com/JetBrains/kotlin - Source code and issue tracking

Future Work
Add persistence layer to save tasks between application sessions using file I/O or a simple database

Implement task categories and tags for better organization using enum classes and collection operations

Add due dates and reminders leveraging Kotlin's date/time capabilities and coroutines for scheduling

Create a graphical user interface using Jetpack Compose to transition from console to mobile app

Implement task synchronization across devices using REST APIs and Kotlin serialization

Add unit tests using Kotlin Test to ensure code reliability and demonstrate testing practices