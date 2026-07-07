package org.maplibre.compose.sources

import kotlinx.serialization.json.JsonObject
import org.maplibre.spatialk.geojson.Feature
import org.maplibre.spatialk.geojson.FeatureCollection
import org.maplibre.spatialk.geojson.toJson

import org.maplibre.kmp.js.stylespec.sources.SourceSpecification

public actual class GeoJsonSource : Source {

  override lateinit var impl: SourceSpecification
  override lateinit var sourceId: String

  public actual constructor(id: String, data: GeoJsonData, options: GeoJsonOptions) {
    this.sourceId = id
    val spec = js("{}")
    spec.type = "geojson"
    spec.data = when (data) {
      is GeoJsonData.Uri -> data.uri
      is GeoJsonData.JsonString -> kotlin.js.JSON.parse<dynamic>(data.json)
      is GeoJsonData.Features -> kotlin.js.JSON.parse<dynamic>(data.geoJson.toJson())
    }
    
    if (options.cluster == true) {
      spec.cluster = true
      options.clusterRadius?.let { spec.clusterRadius = it.toDouble() }
      options.clusterMaxZoom?.let { spec.clusterMaxZoom = it.toDouble() }
      options.clusterMinPoints?.let { spec.clusterMinPoints = it.toDouble() }
    }
    
    impl = spec.unsafeCast<SourceSpecification>()
  }

  public actual fun setData(data: GeoJsonData) {
    val jsData = when (data) {
      is GeoJsonData.Uri -> data.uri
      is GeoJsonData.JsonString -> kotlin.js.JSON.parse<dynamic>(data.json)
      is GeoJsonData.Features -> kotlin.js.JSON.parse<dynamic>(data.geoJson.toJson())
    }
    map?.getSource(sourceId)?.setData(jsData)
  }

  public actual fun isCluster(feature: Feature<*, JsonObject?>): Boolean {
    // Requires querying the map for supercluster data, unsupported synchronously in JS without async getClusterChildren.
    return false
  }

  public actual fun getClusterExpansionZoom(feature: Feature<*, JsonObject?>): Double {
    return 0.0 // Requires async in JS
  }

  @Suppress("UNCHECKED_CAST")
  public actual fun getClusterChildren(
    feature: Feature<*, JsonObject?>
  ): FeatureCollection<*, JsonObject?> {
    return FeatureCollection(emptyList<Feature<org.maplibre.spatialk.geojson.Geometry, JsonObject?>>()) as FeatureCollection<*, JsonObject?>
  }

  @Suppress("UNCHECKED_CAST")
  public actual fun getClusterLeaves(
    feature: Feature<*, JsonObject?>,
    limit: Long,
    offset: Long,
  ): FeatureCollection<*, JsonObject?> {
    return FeatureCollection(emptyList<Feature<org.maplibre.spatialk.geojson.Geometry, JsonObject?>>()) as FeatureCollection<*, JsonObject?>
  }
}
