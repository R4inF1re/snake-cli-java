package application;
import java.util.*;
public class Main{
	public static void main(String[] s){
		Player p = new Player();
		Scanner ch=new Scanner(System.in);
		GameScreen state=new GameScreen();
		System.out.println("Snake Game!");
		System.out.println("w,a,s,d to move");
		do{
			state.drawScreen(p);
			char a = ch.nextLine().charAt(0);
			p.playerMovement(a);
			state.clearScreen();
		}while(true);

	}

}
