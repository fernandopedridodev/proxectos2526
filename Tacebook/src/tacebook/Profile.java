/*
* Este código pertence a @fernandopedridodev, para o seu uso ou modificación
* contactade en fernandopedridodev@gmail.com.
 */
package tacebook;

/**
 *
 * @author fernandopedridodev <fernandopedridodev@gmail.com>
 */
public class Profile {

    private String name;
    private int numberOfPosts;
    private String password;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumberOfPosts() {
        return numberOfPosts;
    }

    public void setNumberOfPosts(int numberOfPosts) {
        this.numberOfPosts = numberOfPosts;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Profile(String name, int numberOfPosts, String password) {
        this.name = name;
        this.numberOfPosts = numberOfPosts;
        this.password = password;
    }
    
    
}
