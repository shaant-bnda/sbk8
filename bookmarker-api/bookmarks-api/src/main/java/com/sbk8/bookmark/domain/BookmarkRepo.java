package com.sbk8.bookmark.domain;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookmarkRepo extends JpaRepository<Bookmark,Long> {

    
}