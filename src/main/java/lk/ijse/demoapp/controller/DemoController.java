package lk.ijse.demoapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 2/9/2026 6:14 AM
 * Project: demo-app
 * --------------------------------------------
 **/

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @GetMapping
    public String get() {
        return "Hello from Demo App! 🚀";
    }

    @GetMapping("/crash")
    public String crash() {
        // 1. Schedule the crash to happen in 1 second
        new Thread(() -> {
            try {
                Thread.sleep(1000); // Wait 1 second
                System.out.println("⚠️ Goodbye world!");
                System.exit(1);     // NOW we die
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        // 2. Return the response immediately (Before the thread wakes up)
        return "🚨 Command Received: Crashing server in 1 second...";
    }
}