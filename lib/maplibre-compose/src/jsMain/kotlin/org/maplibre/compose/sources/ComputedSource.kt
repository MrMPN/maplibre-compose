package org.maplibre.compose.sources

import org.maplibre.spatialk.geojson.BoundingBox
import org.maplibre.spatialk.geojson.FeatureCollection
import org.maplibre.spatialk.geojson.toJson
import org.maplibre.kmp.js.stylespec.sources.SourceSpecification

public actual class ComputedSource : Source {

  override lateinit var impl: SourceSpecification
  override lateinit var sourceId: String

  public actual constructor(
    id: String,
    options: ComputedSourceOptions,
    getFeatures: (bounds: BoundingBox, zoomLevel: Int) -> FeatureCollection<*, *>,
  ) {
    this.sourceId = id
    val spec = js("{}")
    spec.type = "geojson"
    spec.data = js("{}")
    spec.data.type = "FeatureCollection"
    spec.data.features = js("[]")
    impl = spec.unsafeCast<SourceSpecification>()
  }

  public actual fun invalidateBounds(bounds: BoundingBox) {}

  public actual fun invalidateTile(zoomLevel: Int, x: Int, y: Int) {}

  public actual fun setData(zoomLevel: Int, x: Int, y: Int, data: FeatureCollection<*, *>) {
     // A proper implementation would merge features, for now we just set the whole data
     map?.getSource(sourceId)?.setData(kotlin.js.JSON.parse<dynamic>(data.toJson()))
  }
}
