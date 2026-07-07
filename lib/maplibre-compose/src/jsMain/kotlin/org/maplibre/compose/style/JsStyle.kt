package org.maplibre.compose.style

import androidx.compose.ui.graphics.ImageBitmap
import org.maplibre.compose.layers.Layer
import org.maplibre.compose.sources.Source
import org.maplibre.compose.util.ImageResizeOptions
import org.maplibre.kmp.js.map.Map

internal class JsStyle(internal val impl: Map) : Style {

  private val trackedSources = mutableMapOf<String, Source>()
  private val trackedLayers = mutableMapOf<String, Layer>()

  override fun addImage(
    id: String,
    image: ImageBitmap,
    sdf: Boolean,
    resizeOptions: ImageResizeOptions?,
  ) {
    val pixels = IntArray(image.width * image.height)
    image.readPixels(pixels)

    val rgbaBuffer = org.khronos.webgl.Uint8ClampedArray(image.width * image.height * 4)
    val dynamicBuffer = rgbaBuffer.asDynamic()
    for (i in pixels.indices) {
      val argb = pixels[i]
      dynamicBuffer[i * 4] = (argb shr 16) and 0xFF
      dynamicBuffer[i * 4 + 1] = (argb shr 8) and 0xFF
      dynamicBuffer[i * 4 + 2] = argb and 0xFF
      dynamicBuffer[i * 4 + 3] = (argb ushr 24) and 0xFF
    }
    
    val imageData = org.w3c.dom.ImageData(rgbaBuffer, image.width, image.height)
    val options = kotlin.js.json("sdf" to sdf)
    
    if (resizeOptions != null) {
       val left = resizeOptions.left.value
       val top = resizeOptions.top.value
       val right = image.width - resizeOptions.right.value
       val bottom = image.height - resizeOptions.bottom.value
       
       options["content"] = arrayOf(left, top, right, bottom)
       options["stretchX"] = arrayOf(arrayOf(left, right))
       options["stretchY"] = arrayOf(arrayOf(top, bottom))
    }
    
    impl.addImage(id, imageData, options)
  }

  override fun removeImage(id: String) {
    if (impl.hasImage(id)) {
      impl.removeImage(id)
    }
  }

  override fun getSource(id: String): Source? {
    trackedSources[id]?.let { return it }
    val style = impl.asDynamic().getStyle()
    if (style == null || style === undefined) return null
    val sources = style.sources
    if (sources == null || sources === undefined) return null
    
    val sourceDef = sources[id]
    if (sourceDef == null || sourceDef === undefined) return null
    return org.maplibre.compose.sources.UnknownSource(id, sourceDef.unsafeCast<org.maplibre.kmp.js.stylespec.sources.SourceSpecification>())
  }



  override fun getSources(): List<Source> {
    val style = impl.asDynamic().getStyle()
    if (style == null || style === undefined) return trackedSources.values.toList()
    val sources = style.sources
    if (sources == null || sources === undefined) return trackedSources.values.toList()
    
    val result = mutableListOf<Source>()
    val keys = js("Object.keys(sources)") as Array<String>
    for (i in 0 until keys.size) {
      val key = keys[i]
      val tracked = trackedSources[key]
      if (tracked != null) {
        result.add(tracked)
      } else {
        result.add(org.maplibre.compose.sources.UnknownSource(key, sources[key].unsafeCast<org.maplibre.kmp.js.stylespec.sources.SourceSpecification>()))
      }
    }
    return result
  }

  override fun addSource(source: Source) {
    trackedSources[source.id] = source
    source.map = impl
    impl.addSource(source.id, source.impl)
  }

  override fun removeSource(source: Source) {
    trackedSources.remove(source.id)
    val existing = impl.getSource(source.id)
    if (existing != null && existing !== undefined) {
      impl.removeSource(source.id)
    }
  }

  override fun getLayer(id: String): Layer? {
    trackedLayers[id]?.let { return it }
    val style = impl.asDynamic().getStyle()
    if (style == null || style === undefined) return null
    val layers = style.layers
    if (layers == null || layers === undefined) return null
    
    val length = layers.length as Int
    for (i in 0 until length) {
      val l = layers[i]
      if (l.id == id) {
        return org.maplibre.compose.layers.UnknownLayer(l.unsafeCast<org.maplibre.kmp.js.stylespec.layers.LayerSpecification>())
      }
    }
    return null
  }

