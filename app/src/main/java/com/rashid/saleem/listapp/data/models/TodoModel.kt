package com.rashid.saleem.listapp.data.models

data class TodoModel(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val isSelected: Boolean = false
)

fun dummyTodoList() = listOf(
    TodoModel(
        id = 1,
        title = "Buy Groceries",
        description = "Purchase milk, bread, eggs, and fresh vegetables from the supermarket.",
        isCompleted = false
    ),
    TodoModel(
        id = 2,
        title = "Morning Workout",
        description = "Do a 30-minute cardio session followed by stretching.",
        isCompleted = false
    ),
    TodoModel(
        id = 3,
        title = "Pay Electricity Bill",
        description = "Settle the monthly electricity bill online before the due date.",
        isCompleted = false
    ),
    TodoModel(
        id = 4,
        title = "Team Meeting",
        description = "Join the scheduled project status meeting at 10 AM via Zoom.",
        isCompleted = false
    ),
    TodoModel(
        id = 5,
        title = "Call Mom",
        description = "Catch up with Mom and ask about her recent health checkup.",
        isCompleted = false
    ),
    TodoModel(
        id = 6,
        title = "Finish Report",
        description = "Complete the Q3 financial report and send it to the manager.",
        isCompleted = false
    ),
    TodoModel(
        id = 7,
        title = "Water Plants",
        description = "Water indoor plants and check soil moisture for outdoor plants.",
        isCompleted = false
    ),
    TodoModel(
        id = 8,
        title = "Doctor Appointment",
        description = "Visit the clinic at 5 PM for the routine health checkup.",
        isCompleted = false
    ),
    TodoModel(
        id = 9,
        title = "Read Book",
        description = "Read 20 pages of the book 'Atomic Habits' before bedtime.",
        isCompleted = false
    ),
    TodoModel(
        id = 10,
        title = "Weekly Cleaning",
        description = "Vacuum living room, clean kitchen counters, and dust furniture.",
        isCompleted = false
    ),
    // ... continue same pattern until 50 items ...
    TodoModel(
        id = 50,
        title = "Journal Writing",
        description = "Write down daily reflections and gratitude notes.",
        isCompleted = false
    )
)

