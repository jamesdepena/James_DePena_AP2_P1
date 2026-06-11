package edu.ucne.james_depena_ap2_p1.presentation.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListAmonestacionScreen(
    viewModel: ListAmonestacionViewModel = hiltViewModel(),
    createAmonestacion: () -> Unit,
    goToAmonestacion: (Int) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ListAmonestacionBody(
        state = state,
        onEvent = { event ->
            when (event) {
                is ListAmonestacionUiEvent.Edit -> goToAmonestacion(event.id)
                is ListAmonestacionUiEvent.CreateNew -> createAmonestacion()
                else -> viewModel.onEvent(event)
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListAmonestacionBody(
    state: ListAmonestacionUiState,
    onEvent: (ListAmonestacionUiEvent) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val numberFormat = NumberFormat.getNumberInstance(Locale("es", "DO"))
    val decimalFormat = NumberFormat.getNumberInstance(Locale("es", "DO")).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Lista de Amonestaciones") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { onEvent(ListAmonestacionUiEvent.CreateNew) }) {
                Icon(Icons.Default.Add, contentDescription = "Crear Amonestación")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 80.dp)
        ) {
            OutlinedTextField(
                value = state.filtroNombre,
                onValueChange = { onEvent(ListAmonestacionUiEvent.FiltroNombreChanged(it)) },
                label = { Text("Filtrar por nombre") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(6.dp))

            OutlinedTextField(
                value = state.filtroRazon,
                onValueChange = { onEvent(ListAmonestacionUiEvent.FiltroRazonChanged(it)) },
                label = { Text("Filtrar por razón") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(10.dp))

            if (state.filtradas.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No hay amonestaciones registradas.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.filtradas, key = { it.amonestacionId }) { item ->
                        ListAmonestacionItem(
                            amonestacion = item,
                            onClick = { onEvent(ListAmonestacionUiEvent.Edit(item.amonestacionId)) }
                        )
                    }
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Total registros:", fontWeight = FontWeight.SemiBold)
                        Text(numberFormat.format(state.amonestacionesTotales), fontWeight = FontWeight.Bold)
                    }

                    Spacer(Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Total penalizaciones:", fontWeight = FontWeight.SemiBold)
                        Text(decimalFormat.format(state.sumaTotalMonto), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun ListAmonestacionItem(
    amonestacion: Amonestacion,
    onClick: () -> Unit
) {
    val decimalFormat = NumberFormat.getNumberInstance(Locale("es", "DO")).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = amonestacion.nombres, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(text = amonestacion.razon, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = decimalFormat.format(amonestacion.monto), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            }
            IconButton(onClick = onClick) {
                Icon(Icons.Default.Edit, contentDescription = "Editar Amonestación")
            }
        }
    }
}