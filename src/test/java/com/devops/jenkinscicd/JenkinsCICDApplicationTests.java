
package com.devops.jenkinscicd;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class JenkinsCICDApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void testApplicationVersion() {
        HomeController controller = new HomeController();

        assertEquals(
            "Application Version: 1.0",
            controller.version()
        );
    }

    @Test
    void testApplicationHealth() {
        HomeController controller = new HomeController();

        assertEquals(
            "Application is running successfully!",
            controller.health()
        );
    }
}
