package com.iyou.backend.service;

import com.iyou.backend.entity.Guide;
import com.iyou.backend.repository.GuideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GuideService {

    @Autowired
    private GuideRepository guideRepository;

    public List<Guide> findByGameId(Long gameId) {
        return guideRepository.findByGameIdOrderByChapterNumAsc(gameId);
    }

    public List<Guide> findLatest() {
        return guideRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Guide> findHotTop10() {
        return guideRepository.findTop10ByOrderByViewsDesc();
    }

    public Guide findById(Long id) {
        return guideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("攻略不存在: " + id));
    }

    @Transactional
    public Guide getDetailAndIncrementViews(Long id) {
        Guide guide = findById(id);
        guideRepository.incrementViews(id);
        return guide;
    }

    public Guide save(Guide guide) {
        return guideRepository.save(guide);
    }

    public Guide update(Long id, Guide details) {
        Guide guide = findById(id);
        guide.setTitle(details.getTitle());
        guide.setContent(details.getContent());
        guide.setChapterNum(details.getChapterNum());
        if (details.getGame() != null) {
            guide.setGame(details.getGame());
        }
        return guideRepository.save(guide);
    }

    public void delete(Long id) {
        Guide guide = findById(id);
        guideRepository.delete(guide);
    }
}
