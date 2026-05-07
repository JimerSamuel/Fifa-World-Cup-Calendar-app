package com.example.aplicacionesmobilesprimeraapp

data class Match(
    val id: Int,
    val homeTeam: String,
    val awayTeam: String,
    val date: String,
    val time: String,
    val venue: String,
    val city: String,
    val group: String,
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val status: MatchStatus = MatchStatus.SCHEDULED
)

enum class MatchStatus {
    SCHEDULED, LIVE, FINISHED
}