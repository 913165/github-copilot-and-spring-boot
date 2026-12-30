package com.citylibrary.service;

import com.citylibrary.model.ItemStatus;
import com.citylibrary.model.LibraryItem;
import com.citylibrary.model.Member;
import com.citylibrary.model.Renewable;

public class LibraryDesk {
    public void lend(LibraryItem item, Member member) {
        if (item.getStatus() == ItemStatus.BORROWED) {
            System.out.println("Sorry, " + member.name() + ", "
                    + item.getTitle() + " is already borrowed.");
        } else {
            item.setStatus(ItemStatus.BORROWED);
            System.out.println(member.name() + " borrows " + item.getTitle() + ".");
        }
    }

    public void renew(LibraryItem item) {
        if (item instanceof Renewable renewable) {
            renewable.renew();
        } else {
            System.out.println(item.getTitle() + " cannot be renewed.");
        }
    }

    public void takeBack(LibraryItem item, int lateDays) {
        item.setStatus(ItemStatus.AVAILABLE);
        int fee = item.lateFee(Math.max(0, lateDays));
        System.out.println(item.getTitle() + " late fee: " + fee + " rupees.");
    }
}
