package org.example;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Main {
    public static void main(String[] args) {
      //  System.out.println("Hello world!");
        Playwright playwright=Playwright.create();

       // Browser browser=playwright.chromium().launch();
      //  Browser browser=playwright.firefox().launch();
      //  Browser browser=playwright.webkit().launch();
     //   Browser browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserType.LaunchOptions lp=new BrowserType.LaunchOptions();
        //lp.setChannel("chrome");
       // lp.setChannel("msedge");
        lp.setChannel("firefox");
        lp.setHeadless(false);
        //Browser browser=playwright.chromium().launch(lp);
        Browser browser=playwright.firefox().launch(lp);

        Page page=browser.newPage();
        page.navigate("https://amazon.com");

        String title=page.title();
        System.out.println("Page Title is: "+title);
        String url=page.url();
        System.out.println("URL is: "+url);

        browser.close();
        playwright.close();
    }
}