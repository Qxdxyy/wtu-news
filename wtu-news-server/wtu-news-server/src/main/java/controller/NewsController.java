package controller;

import entity.News;
import service.NewsService;
import service.CrawlerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/news")
@CrossOrigin(origins = "*")
public class NewsController {

    @Autowired
    private NewsService newsService;

    @Autowired
    private CrawlerService crawlerService;

    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", newsService.findAll());
        return result;
    }

    @GetMapping("/list/{categoryId}")
    public Map<String, Object> listByCategory(@PathVariable Integer categoryId) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", newsService.findByCategoryId(categoryId));
        return result;
    }

    @GetMapping("/detail/{id}")
    public Map<String, Object> detail(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", newsService.findById(id));
        return result;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody News news) {
        Map<String, Object> result = new HashMap<>();
        news.setIsCrawled(0);
        newsService.add(news);
        result.put("code", 200);
        result.put("msg", "新增成功");
        return result;
    }

    @GetMapping("/crawl")
    public Map<String, Object> crawl() {
        Map<String, Object> result = new HashMap<>();
        int count = crawlerService.crawlAndSave();
        result.put("code", 200);
        result.put("msg", "采集完成，新增 " + count + " 条新闻");
        return result;
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> delete(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        newsService.delete(id);
        result.put("code", 200);
        result.put("msg", "删除成功");
        return result;
    }
}