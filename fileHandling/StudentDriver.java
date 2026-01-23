package fileHandling;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class StudentDriver {
	public static void main(String[] args)  throws Exception{
		Student s = new Student(101,"Dingiluu");
		// to convert jva to object to byte 1st create a file
		FileOutputStream fs = new FileOutputStream("student.txt");
		// pass the file ref for ObjectOutputStream
		ObjectOutputStream os = new ObjectOutputStream(fs);
		// passing the student obj ref for ObjectOutputStream
		// inorder to get converted to Byte code format.
		os.writeObject(s);
		os.close();
		fs.close();
		FileInputStream fis = new FileInputStream("student.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Student ss = (Student)ois.readObject();
		System.out.println(ss.sid);
		System.out.println(ss.sname);
		System.out.println(ss);
//		System.out.println();
	}
}
