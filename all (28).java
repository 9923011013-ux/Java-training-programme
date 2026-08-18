class Demo {
    static int wordcount(String s,String t){
    
    int count =0;
    char key =t.charAt(0);
    for(int i=0;i<s.length();i++)
    {
        if(s.charAt(i)==key)
        {
          count++;  
        }
    }
    return count;
    }
    public static void main(String[]args)
    {
        String s="how are you";
        String t="o";
        System.out.println(wordcount(s,t));
        
    }
}