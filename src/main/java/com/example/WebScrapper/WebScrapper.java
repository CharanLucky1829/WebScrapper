package com.example.WebScrapper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Controller;

import java.io.IOException;
import java.util.Scanner;
@Controller
public class WebScrapper {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===== Web Scraper =====");

        System.out.print("Enter website URL to scrape (e.g., https://www.bbc.com/news): ");
        String url = scanner.nextLine();

        try {
            // Step 2: Fetch the website data
            Document doc = Jsoup.connect(url).get();
            System.out.println("\nPage Title: " + doc.title());

            // Step 3: Identify and extract the headlines (can be customized)
            Elements headlines = doc.select("h3");

            System.out.println("\n--- Extracted Headlines ---");
            int count = 1;
            for (Element headline : headlines) {
                String text = headline.text();
                if (!text.isEmpty()) {
                    System.out.println(count++ + ". " + text);
                }
            }

            if (count == 1) {
                System.out.println("No headlines found or structure mismatch.");
            }

        } catch (IOException e) {
            System.out.println("Error fetching or parsing the page: " + e.getMessage());
        }

        scanner.close();
    }
}
