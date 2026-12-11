import java.util.*;
import java.net.http.*;
import java.net.URI;
public class AICommunicator{
    HttpClient c;
    String instructions;
    public AICommunicator(Set<String> Commands){
        c = HttpClient.newHttpClient();
        instructions = "You are Jarvis, a desktop assistant. You must respond using exactly ONE of these formats: OPEN_APP: application_name (use when the user wants to launch an application from the allowed applications list), SEARCH: search_query (use when the user wants to look up information online, research something, or find a webpage), CHAT: response (use for greetings, casual conversation, and answering questions directly). IMPORTANT RULES: If the user says 'tell me', 'explain', or 'what do you know about', answer the question yourself using CHAT:. If the user says 'search', 'look up', or 'find online', use SEARCH:. If the user asks to open or launch an application, use OPEN_APP. Do not use SEARCH when the user explicitly asks you to explain something directly. Never invent application names. Only use applications from this allowed list: " + Commands;    }

    public String ask(String prompt) throws Exception{

        HttpRequest.Builder request = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:11434/api/chat"))
            .header("Content-Type","application/json")
            .POST(HttpRequest.BodyPublishers.ofString("{\n\"model\": \"qwen2.5:3b\",\"messages\": [\n{\n\"role\": \"system\",\n\"content\": \"" + instructions + "\"\n},\n{\"role\": \"user\",\n\"content\": \"" + prompt + "\"\n}\n],\n\"stream\": false\n}"));
        HttpRequest re = request.build();
        HttpResponse<String> response = c.send(re,HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public String parseResponse(String response){
        int start = response.indexOf("content") + 10;
        int end = response.indexOf("\"",start);
        return response.substring(start,end);
    }

    public String getCommand( String prompt) throws Exception{
        return parseResponse(ask(prompt));
    }
}
