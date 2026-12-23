package com.sjlyes.miniapp.util

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

private val timeOnly = DateTimeFormatter.ofPattern("HH:mm")
private val monthDay = DateTimeFormatter.ofPattern("M月d日 HH:mm")
private val fullDate = DateTimeFormatter.ofPattern("yyyy年M月d日 HH:mm")

/** 把时间戳变成「今天 14:30 / 明天 09:00 / 3月5日 08:00」这样的文案。 */
fun formatDateTime(timestamp: Long): String {
    if (timestamp <= 0L) return ""
    val dateTime = Instant.ofEpochMilli(timestamp).atZone(ZoneId.systemDefault())
    val date = dateTime.toLocalDate()
    val today = LocalDate.now()
    return when {
        date == today -> "今天 ${dateTime.format(timeOnly)}"
        date == today.plusDays(1) -> "明天 ${dateTime.format(timeOnly)}"
        date == today.minusDays(1) -> "昨天 ${dateTime.format(timeOnly)}"
        date.year == today.year -> dateTime.format(monthDay)
        else -> dateTime.format(fullDate)
    }
}

/** 是否已经过期。 */
fun isOverdue(timestamp: Long): Boolean = timestamp > 0L && timestamp < System.currentTimeMillis()
