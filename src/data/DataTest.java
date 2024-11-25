package data;

import java.io.IOException;

/****
 ***** Created by Eduardo González Jaimes on 11/22/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class DataTest
{
   public static void main(String[] args) throws IOException
   {
      String dataApiKey = Data.getData("./data/data.txt", "apiKey");
      System.out.println(dataApiKey);

      String dataUrl = Data.getData("./data/data.txt", "url");
      System.out.println(dataUrl);

      String dataPdfUrl = Data.getData("./data/data.txt", "pdfUrl");
      System.out.println(dataPdfUrl);

      String pdfId = Data.getData("./data/data.txt", "pdfIdentifier");
      System.out.println(pdfId);
   }//main
}//class
