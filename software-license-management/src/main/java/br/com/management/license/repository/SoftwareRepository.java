package br.com.management.license.repository;

import br.com.management.license.model.Software;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoftwareRepository extends JpaRepository<Software, Long> {

    Page<Software> findByStatusIgnoreCase(String status, Pageable paginacao);
}
