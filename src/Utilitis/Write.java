package Utilitis;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;

public class Write {
    public static void main(String[] args) {
        Properties prop = new Properties();
        OutputStream writeFiles = null;

        try {
            writeFiles = new FileOutputStream("ComfigFile.Properties");
            prop.setProperty("Name", "Hitesh Sharma");
            prop.setProperty("Department", "QA");
            prop.setProperty("Employee ID", "0568");
            prop.setProperty("Designation", "Project Engineer");

            prop.store(writeFiles, null);
        } catch (IOException io) {
            io.printStackTrace();
        } finally {
            if (writeFiles != null) {
                try {
                    writeFiles.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}