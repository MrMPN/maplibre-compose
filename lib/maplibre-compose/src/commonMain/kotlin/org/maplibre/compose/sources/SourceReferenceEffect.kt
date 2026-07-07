package org.maplibre.compose.sources

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import org.maplibre.compose.style.LocalStyleNode

@Composable
internal fun SourceReferenceEffect(source: Source) {
  val node = LocalStyleNode.current
  androidx.compose.runtime.remember(source) {
    val isBaseSource = node.sourceManager.getBaseSource(source.id)
    if (isBaseSource == null) {
      node.sourceManager.addReference(source)
    } else if (isBaseSource !== source) {
      error("Source id '${source.id}' conflicts with a base source")
    }

    object : androidx.compose.runtime.RememberObserver {
      override fun onAbandoned() {
        if (isBaseSource == null) {
          node.sourceManager.removeReference(source)
        }
      }
      override fun onForgotten() {
        if (isBaseSource == null) {
          node.sourceManager.removeReference(source)
        }
      }
      override fun onRemembered() {}
    }
  }
}
