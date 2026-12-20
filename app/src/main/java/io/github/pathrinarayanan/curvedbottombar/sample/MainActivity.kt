package io.github.pathrinarayanan.curvedbottombar.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.pathrinarayanan.curvedbottombar.CurvedBottomBar
import io.github.pathrinarayanan.curvedbottombar.FloatedNavigationBar
import io.github.pathrinarayanan.curvedbottombar.model.NavItem
import io.github.pathrinarayanan.curvedbottombar.sample.ui.theme.CurvedBottomBarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CurvedBottomBarTheme {
                SampleScreen()
            }
        }
    }
}

private val tabs = listOf(
    NavItem(Icons.Default.Home, "Home"),
    NavItem(Icons.Default.Search, "Search"),
    NavItem(Icons.Default.FavoriteBorder, "Saved"),
    NavItem(Icons.Default.Person, "Profile"),
)

/** Shows both bars: FloatedNavigationBar as the real bottom bar, CurvedBottomBar with a FAB above it. */
@Composable
fun SampleScreen() {
    var selected by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            FloatedNavigationBar(
                modifier = Modifier.navigationBarsPadding(),
                selectedIndex = selected,
                items = tabs,
                onItemSelected = { selected = it },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("FloatedNavigationBar", style = MaterialTheme.typography.titleMedium)
                Text("Selected: ${tabs[selected].label}", style = MaterialTheme.typography.bodyMedium)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("CurvedBottomBar", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.padding(8.dp))
                CurvedBarDemo()
            }
        }
    }
}

@Composable
private fun CurvedBarDemo() {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
        CurvedBottomBar(
            backgroundColor = MaterialTheme.colorScheme.primaryContainer,
            height = 80.dp,
        ) {
            IconButton(onClick = {}) { Icon(Icons.Default.Home, contentDescription = "Home") }
            IconButton(onClick = {}) { Icon(Icons.Default.Search, contentDescription = "Search") }
            Spacer(Modifier.width(56.dp))
            IconButton(onClick = {}) { Icon(Icons.Default.Notifications, contentDescription = "Alerts") }
            IconButton(onClick = {}) { Icon(Icons.Default.Person, contentDescription = "Profile") }
        }
        FloatingActionButton(onClick = {}, modifier = Modifier.offset(y = (-28).dp)) {
            Icon(Icons.Default.Add, contentDescription = "Add")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SamplePreview() {
    CurvedBottomBarTheme { SampleScreen() }
}
