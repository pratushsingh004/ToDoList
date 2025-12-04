package com.example.todolist;

import android.content.Context;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class FileHelper {

    public static final String FILENAME = "listinfo.dat";

    // Read data safely
    public static ArrayList<String> readData(Context context) {
        ArrayList<String> itemList = new ArrayList<>();

        try {
            FileInputStream fis = context.openFileInput(FILENAME);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            String line;

            while ((line = reader.readLine()) != null) {
                itemList.add(line);
            }
            reader.close();
            fis.close();

        } catch (Exception e) {
            // File does NOT exist → return empty list (NO CRASH)
        }

        return itemList;
    }

    // Write data safely
    public static void writeData(ArrayList<String> list, Context context) {
        try {
            FileOutputStream fos = context.openFileOutput(FILENAME, Context.MODE_PRIVATE);
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(fos));

            for (String item : list) {
                writer.write(item);
                writer.newLine();
            }
            writer.close();
            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
