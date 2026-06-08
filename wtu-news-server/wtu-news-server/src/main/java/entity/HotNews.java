package entity;

public class HotNews {
    private Integer id;
    private String title;
    private String source;
    private String link;
    private Integer viewCount;
    private Integer favoriteCount;
    private Double hotScore;
    private Integer hotRank;
    private String hotTag;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
    public Integer getViewCount() { return viewCount; }
    public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }
    public Integer getFavoriteCount() { return favoriteCount; }
    public void setFavoriteCount(Integer favoriteCount) { this.favoriteCount = favoriteCount; }
    public Double getHotScore() { return hotScore; }
    public void setHotScore(Double hotScore) { this.hotScore = hotScore; }
    public Integer getHotRank() { return hotRank; }
    public void setHotRank(Integer hotRank) { this.hotRank = hotRank; }
    public String getHotTag() { return hotTag; }
    public void setHotTag(String hotTag) { this.hotTag = hotTag; }
}