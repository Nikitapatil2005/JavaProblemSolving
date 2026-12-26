class Program283
{
 public static void main(String args[])
 {
  int n=5;
  for(int i=1; in*2-1; i++)
  {
   if(i<=n)
   {
    for(int j=i; j<n; j++)
               System.out.print(" ");
    for(int j=i*2-1; j>=1; j-- )
               System.out.print(i);
    System.out.println();
   }
   
  }
 }
}