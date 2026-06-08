package service;

import entity.News;
import mapper.NewsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NewsService {

    @Autowired
    private NewsMapper newsMapper;

    public List<News> findAll() {
        return newsMapper.selectAll();
    }

    public List<News> findByCategoryId(Integer categoryId) {
        return newsMapper.selectByCategoryId(categoryId);
    }

    public News findById(Integer id) {
        return newsMapper.selectById(id);
    }

    public void add(News news) {
        newsMapper.insert(news);
    }

    public void delete(Integer id) {
        newsMapper.deleteById(id);
    }
}