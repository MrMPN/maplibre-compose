package org.maplibre.compose.sources

import kotlinx.serialization.json.JsonObject
import org.maplibre.compose.expressions.ast.Expression
import org.maplibre.compose.expressions.value.BooleanValue
import org.maplibre.spatialk.geojson.Feature
import org.maplibre.spatialk.geojson.Geometry
import org.maplibre.kmp.js.stylespec.sources.SourceSpecification

public actual class VectorSource : Source {
  override lateinit var impl: SourceSpecification
  override lateinit var sourceId: String

  public actual constructor(id: String, uri: String) : super() {
    this.sourceId = id
    val spec = js("{}")
    spec.type = "vector"
    spec.url = uri
    impl = spec.unsafeCast<SourceSpecification>()
  }

  public actual constructor(id: String, tiles: List<String>, options: TileSetOptions) : super() {
    this.sourceId = id
    val spec = js("{}")
    spec.type = "vector"
    spec.tiles = tiles.toTypedArray()
    
    options.minZoom?.let { spec.minzoom = it.toDouble() }
    options.maxZoom?.let { spec.maxzoom = it.toDouble() }
    
    impl = spec.unsafeCast<SourceSpecification>()
  }

  public actual fun querySourceFeatures(
    sourceLayerIds: Set<String>,
    predicate: Expression<BooleanValue>,
  ): List<Feature<Geometry, JsonObject?>> {
    return emptyList()
  }
}
