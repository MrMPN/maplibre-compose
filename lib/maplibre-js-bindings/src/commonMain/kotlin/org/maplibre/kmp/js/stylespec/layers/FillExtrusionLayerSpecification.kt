@file:JsModule("maplibre-gl")

package org.maplibre.kmp.js.stylespec.layers

/**
 * An extruded (3D) polygon.
 *
 * [See MapLibre Style Spec](https://maplibre.org/maplibre-style-spec/layers/#fill-extrusion)
 */
public external interface FillExtrusionLayerSpecification : LayerSpecification {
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
