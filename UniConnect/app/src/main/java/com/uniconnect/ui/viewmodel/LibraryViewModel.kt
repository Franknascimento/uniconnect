package com.uniconnect.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uniconnect.data.model.Resource
import com.uniconnect.data.repository.UniConnectRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LibraryViewModel(private val repository: UniConnectRepository = UniConnectRepository()) : ViewModel() {

    // Simulação: Obtém os recursos do primeiro grupo do usuário
    private val defaultGroupId = repository.groups.value.firstOrNull()?.id ?: "default_group_id"

    private val _resources = MutableStateFlow<List<Resource>>(emptyList())
    val resources: StateFlow<List<Resource>> = _resources.asStateFlow()

    init {
        loadResources()
    }

    private fun loadResources() {
        viewModelScope.launch {
            // Em um app real, o usuário selecionaria o grupo. Aqui, usamos o primeiro grupo.
            val loadedResources = repository.getResourcesByGroupId(defaultGroupId)
            _resources.value = loadedResources
        }
    }

    fun downloadResource(resource: Resource) {
        // Lógica de download (simulação)
        println("Iniciando download do recurso: ${resource.title} de ${resource.fileUrl}")
    }
}
