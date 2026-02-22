

public class Square extends TwoDimensionalShape{
	
   public int sides;
   public Square (int sides){
	   super("Square");
	   this.sides = sides;
	   
   }
   public void setSide(int sides){
	   this.sides = sides;
	   
	   
   }
   public int getSides(){
	   return sides;
	   
   }
   public int calculateArea(){
	   return sides * sides;
	   
   }
   public int calculatePerimeter(){
	   return 4 * sides;
   }
   
	
	
}