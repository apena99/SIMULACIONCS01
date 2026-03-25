package com.demoqa.base;

import java.awt.AWTException;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.imageio.ImageIO;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class BaseTest {

    private static final DateTimeFormatter RUN_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    private static final Path EVIDENCE_DIRECTORY = Paths.get("evidencias", "run_" + LocalDateTime.now().format(RUN_FORMATTER));

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        createEvidenceDirectory();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void captureBrowserScreenshot(String fileName) {
        try {
            createEvidenceDirectory();

            FileHandler.copy(
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE),
                    getEvidencePath(fileName).toFile());
        } catch (IOException exception) {
            throw new RuntimeException("No fue posible guardar la captura del navegador.", exception);
        }
    }

    protected void captureDesktopScreenshot(String fileName) {
        if (GraphicsEnvironment.isHeadless()) {
            captureBrowserScreenshot(fileName);
            return;
        }

        try {
            createEvidenceDirectory();

            Rectangle screen = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
            BufferedImage image = new Robot().createScreenCapture(screen);
            ImageIO.write(image, "png", getEvidencePath(fileName).toFile());
        } catch (AWTException | IOException exception) {
            throw new RuntimeException("No fue posible guardar la captura de escritorio.", exception);
        }
    }

    private static void createEvidenceDirectory() {
        try {
            Files.createDirectories(EVIDENCE_DIRECTORY);
        } catch (IOException exception) {
            throw new RuntimeException("No fue posible crear la carpeta de evidencias.", exception);
        }
    }

    private static Path getEvidencePath(String fileName) {
        return EVIDENCE_DIRECTORY.resolve(sanitizeFileName(fileName) + ".png");
    }

    private static String sanitizeFileName(String fileName) {
        return fileName.replaceAll("[^a-zA-Z0-9-_]", "_");
    }

    @AfterAll
    public static void printEvidenceDirectory() {
        System.out.println("Evidencias generadas en: " + EVIDENCE_DIRECTORY.toAbsolutePath());
    }
}
