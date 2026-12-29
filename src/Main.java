import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int charges;
        
        while(true)
        {
        System.out.println("different thresholds of charges");
        charges=sc.nextInt();
            
        if(charges<=0)
        {
            System.out.println("invalid input enter again");
        }
        else
        {
            break;
        }
        }
        double length[]=new double[charges];
        double height[]=new double[charges];
        double width[]=new double[charges];
        double charge[]=new double[charges];
        for(int i=0;i<charges;i++)
        {
        System.out.println("Enter the threshold length");
        
        length[i]=sc.nextDouble();
        System.out.println("Enter the threshold height");
        
        height[i]=sc.nextDouble();
        System.out.println("Enter the threshold width");
        
        width[i]=sc.nextDouble();
        System.out.println("Enter the threshold price per hour");
        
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
            int hours;
            while(true)
            {
                hours=sc.nextInt();
                if(hours<=0)
                {
                    System.out.println("enter valid hours");
                }
                else
                {
                    break;
                }
            }
            if(len<=0||ht<=0||wd<=0)
            {
            System.out.println("enter valid dimensions");
            continue;
            }
            for(int i=(charges-1);i>=0;i--)
            {
                if(len>=length[i]||ht>=height[i]||wd>=width[i])
                {
                    System.out.println("amount to be paid - "+(hours*charge[i]));
                    break;
                    }
                    else if(i==0)
                    {
                        System.out.println("amount to be paid - "+(hours*charge[0]));
                    }
            }

        }
    }
}
