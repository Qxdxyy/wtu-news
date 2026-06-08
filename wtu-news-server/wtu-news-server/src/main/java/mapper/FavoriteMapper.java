package mapper;


import entity.NewsFavorite;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FavoriteMapper {
    int insert(@Param("userId") Integer userId, @Param("newsId") Integer newsId);
    int delete(@Param("userId") Integer userId, @Param("newsId") Integer newsId);
    int exists(@Param("userId") Integer userId, @Param("newsId") Integer newsId);
    List<NewsFavorite> selectByUserId(@Param("userId") Integer userId);
}