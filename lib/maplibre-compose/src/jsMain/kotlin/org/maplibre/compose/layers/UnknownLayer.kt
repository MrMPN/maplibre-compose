package org.maplibre.compose.layers

import org.maplibre.kmp.js.stylespec.layers.LayerSpecification

internal actual class UnknownLayer(override val impl: LayerSpecification) : Layer()
