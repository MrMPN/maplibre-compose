@file:JsModule("maplibre-gl")

package org.maplibre.kmp.js.stylespec.layers

/**
 * Client-side hillshading visualization based on DEM data.
 *
 * [See MapLibre Style Spec](https://maplibre.org/maplibre-style-spec/layers/#hillshade)
 */
public external interface HillshadeLayerSpecification : LayerSpecification {
  /** Name of a source description to be used for this layer. */
  public var source: String?

  /** Layer to use from a vector tile source. Required for vector tile sources. */
  public var `source-layer`: String?

  /**
   * An expression specifying conditions on source features. Only features that match the filter are
   * displayed.
   */
  public var filter: Array<Any>?

  /** Default paint properties for this layer. */
  public var paint: dynamic

  /** Layout properties for the layer. */
  public var layout: dynamic
}
