package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FactorialController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam("number") int number, Model model) {

        long startTime = System.nanoTime();

        if (number < 0) {
            model.addAttribute("result", "❌ Factorial is not defined for negative numbers.");
        }
        else if (number > 20) {
            model.addAttribute("result", "⚠ Please enter a number ≤ 20.");
        }
        else {
            StringBuilder steps = new StringBuilder();
            long result = factorialWithSteps(number, steps);

            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;

            model.addAttribute("result", "✅ Factorial of " + number + " is: " + result);
            model.addAttribute("steps", steps.toString());
            model.addAttribute("time", executionTime + " ns");
        }

        return "index";
    }

    public long factorialWithSteps(int n, StringBuilder steps) {
        if (n == 0 || n == 1) {
            steps.append("1");
            return 1;
        }
        steps.append(n).append(" × ");
        return n * factorialWithSteps(n - 1, steps);
    }
}