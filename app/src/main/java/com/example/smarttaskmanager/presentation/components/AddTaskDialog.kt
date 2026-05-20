package com.example.smarttaskmanager.presentation.components

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.smarttaskmanager.domain.model.*
import com.example.smarttaskmanager.presentation.viewmodel.AddTaskViewModel
import com.example.smarttaskmanager.presentation.viewmodel.CategoryViewModel
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskDialog(
    onDismiss: () -> Unit,
    taskToEdit: Task? = null,
    addTaskViewModel: AddTaskViewModel = hiltViewModel(),
    categoryViewModel: CategoryViewModel = hiltViewModel()
) {

    val context = LocalContext.current
    val categoryState by categoryViewModel.state.collectAsState()

    val isEditing = taskToEdit != null

    var title by remember { mutableStateOf(taskToEdit?.title ?: "") }
    var description by remember { mutableStateOf(taskToEdit?.description ?: "") }
    var selectedPriority by remember { mutableStateOf(taskToEdit?.priority ?: Priority.MEDIUM) }
    var selectedCategoryId by remember { mutableStateOf(taskToEdit?.category) }

    var selectedDate by remember {
        mutableStateOf(taskToEdit?.deadline?.toLocalDate() ?: LocalDate.now())
    }

    var selectedTime by remember {
        mutableStateOf(taskToEdit?.deadline?.toLocalTime() ?: LocalTime.now())
    }

    var selectedRepeatType by remember {
        mutableStateOf(taskToEdit?.repeatType ?: RepeatType.NONE)
    }

    var selectedRepeatDay by remember {
        mutableStateOf(taskToEdit?.repeatDayOfWeek)
    }

    var expandedPriority by remember { mutableStateOf(false) }
    var expandedCategory by remember { mutableStateOf(false) }
    var expandedRepeatType by remember { mutableStateOf(false) }
    var expandedRepeatDay by remember { mutableStateOf(false) }

    val deadline = LocalDateTime.of(selectedDate, selectedTime)

    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, day ->
            selectedDate = LocalDate.of(year, month + 1, day)
        },
        selectedDate.year,
        selectedDate.monthValue - 1,
        selectedDate.dayOfMonth
    )

    val timePickerDialog = TimePickerDialog(
        context,
        { _, hour, minute ->
            selectedTime = LocalTime.of(hour, minute)
        },
        selectedTime.hour,
        selectedTime.minute,
        true
    )

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(
                if (isEditing) "Edit Task" else "Add Task"
            )
        },

        text = {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 600.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // TITLE
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Task Title") },
                    singleLine = true
                )

                // DESCRIPTION
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Description") }
                )

                // CATEGORY
                ExposedDropdownMenuBox(
                    expanded = expandedCategory,
                    onExpandedChange = { expandedCategory = !expandedCategory }
                ) {
                    OutlinedTextField(
                        value = categoryState.categories
                            .find { it.id == selectedCategoryId }?.name ?: "",
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        label = { Text("Category") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expandedCategory)
                        }
                    )

                    ExposedDropdownMenu(
                        expanded = expandedCategory,
                        onDismissRequest = { expandedCategory = false }
                    ) {
                        categoryState.categories.forEach { category ->
                            DropdownMenuItem(
                                text = { Text(category.name) },
                                onClick = {
                                    selectedCategoryId = category.id
                                    expandedCategory = false
                                }
                            )
                        }
                    }
                }

                // PRIORITY
                ExposedDropdownMenuBox(
                    expanded = expandedPriority,
                    onExpandedChange = { expandedPriority = !expandedPriority }
                ) {
                    OutlinedTextField(
                        value = selectedPriority.name,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        label = { Text("Priority") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expandedPriority)
                        }
                    )

                    ExposedDropdownMenu(
                        expanded = expandedPriority,
                        onDismissRequest = { expandedPriority = false }
                    ) {
                        Priority.entries.forEach { priority ->
                            DropdownMenuItem(
                                text = { Text(priority.name) },
                                onClick = {
                                    selectedPriority = priority
                                    expandedPriority = false
                                }
                            )
                        }
                    }
                }

                // REPEAT TYPE
                ExposedDropdownMenuBox(
                    expanded = expandedRepeatType,
                    onExpandedChange = { expandedRepeatType = !expandedRepeatType }
                ) {
                    OutlinedTextField(
                        value = selectedRepeatType.name,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        label = { Text("Repeat Type") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expandedRepeatType)
                        }
                    )

                    ExposedDropdownMenu(
                        expanded = expandedRepeatType,
                        onDismissRequest = { expandedRepeatType = false }
                    ) {
                        RepeatType.entries.forEach { type ->
                            DropdownMenuItem(
                                text = { Text(type.name) },
                                onClick = {
                                    selectedRepeatType = type
                                    if (type != RepeatType.WEEKLY) {
                                        selectedRepeatDay = null
                                    }
                                    expandedRepeatType = false
                                }
                            )
                        }
                    }
                }

                // WEEK DAY
                if (selectedRepeatType == RepeatType.WEEKLY) {
                    ExposedDropdownMenuBox(
                        expanded = expandedRepeatDay,
                        onExpandedChange = { expandedRepeatDay = !expandedRepeatDay }
                    ) {
                        OutlinedTextField(
                            value = selectedRepeatDay?.name ?: "",
                            onValueChange = {},
                            readOnly = true,
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth(),
                            label = { Text("Repeat Day") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expandedRepeatDay)
                            }
                        )

                        ExposedDropdownMenu(
                            expanded = expandedRepeatDay,
                            onDismissRequest = { expandedRepeatDay = false }
                        ) {
                            RepeatDayOfWeek.entries.forEach { day ->
                                DropdownMenuItem(
                                    text = { Text(day.name) },
                                    onClick = {
                                        selectedRepeatDay = day
                                        expandedRepeatDay = false
                                    }
                                )
                            }
                        }
                    }
                }

                // DATE
                Button(
                    onClick = { datePickerDialog.show() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Select Date")
                }

                Text("Date: $selectedDate")

                // TIME
                Button(
                    onClick = { timePickerDialog.show() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Select Time")
                }

                Text("Time: $selectedTime")

                // WARNING
                if (categoryState.categories.isEmpty()) {
                    Text(
                        text = "Create category first!",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },

        confirmButton = {
            TextButton(
                onClick = {

                    val repeatValid =
                        selectedRepeatType != RepeatType.WEEKLY ||
                                selectedRepeatDay != null

                    if (
                        title.isNotBlank() &&
                        selectedCategoryId != null &&
                        repeatValid
                    ) {

                        if (isEditing && taskToEdit != null) {

                            addTaskViewModel.updateTask(
                                taskToEdit.copy(
                                    title = title,
                                    description = description,
                                    priority = selectedPriority,
                                    category = selectedCategoryId!!,
                                    deadline = deadline,
                                    repeatType = selectedRepeatType,
                                    repeatDayOfWeek = selectedRepeatDay
                                )
                            )

                        } else {

                            addTaskViewModel.addTask(
                                title = title,
                                description = description,
                                categoryId = selectedCategoryId!!,
                                priority = selectedPriority,
                                deadline = deadline,
                                repeatType = selectedRepeatType,
                                repeatDayOfWeek = selectedRepeatDay
                            )
                        }

                        onDismiss()
                    }
                }
            ) {
                Text(if (isEditing) "Update" else "Save")
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}