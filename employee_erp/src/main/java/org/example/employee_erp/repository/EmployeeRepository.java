package org.example.employee_erp.repository;

import org.example.employee_erp.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Override
    <S extends Employee> List<S> saveAll(Iterable<S> entities);

    @Override
    List<Employee> findAll();

    @Override
    List<Employee> findAllById(Iterable<Long> longs);

    @Override
    <S extends Employee> S save(S entity);

    @Override
    Optional<Employee> findById(Long aLong);

    @Override
    boolean existsById(Long aLong);

    @Override
    long count();

    @Override
    void deleteById(Long aLong);

    @Override
    void delete(Employee entity);

    @Override
    void deleteAllById(Iterable<? extends Long> longs);

    @Override
    void deleteAll(Iterable<? extends Employee> entities);

    @Override
    void deleteAll();
}
