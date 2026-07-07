package org.maplibre.compose.layers

import org.maplibre.kmp.js.stylespec.layers.LayerSpecification

internal actual sealed class Layer {
  internal abstract val impl: LayerSpecification

  internal var map: org.maplibre.kmp.js.map.Map? = null

  actual val id: String
    get() = impl.id

  actual var minZoom: Float
    get() = impl.minzoom?.toFloat() ?: 0f
    set(value) {
      impl.minzoom = value
    }

  actual var maxZoom: Float
    get() = impl.maxzoom?.toFloat() ?: 24f
    set(value) {
      impl.maxzoom = value
    }

  actual var visible: Boolean
    get() = impl.asDynamic().layout?.visibility == "visible"
    set(value) {
      val layout = impl.asDynamic().layout ?: js("{}")
      layout.visibility = if (value) "visible" else "none"
      impl.asDynamic().layout = layout
      if (map?.getLayer(id) != null) {
        map?.setLayoutProperty(id, "visibility", if (value) "visible" else "none")
      }
    }

  override fun toString() = "${this::class.simpleName}(id=\"$id\")"

  internal fun setPaintProperty(name: String, value: Any?) {
    val paint = impl.asDynamic().paint ?: js("{}")
    if (value == null) {
      js("delete paint[name]")
    } else {
      paint[name] = value
    }
    impl.asDynamic().paint = paint
    if (map?.getLayer(id) != null) {
      map?.setPaintProperty(id, name, value)
    }
  }

  internal fun setLayoutProperty(name: String, value: Any?) {
    val layout = impl.asDynamic().layout ?: js("{}")
    if (value == null) {
      js("delete layout[name]")
    } else {
      layout[name] = value
    }
    impl.asDynamic().layout = layout
    if (map?.getLayer(id) != null) {
      map?.setLayoutProperty(id, name, value)
    }
  }
}
