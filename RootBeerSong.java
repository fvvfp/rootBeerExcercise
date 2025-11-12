public class RootBeerSong {
   public static void main(String[] args) {
      singRootBeerSong(10);
   }
   
   public static void singRootBeerSong(int numOfBottles) {
      int n = numOfBottles;
      while (n > 0) {
         if (n != numOfBottles) System.out.println("\n");
         System.out.println(n + " bottles of root beer on the wall");
         System.out.println(n + " bottles of root beer");
         System.out.println("Take one down, pass it around");
         n--;
         System.out.print(n + " bottles of root beer on the wall");
      }
   }
}
