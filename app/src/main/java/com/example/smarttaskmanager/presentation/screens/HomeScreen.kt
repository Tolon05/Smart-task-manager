package com.example.smarttaskmanager.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.smarttaskmanager.domain.model.Priority
import com.example.smarttaskmanager.domain.model.RepeatType
import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.presentation.components.AddTaskDialog
import com.example.smarttaskmanager.presentation.components.TaskCard
import com.example.smarttaskmanager.presentation.viewmodel.HomeViewModel
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var showMenu by remember { mutableStateOf(false) }           // теперь управляет BottomSheet
    var selectedFilter by remember { mutableStateOf(TaskFilter.ALL) }
    var selectedCategoryId by remember { mutableStateOf<Int?>(null) }

    val filteredTasks = remember(
        state.tasks,
        searchQuery,
        selectedFilter,
        selectedCategoryId
    ) {
        state.tasks
            .filter { task ->
                task.title.contains(searchQuery, ignoreCase = true) ||
                        (task.description?.contains(searchQuery, ignoreCase = true) ?: false)
            }
            .filter { task ->

                val today = LocalDate.now()

                val isDoneToday = when (task.repeatType) {
                    RepeatType.NONE -> task.isCompleted
                    RepeatType.DAILY -> task.lastCompletedDate == today
                    RepeatType.WEEKLY -> task.lastCompletedDate == today
                }

                when (selectedFilter) {

                    TaskFilter.ALL -> true

                    else -> {

                        if (isDoneToday) return@filter false

                        when (selectedFilter) {
                            TaskFilter.TODAY -> task.isToday()
                            TaskFilter.WEEK -> task.isThisWeek()
                            TaskFilter.OVERDUE -> task.isOverdue()
                            TaskFilter.HIGH_PRIORITY -> task.priority == Priority.HIGH
                            TaskFilter.FAVORITES -> task.isFavorite
                            else -> true
                        }
                    }
                }
            }
            .filter { task ->
                selectedCategoryId == null || task.category == selectedCategoryId
            }

            // ================= SORT =================

            .sortedWith(
                compareBy<Task> {

                    when (it.priority) {
                        Priority.HIGH -> 0
                        Priority.MEDIUM -> 1
                        Priority.LOW -> 2
                    }

                }.thenBy {

                    it.deadline

                }
            )
    }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when {
                            selectedFilter != TaskFilter.ALL -> selectedFilter.title
                            selectedCategoryId != null ->
                                state.categories.find { it.id == selectedCategoryId }?.name ?: "Category"
                            else -> "All Tasks"
                        }
                    )
                },
                actions = {
                    IconButton(onClick = { showMenu = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Menu")
                    }
                }
            )
        },
        floatingActionButton = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(end = 16.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                FloatingActionButton(
                    onClick = { viewModel.showAddDialog() },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Task")
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // SEARCH
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                placeholder = { Text("Search tasks...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                singleLine = true
            )

            // LIST
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredTasks, key = { it.id }) { task ->
                    TaskCard(
                        task = task,
                        onComplete = { viewModel.toggleComplete(task) },
                        onFavorite = { viewModel.toggleFavorite(task) },
                        onEdit = { viewModel.editTask(task) },
                        onDelete = { viewModel.deleteTask(task) }
                    )
                }

                if (filteredTasks.isEmpty()) {
                    item {
                        EmptyState(
                            message = if (searchQuery.isNotBlank()) "Nothing found" else "No tasks"
                        )
                    }
                }
            }
        }

        // ==================== FULL SCREEN MENU ====================
        if (showMenu) {
            ModalBottomSheet(
                onDismissRequest = { showMenu = false },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Filters",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    TaskFilter.entries.forEach { filter ->
                        DropdownMenuItem(
                            text = { Text(filter.title) },
                            onClick = {
                                selectedFilter = filter
                                selectedCategoryId = null
                                showMenu = false
                            }
                        )
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    Text(
                        text = "Categories",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    state.categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.name) },
                            onClick = {
                                selectedCategoryId = category.id
                                selectedFilter = TaskFilter.ALL
                                showMenu = false
                            }
                        )
                    }

                    if (selectedCategoryId != null) {
                        DropdownMenuItem(
                            text = { Text("Clear category", color = MaterialTheme.colorScheme.error) },
                            onClick = {
                                selectedCategoryId = null
                                showMenu = false
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }

        // DIALOG
        if (state.showAddDialog || state.taskToEdit != null) {
            AddTaskDialog(
                onDismiss = { viewModel.dismissAddDialog() },
                taskToEdit = state.taskToEdit
            )
        }
    }
}

@Composable
fun EmptyState(message: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

fun Task.isToday(): Boolean =
    this.deadline?.toLocalDate() == LocalDate.now()

fun Task.isThisWeek(): Boolean {
    val today = LocalDate.now()
    val deadlineDate = this.deadline?.toLocalDate() ?: return false
    return deadlineDate in today..today.plusDays(7)
}

fun Task.isOverdue(): Boolean =
    this.deadline?.isBefore(java.time.LocalDateTime.now()) == true && !this.isCompleted