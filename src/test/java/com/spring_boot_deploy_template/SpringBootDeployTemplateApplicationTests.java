package com.spring_boot_deploy_template;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SpringBootDeployTemplateApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void CI_실패() {
		assertThat(1).isEqualTo(2);
	}
}
