package Serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserln {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		FileInputStream fileinp = new FileInputStream("./f.txt");
		ObjectInputStream objin = new ObjectInputStream(fileinp);
		MyGame obj1 = (MyGame) objin.readObject();
		
		System.out.println(obj1.name);
		System.out.println(obj1.level);
		System.out.println(obj1.score);
		System.out.println(obj1.life);
		
	}
}
