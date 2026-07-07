package org.maplibre.compose.util

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import org.maplibre.kmp.js.geometry.LngLat
import org.maplibre.kmp.js.geometry.LngLatBounds
import org.maplibre.kmp.js.geometry.Point
import org.maplibre.kmp.js.map.PaddingOptions
import org.maplibre.spatialk.geojson.BoundingBox
import androidx.compose.ui.graphics.toArgb
import org.maplibre.compose.expressions.ast.BooleanLiteral
import org.maplibre.compose.expressions.ast.ColorLiteral
import org.maplibre.compose.expressions.ast.CompiledExpression
import org.maplibre.compose.expressions.ast.CompiledFunctionCall
import org.maplibre.compose.expressions.ast.CompiledListLiteral
import org.maplibre.compose.expressions.ast.CompiledMapLiteral
import org.maplibre.compose.expressions.ast.CompiledOptions
import org.maplibre.compose.expressions.ast.DpPaddingLiteral
import org.maplibre.compose.expressions.ast.FloatLiteral
import org.maplibre.compose.expressions.ast.NullLiteral
import org.maplibre.compose.expressions.ast.OffsetLiteral
import org.maplibre.compose.expressions.ast.StringLiteral
import kotlin.js.json
import org.maplibre.spatialk.geojson.Position

internal fun Alignment.toControlPosition(layoutDir: LayoutDirection): String {
  val (x, y) = align(IntSize(1, 1), IntSize(2, 2), layoutDir)
  val h =
    when (x) {
      0 -> "left"
      1 -> "right"
      else -> error("Invalid alignment")
    }
  val v =
    when (y) {
      0 -> "top"
      1 -> "bottom"
      else -> error("Invalid alignment")
    }
  return "$v-$h"
}

internal fun LngLat.toPosition() = Position(longitude = lng, latitude = lat)

internal fun Position.toLngLat() = LngLat(lng = longitude, lat = latitude)

internal fun Point.toDpOffset() = DpOffset(x = x.dp, y = y.dp)

internal fun DpOffset.toPoint() = Point(x = x.value.toDouble(), y = y.value.toDouble())

internal fun PaddingOptions.toPaddingValuesAbsolute() =
  PaddingValues.Absolute(left = left.dp, top = top.dp, right = right.dp, bottom = bottom.dp)

internal fun PaddingValues.toPaddingOptions(layoutDir: LayoutDirection) =
  PaddingOptions(
    left = calculateLeftPadding(layoutDir).value.toDouble(),
    top = calculateTopPadding().value.toDouble(),
    right = calculateRightPadding(layoutDir).value.toDouble(),
    bottom = calculateBottomPadding().value.toDouble(),
  )

internal fun LngLatBounds.toBoundingBox() =
  BoundingBox(south = getSouth(), west = getWest(), north = getNorth(), east = getEast())

internal fun BoundingBox.toLatLngBounds() =
  LngLatBounds(sw = southwest.toLngLat(), ne = northeast.toLngLat())


internal fun CompiledExpression<*>.toJsExpression(inLiteral: Boolean = false): Any? =
  when (this) {
    NullLiteral -> null
    is BooleanLiteral -> value
    is FloatLiteral -> value
    is StringLiteral -> value
    is OffsetLiteral -> {
      val arr = arrayOf(value.x, value.y)
      if (inLiteral) arr else arrayOf("literal", arr)
    }
    is ColorLiteral -> {
      value.toArgb().let {
        "rgba(${(it shr 16) and 0xFF}, ${(it shr 8) and 0xFF}, ${it and 0xFF}, ${value.alpha})"
      }
    }
    is DpPaddingLiteral -> {
      val arr = arrayOf(
        value.calculateTopPadding().value,
        value.calculateRightPadding(LayoutDirection.Ltr).value,
        value.calculateBottomPadding().value,
        value.calculateLeftPadding(LayoutDirection.Ltr).value
      )
      if (inLiteral) arr else arrayOf("literal", arr)
    }
    is CompiledFunctionCall -> {
      val arr = arrayOfNulls<Any?>(args.size + 1)
      arr[0] = name
      args.forEachIndexed { i, v -> arr[i + 1] = v.toJsExpression(inLiteral || isLiteralArg(i)) }
      arr
    }
    is CompiledListLiteral<*> -> {
      val arr = Array(value.size) { i -> value[i].toJsExpression(true) }
      if (inLiteral) arr else arrayOf("literal", arr)
    }
    is CompiledMapLiteral<*> -> {
      val pairs = value.map { (k, v) -> k to v.toJsExpression(true) }.toTypedArray()
      val obj = json(*pairs)
      if (inLiteral) obj else arrayOf("literal", obj)
    }
    is CompiledOptions<*> -> {
      val pairs = value.map { (k, v) -> k to v.toJsExpression(inLiteral) }.toTypedArray()
      json(*pairs)
    }
  }
