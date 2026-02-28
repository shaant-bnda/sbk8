package com.sbk8.bookmark.domain;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor

public class BookmarkSrvc {

    private final BookmarkRepo repos;

    @Transactional(readOnly = true)
    public List<Bookmark> getBookmarks(){
        return repos.findAll();
    }

}
