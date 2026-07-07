package org.maplibre.compose.sources

import org.maplibre.kmp.js.stylespec.sources.SourceSpecification

public actual class UnknownSource(
  override val sourceId: String,
  override val impl: SourceSpecification
) : Source()
