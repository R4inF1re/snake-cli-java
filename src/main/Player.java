package application;

import java.util.*;
public class Player{

	public int score;
	public Point head;
	
	public Point tail;
	public List<Point> l=new LinkedList<>();

	public Player(){

		this.score=0;
		head = new Point(5,5);
		tail = new Point(5,5);
		l.addFirst(head);
		

	}
	void grow(){
		Point temp =new Point(tail.getX(),tail.getY());
		l.addLast(temp);	

	}

	void printSnake(){
		for(Point p:l){

			System.out.print(p.getX()+","+p.getY());
		}

	}

	boolean search(Point t){

		for(Point p:l){
			if(p.getX()==t.getX() && p.getY()==t.getY()){

				return true;
			}

		}
		return false;

	}
	void updatePlayerHead(char pos){

		switch(pos){
			case 'a':{
				head.setY(head.getY()-1);	

				break;
			}
			case 'd':{
				head.setY(head.getY()+1);	

				break;
			}
			case 'w':{
				head.setX(head.getX()-1);	

				break;
			}
			case 's':{
				head.setX(head.getX()+1);	

				break;
			}




		}

	}


	void updatePlayerTail(){
		tail.setX(l.get(l.size()-1).getX());

		tail.setY(l.get(l.size()-1).getY());
		for(int i=l.size()-1;i>0;i--){
			Point tempNext=l.get(i-1);
			Point tempCurr=l.get(i);
			tempCurr.setX(tempNext.getX());
	
			tempCurr.setY(tempNext.getY());
		}	

	}

	void playerMovement(char t){

		updatePlayerTail();
		updatePlayerHead(t);
	}



}
