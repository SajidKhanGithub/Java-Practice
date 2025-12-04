package in.codedecode.dp;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class WaysToBreakSingletonDP {
	
	public static void main(String[] args) throws NoSuchMethodException, ClassNotFoundException, InstantiationException, IllegalArgumentException, IllegalAccessException, InvocationTargetException, FileNotFoundException, IOException, CloneNotSupportedException {
		Singleton originalSingletoninstance = Singleton.getInstance();
		Singleton duplicateSingletoninstance = Singleton.getInstance();
		
		System.out.println("HashCode for originalSingletoninstance is: " + originalSingletoninstance.hashCode());
		System.out.println("HashCode for duplicateSingletoninstance is: " + duplicateSingletoninstance.hashCode());
		
		System.out.println("----------------------------------------------");

		// Reflection 
		System.out.println("Breaking using Reflection");
		Class<?> singletonClass = Class.forName("in.codedecode.dp.Singleton");
		Constructor<Singleton> constructor = (Constructor<Singleton>) singletonClass.getDeclaredConstructor();
		constructor.setAccessible(true);
		
		Singleton brokenSingletonUsingUsingReflectionIns =constructor.newInstance();
		
		System.out.println("HashCode for originalSingletoninstance is: " + originalSingletoninstance.hashCode());
		
		System.out.println("HashCode for duplicateSingletoninstance is: " + brokenSingletonUsingUsingReflectionIns.hashCode());
		System.out.println("----------------------------------------------");

		// Serialization process
		System.out.println("Breaking using Serialization");
		ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("D:\\Serialization.ser"));
		objectOutputStream.writeObject(originalSingletoninstance);
		objectOutputStream.close();
		
		// Deserialization process
		ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("D:\\Serialization.ser"));
		Singleton brokenSingletonUsingSerializationIns = (Singleton) inputStream.readObject();
		
		System.out.println("HashCode for originalSingletoninstance is: " + originalSingletoninstance.hashCode());
		
		System.out.println("HashCode for brokenSingletonUsingSerializationIns is: " + brokenSingletonUsingSerializationIns.hashCode());
		System.out.println("----------------------------------------------");
		
		// clone
		System.out.println("Breaking Using Cloning");
		Singleton brokenSingletonUsingCloningIns = (Singleton) originalSingletoninstance.clone();
		System.out.println("HashCode for originalSingletoninstance is: " + originalSingletoninstance.hashCode());
		
		System.out.println("HashCode for brokenSingletonUsingCloningIns is: " + brokenSingletonUsingCloningIns.hashCode());
	}

}
