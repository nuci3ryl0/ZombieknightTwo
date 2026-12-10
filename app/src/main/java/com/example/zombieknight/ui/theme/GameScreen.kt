package com.example.zombieknight.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import com.example.zombieknight.game.Input

private const val TICK_NANO = 1_000_000_000
private val Green = Color(25, 200, 25)

class GlassFonts(val pixel: FontFamily, val title: FontFamily)


@Compasable
fun GameScreen(
    world: World,
    input: Input,
    textures: Texturestore,
    font: GameFonts
){

    var hud by remember { mutableStateOf(world.gane.hud()) }
}