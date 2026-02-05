import java.io.File;
public class LogProcessor implements Runnable {
    private File file;
    private LogResultStore store;
    public LogProcessor(File file,LogResultStore store){
        this.file=file;
        this.store=store;
    }
    @Override
    public void run(){
        LogStats stat=LogReaderUtil.readLogFile(file.getPath());
        store.addresult(file.getName(),stat);
        System.out.println(Thread.currentThread().getName()+"Process"+file.getName());
    }

}
