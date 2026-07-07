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

internal actual class FillExtrusionLayer actual constructor(id: String, source: Source) :
  FeatureLayer(source) {
  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.FillExtrusionLayerSpecification>()
    spec.id = id
    spec.type = "fill-extrusion"
    spec.source = source.id
  }

  actual override var sourceLayer: String
    get() = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.FillExtrusionLayerSpecification>().`source-layer` ?: ""
    set(value) {
      impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.FillExtrusionLayerSpecification>().`source-layer` = value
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

  actual fun setFillExtrusionOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("fill-extrusion-opacity", opacity.toJsExpression())
  }

  actual fun setFillExtrusionColor(color: CompiledExpression<ColorValue>) {
    setPaintProperty("fill-extrusion-color", color.toJsExpression())
  }

  actual fun setFillExtrusionTranslate(translate: CompiledExpression<DpOffsetValue>) {
    setPaintProperty("fill-extrusion-translate", translate.toJsExpression())
  }

  actual fun setFillExtrusionTranslateAnchor(anchor: CompiledExpression<TranslateAnchor>) {
    setPaintProperty("fill-extrusion-translate-anchor", anchor.toJsExpression())
  }

  actual fun setFillExtrusionPattern(pattern: CompiledExpression<ImageValue>) {
    setPaintProperty("fill-extrusion-pattern", pattern.toJsExpression())
  }

  actual fun setFillExtrusionHeight(height: CompiledExpression<FloatValue>) {
    setPaintProperty("fill-extrusion-height", height.toJsExpression())
  }

  actual fun setFillExtrusionBase(base: CompiledExpression<FloatValue>) {
    setPaintProperty("fill-extrusion-base", base.toJsExpression())
  }

  actual fun setFillExtrusionVerticalGradient(verticalGradient: CompiledExpression<BooleanValue>) {
    setPaintProperty("fill-extrusion-vertical-gradient", verticalGradient.toJsExpression())
  }
}
