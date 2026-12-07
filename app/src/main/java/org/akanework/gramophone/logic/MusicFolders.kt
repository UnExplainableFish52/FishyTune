package org.akanework.gramophone.logic

import android.content.Context
import android.net.Uri
import android.os.Environment
import android.provider.DocumentsContract
import org.nift4.mediastorecompat.StorageManagerCompat
import java.io.File

internal object MusicFolders {
    const val PREFERENCE_KEY = "selectedMusicFolders"

    /** Resolve an Android local-storage directory into the path indexed by MediaStore. */
    fun pathFromTree(context: Context, uri: Uri): String? {
        if (uri.authority != "com.android.externalstorage.documents") return null
        val documentId = runCatching { DocumentsContract.getTreeDocumentId(uri) }.getOrNull()
            ?: return null
        val volume = documentId.substringBefore(':', "")
        val relativePath = documentId.substringAfter(':', "")
        if (relativePath.split('/').any { it.isEmpty() || it == "." || it == ".." }) return null
        val root = if (volume.equals("primary", ignoreCase = true)) {
            @Suppress("DEPRECATION")
            Environment.getExternalStorageDirectory()
        } else {
            StorageManagerCompat.getStorageVolumes(context)
                .firstNotNullOfOrNull { storage ->
                    storage.canonicalDirectory?.takeIf { it.name.equals(volume, ignoreCase = true) }
                } ?: return null
        }
        return File(root, relativePath).absolutePath
    }

    fun contains(paths: Set<String>, filePath: String): Boolean =
        paths.any { filePath.startsWith("$it/") }

    /** The separator prevents sibling matches, and wildcard characters in folder names are literal. */
    fun selection(paths: Set<String>, column: String): Pair<String, Array<String>> {
        if (paths.isEmpty()) return "0" to emptyArray()
        val clause = paths.joinToString(" OR ", prefix = "(", postfix = ")") {
            "$column LIKE ? ESCAPE '\\'"
        }
        val args = paths.map {
            it.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_") + "/%"
        }.toTypedArray()
        return clause to args
    }
}
