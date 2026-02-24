package ilanp.my_final_proj.services;

import org.springframework.stereotype.Service;

import ilanp.my_final_proj.datamodels.User;
import ilanp.my_final_proj.repositories.UserRepository;

/**
 * @author ILAN PERETZ | 24.02.2026
 */
@Service
public class UserService
{
   private UserRepository userRepo;

   /**
    * 
    * @param userRepo Dependency Injection הזרקת תלות ביוזר ריפוזיטורי
    */
   public UserService(UserRepository userRepo)
   {
      this.userRepo = userRepo;
   }

   public void insertUser(User user) throws Exception
   {
      if(userRepo.existsById(user.getUsername()))
         throw new Exception("User allready exixt!");

      userRepo.insert(user);
   }
}
