package com.coordinacioncafesystem.Repository;

import com.coordinacioncafesystem.Entity.ActividadesdelCafe;
import com.coordinacioncafesystem.Entity.Apoyos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApoyoRepository extends JpaRepository<Apoyos, Long> {
}
