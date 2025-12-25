package com.example.pixeleaters.people

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pixeleaters.core.Async
import com.example.pixeleaters.people.data.PeopleDirectory
import com.example.pixeleaters.people.model.Person
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PeopleListViewModel(
    private val directory: PeopleDirectory = PeopleDirectory()
) : ViewModel() {

    private val _ui = MutableStateFlow<Async<List<Person>>>(Async.Pending)
    val ui: StateFlow<Async<List<Person>>> = _ui.asStateFlow()

    fun reload() {
        viewModelScope.launch {
            _ui.value = Async.Pending
            directory.fetchAll()
                .onSuccess { list ->
                    _ui.value = if (list.isEmpty()) Async.Empty else Async.Ready(list)
                }
                .onFailure { e ->
                    _ui.value = Async.Failed(e.message ?: "Unknown error")
                }
        }
    }

    init {
        reload()
    }
}


