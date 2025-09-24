package com.example.tweetcollection.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults.contentPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tweetcollection.viewmodels.CategoryViewModel
import java.util.Locale

@Composable
fun CategoryScreen() {
    val categoryViewModel: CategoryViewModel = viewModel()
    val categories: State<List<String>> = categoryViewModel.categories.collectAsState()
    LazyVerticalGrid(
        GridCells.Fixed (2),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.SpaceAround,
    ){
        items(categories.value) {
            CategoryItem(it)
        }
    }
}

@Composable
fun CategoryItem(category: String) {
    Box(
         Modifier.padding(4.dp)
            .size(160.dp)
            .clip(RoundedCornerShape (8.dp))
            .border(1.dp, Color(0xFFEEEEEE)),
         Alignment.BottomCenter
    ) {
        Text(
             text = category,
             18.sp,
             Color.Black,
             Modifier.padding (0.dp, 20.dp),
         MaterialTheme.typography.bodyLarge
        )
    }
}