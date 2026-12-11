import java.util.*;
import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
public class Computer{
    HashMap<String,String> allowable;
    public Computer(){
        allowable = new HashMap<String,String>();
    }

    public void addAllowable(String key, String value){
        allowable.put(key.toLowerCase(),value);
    }

    public void openApp(String name) throws Exception{
        if(allowable.containsKey(name.toLowerCase())){
            new ProcessBuilder(allowable.get(name.toLowerCase())).start();
        }
        else{
            System.out.println("Tried to use " + name);
        }
    }
    
    public void Chat(String input){
        System.out.println(input);
    }
    
    public void search(String input)throws Exception{
        String uri = input;
        Desktop.getDesktop().browse(URI.create("https://www.google.com/search?q=" + URLEncoder.encode(uri,StandardCharsets.UTF_8)));
    }
    
    public void takeInstruction(String instructions)throws Exception{
        //String[] commands = instructions.split("\n");
        for(String s : commands){
            System.out.println(s);
            int pivot = s.indexOf(":");
            String command = s.substring(0,pivot);
            String input = s.substring(pivot+2);
            if(command.equals("OPEN_APP")){
                openApp(input.trim());
            }
            else if(command.equals("CHAT")){
                Chat(input);
            }
            else if(command.equals("SEARCH")){
                search(input);
            }
            else{
                System.out.println("error unkown command " + command);
                System.out.println("and base was " + input);
            }
        }
    }
}