package com.cityshop;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MorningReport {

    @Scheduled(cron = "0 0 7 * * MON-FRI", zone = "Asia/Kolkata")
    public void report() {
        Show.line("the morning report is on the way");
    }
}
