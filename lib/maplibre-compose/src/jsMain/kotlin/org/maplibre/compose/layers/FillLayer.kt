package org.maplibre.compose.layers

import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.value.BooleanValue
import org.maplibre.compose.expressions.value.ColorValue
import org.maplibre.compose.expressions.value.DpOffsetValue
import org.maplibre.compose.expressions.value.FloatValue
import org.maplibre.compose.expressions.value.ImageValue
import org.maplibre.compose.expressions.value.TranslateAnchor
import org.maplibre.compose.sources.Source

import org.maplibre.compose.util.toJsExpression

internal actual class FillLayer actual constructor(id: String, source: Source) :
  FeatureLayer(source) {

  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.FillLayerSpecification>()
    spec.id = id
    spec.type = "fill"
    spec.source = source.id
  }

  actual override var sourceLayer: String
    get() = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.FillLayerSpecification>().`source-layer` ?: ""
    set(value) {
      impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.FillLayerSpecification>().`source-layer` = value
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

  actual fun setFillSortKey(sortKey: CompiledExpression<FloatValue>) {
    setLayoutProperty("fill-sort-key", sortKey.toJsExpression())
  }

  actual fun setFillAntialias(antialias: CompiledExpression<BooleanValue>) {
    setPaintProperty("fill-antialias", antialias.toJsExpression())
  }

  actual fun setFillOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("fill-opacity", opacity.toJsExpression())
  }

  actual fun setFillColor(color: CompiledExpression<ColorValue>) {
    setPaintProperty("fill-color", color.toJsExpression())
  }

  actual fun setFillOutlineColor(outlineColor: CompiledExpression<ColorValue>) {
    setPaintProperty("fill-outline-color", outlineColor.toJsExpression())
  }

  actual fun setFillTranslate(translate: CompiledExpression<DpOffsetValue>) {
    setPaintProperty("fill-translate", translate.toJsExpression())
  }

  actual fun setFillTranslateAnchor(translateAnchor: CompiledExpression<TranslateAnchor>) {
    setPaintProperty("fill-translate-anchor", translateAnchor.toJsExpression())
  }

  actual fun setFillPattern(pattern: CompiledExpression<ImageValue>) {
    setPaintProperty("fill-pattern", pattern.toJsExpression())
  }
}
