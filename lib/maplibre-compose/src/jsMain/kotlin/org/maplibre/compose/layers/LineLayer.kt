package org.maplibre.compose.layers

import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.value.BooleanValue
import org.maplibre.compose.expressions.value.ColorValue
import org.maplibre.compose.expressions.value.DpOffsetValue
import org.maplibre.compose.expressions.value.DpValue
import org.maplibre.compose.expressions.value.FloatValue
import org.maplibre.compose.expressions.value.ImageValue
import org.maplibre.compose.expressions.value.LineCap
import org.maplibre.compose.expressions.value.LineJoin
import org.maplibre.compose.expressions.value.TranslateAnchor
import org.maplibre.compose.expressions.value.VectorValue
import org.maplibre.compose.sources.Source

import org.maplibre.compose.util.toJsExpression

internal actual class LineLayer actual constructor(id: String, source: Source) :
  FeatureLayer(source) {

  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.LineLayerSpecification>()
    spec.id = id
    spec.type = "line"
    spec.source = source.id
  }

  actual override var sourceLayer: String
    get() = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.LineLayerSpecification>().`source-layer` ?: ""
    set(value) {
      impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.LineLayerSpecification>().`source-layer` = value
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

  actual fun setLineCap(cap: CompiledExpression<LineCap>) {
    setLayoutProperty("line-cap", cap.toJsExpression())
  }

  actual fun setLineJoin(join: CompiledExpression<LineJoin>) {
    setLayoutProperty("line-join", join.toJsExpression())
  }

  actual fun setLineMiterLimit(miterLimit: CompiledExpression<FloatValue>) {
    setLayoutProperty("line-miter-limit", miterLimit.toJsExpression())
  }

  actual fun setLineRoundLimit(roundLimit: CompiledExpression<FloatValue>) {
    setLayoutProperty("line-round-limit", roundLimit.toJsExpression())
  }

  actual fun setLineSortKey(sortKey: CompiledExpression<FloatValue>) {
    setLayoutProperty("line-sort-key", sortKey.toJsExpression())
  }

  actual fun setLineOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("line-opacity", opacity.toJsExpression())
  }

  actual fun setLineColor(color: CompiledExpression<ColorValue>) {
    setPaintProperty("line-color", color.toJsExpression())
  }

  actual fun setLineTranslate(translate: CompiledExpression<DpOffsetValue>) {
    setPaintProperty("line-translate", translate.toJsExpression())
  }

  actual fun setLineTranslateAnchor(translateAnchor: CompiledExpression<TranslateAnchor>) {
    setPaintProperty("line-translate-anchor", translateAnchor.toJsExpression())
  }

  actual fun setLineWidth(width: CompiledExpression<DpValue>) {
    setPaintProperty("line-width", width.toJsExpression())
  }

  actual fun setLineGapWidth(gapWidth: CompiledExpression<DpValue>) {
    setPaintProperty("line-gap-width", gapWidth.toJsExpression())
  }

  actual fun setLineOffset(offset: CompiledExpression<DpValue>) {
    setPaintProperty("line-offset", offset.toJsExpression())
  }

  actual fun setLineBlur(blur: CompiledExpression<DpValue>) {
    setPaintProperty("line-blur", blur.toJsExpression())
  }

  actual fun setLineDasharray(dasharray: CompiledExpression<VectorValue<Number>>) {
    setPaintProperty("line-dasharray", dasharray.toJsExpression())
  }

  actual fun setLinePattern(pattern: CompiledExpression<ImageValue>) {
    setPaintProperty("line-pattern", pattern.toJsExpression())
  }

  actual fun setLineGradient(gradient: CompiledExpression<ColorValue>) {
    setPaintProperty("line-gradient", gradient.toJsExpression())
  }
}
