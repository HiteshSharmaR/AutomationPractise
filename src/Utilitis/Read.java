package Utilitis;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Read {
    public static void main(String[] args) {

        Properties prop = new Properties();
        InputStream readFile = null;

        try{
            readFile = new FileInputStream("ComfigFile.properties");

            prop.load(readFile);

            System.out.println(prop.getProperty("Name"));
            System.out.println(prop.getProperty("Department"));
            System.out.println(prop.getProperty("Employee ID"));
            System.out.println(prop.getProperty("Designation"));
        } catch(IOException io){
            io.printStackTrace();
        } finally {
            if(readFile!=null){
                try {
                    readFile.close();
                } catch (IOException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }

    }
}
