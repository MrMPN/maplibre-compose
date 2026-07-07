package org.maplibre.compose.layers

import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.value.BooleanValue
import org.maplibre.compose.expressions.value.ColorValue
import org.maplibre.compose.expressions.value.DpOffsetValue
import org.maplibre.compose.expressions.value.DpPaddingValue
import org.maplibre.compose.expressions.value.DpValue
import org.maplibre.compose.expressions.value.FloatOffsetValue
import org.maplibre.compose.expressions.value.FloatValue
import org.maplibre.compose.expressions.value.FormattedValue
import org.maplibre.compose.expressions.value.IconPitchAlignment
import org.maplibre.compose.expressions.value.IconRotationAlignment
import org.maplibre.compose.expressions.value.IconTextFit
import org.maplibre.compose.expressions.value.ImageValue
import org.maplibre.compose.expressions.value.ListValue
import org.maplibre.compose.expressions.value.StringValue
import org.maplibre.compose.expressions.value.SymbolAnchor
import org.maplibre.compose.expressions.value.SymbolOverlap
import org.maplibre.compose.expressions.value.SymbolPlacement
import org.maplibre.compose.expressions.value.SymbolZOrder
import org.maplibre.compose.expressions.value.TextJustify
import org.maplibre.compose.expressions.value.TextPitchAlignment
import org.maplibre.compose.expressions.value.TextRotationAlignment
import org.maplibre.compose.expressions.value.TextTransform
import org.maplibre.compose.expressions.value.TextVariableAnchorOffsetValue
import org.maplibre.compose.expressions.value.TextWritingMode
import org.maplibre.compose.expressions.value.TranslateAnchor
import org.maplibre.compose.sources.Source
import org.maplibre.compose.util.toJsExpression

