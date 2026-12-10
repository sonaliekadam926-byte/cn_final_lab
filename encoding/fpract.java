import java.util.*;
public class fpract
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String data="1001011";
        System.out.println("1.Unipolar NRZ");
        System.out.println("2.Unipolar RZ");
        System.out.println("3.Polar NRZ");
        System.out.println("4.Polar RZ");
        System.out.println("5.Bipolar AMI");
        System.out.println("6.Manchestor ");
        System.out.println("7.Diff Manchestor ");
        System.out.println("8.NRZ-I ");
        System.out.println("Enter ur choice");
        int ch=sc.nextInt();
        switch(ch)
        {
            case 1:
            System.out.println("Unipolar NRZ");
            System.out.println("Input"+data);
            for(int i=0;i<data.length();i++)
            {
                if(data.charAt(i)=='1')
                 System.out.print("+V\t");
                else
                 System.out.print("0V\t");
            }
            break;
            case 2:
            System.out.println("Unipolar RZ");
            System.out.println("Input"+data);
            for(int i=0;i<data.length();i++)
            {
                if(data.charAt(i)=='1'){
                 System.out.print("+V");
                 System.out.print("0V\t");}
                else{
                 System.out.print("0V");
                System.out.print("0V\t");
                }
            }
            case 3:
            System.out.println("Polar NRZ");
            System.out.println("Input"+data);
            for(int i=0;i<data.length();i++)
            {
                if(data.charAt(i)=='1')
                 System.out.print("+V\t");
                else
                 System.out.print("-V\t");
            }
            break;
            case 4:
            System.out.println("Polar RZ");
            System.out.println("Input"+data);
            for(int i=0;i<data.length();i++)
            {
                if(data.charAt(i)=='1'){
                 System.out.print("+V");
                 System.out.print("0V\t");}
                else{
                 System.out.print("-VV");
                System.out.print("0V\t");
                }
            }
             case 5:
            System.out.println("Bipolar AMI");
            System.out.println("Input"+data);
            int last=-1;
            for(int i=0;i<data.length();i++)
            {
                if(data.charAt(i)=='1')
                {
                    if(last==-1){
                    System.out.print("+v\t");
                    last=1;
                }
                else
                {
                  System.out.print("-v\t");
                    last=-1;  
                }
                }
               
                else
                 System.out.print("-V\t");
            }
            case 6:
            System.out.println("Manchester Encoding");
            for(int i=0;i<data.charAt(i);i++)
            {
                if(data.charAt(i)=='1')
                 System.out.println("-v+v\t");
                else
                  System.out.println("-v+v\t");
            }
            break;
             case 7:
            System.out.println("Differential ");
            System.out.println("Input"+data);
            int first =1;
            for(int i=0;i<data.length();i++)
            {
                int second;
                if(data.charAt(i)=='0')
                {
                    first=-first;
                }
                second=-first;
                if(first==1)
                System.out.print("+v");
                else
                 System.out.print("-v");
                if(second==1)
                System.out.print("+v ");
                else
                 System.out.print("-v  ");

                first=second;
            }
                break;
            case 8:
                System.out.println("NRZ_I");
                System.out.println("Input"+data);
                last=-1;
                for(int i=0;i<data.length();i++)
                {
                    if(data.charAt(i)=='1')
                    {
                        last=-last;
                    }
                    if(last==1)
                    System.out.print("+v");
                else
                 System.out.print("-v");
                }
                break;
            
           default:
            System.out.println("Invalid choice");

        }
    }
}