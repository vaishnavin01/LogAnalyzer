import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
public class Main {
    public static void main(String[] args) {

       File logDir=new File("logs");
       File[]logfile=logDir.listFiles();
       if(logfile==null || logfile.length==0){
           System.out.println("No log file found");
           return;
       }
       LogResultStore store=new LogResultStore();
       ExecutorService executore=Executors.newFixedThreadPool(3);
       for(File file:logfile){
           executore.execute(new LogProcessor(file,store));
       }
        executore.shutdown();
       try{
           executore.awaitTermination(1,TimeUnit.MINUTES);

       }catch(InterruptedException e){
           e.printStackTrace();
       }
        ReportWriter.WriteReport("output/summary.txt", store.getResult());

        System.out.println("Log analysis completed. Check output/summary.txt");
    }
}