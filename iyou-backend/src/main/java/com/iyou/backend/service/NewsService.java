package com.iyou.backend.service;

import com.iyou.backend.entity.News;
import com.iyou.backend.repository.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NewsService {

    @Autowired
    private NewsRepository newsRepository;

    public List<News> findAll() {
        return newsRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<News> findHeadlines() {
        return newsRepository.findByIsHeadlineTrueOrderByCreatedAtDesc();
    }

    public List<News> findHotTop10() {
        return newsRepository.findTop10ByOrderByViewsDesc();
    }

    public News findById(Long id) {
        return newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("新闻不存在: " + id));
    }

    @Transactional
    public News getDetailAndIncrementViews(Long id) {
        News news = findById(id);
        newsRepository.incrementViews(id);
        return news;
    }

    public News save(News news) {
        return newsRepository.save(news);
    }

    public News update(Long id, News details) {
        News news = findById(id);
        news.setTitle(details.getTitle());
        news.setContent(details.getContent());
        news.setCoverImage(details.getCoverImage());
        news.setIsHeadline(details.getIsHeadline());
        return newsRepository.save(news);
    }

    public void delete(Long id) {
        News news = findById(id);
        newsRepository.delete(news);
    }
}
