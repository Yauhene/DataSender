package com.aev.datasender

var f_array = TextFragment.frag_array

fun makeArrayFilling() {
    val str_1: String = "mpw08 - gda51514 czesc1;\n" +
            "auto masz rozladowane puste\n" +
            "w poniedzialek 21.09 na zal1 na 08am\n" +
            "\n" +
            "zal1 dsv - Nirostastraße 3, 47807 Krefeld, Niemcy\n" +
            "ref LOAD REF DEKRE609323533\n" +
            "poiwnno zajac 3,1ldm do;\n" +
            "BEKO TECHNOLOGIES S.r.L.\n" +
            "Via Druento82\n" +
            "10078 Venaria\n" +
            "\n" +
            "zal2;\n" +
            "SINC NOVATION Nettetal GmbH\n" +
            "Lötscher Weg 102\n" +
            "41334 Nettetal\n" +
            "ref epay S-LS2601904, 11pal, 4,4ldm do;\n" +
            "EPAY c/o Magazzini Generali\n" +
            "Via Autosole 3\n" +
            "20070 Cerro al Lambro\n" +
            "\n" +
            "zal3;\n" +
            "August Vormann GmbH & Co. KG\n" +
            "Weichselstr. 9 - 11\n" +
            "58256 Ennepetal\n" +
            "ref 1197899\n" +
            "na 13ppal +1karton 5.6ldm do;\n" +
            "Allchemet AG\n" +
            "Werkstrasse 4\n" +
            "6014 Luzern\n" +
            "\n" +
            "czyli,\n" +
            "zal1; 3.1\n" +
            "zal2; 4.4\n" +
            "zal3 5,6\n" +
            "prosze pilnowac i w razie czego zglaszac jesli gdzies bedzie wiecej\n"

    TextFragment.createFragment(str_1)
    f_array.add(0, TextFragment.createFragment(str_1))
}