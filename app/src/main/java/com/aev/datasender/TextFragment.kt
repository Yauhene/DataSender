package com.aev.datasender

import com.aev.datasender.PrM.prM

class TextFragment(val id: Int, val string: String) {
    companion object {
        var maxId: Int = 0
        var frag_array = ArrayList<TextFragment>()

        fun createFragment(curr_string: String): TextFragment {
            prLog("*** createFragment() *****")
            maxId++
            return TextFragment(maxId, curr_string)
        }
    }
}