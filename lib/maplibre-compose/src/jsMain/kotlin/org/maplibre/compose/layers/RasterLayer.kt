package org.maplibre.compose.layers

import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.value.FloatValue
import org.maplibre.compose.expressions.value.MillisecondsValue
import org.maplibre.compose.expressions.value.RasterResampling
import org.maplibre.compose.sources.Source

import org.maplibre.compose.util.toJsExpression

internal actual class RasterLayer actual constructor(id: String, actual val source: Source) :
  Layer() {
  override val impl: org.maplibre.kmp.js.stylespec.layers.LayerSpecification = js("{}")

  init {
    val spec = impl.unsafeCast<org.maplibre.kmp.js.stylespec.layers.RasterLayerSpecification>()
    spec.id = id
    spec.type = "raster"
    spec.source = source.id
  }

  actual fun setRasterOpacity(opacity: CompiledExpression<FloatValue>) {
    setPaintProperty("raster-opacity", opacity.toJsExpression())
  }

  actual fun setRasterHueRotate(hueRotate: CompiledExpression<FloatValue>) {
    setPaintProperty("raster-hue-rotate", hueRotate.toJsExpression())
  }

  actual fun setRasterBrightnessMin(brightnessMin: CompiledExpression<FloatValue>) {
    setPaintProperty("raster-brightness-min", brightnessMin.toJsExpression())
  }

  actual fun setRasterBrightnessMax(brightnessMax: CompiledExpression<FloatValue>) {
    setPaintProperty("raster-brightness-max", brightnessMax.toJsExpression())
  }

  actual fun setRasterSaturation(saturation: CompiledExpression<FloatValue>) {
    setPaintProperty("raster-saturation", saturation.toJsExpression())
  }

  actual fun setRasterContrast(contrast: CompiledExpression<FloatValue>) {
    setPaintProperty("raster-contrast", contrast.toJsExpression())
  }

  actual fun setRasterResampling(resampling: CompiledExpression<RasterResampling>) {
    setPaintProperty("raster-resampling", resampling.toJsExpression())
  }

  actual fun setRasterFadeDuration(fadeDuration: CompiledExpression<MillisecondsValue>) {
    setPaintProperty("raster-fade-duration", fadeDuration.toJsExpression())
  }
}
