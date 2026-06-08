package service;

import entity.NewsFavorite;
import mapper.FavoriteMapper;
import mapper.NewsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    @Autowired
    private NewsMapper newsMapper;

    public boolean toggleFavorite(Integer userId, Integer newsId) {
        if (favoriteMapper.exists(userId, newsId) > 0) {
            favoriteMapper.delete(userId, newsId);
            newsMapper.decrementFavoriteCount(newsId);
            return false;
        } else {
            favoriteMapper.insert(userId, newsId);
            newsMapper.incrementFavoriteCount(newsId);
            return true;
        }
    }

    public boolean isFavorited(Integer userId, Integer newsId) {
        return favoriteMapper.exists(userId, newsId) > 0;
    }

    public List<NewsFavorite> getUserFavorites(Integer userId) {
        return favoriteMapper.selectByUserId(userId);
    }
}