package com.example.busbooking.repository;
import com.example.busbooking.entity.BusUser; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface BusUserRepository extends JpaRepository<BusUser,Long>{Optional<BusUser> findByEmailIgnoreCase(String email); boolean existsByEmailIgnoreCase(String email);}
