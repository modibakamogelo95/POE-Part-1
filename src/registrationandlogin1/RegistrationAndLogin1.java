
import static java.time.InstantSource.system;



    private static class Login {

        public Login() {
        }

        private String registerUser(String username, String password, String firstName, String lastName) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private boolean loginUser(String loginUsername, String loginPassword) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String returnLoginStatus(boolean loginResult) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }


public class LoginAndRegistration { 
    
    Scanner input = new Scanner(System.in);
    private String username;
    private String password;
    private String fisrtName;
    private String lastName;
    
    public boolean
            checkUserName(String username) {
                boolean hasUnderscore = username.contains("_");
                boolean correctLength = username.length() <= 5;
                
        return hasUnderscore && correctLength;
            }
            
    public boolean  
            checkPasswordComplexity(String password) {
                boolean hasUpperCase = false;
                boolean hasNumber = false;
                boolean hasSpecialChar = false;
                
                for (int i = 0; i < password.length(); i++) {
                    
                    char ch = password.charAt(i);
                    if (Character.isUpperCase(ch)) {hasUpperCase = true;
                }
                    { if (Character.isDigit(ch)) hasNumber = true;
            } 
                    if (!Character.isLetterOrDigit(ch)) {
                        hasSpecialChar = true;
                    }
                } 
                if (password.length() >=8 && hasUpperCase && hasNumber && hasSpecialChar){
                    return true;
                }else{ return false;
                }
            }
            public String registeUser(String username, String password, String firstName, String lastName) {
                
                boolean isUsernameValid = checkUserName(username);
                
                if (!isUsernameValid) {
                    return "Username is not correctly formatted. It must contain an underscore and be no more than 5 characters.";
                }
                
                boolean isPasswordValid = checkPasswordComplexity(password);
                
                if (!isPasswordValid) {
                    return "Password is not correctly formatted. Must be at least 8 characters, contain a capital letter, a number, and a special character.";
                }
                
                this.username = username;
                this.password = password;
                this.fisrtName = fisrtName;
                this.lastName = lastName;
                
                return "User successfully registered.";
            }
            public boolean loginUser(String username, String password){
                
                boolean isUsernameCorrect = this.username.equals(username);
                boolean isPasswordCorrect = this.password.equals(password);
                
                if (isUsernameCorrect && isPasswordCorrect) {
                    return true;
                }else{
                    return false;
                }
                        
            }
             public String returnLoginStatus(boolean loginStatus, String firstName) {

    String message = "";

    if (loginStatus == true) {
        message = "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
    } else {
        message = "Username or password incorrect, please try again.";
    }

    return message;
             }

} 
        
    public static void main(String[] args) {        
        // TODO code application logic here          

       Scanner input = new Scanner(System.in);

        Login user = new Login();

        // Registration
        System.out.println("Enter username:");
        String username = input.nextLine();

        System.out.println("Enter password:");
        String password = input.nextLine();

        System.out.println("Enter first name:");
        String firstName = input.nextLine();

        System.out.println("Enter last name:");
        String lastName = input.nextLine();

        String registrationMessage = user.registerUser(username, password, firstName, lastName);
        System.out.println(registrationMessage);

        // Login
        System.out.println("Enter username to login:");
        String loginUsername = input.nextLine();

        System.out.println("Enter password to login:");
        String loginPassword = input.nextLine();

        boolean loginResult = user.loginUser(loginUsername, loginPassword);

        String loginMessage = user.returnLoginStatus(loginResult);
        System.out.println(loginMessage);

        input.close();
    }
    
    


