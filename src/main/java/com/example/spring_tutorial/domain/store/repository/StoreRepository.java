package com.example.spring_tutorial.domain.store.repository;

import com.example.spring_tutorial.domain.store.entity.Store;
import org.springframework.data.jpa.repository.*;

import java.util.List;

public interface StoreRepository extends JpaRepository<Store, Long> {


}
