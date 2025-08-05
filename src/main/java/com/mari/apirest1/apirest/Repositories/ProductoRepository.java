// puente entre la base de datos y java
package com.mari.apirest1.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mari.apirest1.apirest.Entities.Producto;

public interface ProductoRepository extends JpaRepository <Producto, Long>{

}
