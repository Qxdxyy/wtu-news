package util;

import entity.News;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class WtuNewsCrawler {

    private static final String BASE_URL = "https://news.wtu.edu.cn/";

    public static List<News> crawlNews(String url) {
        List<News> newsList = new ArrayList<>();
        try {
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .timeout(15000)
                    .get();

            // 真实结构: <div class="list"><ul><li><a href="info/..." title="标题">标题</a><span class="time">日期</span></li></ul></div>
            Elements items = doc.select("div.list li[id^=line_u]");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            for (Element item : items) {
                Element linkEl = item.selectFirst("a[href]");
                if (linkEl == null) continue;

                String title = linkEl.attr("title");
                if (title == null || title.isEmpty()) {
                    title = linkEl.text().trim();
                }
                String href = linkEl.attr("abs:href");
                if (href.isEmpty()) {
                    href = BASE_URL + linkEl.attr("href");
                }
                if (title.isEmpty() || href.isEmpty()) continue;

                News news = new News();
                news.setTitle(title);
                news.setLink(href);
                news.setSource("武汉纺织大学新闻网");
                news.setIsCrawled(1);

                // 解析日期
                Element timeEl = item.selectFirst("span.time");
                if (timeEl != null) {
                    try {
                        news.setPublishTime(sdf.parse(timeEl.text().trim()));
                    } catch (Exception ignored) {}
                }

                newsList.add(news);
            }
            System.out.println("从 " + url + " 抓取到 " + newsList.size() + " 条新闻");
        } catch (Exception e) {
            System.err.println("抓取失败: " + url + " - " + e.getMessage());
        }
        return newsList;
    }

    public static String extractCoverImage(String articleUrl) {
        try {
            Document doc = Jsoup.connect(articleUrl)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(15000)
                    .get();

            // 正文区域找第一张图片
            Element img = doc.selectFirst("#vsb_content img, .v_news_content img, .article-content img");
            if (img == null) {
                img = doc.selectFirst("div.content img");
            }
            if (img != null) {
                String src = img.attr("src");
                if (!src.isEmpty()) {
                    if (src.startsWith("http")) return src;
                    if (src.startsWith("/")) return BASE_URL + src.substring(1);
                    return BASE_URL + src;
                }
            }
        } catch (Exception e) {
            System.err.println("提取封面图失败: " + articleUrl + " - " + e.getMessage());
        }
        return null;
    }
}
