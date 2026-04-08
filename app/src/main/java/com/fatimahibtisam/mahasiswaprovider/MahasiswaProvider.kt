package com.fatimahibtisam.mahasiswaprovider

import android.content.*
import android.database.Cursor
import android.net.Uri
import android.content.UriMatcher

class MahasiswaProvider : ContentProvider() {

    private lateinit var dbHelper: DatabaseHelper

    companion object {
        const val AUTHORITY = "com.fatimahibtisam.mahasiswaprovider"
        val CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY/mahasiswa")

        const val MAHASISWA = 1
        const val MAHASISWA_ID = 2

        val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(AUTHORITY, "mahasiswa", MAHASISWA)
            addURI(AUTHORITY, "mahasiswa/#", MAHASISWA_ID)
        }
    }

    override fun onCreate(): Boolean {
        dbHelper = DatabaseHelper(context!!)
        return true
    }

    override fun query(
        uri: Uri,
        projection: Array<String>?,
        selection: String?,
        selectionArgs: Array<String>?,
        sortOrder: String?
    ): Cursor {
        val db = dbHelper.readableDatabase

        return when (uriMatcher.match(uri)) {
            MAHASISWA -> db.query("mahasiswa", projection, selection, selectionArgs, null, null, sortOrder)
            MAHASISWA_ID -> {
                val id = uri.lastPathSegment
                db.query("mahasiswa", projection, "id=?", arrayOf(id), null, null, sortOrder)
            }
            else -> throw IllegalArgumentException("Unknown URI")
        }
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        val db = dbHelper.writableDatabase
        val id = db.insert("mahasiswa", null, values)
        context?.contentResolver?.notifyChange(uri, null)
        return Uri.withAppendedPath(CONTENT_URI, id.toString())
    }

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<String>?): Int {
        val db = dbHelper.writableDatabase
        val count = db.delete("mahasiswa", selection, selectionArgs)
        context?.contentResolver?.notifyChange(uri, null)
        return count
    }

    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<String>?): Int {
        val db = dbHelper.writableDatabase
        val count = db.update("mahasiswa", values, selection, selectionArgs)
        context?.contentResolver?.notifyChange(uri, null)
        return count
    }

    override fun getType(uri: Uri): String? = null
}