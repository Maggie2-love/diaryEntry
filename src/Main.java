public class Main{
    public static void main(String[] args) {
        String username = input("Enter your username");
        if(username == null){
            return ;
        }
        String password = input("Create a diary password");
        if(password == null){
            return ;
        }
        Diary diary = new Diary(username, password);

         while (true){
             String choice = input("Enter your choice");


        }


    }

    private static String input(String enterYourUsername) {

    }

}
