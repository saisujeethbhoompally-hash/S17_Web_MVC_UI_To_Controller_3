package src.main.java.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import src.main.java.formentity.BooksFormEntity;

public interface IBooksRepository extends JpaRepository<BooksFormEntity,Integer>{

}
