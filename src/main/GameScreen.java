package application;

public class GameScreen{

		Food food=new Food(2,2);
	void drawScreen(Player p){
		if(p.head.getX()==food.loc.getX() && p.head.getY()==food.loc.getY()){
			food.generateFood();
			p.grow();
		}

		for(int i=0;i<12;i++){

			for(int j=0;j<12;j++){
				if(i==0 || i==11){
					System.out.print("#");
				}else if(j==0 || j==11){

					System.out.print("#");

				}else{
					Point t = new Point(i,j);
					if(p.search(t)){
						if(p.head.getX()==t.getX() && p.head.getY()==t.getY()){
							System.out.print("@");
								}else{
							
							System.out.print("~");
						}

					}else{
						if(food.loc.getX()==i && food.loc.getY()==j){
							
							System.out.print("*");
						}else{

							System.out.print(" ");
						}
					}
				}
			}

							System.out.print("\n");


		}



	}


	void clearScreen(){

		for(int i=0;i<12;i++){


			for(int j=0;j<12;j++){

				System.out.print("\b");

			}

		}
	}

	


}
