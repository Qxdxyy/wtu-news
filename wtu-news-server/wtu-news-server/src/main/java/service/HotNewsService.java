package service;

import entity.HotNews;
import mapper.HotNewsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HotNewsService {

    @Autowired
    private HotNewsMapper hotNewsMapper;

    public List<HotNews> getHotTop50() {
        List<HotNews> list = hotNewsMapper.selectHotTop50();
        for (int i = 0; i < list.size(); i++) {
            HotNews hot = list.get(i);
            hot.setHotRank(i + 1);
            if (i == 0) {
                hot.setHotTag("沸");
            } else if (i < 3) {
                hot.setHotTag("热");
            } else if (hot.getHotScore() != null && hot.getHotScore() > 80) {
                hot.setHotTag("新");
            } else {
                hot.setHotTag("");
            }
        }
        return list;
    }

    public List<HotNews> getHotByCategory(Integer categoryId) {
        return hotNewsMapper.selectHotByCategory(categoryId);
    }

    public void recordView(Integer newsId, Integer userId) {
        hotNewsMapper.insertViewLog(newsId, userId);
        hotNewsMapper.incrementViewCount(newsId);
    }
}