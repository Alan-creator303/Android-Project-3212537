package com.example.shakeit.data

// the options that come with the app, so the screen does not hold the data
object OptionCatalog {

    val sports = listOf(
        "🏃 Running", "🏀 Basketball", "⚽ Soccer", "🏋️ Fitness",
        "🏊 Swimming", "🏸 Badminton", "🚴 Cycling", "🎾 Tennis", "🏓 Table Tennis"
    )

    val food = listOf(
        "🍔 Burger", "🍟 Fries", "🥩 Steak", "🥤 Cola",
        "🥪 Sandwich", "🍕 Pizza", "🍜 Noodles", "🧃 Juice"
    )

    val daily = listOf(
        "📚 Homework", "📖 Reading", "🎉 Party", "🛌 Rest"
    )

    // the categories in the order we show them
    val categories = listOf(
        "Sports" to sports,
        "Food" to food,
        "Daily Tasks" to daily
    )
}
