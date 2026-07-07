package org.maplibre.compose.layers

import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.value.BooleanValue
import org.maplibre.compose.expressions.value.ColorValue
import org.maplibre.compose.expressions.value.DpValue
import org.maplibre.compose.expressions.value.FloatValue
import org.maplibre.compose.sources.Source

import org.maplibre.compose.util.toJsExpression

internal actual class HeatmapLayer actual constructor(id: String, source: Source) :
  FeatureLayer(source) {
  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.HeatmapLayerSpecification>()
    spec.id = id
    spec.type = "heatmap"
    spec.source = source.id
  }

  actual override var sourceLayer: String
    get() = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.HeatmapLayerSpecification>().`source-layer` ?: ""
    set(value) {
      impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.HeatmapLayerSpecification>().`source-layer` = value
    }

  actual override fun setFilter(filter: CompiledExpression<BooleanValue>) {
    val jsFilter = filter.toJsExpression()
    val implObj = impl.asDynamic()
    if (jsFilter == null) {
      js("delete implObj.filter")
      if (map?.getLayer(id) != null) map?.setFilter(id, null)
    } else {
      implObj.filter = jsFilter
      if (map?.getLayer(id) != null) map?.setFilter(id, jsFilter.unsafeCast<Array<Any>>())
    }
  }

  actual fun setHeatmapRadius(radius: CompiledExpression<DpValue>) {
    setPaintProperty("heatmap-radius", radius.toJsExpression())
  }

  actual fun setHeatmapWeight(weight: CompiledExpression<FloatValue>) {
    setPaintProperty("heatmap-weight", weight.toJsExpression())
  }

  actual fun setHeatmapIntensity(intensity: CompiledExpression<FloatValue>) {
    setPaintProperty("heatmap-intensity", intensity.toJsExpression())
  }

  actual fun setHeatmapColor(color: CompiledExpression<ColorValue>) {
    setPaintProperty("heatmap-color", color.toJsExpression())
  }

  actual fun setHeatmapOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("heatmap-opacity", opacity.toJsExpression())
  }
}
