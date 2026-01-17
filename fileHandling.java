import java.io.*;

public class fileHandling {
    public static void main(String [] args){
//        try(FileReader fr = new FileReader("something.txt")){
//            System.out.println("Enter something: ");
//            int data;
//            while ((data=fr.read()) != -1){
//                System.out.print((char)data);
//            }
//            System.out.println();
//        } catch (IOException e) {
//            System.out.println("An error occurred: " + e.getMessage());
//        }
//
//    try(BufferedWriter bw = new BufferedWriter(new FileWriter("something.txt",true))){
//        bw.write("\nthis line is appended through buffered writer");
//
//    }catch (IOException e){
//        System.out.print(e.getMessage());
//    }
//
        File file = new File("newfile.txt");
        try {
            if (file.exists()) {
                System.out.println("file exists.");
            } else if (file.createNewFile()) {
                System.out.println("File created successfilly.");
            }

        }catch(IOException e){
                System.out.println(e.getMessage());
            }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("newfile.txt", true))) {
                bw.write("this is whole program of file handling");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
        try (BufferedReader br = new BufferedReader(new FileReader("newFile.txt"))){
            String data;
            while((data = br.readLine()) != null){
                System.out.println(data);
            }

        }catch(IOException e){
            System.out.println(e.getMessage());
        }

    }
}


