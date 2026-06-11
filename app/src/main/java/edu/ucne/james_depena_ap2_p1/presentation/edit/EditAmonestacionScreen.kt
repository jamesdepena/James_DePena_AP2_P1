package edu.ucne.james_depena_ap2_p1.presentation.edit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun EditAmonestacionScreen(
    amonestacionId: Int,
    viewModel: EditAmonestacionViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(amonestacionId) {
        viewModel.onEvent(EditAmonestacionUiEvent.Load(amonestacionId))
    }

    LaunchedEffect(state.saved, state.deleted) {
        if (state.saved || state.deleted) {
            onBack()
        }
    }

    EditAmonestacionBody(
        state = state,
        onEvent = viewModel::onEvent,
        onBack = onBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditAmonestacionBody(
    state: EditAmonestacionUiState,
    onEvent: (EditAmonestacionUiEvent) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Crear Amonestación") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(8.dp)
        ) {
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                ) {

                    OutlinedTextField(
                        value = state.nombres,
                        onValueChange = { onEvent(EditAmonestacionUiEvent.NombresChanged(it)) },
                        label = { Text("Nombres") },
                        isError = state.nombresError != null,
                        modifier = Modifier.fillMaxWidth()
                    )

                    state.nombresError?.let { Text(text = it, color = Color.Red) }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = state.razon,
                        onValueChange = { onEvent(EditAmonestacionUiEvent.RazonChanged(it)) },
                        label = { Text("Razón") },
                        isError = state.razonError != null,
                        modifier = Modifier.fillMaxWidth()
                    )

                    state.razonError?.let { Text(text = it, color = Color.Red) }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = state.monto,
                        onValueChange = { onEvent(EditAmonestacionUiEvent.MontoChanged(it)) },
                        label = { Text("Monto") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = state.montoError != null,
                        modifier = Modifier.fillMaxWidth()
                    )

                    state.montoError?.let { Text(text = it, color = Color.Red) }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        OutlinedButton(
                            onClick = { onEvent(EditAmonestacionUiEvent.Save) },
                            enabled = !state.isSaving
                        ) {
                            Icon(Icons.Default.Edit, contentDescription = "Editar")
                            Text("Guardar")
                        }

                        if (!state.isNew) {
                            OutlinedButton(
                                onClick = { onEvent(EditAmonestacionUiEvent.Delete) },
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
                                enabled = !state.isDeleting
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EditAmonestacionPreview() {
    EditAmonestacionBody(
        state = EditAmonestacionUiState(
            nombres = "Luis",
        ),
        onEvent = { },
        onBack = { }
    )
}