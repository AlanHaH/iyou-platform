package com.iyou.backend.repository;

import com.iyou.backend.entity.Guide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuideRepository extends JpaRepository<Guide, Long> {
    List<Guide> findByGameIdOrderByChapterNumAsc(Long gameId);
    List<Guide> findAllByOrderByCreatedAtDesc();
    List<Guide> findTop10ByOrderByViewsDesc();

    @Modifying
    @Query("UPDATE Guide g SET g.views = g.views + 1 WHERE g.id = :id")
    void incrementViews(@Param("id") Long id);
}
