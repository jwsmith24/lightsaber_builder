package com.example.lightsaberworkbench.ui


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lightsaberworkbench.domain.model.CrystalColor
import com.example.lightsaberworkbench.domain.model.EmitterMod
import com.example.lightsaberworkbench.domain.model.HiltStyle
import com.example.lightsaberworkbench.domain.model.LightSaber
import com.example.lightsaberworkbench.ui.viewmodel.ForgeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgeScreen(viewModel: ForgeViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val savedSabers by viewModel.savedLightsabers.collectAsState(initial = emptyList())
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Lightsaber Forge") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(scrollState)
            ,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "Pick your components!", style = MaterialTheme.typography.titleMedium)

            SectionTitle(text = "Crystals")
            EnumChips(
                options = CrystalColor.entries.toList(),
                selected = uiState.parts.crystalColor,
                label = {it.name},
                onSelected = viewModel::onCrystalSelected
            )

            SectionTitle(text = "Hilt")
            EnumChips(
                options = HiltStyle.entries.toList(),
                selected = uiState.parts.hiltStyle,
                label = {it.name},
                onSelected = viewModel::onHiltSelected
            )

            SectionTitle(text = "Emitter Mod")
            EnumChips(
                options = EmitterMod.entries.toList(),
                selected = uiState.parts.emitterMod,
                label = {it.name},
                onSelected = viewModel::onEmitterSelected
            )

            Button(
                onClick = viewModel::onAssembleClicked,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Assemble") }

            uiState.errorMessage?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }

            uiState.assembledLightSaber?.let { saber ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(saber.name, style = MaterialTheme.typography.titleLarge)
                        Text("Power: ${saber.stats.power}")
                        Text("Stability: ${saber.stats.stability}")
                        Text("Finesse: ${saber.stats.finesse}")
                    }
                }
            }

            SectionTitle("Saved Lightsabers")

            savedSabers.forEach { SaberEntry(it) }

        }
    }
}
@Composable
private fun SaberEntry(saber: LightSaber) {

    val saberColor: Color = when(saber.parts.crystalColor) {
        CrystalColor.BLUE -> Color.Blue
        CrystalColor.RED -> Color.Red
        CrystalColor.GREEN -> Color.Green
        CrystalColor.YELLOW -> Color.Yellow
    }

    Row() {
        Text(
            text = "${saber.name} - Power: ${saber.stats.power} - Color: ",
            style = MaterialTheme.typography.bodyMedium,
        )

        Text(
            text = saber.parts.crystalColor.name.lowercase().replaceFirstChar { it.uppercase()},
            color = saberColor,
            style = MaterialTheme.typography.bodyMedium,
        )
    }

}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleSmall)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun <T> EnumChips(
    options: List<T>,
    selected: T,
    label: (T) -> String,
    onSelected: (T) -> Unit
) {
    LazyRow (horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(options) { option ->
            FilterChip(
                selected = option == selected,
                onClick = { onSelected(option) },
                label = { Text(label(option)) }
            )
        }
    }
}