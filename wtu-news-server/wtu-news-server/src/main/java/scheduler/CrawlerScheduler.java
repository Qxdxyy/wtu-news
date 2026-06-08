package scheduler;

import service.CrawlerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class CrawlerScheduler {

    @Autowired
    private CrawlerService crawlerService;

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * 每30分钟自动采集一次
     * 其他常用表达式：
     * "0 0 8,12,18 * * ?"  = 每天8点、12点、18点
     * "0 0/60 * * * ?"     = 每60分钟
     */
    @Scheduled(cron = "0 0/30 * * * ?")
    public void autoCrawl() {
        System.out.println("========================================");
        System.out.println("[定时任务] 开始自动采集 " + sdf.format(new Date()));
        System.out.println("========================================");
        try {
            int count = crawlerService.crawlAndSave();
            System.out.println("[定时任务] 采集完成，新增 " + count + " 条新闻");
        } catch (Exception e) {
            System.err.println("[定时任务] 采集异常: " + e.getMessage());
        }
    }

    @Scheduled(cron = "0 0 2 * * ?")
    public void cleanOldViewLogs() {
        System.out.println("[定时任务] 清理旧浏览日志...");
        crawlerService.cleanOldViewLogs();
    }
}