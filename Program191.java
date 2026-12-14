class Program191
{
 public static void main(String args[])
 {
  int a=10, b=70, c=30;
  String ans=(a>b)?(a>c)?"a is greater":"c is greater":
             (b>c)?"b is greater":"c is greater";
  System.out.println(ans);
 }
}