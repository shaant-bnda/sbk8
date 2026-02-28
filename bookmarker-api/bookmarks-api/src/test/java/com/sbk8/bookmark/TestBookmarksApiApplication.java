package com.sbk8.bookmark;

import org.springframework.boot.SpringApplication;

public class TestBookmarksApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(BookmarksApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
