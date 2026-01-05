package com.master.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.master.entity.Caste;
import java.util.List;


public interface CasteRepository extends JpaRepository<Caste, Long> {
	List<Caste> findByReligionId(Long religionId);

}
