package com.iyou.backend.controller;

import com.iyou.backend.entity.Guide;
import com.iyou.backend.service.GuideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guides")
@CrossOrigin(origins = "*")
public class GuideController {

    @Autowired
    private GuideService guideService;

    // 按游戏ID获取攻略列表
    @GetMapping
    public List<Guide> getGuidesByGame(@RequestParam Long gameId) {
        return guideService.findByGameId(gameId);
    }

    // 最新攻略
    @GetMapping("/latest")
    public List<Guide> getLatestGuides() {
        return guideService.findLatest();
    }

    // 获取单个攻略详情（自增阅读量）
    @GetMapping("/{id}")
    public Guide getGuideById(@PathVariable Long id) {
        return guideService.getDetailAndIncrementViews(id);
    }

    // 新增攻略（管理用）
    @PostMapping
    public Guide createGuide(@RequestBody Guide guide) {
        return guideService.save(guide);
    }

    // 更新攻略（管理用）
    @PutMapping("/{id}")
    public ResponseEntity<Guide> updateGuide(@PathVariable Long id, @RequestBody Guide guide) {
        return ResponseEntity.ok(guideService.update(id, guide));
    }

    // 删除攻略（管理用）
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGuide(@PathVariable Long id) {
        guideService.delete(id);
        return ResponseEntity.ok().build();
    }
}
