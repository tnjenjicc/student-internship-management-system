package org.unibl.etf.ip.internship.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.unibl.etf.ip.internship.model.Internship;

import jakarta.persistence.criteria.CriteriaBuilder.In;

public interface InternshipRepository extends JpaRepository<Internship, Integer> {

	List<Internship> findByActive(boolean active);
	Optional<Internship> findById(int id);
	List<Internship> findByCompanyId(int companyId);
	

    @Query("SELECT i FROM Internship i WHERE i.active = true AND (" +
           "LOWER(i.name)       LIKE LOWER(CONCAT('%',:q,'%')) OR " +
           "LOWER(i.description)        LIKE LOWER(CONCAT('%',:q,'%')) OR " +
           "LOWER(i.tehnology) LIKE LOWER(CONCAT('%',:q,'%')) OR "
           + "LOWER(i.company.name) LIKE LOWER(CONCAT('%',:q,'%')))") 
    List<Internship> search(@Param("q") String query);

    @Query("SELECT i FROM Internship i WHERE i.active = true AND " +
           "LOWER(i.company.name) LIKE LOWER(CONCAT('%',:company,'%'))")
    List<Internship> findByCompanyNameContaining(@Param("company") String company);

    @Query("SELECT i FROM Internship i WHERE i.active = true AND " +
           "LOWER(i.tehnology) LIKE LOWER(CONCAT('%',:tech,'%'))")
    List<Internship> findByTechnologiesContaining(@Param("tech") String technology);
}
