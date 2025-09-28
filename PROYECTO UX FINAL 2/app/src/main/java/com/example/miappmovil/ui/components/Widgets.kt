package com.example.miappmovil.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.miappmovil.ui.theme.Emerald
import com.example.miappmovil.ui.theme.EmeraldContainer
import com.example.miappmovil.ui.theme.OutlinePill
import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Mic
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

@Composable
fun FilledField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        placeholder = { Text(placeholder) },
        shape = RoundedCornerShape(10.dp),         // esquinas suaves (como el mock)
        colors = TextFieldDefaults.colors(
            // fondo gris claro (igual al mock). Usa el de tu Theme:
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            errorContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            // SIN líneas/bordes:
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            cursorColor = MaterialTheme.colorScheme.onSurface
        )
    )
}

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Emerald)
    ) { Text(text, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun OutlineButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = Emerald),
        border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.6.dp)
    ) { Text(text, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SocialButton(label: String, @DrawableRes iconRes: Int?, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(18.dp)
    ) {
        if (iconRes != null) {
            Image(
                painter = painterResource(iconRes),
                contentDescription = label,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(12.dp))
        }
        Text(label)
    }
}

@Composable
fun BrandBadge() {
    Box(
        Modifier
            .size(88.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(EmeraldContainer),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.Mic,
            contentDescription = "Record AI",
            tint = Emerald,                // verde marca
            modifier = Modifier.size(38.dp)
        )
    }
}

@Composable
fun LabeledDivider(text: String, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Divider(Modifier.weight(1f))
        Text(text, modifier = Modifier.padding(horizontal = 12.dp), color = Color.Gray)
        Divider(Modifier.weight(1f))
    }
}

@Composable
fun ChipPill(text: String, selected: Boolean, onClick: () -> Unit, padH: Dp = 14.dp) {
    val bg = if (selected) Emerald.copy(alpha = .12f) else Color.Transparent
    val borderColor = if (selected) Emerald else OutlinePill
    Surface(
        shape = RoundedCornerShape(50),
        tonalElevation = 0.dp,
        color = bg,
        modifier = Modifier
            .border(1.dp, borderColor, RoundedCornerShape(50))
    ) {
        Text(
            text,
            modifier = Modifier
                .padding(horizontal = padH, vertical = 10.dp),
            color = if (selected) Emerald else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun NumberBadge(n: Int) {
    Surface(
        shape = CircleShape,
        color = Color.Transparent,
        border = BorderStroke(1.2.dp, OutlinePill)
    ) {
        Text(
            "$n",
            modifier = Modifier.size(38.dp).wrapContentHeight(Alignment.CenterVertically),
            textAlign = TextAlign.Center
        )
    }
}

