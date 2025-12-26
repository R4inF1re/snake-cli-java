package application;

import java.util.Random;
public class Food{
	

	public Point loc;

	public Food(int a,int b){
		loc=new Point(a,b);
	}

	void generateFood(){
		Random r = new Random();
		int x1=r.nextInt(9)+1;

		int y1=r.nextInt(9)+1;
		loc.setX(x1);
		loc.setY(y1);

	}


}
