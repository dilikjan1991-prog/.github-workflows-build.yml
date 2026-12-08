package com.syncstay.app.ui.screens.properties

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.syncstay.app.data.model.Property

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertiesScreen(
    onBack: () -> Unit,
    onPropertyClick: (Long) -> Unit
) {
    // Временные данные (позже заменим на базу данных)
    val properties = remember {
        listOf(
            Property(1, "Дом у моря", "Батуми", airbnbIcalUrl = "https://...", bookingIcalUrl = "https://..."),
            Property(2, "Квартира в центре", "Тбилиси"),
            Property(3, "Вилла с видом", "Кобулети"),
            Property(4, "Апартаменты у парка", "Батуми"),
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Мои объекты") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO: Добавить объект */ }) {
                        Icon(Icons.Default.Add, contentDescription = "Добавить")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(properties) { property ->
                PropertyListItem(
                    property = property,
                    onClick = { onPropertyClick(property.id) }
                )
            }
        }
    }
}

@Composable
fun PropertyListItem(
    property: Property,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(40.dp),
                shape = MaterialTheme.shapes.medium,
                color = Color(property.color).copy(alpha = 0.15f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = null,
                        tint = Color(property.color)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = property.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                if (property.address.isNotBlank()) {
                    Text(
                        text = property.address,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (property.airbnbIcalUrl.isNotBlank()) {
                        AssistChip(
                            onClick = {},
                            label = { Text("Airbnb", style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                    if (property.bookingIcalUrl.isNotBlank()) {
                        AssistChip(
                            onClick = {},
                            label = { Text("Booking", style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }
            }
        }
    }
}
