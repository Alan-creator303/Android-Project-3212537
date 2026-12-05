package com.example.shakeit.logic

// the small pieces of logic that the screens need
object DecisionMaker {

    // pick one option at random
    fun pick(options: List<String>): String {
        return options.random()
    }

    // how far to turn the wheel so the chosen slice is under the pointer
    fun wheelAngleFor(index: Int): Float {
        val slice = 360f / 6f
        val middleOfSlice = (index % 6) * slice + slice / 2f
        return 360f * 3f + (270f - middleOfSlice)
    }
}
