package ilanp.my_final_proj.datamodels;

import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @author ILAN PERETZ | 24.02.2026
 */
@Document(collection="Users")
public class User
{
   private String username;
   private String password;
   
   public User(String username, String password)
   {
      this.username = username;
      this.password = password;
   }

   public String getUsername()
   {
      return username;
   }

   public void setUsername(String username)
   {
      this.username = username;
   }

   public String getPassword()
   {
      return password;
   }

   public void setPassword(String password)
   {
      this.password = password;
   }

   @Override
   public String toString()
   {
      return "User [username=" + username + ", password=" + password + "]";
   }
}
