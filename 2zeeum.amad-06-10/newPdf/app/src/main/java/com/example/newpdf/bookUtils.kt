package com.example.newpdf


import android.content.Context


fun getBooksFromAssets(context: Context): List<Book> {
    val files = context.assets.list("") ?: emptyArray()
    return files.filter { it.endsWith(".pdf") }
        .map { Book(name = it.removeSuffix(".pdf"), fileName = it) }
}

