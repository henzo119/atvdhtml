package com.example.atv_mysql_front_end.repository;

import com.example.atv_mysql_front_end.model.usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface usuarioRepository extends JpaRepository<usuario,Long> {
}
