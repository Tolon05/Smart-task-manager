// presentation/viewmodel/TaskFilter.kt
enum class TaskFilter(val title: String) {
    ALL("Все задачи"),
    TODAY("Сегодня"),
    WEEK("На этой неделе"),
    OVERDUE("Просроченные"),
    HIGH_PRIORITY("Высокий приоритет"),
    FAVORITES("Избранное")
}