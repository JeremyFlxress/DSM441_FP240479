package com.example.guia10_jetpack.viewmodel
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.guia10_jetpack.Data.sampleCarreras
import com.example.guia10_jetpack.Model.Materia

class CarrerasViewModel : ViewModel() {
    private val _carreras = mutableStateOf(sampleCarreras)
    val carreras: State<Map<String, List<Materia>>> = _carreras
    fun buscarMateriaPorCodigo(codigo: String): Materia? {
        return _carreras.value.values.flatten().firstOrNull { it.codigo ==
                codigo }
    }
}
