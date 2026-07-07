package org.maplibre.compose.sources

import org.maplibre.kmp.js.stylespec.sources.SourceSpecification

public actual sealed class Source {
  internal abstract val impl: SourceSpecification
  internal abstract val sourceId: String
  internal var map: org.maplibre.kmp.js.map.Map? = null

  internal actual val id: String
    get() = sourceId

  public actual val attributionHtml: String
    get() = impl.asDynamic().attribution as? String ?: ""

  override fun toString(): String = "${this::class.simpleName}(id=\"$id\")"
}
