src/Main.java
import java.util.*;
class DimensionCheck
{

}
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        while(true)
        {
        System.out.ptintln("different thresholds of charges");
        int charges=sc.nextInt();
        if(charges<=0)
        {
            System.out.println("invalid input enter again");
        }
        else
        {
            break;
        }
        }
        for(int i=0;i<charges;i++)
        {
        System.out.println("Enter the threshold length");
        double length[]=new length[charges];
        length[i]=sc.nextDouble();
        System.out.println("Enter the threshold height");
        double height[]=new height[charges];
        height[i]=sc.nextDouble();
        System.out.println("Enter the threshold width");
        double width[]=new width[charges];
        width[i]=sc.nextDouble();
        System.out.println("Enter the threshold price per hour");
        double charge[]=new charge[charges];
        charge[i]=sc.nextDouble();
        }
        while(true)
        {
            Arrays.sort(charge);
            Arrays.sort(length);
            Arrays.sort(height);
            Arrays.sort(width);
            System.out.println("Enter the length of your vehicle");
            double len=sc.nextDouble();
            System.out.println("Enter the height of your vehicle");
            double ht=sc.nextDouble();
            System.out.println("Enter the width of your vehicle");
            double wd=sc.nextDouble();
            System.out.println("Enter the number of hours vehicle parked");
            int hours=sc.nextInt();
            if(len<=0||ht<=0||wd<=0)
            {
            System.out.println("enter valid dimensions");
            continue;
            }
            for(int i=(charges-1);i>=0;i++)
            {
                if(len>=length[i]||ht>=height[i]||wd>=width[i])
                {
                    System.out.println("amount to be paid - "+(hours*charge[i]));
                    }
                    else
                    {
                        System.out.println("amount to be paid - "+(hours*charge[0]));
                    }
            }

        }
    }
}