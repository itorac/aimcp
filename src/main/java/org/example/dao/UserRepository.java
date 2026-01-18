package org.example.dao;

import org.example.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

/**
 * @author 1yong
 */
public interface UserRepository extends CrudRepository<User,Long> {

    /**
     * @param name
     * @return
     */
	@Query(value="select * from tb_user u where u.name=?1",nativeQuery = true)
    User findByName(@Param("name") String name);
    
    /**
     * 
     * @param name
     * @param password
     * @return
     */
    @Query(value="select * from tb_user u where u.name=?1 and u.password=?2",nativeQuery = true)
    User findByNameAndPassword(@Param("name") String name,@Param("password") String password);
}
