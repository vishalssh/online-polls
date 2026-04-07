package com.onlinepolls.Repository;

import com.onlinepolls.entity.Options;
import org.springframework.data.jpa.repository.JpaRepository;

public interface optionsRepo extends JpaRepository<Options, Integer> {
}
