package org.maplibre.compose.sources

import org.maplibre.kmp.js.stylespec.sources.SourceSpecification

public actual class RasterDemSource : Source {
  override lateinit var impl: SourceSpecification
  override lateinit var sourceId: String

  public actual constructor(id: String, uri: String, tileSize: Int) : super() {
    this.sourceId = id
    val spec = js("{}")
    spec.type = "raster-dem"
    spec.url = uri
    spec.tileSize = tileSize
    impl = spec.unsafeCast<SourceSpecification>()
  }

  public actual constructor(
    id: String,
    tiles: List<String>,
    options: TileSetOptions,
    tileSize: Int,
    demEncoding: RasterDemEncoding,
  ) : super() {
    this.sourceId = id
    val spec = js("{}")
    spec.type = "raster-dem"
    spec.tiles = tiles.toTypedArray()
    spec.tileSize = tileSize
    spec.encoding = demEncoding.value
    
    options.minZoom?.let { spec.minzoom = it.toDouble() }
    options.maxZoom?.let { spec.maxzoom = it.toDouble() }
    
    impl = spec.unsafeCast<SourceSpecification>()
  }
}
