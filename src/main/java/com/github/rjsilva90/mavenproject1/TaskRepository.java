/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.github.rjsilva90.mavenproject1;

import jakarta.data.Limit;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Param;
import jakarta.data.repository.Query;
import jakarta.data.repository.Repository;
import java.util.List;

/**
 *
 * @author rjsilva
 */
@Repository
public interface TaskRepository extends CrudRepository<Task, Long>{
    
    // Os métodos save(Task), deleteById(Long), findById(Long) e findAll() 
    // já são herdados automaticamente de CrudRepository.

    @Query("SELECT t FROM Task t " +
           "WHERE LOWER(t.titulo) LIKE LOWER(:titulo) " +
           "ORDER BY t.prazo ASC, t.titulo ASC")
    List<Task> buscarPorTitulo(@Param("titulo") String titulo, Limit limit);

    @Query("SELECT t FROM Task t ORDER BY t.id DESC")
    List<Task> listarTodas();
    
    List<Task> findByStatus(String status);
}
