@file:JsModule("maplibre-gl")

package org.maplibre.kmp.js.stylespec.layers

/**
 * The background color or pattern of the map.
 *
 * [See MapLibre Style Spec](https://maplibre.org/maplibre-style-spec/layers/#background)
 */
public external interface BackgroundLayerSpecification : LayerSpecification {
  /** Default paint properties for this layer. */
  public var paint: dynamic

  /** Layout properties for the layer. */
  public var layout: dynamic
}
