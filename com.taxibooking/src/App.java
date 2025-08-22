import java.util.*;
public class App {
    public static void main(String[] args) throws CloneNotSupportedException{
        Scanner s=new Scanner(System.in);
        boolean logic=true;
        while(logic){
            int inp;
            System.out.println("Taxi Booking \nEnter the number:\n1.Taxi Booking\n2.Display Taxi Histroy\n3.Exit");

            inp=s.nextInt();
            switch(inp)
            {
                case 1:
                {
                    System.out.println("Enter Pickup location :");
                    char pk=s.next().charAt(0);
                    if(pk=='A'||pk=='B'||pk=='C'||pk=='D'||pk=='E'||pk=='F')
                    {
                    System.out.println("Enter Drop Location :");
                    char dp=s.next().charAt(0);
                    if(dp=='A'||dp=='B'||dp=='C'||dp=='D'||dp=='E'||dp=='F')
                    {
                    System.out.println("Enter Pickup Time");
                    int tm=s.nextInt();
                    System.out.println(Taxibooking.taxibook(pk,dp,tm));
                    System.out.println("_________________________________");
                    }
                    else{
                         System.out.println("InValid Location\n Available Locations Are: A| B| C | D | E | F");

                    }
                    }
                    else {
                        System.out.println("InValid Location\n Available Locations Are: A| B| C | D | E | F");
                    }
                    break;
                }
                case 2:
                {
                    Taxibooking.display();
                    break;
                }
                case 3:
                {
                    System.out.println("Thank you ");
                    logic=false;
                    break;
                }

            }

        }
        s.close();
    }
}
