package com.aev.datasender

class TextFragment(val id: Int, val string: String) {
    companion object {
        var maxId: Int = 0
        var frag_array = ArrayList<TextFragment>()

        fun createFragment(curr_string: String): TextFragment {
            maxId++
            return TextFragment(maxId, curr_string)
        }
    }
}