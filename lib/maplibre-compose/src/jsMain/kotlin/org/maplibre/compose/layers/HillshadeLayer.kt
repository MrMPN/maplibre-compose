package org.maplibre.compose.layers

import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.value.ColorValue
import org.maplibre.compose.expressions.value.FloatValue
import org.maplibre.compose.expressions.value.IlluminationAnchor
import org.maplibre.compose.sources.Source

import org.maplibre.compose.util.toJsExpression

internal actual class HillshadeLayer actual constructor(id: String, actual val source: Source) :
  Layer() {
  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.HillshadeLayerSpecification>()
    spec.id = id
    spec.type = "hillshade"
    spec.source = source.id
  }

  actual fun setHillshadeIlluminationDirection(direction: CompiledExpression<FloatValue>) {
    setPaintProperty("hillshade-illumination-direction", direction.toJsExpression())
  }

  actual fun setHillshadeIlluminationAnchor(anchor: CompiledExpression<IlluminationAnchor>) {
    setPaintProperty("hillshade-illumination-anchor", anchor.toJsExpression())
  }

  actual fun setHillshadeExaggeration(exaggeration: CompiledExpression<FloatValue>) {
    setPaintProperty("hillshade-exaggeration", exaggeration.toJsExpression())
  }

  actual fun setHillshadeShadowColor(shadowColor: CompiledExpression<ColorValue>) {
    setPaintProperty("hillshade-shadow-color", shadowColor.toJsExpression())
  }

  actual fun setHillshadeHighlightColor(highlightColor: CompiledExpression<ColorValue>) {
    setPaintProperty("hillshade-highlight-color", highlightColor.toJsExpression())
  }

  actual fun setHillshadeAccentColor(accentColor: CompiledExpression<ColorValue>) {
    setPaintProperty("hillshade-accent-color", accentColor.toJsExpression())
  }
}
