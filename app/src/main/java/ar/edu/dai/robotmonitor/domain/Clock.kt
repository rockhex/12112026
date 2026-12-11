package ar.edu.dai.robotmonitor.domain

fun interface Clock { fun nowMs(): Long }

object SystemTimeClock : Clock {
    override fun nowMs(): Long = System.currentTimeMillis()
}
