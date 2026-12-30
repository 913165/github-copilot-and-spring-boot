package com.citylibrary.app;

import com.citylibrary.model.Book;
import com.citylibrary.model.Magazine;
import com.citylibrary.model.Member;
import com.citylibrary.service.LibraryDesk;

public class LibraryApp {
    public static void main(String[] args) {
        LibraryDesk desk = new LibraryDesk();

        Book book = new Book("Java Made Easy");
        Magazine magazine = new Magazine("Tech Today");

        Member emma = new Member("Emma");
        Member daniel = new Member("Daniel");

        desk.lend(book, emma);
        desk.lend(book, daniel);
        desk.lend(magazine, daniel);

        desk.renew(book);
        desk.renew(magazine);

        desk.takeBack(book, 3);
        desk.takeBack(magazine, 3);
    }
}