  override fun getLayers(): List<Layer> {
    js("console.log('GETLAYERS_CALLED');")
    val style = impl.asDynamic().getStyle()
    if (style == null || style === undefined) {
      return trackedLayers.values.toList()
    }
    val layers = style.layers
    js("console.log('LAYERS IS: ', layers);")
    if (layers == null || layers === undefined) {
      js("console.log('LAYERS UNDEFINED');")
      return trackedLayers.values.toList()
    }
    
    val result = mutableListOf<Layer>()
    val length = layers.length as Int
    js("console.log('LAYERS LENGTH: ', length);")
    for (i in 0 until length) {
      val l = layers[i]
      val id = l.id as String
      js("console.log('LAYER ID: ', id);")
      val tracked = trackedLayers[id]
      if (tracked != null) {
        result.add(tracked)
      } else {
        result.add(org.maplibre.compose.layers.UnknownLayer(l.unsafeCast<org.maplibre.kmp.js.stylespec.layers.LayerSpecification>()))
      }
    }
    return result
  }

  override fun addLayer(layer: Layer) {
    trackedLayers[layer.id] = layer
    layer.map = impl
    impl.addLayer(layer.impl)
  }

  override fun addLayerAbove(id: String, layer: Layer) {
    trackedLayers[layer.id] = layer
    layer.map = impl
    console.log("Adding layer ${layer.id} above $id")
    
    val style = impl.asDynamic().getStyle()
    if (style != null && style !== undefined) {
      val layers = style.layers
      if (layers != null && layers !== undefined) {
        val length = layers.length as Int
        var targetIndex = -1
        for (i in 0 until length) {
          if (layers[i].id == id) {
            targetIndex = i
            break
          }
        }
        val beforeId = if (targetIndex != -1 && targetIndex < length - 1) layers[targetIndex + 1].id as String else null
        try {
          impl.addLayer(layer.impl, beforeId)
          console.log("Successfully added layer ${layer.id}")
        } catch (e: dynamic) {
          console.error("Failed to add layer ${layer.id}: ", e)
        }
        return
      }
    }
    try {
      impl.addLayer(layer.impl)
      console.log("Successfully added layer ${layer.id}")
    } catch (e: dynamic) {
      console.error("Failed to add layer ${layer.id}: ", e)
    }
  }

  override fun addLayerBelow(id: String, layer: Layer) {
    trackedLayers[layer.id] = layer
    layer.map = impl
    console.log("Adding layer ${layer.id} below $id")
    try {
      impl.addLayer(layer.impl, id)
      console.log("Successfully added layer ${layer.id}")
    } catch (e: dynamic) {
      console.error("Failed to add layer ${layer.id}: ", e)
    }
  }

  override fun addLayerAt(index: Int, layer: Layer) {
    trackedLayers[layer.id] = layer
    layer.map = impl
    console.log("Adding layer ${layer.id} at $index")
    
    val style = impl.asDynamic().getStyle()
    if (style != null && style !== undefined) {
      val layers = style.layers
      if (layers != null && layers !== undefined) {
        val length = layers.length as Int
        val beforeId = if (index >= 0 && index < length) layers[index].id as String else null
        try {
          impl.addLayer(layer.impl, beforeId)
          console.log("Successfully added layer ${layer.id}")
        } catch (e: dynamic) {
          console.error("Failed to add layer ${layer.id}: ", e)
        }
        return
      }
    }
    try {
      impl.addLayer(layer.impl)
      console.log("Successfully added layer ${layer.id}")
    } catch (e: dynamic) {
      console.error("Failed to add layer ${layer.id}: ", e)
    }
  }

  override fun removeLayer(layer: Layer) {
    trackedLayers.remove(layer.id)
    val existing = impl.getLayer(layer.id)
    if (existing != null && existing !== undefined) {
      impl.removeLayer(layer.id)
    }
  }
}
