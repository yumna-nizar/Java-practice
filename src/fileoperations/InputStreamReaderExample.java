package fileoperations;

import java.io.*;

public class InputStreamReaderExample {
    static void main() throws IOException {
        try(FileInputStream fr=new FileInputStream("src\\fileoperations\\sentence.txt");
            FileOutputStream fw=new FileOutputStream("src\\fileoperations\\sentencecopy.txt");
            InputStreamReader isr=new InputStreamReader(fr);
            OutputStreamWriter osw=new OutputStreamWriter(fw))
        {


        }
    }
}
