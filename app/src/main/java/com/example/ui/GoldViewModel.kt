package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ClabeUtil
import com.example.data.local.GoldDatabase
import com.example.data.local.TransactionEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class UiState(
    val transactions: List<TransactionEntity> = emptyList(),
    val clabeInput: String = "",
    val amountInput: String = "",
    val conceptInput: String = "",
    val isClabeValid: Boolean = false,
    val detectedBank: String = "",
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val isProcessing: Boolean = false
)

class GoldViewModel(application: Application) : AndroidViewModel(application) {
    private val db = GoldDatabase.getDatabase(application, viewModelScope)
    private val dao = db.transactionDao()

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        // Collect Flow reactively for rendering up to 120 FPS
        viewModelScope.launch {
            dao.getAllTransactions().collectLatest { list ->
                _uiState.value = _uiState.value.copy(transactions = list)
            }
        }
    }

    fun onClabeChanged(newClabe: String) {
        if (newClabe.length <= 18 && newClabe.all { it.isDigit() }) {
            val isValid = ClabeUtil.validateClabe(newClabe)
            val bank = if (newClabe.length >= 3) ClabeUtil.getBankName(newClabe) else ""
            _uiState.value = _uiState.value.copy(
                clabeInput = newClabe,
                isClabeValid = isValid,
                detectedBank = bank,
                successMessage = null,
                errorMessage = null
            )
        }
    }

    fun onAmountChanged(newAmount: String) {
        // Only allow valid numeric string format
        if (newAmount.isEmpty() || newAmount.toDoubleOrNull() != null) {
            _uiState.value = _uiState.value.copy(
                amountInput = newAmount,
                successMessage = null,
                errorMessage = null
            )
        }
    }

    fun onConceptChanged(newConcept: String) {
        _uiState.value = _uiState.value.copy(
            conceptInput = newConcept,
            successMessage = null,
            errorMessage = null
        )
    }

    fun executeTransfer() {
        val state = _uiState.value
        val amount = state.amountInput.toDoubleOrNull() ?: 0.0
        if (!state.isClabeValid || state.amountInput.isEmpty() || amount <= 0.0) {
            _uiState.value = _uiState.value.copy(errorMessage = "Por favor ingrese un monto y CLABE válidos.")
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = _uiState.value.copy(
                isProcessing = true,
                errorMessage = null,
                successMessage = null
            )

            // Simulate small delays for premium network call visual feedback
            kotlinx.coroutines.delay(1200)

            val concept = state.conceptInput.trim().ifEmpty { "Transferencia Activa STP Sandbox" }
            val newTx = TransactionEntity(
                id = "STP-TX-${(100000..999999).random()}",
                clabeOrigen = "646180123456789012", // Fix source CLABE
                clabeDestino = state.clabeInput,
                monto = amount,
                concepto = concept,
                fecha = java.time.Instant.now().toString(),
                status = "COMPLETED"
            )

            dao.insert(newTx)

            _uiState.value = _uiState.value.copy(
                isProcessing = false,
                clabeInput = "",
                amountInput = "",
                conceptInput = "",
                successMessage = "Transferencia ejecutada e indexada con éxito."
            )
        }
    }
}
