package fileoperations;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReaderWriterTextCopying {
    static void main() throws IOException {
        try(FileReader fr=new FileReader("src\\fileoperations\\sentence.txt");
        FileWriter fw=new FileWriter("src\\fileoperations\\sentencecopy.txt"))
        {
            int data;
            while((data=fr.read())!=-1)
            {
                fw.write(data);
            }
        }
        System.out.println("sentence copied successful");
    }

}
