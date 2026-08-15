import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class writeFiles {
    public static void main(String[] args) {

        String content = """
        Lorem ipsum dolor sit amet consectetur adipisicing elit.
        Perspiciatis porro aperiam recusandae quod suscipit amet,
        accusamus minus sapiente laboriosam unde corporis neque
        nam odio incidunt sequi? Dolorum aut fuga modi.
        """;
        
        try(FileWriter writer = new FileWriter("test.txt");){
            writer.write(content);
            System.out.println("File has been written");
        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate file location");
        }
        catch(IOException e){
            System.out.println("Could not write file.");
        }
    }
}
