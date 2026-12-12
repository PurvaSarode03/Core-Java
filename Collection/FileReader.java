package q3_filereader;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Main {
	public static void main(String[] args) throws IOException {
		FileReader fileReader= new FileReader("C:\\Users\\khushbu\\OneDrive\\Desktop\\javaboo1revision\\chapter12_collection\\Untitled 1");
		Properties properties= new Properties();
		properties.load(fileReader);
		System.out.println(properties.getProperty("username"));
	}

}
