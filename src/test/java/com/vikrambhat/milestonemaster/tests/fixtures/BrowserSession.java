package com.vikrambhat.milestonemaster.tests.fixtures;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.vikrambhat.milestonemaster.tests.config.TestConfig;
import io.cucumber.java.Scenario;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class BrowserSession {
    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    private BrowserSession() {
    }

    public static void start() {
        TestConfig config = TestConfig.get();
        Playwright playwright = Playwright.create();
        Browser browser = browserType(playwright, config.browser())
                .launch(new com.microsoft.playwright.BrowserType.LaunchOptions().setHeadless(config.headless()));
        BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                .setBaseURL(config.appBaseUrl())
                .setIgnoreHTTPSErrors(true)
                .setViewportSize(1366, 768));

        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        PLAYWRIGHT.set(playwright);
        BROWSER.set(browser);
        CONTEXT.set(context);
        PAGE.set(context.newPage());
    }

    public static Page page() {
        Page page = PAGE.get();
        if (page == null) {
            throw new IllegalStateException("No Playwright page is active for this scenario.");
        }
        return page;
    }

    public static void stop(Scenario scenario) {
        try {
            BrowserContext context = CONTEXT.get();
            Page page = PAGE.get();
            if (context != null) {
                if (scenario.isFailed()) {
                    captureFailureArtifacts(scenario, context, page);
                } else {
                    context.tracing().stop();
                }
            }
        } finally {
            closeQuietly(PAGE.get());
            closeQuietly(CONTEXT.get());
            closeQuietly(BROWSER.get());
            closeQuietly(PLAYWRIGHT.get());
            PAGE.remove();
            CONTEXT.remove();
            BROWSER.remove();
            PLAYWRIGHT.remove();
        }
    }

    private static com.microsoft.playwright.BrowserType browserType(Playwright playwright, String browserName) {
        return switch (browserName.toLowerCase()) {
            case "firefox" -> playwright.firefox();
            case "webkit" -> playwright.webkit();
            case "chromium" -> playwright.chromium();
            default -> throw new IllegalArgumentException("Unsupported BROWSER: " + browserName);
        };
    }

    private static void captureFailureArtifacts(Scenario scenario, BrowserContext context, Page page) {
        String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9.-]", "-");
        Path screenshotPath = Path.of("target", "playwright-screenshots", scenarioName + ".png");
        Path tracePath = Path.of("target", "playwright-traces", scenarioName + ".zip");

        try {
            Files.createDirectories(screenshotPath.getParent());
            Files.createDirectories(tracePath.getParent());
            if (page != null) {
                byte[] screenshot = page.screenshot(new Page.ScreenshotOptions()
                        .setFullPage(true)
                        .setPath(screenshotPath));
                scenario.attach(screenshot, "image/png", "failure screenshot");
            }
            context.tracing().stop(new Tracing.StopOptions().setPath(tracePath));
        } catch (IOException ex) {
            throw new IllegalStateException("Could not create Playwright artifact directory.", ex);
        }
    }

    private static void closeQuietly(AutoCloseable closeable) {
        if (closeable == null) {
            return;
        }

        try {
            closeable.close();
        } catch (Exception ignored) {
            // Best-effort cleanup after a test scenario.
        }
    }
}
