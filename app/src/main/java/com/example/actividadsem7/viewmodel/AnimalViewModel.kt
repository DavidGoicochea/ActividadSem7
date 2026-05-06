package com.example.actividadsem7.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.actividadsem7.model.Animal
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class AnimalViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    private val animalsCollection = db.collection("animals")

    private val _animals = MutableStateFlow<List<Animal>>(emptyList())
    val animals: StateFlow<List<Animal>> = _animals

    init {
        getAnimals()
    }

    private fun getAnimals() {
        animalsCollection.addSnapshotListener { snapshot, e ->
            if (e != null) return@addSnapshotListener
            if (snapshot != null) {
                val animalList = snapshot.toObjects(Animal::class.java)
                _animals.value = animalList
            }
        }
    }

    fun addAnimal(animal: Animal, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        viewModelScope.launch {
            try {
                val newDocRef = animalsCollection.document()
                val animalWithId = animal.copy(id = newDocRef.id)
                newDocRef.set(animalWithId).await()
                onSuccess()
            } catch (e: Exception) {
                onFailure(e)
            }
        }
    }
}
