package com.aev.datasender

import android.app.Activity
import android.widget.TextView
import com.aev.datasender.PrM.prM

var f_array = TextFragment.frag_array

fun makeArrayFilling() {
    prLog("*** fun makeArrayFilling() ***")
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

//    f_array.add(0, TextFragment.createFragment(str_1))
    val str_2: String = "[23.09, 16:38] Michal exellent: zal na 13:30 jutro\n" +
            "WHS Rivalta\n" +
            "14 and 23 Via Adige 7\n" +
            "10040 Rivalta di Torino\n" +
            "[23.09, 16:38] Michal exellent: ref VR16002441 + 6556039\n" +
            "[23.09, 16:38] Michal exellent: rozl w poniedzialek w;\n" +
            "WHS Opel Bochum\n" +
            "Hauptstr. 63\n" +
            "44894 Bochum\n" +
            "[23.09, 16:38] Michal exellent: fix 08:30am"
//    prM("TextFragment.createFragment(str_2)")
    f_array.add(0, TextFragment.createFragment(str_2))
}
fun findWhatsAppMark(activity: MainActivity,strIn: String, lastPos: Int): String {
//    val inputField: TextView =  activity.etDisplay
    var result: String = ""
    var oldString: String = activity.etDisplay.text.toString()
    var subStr: String = ""
    var more: Boolean = true
    var counter = 0

    for (i in lastPos  downTo  0 ) {
        if (!oldString[i].equals('[') && more) {
            subStr = oldString[i] + subStr
        } else {
            more = false
            subStr = oldString[i] + subStr
        }
        if(!more) {
            break
        }
    }
    while (oldString.contains(subStr)) {
        oldString = oldString.replaceFirst(subStr, "")
        counter++
    }
    prM("Количество удаленных фрагментов: ${counter}")

    return oldString
}