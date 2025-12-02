package org.example;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
public class InstallBrowsers {
	public static void main(String[] args) {
		/*
		 * try (Playwright playwright = Playwright.create()) { Browser browser =
		 * playwright.chromium().launch(); Page page = browser.newPage();
		 * page.navigate("https://amazon.com"); System.out.println(page.title()); }
		 */
		try (Playwright playwright = Playwright.create()) {
		      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
		        .setHeadless(false));
		      BrowserContext context = browser.newContext();
		      Page page = context.newPage();
		      page.navigate("https://www.amazon.com/");
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue shopping")).click();
		}
}
}