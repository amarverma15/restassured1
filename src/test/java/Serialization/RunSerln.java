package Serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class MyGame implements Serializable{
	
	String name;
	int level; 
	long score;
	int life;
	public MyGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	
	}
}
public class RunSerln {
	public static void main(String[] args) throws IOException {
	
		MyGame obj1 = new MyGame("amar", 20, 5000, 2);
		FileOutputStream fileout = new FileOutputStream("./f.txt");
		ObjectOutputStream objout = new ObjectOutputStream(fileout);
		objout.writeObject(obj1);
		System.out.println("end");
		 
	}
}
