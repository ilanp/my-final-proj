package ilanp.my_final_proj.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import ilanp.my_final_proj.datamodels.User;

/**
 * @author ILAN PERETZ | 24.02.2026
 */
@Repository
public interface UserRepository extends MongoRepository<User,String>
{
   
}
