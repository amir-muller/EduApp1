package com.example.eduapp1
import android.content.Context
import android.telephony.mbms.FileInfo
import java.io.FileInputStream
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.ObjectInput
import java.io.ObjectInputStream
import java.io.ObjectOutputStream

class FileHelper {
    val fileName = "listInfo.dat"

    fun writeData(item: ArrayList<String>, context: Context){
        val fos : FileOutputStream = context.openFileOutput(fileName, Context.MODE_PRIVATE)
        val oos = ObjectOutputStream(fos)
        oos.writeObject(item)

        oos.close()
        fos.close()
    }

    fun readData(context: Context): ArrayList<String>{
        var itemsList: ArrayList<String>
        try {
            val fis: FileInputStream = context.openFileInput(fileName)
            val ois = ObjectInputStream(fis)
            itemsList = ois.readObject() as ArrayList <String>
        } catch (e: FileNotFoundException){
            itemsList = ArrayList()
        }
        return itemsList
    }
}