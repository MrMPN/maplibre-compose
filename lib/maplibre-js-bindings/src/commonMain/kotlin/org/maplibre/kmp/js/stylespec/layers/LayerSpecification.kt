@file:JsModule("maplibre-gl")

package org.maplibre.kmp.js.stylespec.layers

/**
 * Represents any layer specification type.
 *
 * See [MapLibre Style Spec - Layers](https://maplibre.org/maplibre-style-spec/layers/)
 */
public sealed external interface LayerSpecification {
  /** Unique layer name. */
  public var id: String

  /** Rendering type of this layer. */
  public var type: String

  /**
   * The minimum zoom level for the layer. At zoom levels less than the minzoom, the layer will be
   * hidden.
   */
  public var minzoom: Number?

  /**
   * The maximum zoom level for the layer. At zoom levels equal to or greater than the maxzoom, the
   * layer will be hidden.
   */
  public var maxzoom: Number?
}
