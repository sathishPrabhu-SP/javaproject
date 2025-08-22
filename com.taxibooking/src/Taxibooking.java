import java.util.*;
public class Taxibooking {
    public static int taxilimit=4,idprovider=1;
    

    public static ArrayList<Taxi> taxilist=new ArrayList<>();
    public static ArrayList<Taxi>bookhistroy=new ArrayList<>();

    public static String taxibook(char pickuplo,char droplo,int picktm) throws CloneNotSupportedException
    {
        if(taxilist.size()<taxilimit)
        {
            taxilist.add(new Taxi());
        }
        int min=Integer.MAX_VALUE;
        Taxi taxiready=null;
        for(Taxi t:taxilist)
        {
            if(t.getdroti()<=picktm && Math.abs(pickuplo-t.getcurrLoc())<=min)
            {
                if(Math.abs(pickuplo-t.getcurrLoc())==min)
                {
                    if(taxiready!=null&t.getearninng()<taxiready.getearninng())
                     taxiready=t;
                }
                else{
                    taxiready=t;
                    min=Math.abs(pickuplo-t.getcurrLoc());
                }
            }
        }
        if(taxiready!=null)
        {
            taxiready.setcustomerid(idprovider++);
           // taxiready.setcurrLoc(taxiready.getcurrLoc());
            taxiready.setpicloc(pickuplo);
            taxiready.setdroloc(droplo);
            taxiready.setpicti(picktm);
            taxiready.setdroti(picktm+Math.abs(droplo-pickuplo));
            taxiready.setcurrLoc(droplo);
            taxiready.setearning((taxiready.getearninng())+(Math.abs(droplo-pickuplo)*15-5)*10+100);
            taxiready.settaxid(taxilist.indexOf(taxiready)+1);
            bookhistroy.add((Taxi)taxiready.clone());
            
        }
        return taxiready!=null? "Taxi Number :"+taxiready.gettaxiid()+" is Booked " : "Taxi Not Available";
    }

    public static void display()
    {
        System.out.println("___________________________________");
        for(Taxi c:bookhistroy)
        {
            System.out.println(c.tostring());
            System.out.println("---------------------------------");
        }
    }
    
}
