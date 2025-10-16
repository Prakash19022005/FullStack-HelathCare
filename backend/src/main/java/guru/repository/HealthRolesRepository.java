package guru.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import guru.model.HealthRoles;

@Repository
public interface HealthRolesRepository extends JpaRepository<HealthRoles, Long> {
}
