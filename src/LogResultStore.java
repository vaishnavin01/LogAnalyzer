import java.util.concurrent.ConcurrentHashMap;
public class LogResultStore {
    ConcurrentHashMap<String ,LogStats>result=new ConcurrentHashMap<>();
    public void addresult(String Filename,LogStats stat){
        result.put(Filename,stat);
    }
    public ConcurrentHashMap<String ,LogStats>getResult(){
        return result;
    }
}
