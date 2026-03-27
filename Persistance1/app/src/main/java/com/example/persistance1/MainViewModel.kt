package com.example.persistance1
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository
    val allNotes: LiveData<List<Note>>

    private val _counter = MutableLiveData(0)
    val counter: LiveData<Int> = _counter

    init {
        val dao = NoteDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(dao)
        allNotes = repository.allNotes
    }

    fun increaseCounter() {
        _counter.value = (_counter.value ?: 0) + 1
    }

    fun insertNote(text: String) {
        viewModelScope.launch {
            repository.insert(Note(text = text))
        }
    }
}