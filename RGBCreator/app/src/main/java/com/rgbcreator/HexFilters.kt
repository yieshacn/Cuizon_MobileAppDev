package com.rgbcreator

import android.text.InputFilter
import android.text.Spanned


class HexInputFilter : InputFilter {
    override fun filter(
        source: CharSequence,
        start: Int,
        end: Int,
        dest: Spanned,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        val out = StringBuilder()
        for (i in start until end) {
            val c = source[i]
            if (c.isDigit() || c in 'a'..'f' || c in 'A'..'F') {
                out.append(c.uppercaseChar())
            }
        }
        // return null to accept original, or the modified text if we changed it
        val filtered = out.toString()
        return if (filtered == source.subSequence(start, end).toString()) null else filtered
    }
}