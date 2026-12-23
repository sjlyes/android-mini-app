package com.sjlyes.miniapp.ui.tasks

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.sjlyes.miniapp.data.AppDatabase
import com.sjlyes.miniapp.data.Task
import com.sjlyes.miniapp.data.TaskRepository
import com.sjlyes.miniapp.reminder.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class TaskFilter(val label: String) {
    ALL("全部"),
    TODO("未完成"),
    DONE("已完成"),
}

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    private val _filter = MutableStateFlow(TaskFilter.ALL)
    val filter: StateFlow<TaskFilter> = _filter.asStateFlow()

    val tasks: StateFlow<List<Task>> = combine(repository.observeTasks(), _filter) { list, f ->
        when (f) {
            TaskFilter.ALL -> list
            TaskFilter.TODO -> list.filter { !it.isDone }
            TaskFilter.DONE -> list.filter { it.isDone }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun setFilter(filter: TaskFilter) {
        _filter.value = filter
    }

    fun save(task: Task) = viewModelScope.launch { repository.save(task) }

    fun setDone(task: Task, done: Boolean) = viewModelScope.launch { repository.setDone(task, done) }

    fun delete(task: Task) = viewModelScope.launch { repository.delete(task) }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = context.applicationContext
                TaskViewModel(
                    TaskRepository(
                        dao = AppDatabase.get(app).taskDao(),
                        scheduler = ReminderScheduler(app),
                    )
                )
            }
        }
    }
}
