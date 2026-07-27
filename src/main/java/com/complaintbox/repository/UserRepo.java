package com.complaintbox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.complaintbox.entity.UserMaster;



// JPARepository =  CrrudRepo + Pagination + Sorting
@Repository
public interface UserRepo extends JpaRepository<UserMaster, Integer>
{

}
