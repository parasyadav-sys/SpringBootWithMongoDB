package com.paras.FirstProject.Repository;

import com.paras.FirstProject.Model.users;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo1 extends MongoRepository<users,String>
{

//    users findByUserName(String username);

    users findByUsername(String username);
}
