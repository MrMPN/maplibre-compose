package org.maplibre.compose.layers

import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.value.ColorValue
import org.maplibre.compose.expressions.value.FloatValue
import org.maplibre.compose.expressions.value.ImageValue

import org.maplibre.compose.util.toJsExpression

internal actual class BackgroundLayer actual constructor(id: String) : Layer() {

  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.BackgroundLayerSpecification>()
    spec.id = id
    spec.type = "background"
  }

  actual fun setBackgroundColor(color: CompiledExpression<ColorValue>) {
    setPaintProperty("background-color", color.toJsExpression())
  }

  actual fun setBackgroundPattern(pattern: CompiledExpression<ImageValue>) {
    setPaintProperty("background-pattern", pattern.toJsExpression())
  }

  actual fun setBackgroundOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("background-opacity", opacity.toJsExpression())
  }
}
