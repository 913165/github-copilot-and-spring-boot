package com.cityshop;

import java.time.Instant;
import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MailJob {

    private final OrderMailRepository mails;
    private final MailSender sender;

    public MailJob(OrderMailRepository mails, MailSender sender) {
        this.mails = mails;
        this.sender = sender;
    }

    @Scheduled(fixedDelayString = "2s")
    public void sendWaitingMails() {
        List<OrderMail> waiting =
                mails.findTop20ByStatusAndNextTryBeforeOrderByNextTryAsc(
                        MailStatus.WAITING, Instant.now());
        for (OrderMail mail : waiting) {
            process(mail);
        }
    }

    private void process(OrderMail mail) {
        String reason = "";
        try {
            sender.send(mail.getEmail(), mail.getText());
            mail.sent();
        } catch (Exception e) {
            mail.sendingFailed();
            reason = ", try " + mail.getAttempts() + ": " + e.getMessage();
        }
        mails.save(mail);
        Show.line("mail " + mail.getId() + " " + mail.getStatus() + reason);
    }
}
