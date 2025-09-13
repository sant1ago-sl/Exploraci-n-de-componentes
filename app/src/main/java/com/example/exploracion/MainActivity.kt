package com.example.exploracion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.exploracion.ui.theme.ExploracionTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExploracionTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { TopAppBar(title = { Text("Exploración Componentes") }) }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Contenedores()
                        Controles()
                    }
                }
            }
        }
    }
}

// ----------- CONTENEDORES -----------

@Composable
fun Contenedores() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Contenedores", style = MaterialTheme.typography.titleMedium)

        LazyColumnExample()
        LazyRowExample()
        RowButtonsExample()
        SurfaceExample()
        CardExample()
    }
}

@Composable
fun LazyColumnExample() {
    LazyColumn(modifier = Modifier.fillMaxWidth()) {
        items(3) { index ->
            Text("Elemento LazyColumn $index", modifier = Modifier.padding(4.dp))
        }
    }
}

@Composable
fun LazyRowExample() {
    LazyRow(modifier = Modifier.fillMaxWidth()) {
        items(3) { index ->
            Text("Elemento LazyRow $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
fun RowButtonsExample() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        Button(onClick = {}) { Text("Aceptar") }
        Button(onClick = {}) { Text("Rechazar") }
    }
}

@Composable
fun SurfaceExample() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        color = MaterialTheme.colorScheme.primary
    ) {
        Box(contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(id = R.drawable.imagen1),
                contentDescription = "Surface Image",
                modifier = Modifier.size(60.dp)
            )
        }
    }
}

@Composable
fun CardExample() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(id = R.drawable.imagen2),
                contentDescription = "Card Image",
                modifier = Modifier.size(80.dp)
            )
        }
    }
}

// ----------- CONTROLES -----------

@Composable
fun Controles() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Controles", style = MaterialTheme.typography.titleMedium)

        ButtonExample()
        CheckboxExample()
        RadioButtonExample()
        SwitchExample()
        ImageExample()
        IconExample()
        ProgressBarExample()
    }
}

@Composable
fun ButtonExample() {
    Button(onClick = {}) {
        Image(
            painter = painterResource(id = R.drawable.imagen3),
            contentDescription = "Button Image",
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text("Botón")
    }
}

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Spacer(modifier = Modifier.width(8.dp))
        Text("Checkbox")
    }
}

@Composable
fun RadioButtonExample() {
    var selected by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected = selected, onClick = { selected = !selected })
        Spacer(modifier = Modifier.width(8.dp))
        Text("RadioButton")
    }
}

@Composable
fun SwitchExample() {
    var checked by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Switch(checked = checked, onCheckedChange = { checked = it })
        Spacer(modifier = Modifier.width(8.dp))
        Text("Switch")
    }
}

@Composable
fun ImageExample() {
    Image(
        painter = painterResource(id = R.drawable.imagen4),
        contentDescription = "Imagen ejemplo",
        modifier = Modifier.size(100.dp)
    )
}

@Composable
fun IconExample() {
    Icon(
        painter = painterResource(id = R.drawable.imagen5),
        contentDescription = "Icono personalizado",
        modifier = Modifier.size(40.dp)
    )
}

@Composable
fun ProgressBarExample() {
    CircularProgressIndicator()
}

// ----------- PREVIEW -----------

@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    ExploracionTheme {
        Column {
            Contenedores()
            Controles()
        }
    }
}
