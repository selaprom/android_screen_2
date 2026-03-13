package kh.com.sela.it.model

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.Color

data class CardObject(
    val label: String,
    val icon: ImageVector, // More flexible
    val primaryColor: Color,
    val secondaryColor: Color
)