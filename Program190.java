class Program190 
{
 public static void main(String args[])
 {
  double percentage=61.12;
  String ans=(percentage>=70)?"distintion":
             (percentage>=60)?"first class":
             (percentage>=50)?"second class":
             (percentage>=40)?"third class":
                             "failed";
  System.out.println(ans);
 
 }
}