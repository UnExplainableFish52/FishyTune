package org.akanework.gramophone

import org.akanework.gramophone.logic.MusicFolders
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MusicFoldersTest {
    @Test
    fun onlyIncludesFilesBelowSelectedFolders() {
        val folders = setOf("/storage/emulated/0/Music", "/storage/ABCD-1234/Collection")

        assertTrue(MusicFolders.contains(folders, "/storage/emulated/0/Music/song.mp3"))
        assertTrue(MusicFolders.contains(folders, "/storage/ABCD-1234/Collection/Album/song.flac"))
        assertFalse(MusicFolders.contains(folders, "/storage/emulated/0/MusicBackup/song.mp3"))
        assertFalse(MusicFolders.contains(folders, "/storage/emulated/0/Recordings/class.m4a"))
        assertFalse(MusicFolders.contains(emptySet(), "/storage/emulated/0/Music/song.mp3"))
    }

    @Test
    fun bindsFolderNamesWithLiteralSqlWildcards() {
        val (clause, arguments) = MusicFolders.selection(setOf("/Music/100%_Jazz"), "_data")

        assertEquals("(_data LIKE ? ESCAPE '\\')", clause)
        assertArrayEquals(arrayOf("/Music/100\\%\\_Jazz/%"), arguments)
        assertEquals("0", MusicFolders.selection(emptySet(), "_data").first)
    }
}
