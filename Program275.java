class Program275
{
 public static void main(String args[])
 {
  int n=5;
  for(int i=1; i<=n; i++)
  {
   for(int j=i; j>1; j--)
              System.out.print(" ");
   for(int j=i; j<=n*2-i; j++)
         if(i%2!=0)
              System.out.print((char)(n-i+1+64));
         else
              System.out.print((char)(n-i+1+96));
   System.out.println();
  }
 }
}