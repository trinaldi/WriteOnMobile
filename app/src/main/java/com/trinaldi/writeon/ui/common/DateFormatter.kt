package com.trinaldi.writeon.ui.common

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateFormatter {

    private val weekdayFormatter =
        DateTimeFormatter.ofPattern("EEEE", Locale.ENGLISH)

    private val dateFormatter =
        DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH)

    fun weekday(date: String): String =
        LocalDate.parse(date).format(weekdayFormatter)

    fun fullDate(date: String): String =
        LocalDate.parse(date).format(dateFormatter)
}