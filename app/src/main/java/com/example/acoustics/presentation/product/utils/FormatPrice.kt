package com.example.acoustics.presentation.product.utils

fun formatPrice(value: Int): String {
    return "%,d".format(value).replace(',', ' ')
}
