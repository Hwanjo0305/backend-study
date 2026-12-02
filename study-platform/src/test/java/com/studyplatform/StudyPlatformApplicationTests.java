package com.studyplatform;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class StudyPlatformApplicationTests {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Test
	void contextLoads() {
	}

	@Test 
	void databaseConnectionTest() {
		String database = jdbcTemplate.queryForObject("SELECT current_database()", String.class);
		assertEquals("study_platform", database);
	}

}
