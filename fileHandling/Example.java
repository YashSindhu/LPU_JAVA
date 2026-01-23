package fileHandling;
import java.io.*;
 

public class Example {
	public static void main(String[] args) throws IOException {
		// Create main folder
        File f = new File("C:\\FileHandling");
        f.mkdir();
        System.out.println("Folder FileHandling created");

        // Create subfolder
        File sub = new File("C:\\FileHandling\\Demo");
        sub.mkdirs();
        System.out.println("Subfolder Demo created");

        // Create another subfolder using parent reference
        File f1 = new File(f, "Demo1");
        f1.mkdirs();
        System.out.println("Subfolder Demo1 created");

        // Create a file
        File f2 = new File(f, "Example.java");
        try {
			f2.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println("File "+f2.getName()+" is created");
        
        System.out.println(f2.getAbsolutePath());
        
        // Getting files inside a folder
//        File[] folder = f.listFiles();
//        if(folder != null) {
//        	for(File f4:folder) {
//        		System.out.println(f4.getName());
//        	}
//        }
        
        // Writing in file --> FileWriter
//        FileWriter fw = new FileWriter(f2);
//        fw.write("Hello Guyz... welcome to java.\n");
//        fw.write("Bye Guyz.... Bye from java");
//        fw.close();
        
        // BufferedWriter
//        BufferedWriter bw = new BufferedWriter(new FileWriter(f2));
//        bw.write("class Example {\n");
//        bw.write("int marks = 90;");
//        bw.newLine();
//        bw.write("String name = \"Yash\";\n");
//        bw.write("}");
//        bw.close();
        
        // to read the data from the file --> FileRead
        // this takes char by char
        FileReader fr = new FileReader(f2);
        int read;
        while((read = fr.read())!=-1) {
        	System.out.print((char)read);
        }
        System.out.println("\n");
        fr.close();
        
        // Bufferedreader
        // this takes line by line 
        BufferedReader br = new BufferedReader(new FileReader(f2));
        String reading;
        while((reading = br.readLine())!=null) {
        	System.out.println(reading);
        }
        br.close();
        
        // delete
        File neww = new File(f,"Haii.java");
        neww.createNewFile();
        
        neww.delete(); 
	}
}
