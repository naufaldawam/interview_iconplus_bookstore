package interview.iconnect.bookstore.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import interview.iconnect.bookstore.entity.Books;

@Repository
public interface BookRepository extends JpaRepository<Books, Long> {

    @Query("SELECT b FROM Books b WHERE b.id = :id")
    Optional<Books> findByIdForUpdate(Long id);
}
