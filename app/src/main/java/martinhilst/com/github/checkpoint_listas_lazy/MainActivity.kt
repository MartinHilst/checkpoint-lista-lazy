package martinhilst.com.github.checkpoint_listas_lazy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.tooling.preview.Preview
import martinhilst.com.github.checkpoint_listas_lazy.ui.theme.CheckpointlistaslazyTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import martinhilst.com.github.checkpoint_listas_lazy.components.FelineCard
import martinhilst.com.github.checkpoint_listas_lazy.components.GenusCard
import martinhilst.com.github.checkpoint_listas_lazy.model.Feline
import martinhilst.com.github.checkpoint_listas_lazy.repository.getAllFelines
import martinhilst.com.github.checkpoint_listas_lazy.repository.getFelinesByGenus

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CheckpointlistaslazyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FelinesScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun FelinesScreen(modifier: Modifier = Modifier) {
    var searchTextState by remember { mutableStateOf("") }
    var FelinesListState by remember { mutableStateOf(getAllFelines()) }

    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Meus Felinos favoritos",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = searchTextState,
            onValueChange = { searchTextState = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = "Nome do gênero") },
            trailingIcon = {
                IconButton(onClick = { FelinesListState = getFelinesByGenus(searchTextState) }) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = ""
                    )
                }
            }
        )
        // Botão de limpar filtro
        if (searchTextState.isNotEmpty() || FelinesListState != getAllFelines()) {
            Text(
                text = "Limpar filtro",
                modifier = Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .clickable {
                        searchTextState = ""
                        FelinesListState = getAllFelines()
                    },
                fontWeight = FontWeight.SemiBold,
                color = androidx.compose.ui.graphics.Color.Blue
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(){
            items(FelinesListState){ game ->
                GenusCard(feline = game, onClick = {
                    searchTextState = game.genus
                    FelinesListState = getFelinesByGenus(game.genus)
                })
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn() {
            items(FelinesListState) {
                FelineCard(feline = it)
            }
        }
    }
}

@Preview(showBackground = true, name = "Felines Screen Preview")
@Composable
fun PreviewFelinesScreen() {
    CheckpointlistaslazyTheme {
        FelinesScreen()
    }
}

@Preview(showBackground = true, name = "Genus Card Preview")
@Composable
fun PreviewGenusCard() {
    CheckpointlistaslazyTheme {
        GenusCard(feline = Feline(1, "Example Game", "Example Genus", 2023))
    }
}

@Preview(showBackground = true, name = "Game Card Preview")
@Composable
fun PreviewGameCard() {
    CheckpointlistaslazyTheme {
        FelineCard(feline = Feline(1, "Example Game", "Example Genus", 2023))
    }
}