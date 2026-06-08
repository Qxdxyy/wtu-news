package controller;

import service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/favorite")
@CrossOrigin(origins = "*")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @PostMapping("/toggle")
    public Map<String, Object> toggle(@RequestParam Integer userId, @RequestParam Integer newsId) {
        Map<String, Object> result = new HashMap<>();
        boolean isFav = favoriteService.toggleFavorite(userId, newsId);
        result.put("code", 200);
        result.put("data", isFav);
        result.put("msg", isFav ? "收藏成功" : "已取消收藏");
        return result;
    }

    @GetMapping("/check")
    public Map<String, Object> check(@RequestParam Integer userId, @RequestParam Integer newsId) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", favoriteService.isFavorited(userId, newsId));
        return result;
    }

    @GetMapping("/list/{userId}")
    public Map<String, Object> list(@PathVariable Integer userId) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", favoriteService.getUserFavorites(userId));
        return result;
    }
}