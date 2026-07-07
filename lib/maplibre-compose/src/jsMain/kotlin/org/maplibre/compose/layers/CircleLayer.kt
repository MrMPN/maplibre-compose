package org.maplibre.compose.layers

import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.value.BooleanValue
import org.maplibre.compose.expressions.value.CirclePitchAlignment
import org.maplibre.compose.expressions.value.CirclePitchScale
import org.maplibre.compose.expressions.value.ColorValue
import org.maplibre.compose.expressions.value.DpOffsetValue
import org.maplibre.compose.expressions.value.DpValue
import org.maplibre.compose.expressions.value.FloatValue
import org.maplibre.compose.expressions.value.TranslateAnchor
import org.maplibre.compose.sources.Source
import org.maplibre.compose.util.toJsExpression

internal actual class CircleLayer actual constructor(id: String, source: Source) :
  FeatureLayer(source) {
  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.CircleLayerSpecification>()
    spec.id = id
    spec.type = "circle"
    spec.source = source.id
  }

  actual override var sourceLayer: String
    get() = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.CircleLayerSpecification>().`source-layer` ?: ""
    set(value) {
      impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.CircleLayerSpecification>().`source-layer` = value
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

  actual fun setCircleSortKey(sortKey: CompiledExpression<FloatValue>) {
    setLayoutProperty("circle-sort-key", sortKey.toJsExpression())
  }

  actual fun setCircleRadius(radius: CompiledExpression<DpValue>) {
    setPaintProperty("circle-radius", radius.toJsExpression())
  }

  actual fun setCircleColor(color: CompiledExpression<ColorValue>) {
    setPaintProperty("circle-color", color.toJsExpression())
  }

  actual fun setCircleBlur(blur: CompiledExpression<FloatValue>) {
    setPaintProperty("circle-blur", blur.toJsExpression())
  }

  actual fun setCircleOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("circle-opacity", opacity.toJsExpression())
  }

  actual fun setCircleTranslate(translate: CompiledExpression<DpOffsetValue>) {
    setPaintProperty("circle-translate", translate.toJsExpression())
  }

  actual fun setCircleTranslateAnchor(translateAnchor: CompiledExpression<TranslateAnchor>) {
    setPaintProperty("circle-translate-anchor", translateAnchor.toJsExpression())
  }

  actual fun setCirclePitchScale(pitchScale: CompiledExpression<CirclePitchScale>) {
    setPaintProperty("circle-pitch-scale", pitchScale.toJsExpression())
  }

  actual fun setCirclePitchAlignment(pitchAlignment: CompiledExpression<CirclePitchAlignment>) {
    setPaintProperty("circle-pitch-alignment", pitchAlignment.toJsExpression())
  }

  actual fun setCircleStrokeWidth(strokeWidth: CompiledExpression<DpValue>) {
    setPaintProperty("circle-stroke-width", strokeWidth.toJsExpression())
  }

  actual fun setCircleStrokeColor(strokeColor: CompiledExpression<ColorValue>) {
    setPaintProperty("circle-stroke-color", strokeColor.toJsExpression())
  }

  actual fun setCircleStrokeOpacity(strokeOpacity: CompiledExpression<FloatValue>) {
    setPaintProperty("circle-stroke-opacity", strokeOpacity.toJsExpression())
  }
}
