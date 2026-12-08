package br.edu.ifms.rest_time.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifms.rest_time.entity.Time;

public interface TimeRepository extends JpaRepository<Time, Long> {

}
