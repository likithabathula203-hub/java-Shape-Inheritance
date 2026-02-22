


public class Rectangle extends TwoDimensionalShape{
	
   public int length;
   public int width;
   public Rectangle (int length, int width){
	   super("Rectangle");
	   this.length = length;
	   this.width = width;
	   
   }
   public void setLength(int length){
	   this.length = length;
	   
	   
   }
   public int getLength(){
	   return length;
	   
   }
    public void setWidth(int width){
	   this.width = width;
	   
	   
   }
   public int getWidth(){
	   return width;
	   
   }
   public int calculateArea(){
	   return length * width;
	   
   }
   public int calculatePerimeter(){
	   return 2 * (length + width);
   }
   
	
	
}