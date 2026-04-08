package com.fatimahibtisam.mahasiswaprovider

import android.content.ContentValues
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val dataList = listOf(
            arrayOf("Fatimah Ibtisam", "105223009", "Ilmu Komputer", 6, 3.8),
            arrayOf("Johnny Suh", "104223050", "Sastra Inggris", 5, 3.5),
            arrayOf("Emily Stanford", "103223065", "Manajemen", 7, 3.7)
        )

        val uri = Uri.parse("content://com.fatimahibtisam.mahasiswaprovider/mahasiswa")

        for (data in dataList) {
            val values = ContentValues().apply {
                put("nama", data[0] as String)
                put("nim", data[1] as String)
                put("prodi", data[2] as String)
                put("semester", data[3] as Int)
                put("ipk", data[4] as Double)
            }
            contentResolver.insert(uri, values)
        }
    }
}