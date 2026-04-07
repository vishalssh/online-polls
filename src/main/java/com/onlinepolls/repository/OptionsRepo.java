package com.onlinepolls.repository;

import com.onlinepolls.entity.Options;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OptionsRepo extends JpaRepository<Options, Integer> {
}
