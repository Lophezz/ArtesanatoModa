package com.artesanato.moda.repository;

import com.artesanato.moda.model.Blog;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {
    public List<Blog> findAllByTituloContainingIgnoreCase(String titulo);
}