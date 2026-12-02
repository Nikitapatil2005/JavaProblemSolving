class Program174
{
 public static void main(String args[])
 {
  int n=5;
  int count1=n;
  int count2=n;
  for(int i=n; i1; i--)
  {
   int c1=count1;
   int c2=count2;
   for(int j=i; j>=1; j--)
   {
    System.out.print(c1);
    System.out.print("\t");
    c1--;
   }
   System.out.println();
   count+=i-1;
  }
 }
}