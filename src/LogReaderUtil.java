import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class LogReaderUtil {
    public static LogStats readLogFile(String filepath){
        LogStats stat=new LogStats();
        try(BufferedReader br=new BufferedReader(new FileReader(filepath))){
            String line;
            while((line=br.readLine())!=null){
                stat.IncrementTotalLines();
                if(line.startsWith("INFO")){
                    stat.Incrementinfo();
                }
                if(line.startsWith("WARN")){
                    stat.Incrementwarn();
                }
                if(line.startsWith("ERROR")){
                    stat.Incrementerror();
                }
            }
        }
        catch(IOException e){
            System.out.println("Error in reading file "+filepath);
        }
        return stat;
    }
}
