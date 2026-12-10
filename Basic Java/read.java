import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class read {
  public static void main(String[] args) {
    int ch;
    try(FileReader fr=new FileReader("a.txt")){
      while((ch=fr.read())!=-1){
        System.out.print((char)ch);
      }
    }
    catch(IOException e){
      System.out.println("kya hui ??");
    }
  }
  }

