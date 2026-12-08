package com.sportsnews.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sportsnews.entity.PlayerEntity;

@Repository
public interface PlayerRepo extends JpaRepository<PlayerEntity, Long> {

}
