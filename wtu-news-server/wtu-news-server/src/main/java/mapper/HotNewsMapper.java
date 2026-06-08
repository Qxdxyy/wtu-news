package mapper;


import entity.HotNews;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface HotNewsMapper {
    int insertViewLog(@Param("newsId") Integer newsId, @Param("userId") Integer userId);
    int incrementViewCount(@Param("newsId") Integer newsId);
    List<HotNews> selectHotTop50();
    List<HotNews> selectHotByCategory(@Param("categoryId") Integer categoryId);
    int deleteOldViewLogs();
}