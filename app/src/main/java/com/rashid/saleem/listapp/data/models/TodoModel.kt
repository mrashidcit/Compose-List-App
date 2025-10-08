package com.rashid.saleem.listapp.data.models

import java.time.LocalDate

data class TodoModel(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val isSelected: Boolean = false,
    val createdAt: LocalDate,
    val presentableCreatedAt: String = "",
)

fun dummyTodoList() = listOf(
    // 10-Sep-2025 (15 entries)
    TodoModel(1, "Buy Groceries", "Purchase milk, bread, eggs, and fresh vegetables from the supermarket.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(2, "Morning Workout", "Do a 30-minute cardio session followed by stretching.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(3, "Pay Electricity Bill", "Settle the monthly electricity bill online before the due date.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(4, "Team Meeting", "Join the scheduled project status meeting at 10 AM via Zoom.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(5, "Call Mom", "Catch up with Mom and ask about her recent health checkup.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(6, "Finish Report", "Complete the Q3 financial report and send it to the manager.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(7, "Water Plants", "Water indoor plants and check soil moisture for outdoor plants.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(8, "Doctor Appointment", "Visit the clinic at 5 PM for the routine health checkup.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(9, "Read Book", "Read 20 pages of the book 'Atomic Habits' before bedtime.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(10, "Weekly Cleaning", "Vacuum living room, clean kitchen counters, and dust furniture.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(11, "Prepare Presentation", "Work on slides for Friday’s client presentation.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(12, "Car Wash", "Take the car to the service station for washing and vacuuming.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(13, "Update Resume", "Add recent projects and skills to the resume.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(14, "Plan Weekend Trip", "Research nearby places and book tickets for the weekend trip.", false, false, LocalDate.of(2025, 9, 10)),
    TodoModel(15, "Buy Birthday Gift", "Purchase a thoughtful gift for Sarah’s birthday.", false, false, LocalDate.of(2025, 9, 10)),

    // 11-Sep-2025 (10 entries)
    TodoModel(16, "Organize Desk", "Clean and organize the office desk for a tidy workspace.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(17, "Call Bank", "Resolve issues with online banking credentials.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(18, "Watch Tutorial", "Watch a Kotlin coroutines tutorial on YouTube.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(19, "Backup Files", "Backup project files to Google Drive.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(20, "Grocery List Update", "Add cereals and fruits to the grocery list.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(21, "Plan Meals", "Create a healthy meal plan for the upcoming week.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(22, "Evening Walk", "Go for a 20-minute evening walk after dinner.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(23, "Respond to Emails", "Clear inbox and respond to pending client emails.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(24, "Clean Refrigerator", "Remove expired items and wipe down shelves.", false, false, LocalDate.of(2025, 9, 11)),
    TodoModel(25, "Laundry", "Wash clothes and fold clean laundry.", false, false, LocalDate.of(2025, 9, 11)),

    // 12-Sep-2025 (8 entries)
    TodoModel(26, "Budget Planning", "Review monthly expenses and update budget sheet.", false, false, LocalDate.of(2025, 9, 12)),
    TodoModel(27, "Pick Up Package", "Collect the online order from the courier service.", false, false, LocalDate.of(2025, 9, 12)),
    TodoModel(28, "Test App Build", "Run the latest build and verify bug fixes.", false, false, LocalDate.of(2025, 9, 12)),
    TodoModel(29, "Learn New Recipe", "Try making homemade pasta for dinner.", false, false, LocalDate.of(2025, 9, 12)),
    TodoModel(30, "Meditation", "Practice 15 minutes of mindfulness meditation.", false, false, LocalDate.of(2025, 9, 12)),
    TodoModel(31, "Call Friend", "Catch up with college friend over the phone.", false, false, LocalDate.of(2025, 9, 12)),
    TodoModel(32, "Buy Stationery", "Purchase pens, notebooks, and sticky notes.", false, false, LocalDate.of(2025, 9, 12)),
    TodoModel(33, "Clean Garage", "Sort out old boxes and organize tools.", false, false, LocalDate.of(2025, 9, 12)),

    // 14-Sep-2025 (10 entries)
    TodoModel(34, "Install Updates", "Update system software and apps on laptop. Update system software and apps on laptop.Update system software and apps on laptop.Update system software and apps on laptop.Update system software and apps on laptop.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(35, "Practice Guitar", "Play guitar for at least 20 minutes.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(36, "Order Medicines", "Buy prescribed medicines online.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(37, "Fix Bike", "Check and repair the bicycle brakes.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(38, "Organize Photos", "Sort and categorize last month’s photos.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(39, "Morning Journal", "Write 3 things to achieve today.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(40, "Watch Documentary", "Watch a documentary about space exploration.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(41, "Practice Coding", "Solve at least 2 coding problems on LeetCode.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(42, "Declutter Wardrobe", "Sort clothes and donate unused items.", false, false, LocalDate.of(2025, 9, 14)),
    TodoModel(43, "Prepare Lunchbox", "Cook and pack lunch for tomorrow.", false, false, LocalDate.of(2025, 9, 14)),

    // 15-Sep-2025 (7 entries)
    TodoModel(44, "Change Bedsheets", "Replace old bedsheets with fresh ones.", false, false, LocalDate.of(2025, 9, 15)),
    TodoModel(45, "Schedule Dentist Visit", "Book appointment for dental cleaning.", false, false, LocalDate.of(2025, 9, 15)),
    TodoModel(46, "Learn Kotlin DSL", "Read tutorial on Gradle Kotlin DSL basics.", false, false, LocalDate.of(2025, 9, 15)),
    TodoModel(47, "Family Dinner", "Have dinner with family and spend quality time.", false, false, LocalDate.of(2025, 9, 15)),
    TodoModel(48, "Plan Next Week", "Prepare task list and goals for next week.", false, false, LocalDate.of(2025, 9, 15)),
    TodoModel(49, "Clean Shoes", "Polish and clean formal shoes.", false, false, LocalDate.of(2025, 9, 15)),
    TodoModel(50, "Journal Writing", "Write down daily reflections and gratitude notes.", false, false, LocalDate.of(2025, 9, 15))
)

