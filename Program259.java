class Program259 
{
 public static void main(String args[])
 {
  int n=5;
  for(int i=n; i>=1; i--)
  {
   for(int j=i; j<n; j++)
                System.out.print(" ");
   for(int j=i*2-1; j>=1; j--)
           if(j%2!=0)
                System.out.print("*");
           else
                System.out.print(" ");
   System.out.println();
  }
 }
}