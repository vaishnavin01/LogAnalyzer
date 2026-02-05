public class LogStats {
    private int infocount;
    private int warncount;
    private int errorcount;
    private int totallines;
    public void Incrementinfo(){
        infocount++;
    }
    public void Incrementwarn(){
        warncount++;
    }
    public void Incrementerror(){
        errorcount++;
    }
    public void IncrementTotalLines(){
        totallines++;
    }
    public int getInfocount(){
        return infocount;
    }
    public int getWarncount(){
        return warncount;
    }
    public int getErrorcount(){
        return errorcount;
    }
    public int getTotallines(){
        return totallines;
    }
}
