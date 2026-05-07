package com.example.aplicacionesmobilesprimeraapp

object MatchRepository {

    // Horas en UTC — se convierten a Ecuador (UTC-5) automáticamente
    fun getMockMatches(): List<Match> = listOf(

        // --- 12 JUN ---
        Match(1,  "México",       "Polonia",         "2026-06-12", "17:00", "AT&T Stadium",        "Dallas",          "Grupo B"),
        Match(2,  "Argentina",    "Arabia Saudita",  "2026-06-12", "20:00", "SoFi Stadium",         "Los Ángeles",     "Grupo C"),

        // --- 13 JUN ---
        Match(3,  "Dinamarca",    "Túnez",           "2026-06-13", "14:00", "MetLife Stadium",      "Nueva York",      "Grupo A"),
        Match(4,  "Brasil",       "Serbia",          "2026-06-13", "17:00", "Estadio Azteca",       "Ciudad de México","Grupo G"),
        Match(5,  "Bélgica",      "Canadá",          "2026-06-13", "20:00", "BC Place",             "Vancouver",       "Grupo F"),

        // --- 14 JUN ---
        Match(6,  "España",       "Costa Rica",      "2026-06-14", "14:00", "SoFi Stadium",         "Los Ángeles",     "Grupo E"),
        Match(7,  "Alemania",     "Japón",           "2026-06-14", "17:00", "AT&T Stadium",         "Dallas",          "Grupo E"),
        Match(8,  "Marruecos",    "Croacia",         "2026-06-14", "20:00", "Levi's Stadium",       "San Francisco",   "Grupo F"),

        // --- 15 JUN ---
        Match(9,  "Francia",      "Australia",       "2026-06-15", "14:00", "Estadio Azteca",       "Ciudad de México","Grupo D"),
        Match(10, "Portugal",     "Ghana",           "2026-06-15", "17:00", "Hard Rock Stadium",    "Miami",           "Grupo H"),
        Match(11, "Uruguay",      "Corea del Sur",   "2026-06-15", "20:00", "SoFi Stadium",         "Los Ángeles",     "Grupo H"),

        // --- 16 JUN ---
        Match(12, "Inglaterra",   "Irán",            "2026-06-16", "14:00", "MetLife Stadium",      "Nueva York",      "Grupo B"),
        Match(13, "Senegal",      "Países Bajos",    "2026-06-16", "17:00", "BC Place",             "Vancouver",       "Grupo A"),
        Match(14, "Ecuador",      "Qatar",           "2026-06-16", "20:00", "Levi's Stadium",       "San Francisco",   "Grupo A"),

        // --- 17 JUN ---
        Match(15, "Estados Unidos","Gales",          "2026-06-17", "14:00", "Rose Bowl",            "Los Ángeles",     "Grupo B"),
        Match(16, "México",       "Argentina",       "2026-06-17", "17:00", "AT&T Stadium",         "Dallas",          "Grupo C"),
        Match(17, "Polonia",      "Arabia Saudita",  "2026-06-17", "20:00", "Estadio Azteca",       "Ciudad de México","Grupo C"),

        // --- 18 JUN ---
        Match(18, "Francia",      "Dinamarca",       "2026-06-18", "14:00", "SoFi Stadium",         "Los Ángeles",     "Grupo D"),
        Match(19, "Australia",    "Túnez",           "2026-06-18", "17:00", "Hard Rock Stadium",    "Miami",           "Grupo D"),
        Match(20, "España",       "Alemania",        "2026-06-18", "20:00", "MetLife Stadium",      "Nueva York",      "Grupo E"),

        // --- 19 JUN ---
        Match(21, "Japón",        "Costa Rica",      "2026-06-19", "14:00", "BC Place",             "Vancouver",       "Grupo E"),
        Match(22, "Bélgica",      "Marruecos",       "2026-06-19", "17:00", "Levi's Stadium",       "San Francisco",   "Grupo F"),
        Match(23, "Croacia",      "Canadá",          "2026-06-19", "20:00", "Rose Bowl",            "Los Ángeles",     "Grupo F"),

        // --- 20 JUN ---
        Match(24, "Brasil",       "Suiza",           "2026-06-20", "14:00", "AT&T Stadium",         "Dallas",          "Grupo G"),
        Match(25, "Serbia",       "Camerún",         "2026-06-20", "17:00", "Estadio Azteca",       "Ciudad de México","Grupo G"),
        Match(26, "Portugal",     "Uruguay",         "2026-06-20", "20:00", "SoFi Stadium",         "Los Ángeles",     "Grupo H"),

        // --- 21 JUN ---
        Match(27, "Corea del Sur","Ghana",           "2026-06-21", "14:00", "Hard Rock Stadium",    "Miami",           "Grupo H"),
        Match(28, "Ecuador",      "Senegal",         "2026-06-21", "17:00", "BC Place",             "Vancouver",       "Grupo A"),
        Match(29, "Países Bajos", "Qatar",           "2026-06-21", "20:00", "MetLife Stadium",      "Nueva York",      "Grupo A"),

        // --- 22 JUN ---
        Match(30, "Inglaterra",   "Estados Unidos",  "2026-06-22", "14:00", "Levi's Stadium",       "San Francisco",   "Grupo B"),
        Match(31, "Irán",         "Gales",           "2026-06-22", "17:00", "Rose Bowl",            "Los Ángeles",     "Grupo B"),
        Match(32, "Argentina",    "Polonia",         "2026-06-22", "20:00", "AT&T Stadium",         "Dallas",          "Grupo C"),

        // --- 23 JUN ---
        Match(33, "México",       "Arabia Saudita",  "2026-06-23", "20:00", "Estadio Azteca",       "Ciudad de México","Grupo C"),
        Match(34, "Australia",    "Dinamarca",       "2026-06-23", "14:00", "SoFi Stadium",         "Los Ángeles",     "Grupo D"),
        Match(35, "Túnez",        "Francia",         "2026-06-23", "17:00", "Hard Rock Stadium",    "Miami",           "Grupo D"),

        // --- 24 JUN ---
        Match(36, "Japón",        "España",          "2026-06-24", "14:00", "BC Place",             "Vancouver",       "Grupo E"),
        Match(37, "Costa Rica",   "Alemania",        "2026-06-24", "17:00", "MetLife Stadium",      "Nueva York",      "Grupo E"),
        Match(38, "Canadá",       "Marruecos",       "2026-06-24", "20:00", "Rose Bowl",            "Los Ángeles",     "Grupo F"),

        // --- 25 JUN ---
        Match(39, "Bélgica",      "Croacia",         "2026-06-25", "14:00", "AT&T Stadium",         "Dallas",          "Grupo F"),
        Match(40, "Camerún",      "Suiza",           "2026-06-25", "17:00", "Levi's Stadium",       "San Francisco",   "Grupo G"),
        Match(41, "Brasil",       "Serbia",          "2026-06-25", "20:00", "Estadio Azteca",       "Ciudad de México","Grupo G"),

        // --- 26 JUN ---
        Match(42, "Ghana",        "Uruguay",         "2026-06-26", "14:00", "Hard Rock Stadium",    "Miami",           "Grupo H"),
        Match(43, "Corea del Sur","Portugal",        "2026-06-26", "17:00", "SoFi Stadium",         "Los Ángeles",     "Grupo H"),
        Match(44, "Qatar",        "Ecuador",         "2026-06-26", "20:00", "BC Place",             "Vancouver",       "Grupo A"),
        Match(45, "Senegal",      "Países Bajos",    "2026-06-26", "20:00", "MetLife Stadium",      "Nueva York",      "Grupo A")
    )

    fun groupMatchesByDate(matches: List<Match>): Map<String, List<Match>> {
        return matches.groupBy { it.date }
    }
}