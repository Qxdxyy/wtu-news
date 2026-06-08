package service;

import entity.News;
import mapper.HotNewsMapper;
import mapper.NewsMapper;
import util.WtuNewsCrawler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CrawlerService {

    @Autowired
    private NewsMapper newsMapper;

    @Autowired
    private HotNewsMapper hotNewsMapper;

    public int crawlAndSave() {
        String[] urls = {
                "https://news.wtu.edu.cn/xxxw.htm",
                "https://news.wtu.edu.cn/sxgd.htm",
                "https://news.wtu.edu.cn/zhxw1.htm",
                "https://news.wtu.edu.cn/xsdt.htm"
        };
        int count = 0;
        for (String url : urls) {
            List<News> crawled = WtuNewsCrawler.crawlNews(url);
            for (News news : crawled) {
                if (news.getLink() != null && newsMapper.selectByLink(news.getLink()) == null) {
                    if (news.getImageUrl() == null || news.getImageUrl().isEmpty()) {
                        String coverImage = WtuNewsCrawler.extractCoverImage(news.getLink());
                        news.setImageUrl(coverImage);
                    }
                    news.setCategoryId(1);
                    newsMapper.insert(news);
                    count++;
                }
            }
        }
        return count;
    }

    public void cleanOldViewLogs() {
        hotNewsMapper.deleteOldViewLogs();
    }
}