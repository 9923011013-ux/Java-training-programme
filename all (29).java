import java.util.*;
class demo
{
    static boolean ispanagram(String s){
        String t="abcdefghijklmnopqrstuvwxyz";
        s =s.toLowerCase();
        System.out.println(s);
        int count =0;
        for(int i=0;i<t.length();i++)
        {
            if(s.indexOf(t.charAt(i))>=0){
                count++;
            }
            else
            {
                break;
            }
        }
        if(count ==26)
        {
            return true;
            
        }
        else
        {
            return false;
            
        }
        
    }
    public static void main(String[]args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String s = sc.nextLine();
        System.out.println(ispanagram(s));
    }
}