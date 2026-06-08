package mapper;

import entity.News;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface NewsMapper {
    List<News> selectAll();
    List<News> selectByCategoryId(@Param("categoryId") Integer categoryId);
    News selectById(@Param("id") Integer id);
    News selectByLink(@Param("link") String link);
    int insert(News news);
    int update(News news);
    int deleteById(@Param("id") Integer id);
    int incrementViewCount(@Param("id") Integer id);
    int incrementFavoriteCount(@Param("id") Integer id);
    int decrementFavoriteCount(@Param("id") Integer id);
}