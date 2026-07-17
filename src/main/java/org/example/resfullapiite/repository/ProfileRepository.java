package org.example.resfullapiite.repository;

import org.example.resfullapiite.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
