package br.com.begood.bmp.ui

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Paleta escura do Oficina, compartilhada com o Na Rota e a Listinha. */
internal object Oficina {
    val fundo = Color(0xFF121316)
    val painel = Color(0xFF101014)
    val rebaixo = Color(0xFF060607)
    val texto = Color(0xFFF2F1EE)
    val textoSuave = Color(0x99F2F1EE)
    val linha = Color(0x26F2F1EE)
    val linhaForte = Color(0x66F2F1EE)
    val azul = Color(0xFF2D81FF)
    val destaque = Color(0xFF74AAFF)
    val branco = Color.White
    val sobreBranco = Color(0xFF0B0B0C)
    val erro = Color(0xFFFF6259)
    val sucesso = Color(0xFF5EE089)
}

private val coresOficina = darkColorScheme(
    primary = Oficina.branco,
    onPrimary = Oficina.sobreBranco,
    primaryContainer = Oficina.azul,
    onPrimaryContainer = Oficina.sobreBranco,
    secondary = Oficina.destaque,
    onSecondary = Oficina.sobreBranco,
    secondaryContainer = Color(0xFF182942),
    onSecondaryContainer = Oficina.destaque,
    tertiary = Oficina.sucesso,
    onTertiary = Oficina.sobreBranco,
    background = Oficina.fundo,
    onBackground = Oficina.texto,
    surface = Oficina.fundo,
    onSurface = Oficina.texto,
    surfaceVariant = Oficina.rebaixo,
    onSurfaceVariant = Oficina.textoSuave,
    surfaceContainerLowest = Oficina.rebaixo,
    surfaceContainerLow = Oficina.painel,
    surfaceContainer = Oficina.painel,
    surfaceContainerHigh = Oficina.painel,
    surfaceContainerHighest = Oficina.fundo,
    outline = Oficina.linhaForte,
    outlineVariant = Oficina.linha,
    inverseSurface = Oficina.branco,
    inverseOnSurface = Oficina.sobreBranco,
    inversePrimary = Oficina.sobreBranco,
    error = Oficina.erro,
    onError = Oficina.sobreBranco,
    errorContainer = Color(0xFF44201F),
    onErrorContainer = Color(0xFFFFDAD6),
)

private val cantoReto = RoundedCornerShape(0.dp)
private val formasOficina = Shapes(
    extraSmall = cantoReto,
    small = cantoReto,
    medium = cantoReto,
    large = cantoReto,
    extraLarge = cantoReto,
)

private val tiposPadrao = Typography()
private val tiposOficina = Typography(
    titleLarge = tiposPadrao.titleLarge.copy(fontWeight = FontWeight.SemiBold, fontSize = 20.sp),
    titleMedium = tiposPadrao.titleMedium.copy(fontWeight = FontWeight.SemiBold),
    labelLarge = tiposPadrao.labelLarge.copy(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        letterSpacing = 0.sp,
    ),
    labelMedium = tiposPadrao.labelMedium.copy(fontFamily = FontFamily.Monospace),
    labelSmall = tiposPadrao.labelSmall.copy(fontFamily = FontFamily.Monospace),
)

@Composable
internal fun TemaOficina(conteudo: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = coresOficina,
        shapes = formasOficina,
        typography = tiposOficina,
        content = conteudo,
    )
}
