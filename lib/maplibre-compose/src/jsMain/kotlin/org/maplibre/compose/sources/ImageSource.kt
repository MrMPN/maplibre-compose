package org.maplibre.compose.sources

import androidx.compose.ui.graphics.ImageBitmap
import org.maplibre.compose.util.PositionQuad
import org.maplibre.kmp.js.stylespec.sources.SourceSpecification

public actual class ImageSource : Source {
  override lateinit var impl: SourceSpecification
  override lateinit var sourceId: String

  public actual constructor(id: String, position: PositionQuad, image: ImageBitmap) : super() {
    this.sourceId = id
    // Setting image data dynamically requires canvas. For now, create empty image source
    val spec = js("{}")
    spec.type = "image"
    spec.coordinates = arrayOf(
      arrayOf(position.topLeft.longitude, position.topLeft.latitude),
      arrayOf(position.topRight.longitude, position.topRight.latitude),
      arrayOf(position.bottomRight.longitude, position.bottomRight.latitude),
      arrayOf(position.bottomLeft.longitude, position.bottomLeft.latitude)
    )
    impl = spec.unsafeCast<SourceSpecification>()
  }

  public actual constructor(id: String, position: PositionQuad, uri: String) : super() {
    this.sourceId = id
    val spec = js("{}")
    spec.type = "image"
    spec.url = uri
    spec.coordinates = arrayOf(
      arrayOf(position.topLeft.longitude, position.topLeft.latitude),
      arrayOf(position.topRight.longitude, position.topRight.latitude),
      arrayOf(position.bottomRight.longitude, position.bottomRight.latitude),
      arrayOf(position.bottomLeft.longitude, position.bottomLeft.latitude)
    )
    impl = spec.unsafeCast<SourceSpecification>()
  }

  public actual fun setBounds(bounds: PositionQuad) {
    val coordinates = arrayOf(
      arrayOf(bounds.topLeft.longitude, bounds.topLeft.latitude),
      arrayOf(bounds.topRight.longitude, bounds.topRight.latitude),
      arrayOf(bounds.bottomRight.longitude, bounds.bottomRight.latitude),
      arrayOf(bounds.bottomLeft.longitude, bounds.bottomLeft.latitude)
    )
    map?.getSource(sourceId)?.setCoordinates(coordinates)
  }

  public actual fun setImage(image: ImageBitmap) {} // requires drawing to canvas and updating url or Data URI

  public actual fun setUri(uri: String) {
    map?.getSource(sourceId)?.updateImage(kotlin.js.json("url" to uri))
  }
}
