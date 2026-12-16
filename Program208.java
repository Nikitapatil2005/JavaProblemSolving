class Program208
{
 public static void main(String args[])
 {
  int n=5;
  for(int i=1; i<=n; i++)
  {
   for(int j=1; j<=n; j++)
   {
    if(i==1||i==5)
    {
     System.out.print(j);
    }
    else 
    {
      if(i==j)
              System.out.print("#");
      else
              System.out.print(j);
    }
   }
   System.out.println();
  }
 }
}