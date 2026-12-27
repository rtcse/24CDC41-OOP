import java.io.*;
public class BinaryFileIO {
    public static void main(String[] args) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream("student.dat"))) {
            out.writeInt(101); out.writeUTF("Anu"); out.writeInt(85);
        }
        try (DataInputStream in = new DataInputStream(new FileInputStream("student.dat"))) {
            int id = in.readInt(); String name = in.readUTF(); int mark = in.readInt();
            System.out.printf("Record: %d, %s, %d%n", id, name, mark);
        }
    }
}
