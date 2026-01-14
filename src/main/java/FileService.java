import java.io.*;
import java.util.*;

public class FileService {

    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("users.json"));
            StringBuilder json = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                json.append(line.trim());
            }
            br.close();

            String content = json.toString()
                    .replace("[", "")
                    .replace("]", "");

            String[] objects = content.split("\\},\\{");

            for (String obj : objects) {
                obj = obj.replace("{", "").replace("}", "");

                String[] parts = obj.split(",");
                String username = "";
                String password = "";
                String role = "";

                for (String part : parts) {
                    String[] keyValue = part.split(":");

                    String key = keyValue[0].replace("\"", "").trim();
                    String value = keyValue[1].replace("\"", "").trim();

                    if (key.equals("username")) username = value;
                    if (key.equals("password")) password = value;
                    if (key.equals("role")) role = value;
                }

                users.add(new User(username, password, role));
            }

        } catch (Exception e) {
            System.out.println("Error reading users.json");
            e.printStackTrace();
        }

        return users;
    }


    public static void saveQuestion(Question q) {
        try {
            File file = new File("quiz.json");
            BufferedReader br = new BufferedReader(new FileReader(file));
            String old = "", line;
            while ((line = br.readLine()) != null) old += line;
            br.close();

            old = old.trim();
            if (old.equals("[]")) old = "";
            else old = old.substring(0, old.length() - 1) + ",";

            String newQ = "{"
                    + "\"question\":\"" + q.question + "\","
                    + "\"option 1\":\"" + q.options[0] + "\","
                    + "\"option 2\":\"" + q.options[1] + "\","
                    + "\"option 3\":\"" + q.options[2] + "\","
                    + "\"option 4\":\"" + q.options[3] + "\","
                    + "\"answerkey\":" + q.answerKey
                    + "}";

            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write("[" + old + newQ + "]");
            bw.close();

        } catch(Exception e) {
            System.out.println("Error saving question.");
        }
    }

    public static List<Question> loadQuestions() {
        List<Question> list = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("quiz.json"));
            String json="", line;
            while((line=br.readLine())!=null) json+=line;
            br.close();

            if(json.equals("[]")) return list;

            json = json.substring(1, json.length()-1);
            String[] objs = json.split("\\},\\{");

            for(String o: objs) {
                o = o.replace("{","").replace("}","");
                String[] parts = o.split(",");
                String q="";
                String[] ops = new String[4];
                int ans=0;

                for(String p:parts){
                    if(p.contains("question")) q=p.split(":")[1].replace("\"","");
                    if(p.contains("option 1")) ops[0]=p.split(":")[1].replace("\"","");
                    if(p.contains("option 2")) ops[1]=p.split(":")[1].replace("\"","");
                    if(p.contains("option 3")) ops[2]=p.split(":")[1].replace("\"","");
                    if(p.contains("option 4")) ops[3]=p.split(":")[1].replace("\"","");
                    if(p.contains("answerkey")) ans=Integer.parseInt(p.split(":")[1]);
                }
                list.add(new Question(q, ops, ans));
            }

        } catch(Exception e){}
        return list;
    }
}
