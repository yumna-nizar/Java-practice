package fileoperations;

import java.io.*;

public class ReaderWriterTextCopyBuffer {
    static void main() throws IOException {
        try(FileReader fr=new FileReader("src\\fileoperations\\sentence.txt");
            FileWriter fw=new FileWriter("src\\fileoperations\\sentencecopy.txt");
            BufferedReader br=new BufferedReader(fr);
            BufferedWriter bw=new BufferedWriter(fw))
        {
            int data;
            while((data=br.read())!=-1)
            {
                bw.write(data);
            }
            System.out.println("sentence completed");

        }
    }
}
