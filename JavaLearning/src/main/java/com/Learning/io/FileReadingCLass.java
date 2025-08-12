package com.Learning.io;

import javax.sound.sampled.Line;
import java.io.*;
import java.net.URI;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileReadingCLass {
    public static void main(String[] args) throws IOException {

        //readTxtFile();
streamWriterReader();


    }

    public static void readTxtFile() throws IOException {
        String fileName="D:\\Sample Files\\FileReader.txt";

//       BufferedReader reader=new BufferedReader(new FileReader(new File(fileName)));
//       reader.lines().forEach(n-> System.out.println(n.trim()));
//
//        System.out.println("==============================================================");
//       String line;
//       while(!((line=reader.readLine()) ==null)){
//           System.out.println(line);
//
//       }

       BufferedWriter writer=new BufferedWriter(new FileWriter(fileName,true));
        BufferedReader readers=new BufferedReader(new FileReader(new File(fileName)));



        String line1;
        boolean found = false;
        String linetxt="Adding this Line";
        while(!((line1=readers.readLine()) ==null)){

            System.out.println(line1);

            if((line1.equalsIgnoreCase(linetxt))){
                    found=true;

                            }




        }
        if(!found){
            writer.newLine();
            writer.write(linetxt);
        }
        writer.flush();
        writer.close();
        readers.close();
    }

    public static void streamWriterReader() throws IOException {
        String fileName="D:\\Sample Files\\FileReader.txt";

        Long start=System.currentTimeMillis();
        InputStream stream=new FileInputStream(fileName);

        byte[] b=stream.readAllBytes();
        for(byte c:b ){
            System.out.print((char) c);
        }
        System.out.println();

        Long end=System.currentTimeMillis();
        System.out.println(end-start);

        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++");
        Long start1=System.currentTimeMillis();
        Path path=Path.of(fileName);
        List<String> listLines=        Files.readAllLines(path);
        listLines.stream().forEach(System.out::println);
        Long end1=System.currentTimeMillis();
        System.out.println(end1-start1);
        stream.close();


    }


}
