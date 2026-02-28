package com.sbk8.bookmark.api;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sbk8.bookmark.domain.BookmarkSrvc;
import com.sbk8.bookmark.domain.Bookmark;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/bookmarks")
@RequiredArgsConstructor

public class BookmarkController {
    private final BookmarkSrvc bookmarkSrvc;

    @GetMapping
    public List<Bookmark> getBookmarks(){
        return bookmarkSrvc.getBookmarks();
    }
}