internal actual class SymbolLayer actual constructor(id: String, source: Source) :
  FeatureLayer(source) {
  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.SymbolLayerSpecification>()
    spec.id = id
    spec.type = "symbol"
    spec.source = source.id
  }

  actual override var sourceLayer: String
    get() = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.SymbolLayerSpecification>().`source-layer` ?: ""
    set(value) {
      impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.SymbolLayerSpecification>().`source-layer` = value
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

  actual fun setSymbolPlacement(placement: CompiledExpression<SymbolPlacement>) {
    setLayoutProperty("symbol-placement", placement.toJsExpression())
  }

  actual fun setSymbolSpacing(spacing: CompiledExpression<DpValue>) {
    setLayoutProperty("symbol-spacing", spacing.toJsExpression())
  }

  actual fun setSymbolAvoidEdges(avoidEdges: CompiledExpression<BooleanValue>) {
    setLayoutProperty("symbol-avoid-edges", avoidEdges.toJsExpression())
  }

  actual fun setSymbolSortKey(sortKey: CompiledExpression<FloatValue>) {
    setLayoutProperty("symbol-sort-key", sortKey.toJsExpression())
  }

  actual fun setSymbolZOrder(zOrder: CompiledExpression<SymbolZOrder>) {
    setLayoutProperty("symbol-z-order", zOrder.toJsExpression())
  }

  actual fun setIconAllowOverlap(allowOverlap: CompiledExpression<BooleanValue>) {
    setLayoutProperty("icon-allow-overlap", allowOverlap.toJsExpression())
  }

  actual fun setIconOverlap(overlap: CompiledExpression<StringValue>) {
    setLayoutProperty("icon-overlap", overlap.toJsExpression())
  }

  actual fun setIconIgnorePlacement(ignorePlacement: CompiledExpression<BooleanValue>) {
    setLayoutProperty("icon-ignore-placement", ignorePlacement.toJsExpression())
  }

  actual fun setIconOptional(optional: CompiledExpression<BooleanValue>) {
    setLayoutProperty("icon-optional", optional.toJsExpression())
  }

  actual fun setIconRotationAlignment(
    rotationAlignment: CompiledExpression<IconRotationAlignment>
  ) {
    setLayoutProperty("icon-rotation-alignment", rotationAlignment.toJsExpression())
  }

  actual fun setIconSize(size: CompiledExpression<FloatValue>) {
    setLayoutProperty("icon-size", size.toJsExpression())
  }

  actual fun setIconTextFit(textFit: CompiledExpression<IconTextFit>) {
    setLayoutProperty("icon-text-fit", textFit.toJsExpression())
  }

  actual fun setIconTextFitPadding(textFitPadding: CompiledExpression<DpPaddingValue>) {
    setLayoutProperty("icon-text-fit-padding", textFitPadding.toJsExpression())
  }

  actual fun setIconImage(image: CompiledExpression<ImageValue>) {
    setLayoutProperty("icon-image", image.toJsExpression())
  }

  actual fun setIconRotate(rotate: CompiledExpression<FloatValue>) {
    setLayoutProperty("icon-rotate", rotate.toJsExpression())
  }

  actual fun setIconPadding(padding: CompiledExpression<DpPaddingValue>) {
    setLayoutProperty("icon-padding", padding.toJsExpression())
  }

  actual fun setIconKeepUpright(keepUpright: CompiledExpression<BooleanValue>) {
    setLayoutProperty("icon-keep-upright", keepUpright.toJsExpression())
  }

  actual fun setIconOffset(offset: CompiledExpression<DpOffsetValue>) {
    setLayoutProperty("icon-offset", offset.toJsExpression())
  }

  actual fun setIconAnchor(anchor: CompiledExpression<SymbolAnchor>) {
    setLayoutProperty("icon-anchor", anchor.toJsExpression())
  }

  actual fun setIconPitchAlignment(pitchAlignment: CompiledExpression<IconPitchAlignment>) {
    setLayoutProperty("icon-pitch-alignment", pitchAlignment.toJsExpression())
  }

  actual fun setIconOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("icon-opacity", opacity.toJsExpression())
  }

  actual fun setIconColor(color: CompiledExpression<ColorValue>) {
    setPaintProperty("icon-color", color.toJsExpression())
  }

  actual fun setIconHaloColor(haloColor: CompiledExpression<ColorValue>) {
    setPaintProperty("icon-halo-color", haloColor.toJsExpression())
  }

  actual fun setIconHaloWidth(haloWidth: CompiledExpression<DpValue>) {
    setPaintProperty("icon-halo-width", haloWidth.toJsExpression())
  }

  actual fun setIconHaloBlur(haloBlur: CompiledExpression<DpValue>) {
    setPaintProperty("icon-halo-blur", haloBlur.toJsExpression())
  }

  actual fun setIconTranslate(translate: CompiledExpression<DpOffsetValue>) {
    setPaintProperty("icon-translate", translate.toJsExpression())
  }

  actual fun setIconTranslateAnchor(translateAnchor: CompiledExpression<TranslateAnchor>) {
    setPaintProperty("icon-translate-anchor", translateAnchor.toJsExpression())
  }

  actual fun setTextPitchAlignment(pitchAlignment: CompiledExpression<TextPitchAlignment>) {
    setLayoutProperty("text-pitch-alignment", pitchAlignment.toJsExpression())
  }

  actual fun setTextRotationAlignment(
    rotationAlignment: CompiledExpression<TextRotationAlignment>
  ) {
    setLayoutProperty("text-rotation-alignment", rotationAlignment.toJsExpression())
  }

  actual fun setTextField(field: CompiledExpression<FormattedValue>) {
    setLayoutProperty("text-field", field.toJsExpression())
  }

  actual fun setTextFont(font: CompiledExpression<ListValue<StringValue>>) {
    setLayoutProperty("text-font", font.toJsExpression())
  }

  actual fun setTextSize(size: CompiledExpression<DpValue>) {
    setLayoutProperty("text-size", size.toJsExpression())
  }

  actual fun setTextMaxWidth(maxWidth: CompiledExpression<FloatValue>) {
    setLayoutProperty("text-max-width", maxWidth.toJsExpression())
  }

  actual fun setTextLineHeight(lineHeight: CompiledExpression<FloatValue>) {
    setLayoutProperty("text-line-height", lineHeight.toJsExpression())
  }

  actual fun setTextLetterSpacing(letterSpacing: CompiledExpression<FloatValue>) {
    setLayoutProperty("text-letter-spacing", letterSpacing.toJsExpression())
  }

  actual fun setTextJustify(justify: CompiledExpression<TextJustify>) {
    setLayoutProperty("text-justify", justify.toJsExpression())
  }

  actual fun setTextRadialOffset(radialOffset: CompiledExpression<FloatValue>) {
    setLayoutProperty("text-radial-offset", radialOffset.toJsExpression())
  }

  actual fun setTextVariableAnchor(variableAnchor: CompiledExpression<ListValue<SymbolAnchor>>) {
    setLayoutProperty("text-variable-anchor", variableAnchor.toJsExpression())
  }

  actual fun setTextVariableAnchorOffset(
    variableAnchorOffset: CompiledExpression<TextVariableAnchorOffsetValue>
  ) {
    setLayoutProperty("text-variable-anchor-offset", variableAnchorOffset.toJsExpression())
  }

  actual fun setTextAnchor(anchor: CompiledExpression<SymbolAnchor>) {
    setLayoutProperty("text-anchor", anchor.toJsExpression())
  }

  actual fun setTextMaxAngle(maxAngle: CompiledExpression<FloatValue>) {
    setLayoutProperty("text-max-angle", maxAngle.toJsExpression())
  }

  actual fun setTextWritingMode(writingMode: CompiledExpression<ListValue<TextWritingMode>>) {
    setLayoutProperty("text-writing-mode", writingMode.toJsExpression())
  }

  actual fun setTextRotate(rotate: CompiledExpression<FloatValue>) {
    setLayoutProperty("text-rotate", rotate.toJsExpression())
  }

  actual fun setTextPadding(padding: CompiledExpression<DpValue>) {
    setLayoutProperty("text-padding", padding.toJsExpression())
  }

  actual fun setTextKeepUpright(keepUpright: CompiledExpression<BooleanValue>) {
    setLayoutProperty("text-keep-upright", keepUpright.toJsExpression())
  }

  actual fun setTextTransform(transform: CompiledExpression<TextTransform>) {
    setLayoutProperty("text-transform", transform.toJsExpression())
  }

  actual fun setTextOffset(offset: CompiledExpression<FloatOffsetValue>) {
    setLayoutProperty("text-offset", offset.toJsExpression())
  }

  actual fun setTextAllowOverlap(allowOverlap: CompiledExpression<BooleanValue>) {
    setLayoutProperty("text-allow-overlap", allowOverlap.toJsExpression())
  }

  actual fun setTextOverlap(overlap: CompiledExpression<SymbolOverlap>) {
    setLayoutProperty("text-overlap", overlap.toJsExpression())
  }

  actual fun setTextIgnorePlacement(ignorePlacement: CompiledExpression<BooleanValue>) {
    setLayoutProperty("text-ignore-placement", ignorePlacement.toJsExpression())
  }

  actual fun setTextOptional(optional: CompiledExpression<BooleanValue>) {
    setLayoutProperty("text-optional", optional.toJsExpression())
  }

  actual fun setTextOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("text-opacity", opacity.toJsExpression())
  }

  actual fun setTextColor(color: CompiledExpression<ColorValue>) {
    setPaintProperty("text-color", color.toJsExpression())
  }

  actual fun setTextHaloColor(haloColor: CompiledExpression<ColorValue>) {
    setPaintProperty("text-halo-color", haloColor.toJsExpression())
  }

  actual fun setTextHaloWidth(haloWidth: CompiledExpression<DpValue>) {
    setPaintProperty("text-halo-width", haloWidth.toJsExpression())
  }

  actual fun setTextHaloBlur(haloBlur: CompiledExpression<DpValue>) {
    setPaintProperty("text-halo-blur", haloBlur.toJsExpression())
  }

  actual fun setTextTranslate(translate: CompiledExpression<DpOffsetValue>) {
    setPaintProperty("text-translate", translate.toJsExpression())
  }

  actual fun setTextTranslateAnchor(translateAnchor: CompiledExpression<TranslateAnchor>) {
    setPaintProperty("text-translate-anchor", translateAnchor.toJsExpression())
  }
}
