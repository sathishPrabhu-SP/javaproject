public class Taxi implements Cloneable {
    private char currentLoc='A';
    private int customerid;
    private int taxiid;
    private char pickuploc;
    private char droploc;
    private int pickuptime;
    private int droptime;
    private int earning;

  /* Taxi(char pk,char dp,int pt)
    {
        this.pickuptime=pt;
        this.pickuploc=pk;
        this.droploc=dp;
    }*/
    protected Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
    public void setcurrLoc(char a)
    {
        this.currentLoc=a;
    }
    public char getcurrLoc()
    {
        return this.currentLoc;
    }
    public void setcustomerid(int in){
        this.customerid=in;
    }
    public int getCustid()
    {
        return this.customerid;
    }
    public void settaxid(int it){
        this.taxiid=it;
    }
    public int gettaxiid()
    {
        return this.taxiid;
    }
    public void setpicloc(char c){
        this.pickuploc=c;
    }
    public char getpicloc()
    {
        return this.pickuploc;
    }
    public void setdroloc(char cd){
        this.droploc=cd;
    }
    public char getdroloc()
    {
        return this.droploc;
    }
    public void setpicti(int pit){
        this.pickuptime=pit;
    }
    public int getpicti()
    {
        return this.pickuptime;
    }
    public void setdroti(int dit){
        this.droptime=dit;
    }
    public int getdroti()
    {
        return this.droptime;
    }
    public void setearning(int ear){
        this.earning=ear;
    }
    public int getearninng()
    {
        return this.earning;
    }
    public String tostring()
    {
        System.out.println("________________________________________");
        return "\nTaxi Id:"+gettaxiid()+"\nCustomer id:"+customerid+"\nPickup Location:"+pickuploc+"\npickup Time:"+pickuptime+"\nDrop Location: "+droploc+"\nDrop Time : "+droptime+"\nEarnings: "+earning;
        
    }
    
}
