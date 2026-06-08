package org.unibl.etf.ip.internship.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.unibl.etf.ip.internship.model.Company;
import org.unibl.etf.ip.internship.model.Internship;


@Repository
public interface CompanyRepository extends JpaRepository<Company, Integer> {
	Optional<Company> findByUserId(int userId);
	List<Company> findByActive(boolean active);
	
	@Query("SELECT c FROM Company c WHERE " +
	       "LOWER(c.name) LIKE LOWER(CONCAT('%',:q,'%')) OR " +
	       "LOWER(c.description)  LIKE LOWER(CONCAT('%',:q,'%'))")
	List<Company> search(@Param("q") String query);

	
	
}
