interface Resizeable
{
void resizeWidth(int Width);
void resizeHeight(int Height);
}



class Rectangle implements Resizeable {
private int width;
private int height;

public Rectangle(int width, int height)
{ this.width = width;
this.height=height;
}

 

public int getWidth() 
{
return width;
}

public int getHeight()
{ 
    return height;
}



public void resizeWidth(int width)
{ 
    this.width = width;
}



public void resizeHeight(int height)
{ 
    this.height = height;
}
}


public class Inter{
public static void main(String args[]){


Rectangle rectangle=new Rectangle(10,5);


System.out.println("Initial Width: " + rectangle.getWidth());
System.out.println("Initial Height:"+rectangle.getHeight());


rectangle.resizeWidth(15); 
rectangle.resizeHeight(8);



System.out.println("Resized Width: " + rectangle.getWidth());
System.out.println("Resized Height:"+rectangle.getHeight());
}
}

