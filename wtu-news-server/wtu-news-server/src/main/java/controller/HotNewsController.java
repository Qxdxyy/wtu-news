package controller;

import entity.HotNews;
import service.HotNewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/hot")
@CrossOrigin(origins = "*")
public class HotNewsController {

    @Autowired
    private HotNewsService hotNewsService;

    @GetMapping("/list")
    public Map<String, Object> hotList() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", hotNewsService.getHotTop50());
        return result;
    }

    @GetMapping("/list/{categoryId}")
    public Map<String, Object> hotByCategory(@PathVariable Integer categoryId) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", hotNewsService.getHotByCategory(categoryId));
        return result;
    }

    @PostMapping("/view")
    public Map<String, Object> recordView(@RequestParam Integer newsId,
                                          @RequestParam(required = false) Integer userId) {
        Map<String, Object> result = new HashMap<>();
        hotNewsService.recordView(newsId, userId);
        result.put("code", 200);
        result.put("msg", "ok");
        return result;
    }
}