class Program267 
{
 public static void main(String args[])
 {
  int n=5;
  for(int i=1; i<=n; i++)
  {
   for(int j=i; j>1; j--)
              System.out.print(" ");
   for(int j=i; j<=n*2-i; j++)
              System.out.print(n-i+1);
   System.out.println();
  }
 }
}