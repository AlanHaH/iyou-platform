package com.iyou.backend.repository;

import com.iyou.backend.entity.News;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NewsRepository extends JpaRepository<News, Long> {
    List<News> findByIsHeadlineTrueOrderByCreatedAtDesc();
    List<News> findAllByOrderByCreatedAtDesc();
    List<News> findTop10ByOrderByViewsDesc();

    @Modifying
    @Query("UPDATE News n SET n.views = n.views + 1 WHERE n.id = :id")
    void incrementViews(@Param("id") Long id);
}
