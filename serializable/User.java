import java.io.Serializable;
public class User implements Serializable{
private static final long serailVersionUID =100L;
    private String userName;
    private transient String password;
    User(String userName,String password){
        this.userName=userName;
        this.password=password;
    }
    public void printInfo(){
        System.out.println(userName);
        System.out.println(password);
    } 
    
}
 
