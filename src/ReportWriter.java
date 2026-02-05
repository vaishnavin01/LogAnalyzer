import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
public class ReportWriter {
    public static void WriteReport(String outputPath,Map<String,LogStats>result){
        try(BufferedWriter writer=new BufferedWriter(new FileWriter(outputPath))){
            for(String filename:result.keySet()){
                LogStats stat= result.get(filename);
                writer.write("File "+filename);
                writer.newLine();
                writer.write("Total Lines "+stat.getTotallines());
                writer.newLine();
                writer.write("WARN"+stat.getWarncount());
                writer.newLine();
                writer.write("INFO "+stat.getInfocount());

                writer.newLine();
                writer.write("ERROR "+stat.getErrorcount());
                writer.newLine();
                writer.write("---------------------------");
                writer.newLine();

            }

        }catch(IOException e){
            e.printStackTrace();
        }

    }
}
