package com.rashid.saleem.listapp.data.models

data class TodoModel(
    val id: Int,
    val title: String,
    val description: String,
)

fun dummyTodoList() = listOf(
    TodoModel(
        id = 1,
        title = "Buy Groceries",
        description = "Purchase milk, bread, eggs, and fresh vegetables from the supermarket."
    ),
    TodoModel(
        id = 2,
        title = "Morning Workout",
        description = "Do a 30-minute cardio session followed by stretching."
    ),
    TodoModel(
        id = 3,
        title = "Pay Electricity Bill",
        description = "Settle the monthly electricity bill online before the due date."
    ),
    TodoModel(
        id = 4,
        title = "Team Meeting",
        description = "Join the scheduled project status meeting at 10 AM via Zoom."
    ),
    TodoModel(
        id = 5,
        title = "Call Mom",
        description = "Catch up with Mom and ask about her recent health checkup."
    ),
    TodoModel(
        id = 6,
        title = "Finish Report",
        description = "Complete the Q3 financial report and send it to the manager."
    ),
    TodoModel(
        id = 7,
        title = "Water Plants",
        description = "Water indoor plants and check soil moisture for outdoor plants."
    ),
    TodoModel(
        id = 8,
        title = "Doctor Appointment",
        description = "Visit the clinic at 5 PM for the routine health checkup."
    ),
    TodoModel(
        id = 9,
        title = "Read Book",
        description = "Read 20 pages of the book 'Atomic Habits' before bedtime."
    ),
    TodoModel(
        id = 10,
        title = "Weekly Cleaning",
        description = "Vacuum living room, clean kitchen counters, and dust furniture."
    ),
    TodoModel(
        id = 11,
        title = "Update Resume",
        description = "Add recent projects and skills to the resume document."
    ),
    TodoModel(
        id = 12,
        title = "Study Kotlin",
        description = "Learn about coroutines and practice with sample projects."
    ),
    TodoModel(
        id = 13,
        title = "Prepare Presentation",
        description = "Work on slides for the upcoming client pitch."
    ),
    TodoModel(
        id = 14,
        title = "Plan Weekend Trip",
        description = "Decide on destination, book tickets, and make a packing list."
    ),
    TodoModel(
        id = 15,
        title = "Organize Desk",
        description = "Clear clutter, arrange files, and wipe down the work desk."
    ),
    TodoModel(
        id = 16,
        title = "Respond to Emails",
        description = "Reply to pending work emails and clear the inbox."
    ),
    TodoModel(
        id = 17,
        title = "Cook Dinner",
        description = "Prepare pasta with salad and set the table for family."
    ),
    TodoModel(
        id = 18,
        title = "Backup Data",
        description = "Backup important documents and photos to cloud storage."
    ),
    TodoModel(
        id = 19,
        title = "Learn New Recipe",
        description = "Try baking a chocolate cake by following an online tutorial."
    ),
    TodoModel(
        id = 20,
        title = "Meditation",
        description = "Spend 15 minutes meditating to relax and improve focus."
    ),
    TodoModel(
        id = 21,
        title = "Morning Walk",
        description = "Take a brisk 20-minute walk around the neighborhood."
    ),
    TodoModel(
        id = 22,
        title = "Laundry",
        description = "Wash clothes and fold them neatly after drying."
    ),
    TodoModel(
        id = 23,
        title = "Plan Weekly Meals",
        description = "Create a menu for the week and note ingredients to buy."
    ),
    TodoModel(
        id = 24,
        title = "Clean Fridge",
        description = "Remove expired items and wipe shelves for hygiene."
    ),
    TodoModel(
        id = 25,
        title = "Call Friend",
        description = "Check in with an old friend and catch up on life events."
    ),
    TodoModel(
        id = 26,
        title = "Review Budget",
        description = "Analyze monthly expenses and adjust savings goals."
    ),
    TodoModel(
        id = 27,
        title = "Update LinkedIn Profile",
        description = "Add new skills and certifications to professional profile."
    ),
    TodoModel(
        id = 28,
        title = "Learn Jetpack Compose",
        description = "Build a small app to practice Compose UI basics."
    ),
    TodoModel(
        id = 29,
        title = "Walk the Dog",
        description = "Take the dog for a 30-minute evening walk."
    ),
    TodoModel(
        id = 30,
        title = "Declutter Closet",
        description = "Sort old clothes and set aside items to donate."
    ),
    TodoModel(
        id = 31,
        title = "Online Course",
        description = "Complete one module from the online programming course."
    ),
    TodoModel(
        id = 32,
        title = "Prepare Lunch",
        description = "Cook a healthy meal with rice, chicken, and vegetables."
    ),
    TodoModel(
        id = 33,
        title = "Check Bank Account",
        description = "Review recent transactions and check account balance."
    ),
    TodoModel(
        id = 34,
        title = "Plan Family Outing",
        description = "Decide location for the weekend picnic with family."
    ),
    TodoModel(
        id = 35,
        title = "Clean Car",
        description = "Wash and vacuum the car for a fresh look."
    ),
    TodoModel(
        id = 36,
        title = "Pay Credit Card Bill",
        description = "Clear outstanding credit card dues before due date."
    ),
    TodoModel(
        id = 37,
        title = "Attend Webinar",
        description = "Join the online webinar on mobile app development."
    ),
    TodoModel(
        id = 38,
        title = "Stretch Exercises",
        description = "Do 15 minutes of yoga stretches to relax muscles."
    ),
    TodoModel(
        id = 39,
        title = "Meal Prep",
        description = "Chop vegetables and cook rice for next day’s lunch."
    ),
    TodoModel(
        id = 40,
        title = "Organize Files",
        description = "Arrange digital files into folders and delete duplicates."
    ),
    TodoModel(
        id = 41,
        title = "Check Emails",
        description = "Respond to urgent emails and archive old ones."
    ),
    TodoModel(
        id = 42,
        title = "Plan Shopping List",
        description = "Make a list of items needed for household shopping."
    ),
    TodoModel(
        id = 43,
        title = "Visit Library",
        description = "Return borrowed books and pick up new reads."
    ),
    TodoModel(
        id = 44,
        title = "Evening Walk",
        description = "Stroll for 20 minutes to relax after dinner."
    ),
    TodoModel(
        id = 45,
        title = "Prepare Breakfast",
        description = "Cook oatmeal with fruits for a healthy start."
    ),
    TodoModel(
        id = 46,
        title = "Organize Photos",
        description = "Sort old photos into albums and back them up."
    ),
    TodoModel(
        id = 47,
        title = "Check News",
        description = "Read today’s top headlines and world updates."
    ),
    TodoModel(
        id = 48,
        title = "Practice Coding",
        description = "Solve at least two algorithm problems online."
    ),
    TodoModel(
        id = 49,
        title = "Clean Kitchen",
        description = "Wash dishes, wipe counters, and mop the floor."
    ),
    TodoModel(
        id = 50,
        title = "Journal Writing",
        description = "Write down daily reflections and gratitude notes."
    )
)
