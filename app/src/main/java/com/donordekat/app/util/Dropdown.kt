package com.donordekat.app.util

import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView

/** Mengisi pilihan dropdown (ExposedDropdownMenu) dengan daftar teks. */
fun AutoCompleteTextView.isiPilihan(pilihan: List<String>, terpilih: String? = null) {
    setAdapter(ArrayAdapter(context, android.R.layout.simple_list_item_1, pilihan))
    if (!terpilih.isNullOrBlank()) setText(terpilih, false)
}
