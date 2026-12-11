import java.util.*;
public class AI{
    Computer c;
    AICommunicator com;
    public AI(){
        c = new Computer();
        com = new AICommunicator(c.allowable.keySet());
    }
    public void addAllowable(String key, String value){
        c.addAllowable(key,value);
        com = new AICommunicator(c.allowable.keySet());
    }
    public void command(String command)throws Exception{
        c.takeInstruction(com.getCommand(command));
    }
}