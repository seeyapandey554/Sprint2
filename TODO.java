package com.Sprint2;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class TODO extends BaseTest {

    WebDriverWait wait;

    public void initializeWait() {

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );
    }

    // TC01: Add Task
    @Test(priority = 1)
    public void addTask() {

        initializeWait();

        driver.findElement(By.id("taskInput"))
              .sendKeys("Learn Selenium");

        driver.findElement(By.id("addTask"))
              .click();

        WebElement task = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#taskList li .taskName")
            )
        );

        Assert.assertEquals(
            task.getText(),
            "Learn Selenium"
        );

        System.out.println(
            "TC01: Task added successfully"
        );
    }

    // TC02: Complete Task
    @Test(priority = 2)
    public void completeTask() {

        initializeWait();

        driver.findElement(By.id("taskInput"))
              .sendKeys("Practice Java");

        driver.findElement(By.id("addTask"))
              .click();

        WebElement completeButton =
            wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".completeTask")
                )
            );

        completeButton.click();

        WebElement task = driver.findElement(
            By.cssSelector("#taskList li .taskName")
        );

        String actualClass =
            task.getAttribute("class");

        Assert.assertTrue(
            actualClass.contains("completed")
        );

        System.out.println(
            "TC02: Task completed successfully"
        );
    }

    // TC03: Edit Task
    @Test(priority = 3)
    public void editTask() {

        initializeWait();

        driver.findElement(By.id("taskInput"))
              .sendKeys("Learn Java");

        driver.findElement(By.id("addTask"))
              .click();

        driver.findElement(
            By.cssSelector(".editTask")
        ).click();

        Alert alert = wait.until(
            ExpectedConditions.alertIsPresent()
        );

        alert.sendKeys(
            "Learn Java and Selenium"
        );

        alert.accept();

        WebElement updatedTask = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#taskList li .taskName")
            )
        );

        Assert.assertEquals(
            updatedTask.getText(),
            "Learn Java and Selenium"
        );

        System.out.println(
            "TC03: Task edited successfully"
        );
    }

    // TC04: Delete Task
    @Test(priority = 4)
    public void deleteTask() {

        initializeWait();

        String taskName = "Complete assignment";

        driver.findElement(By.id("taskInput"))
              .sendKeys(taskName);

        driver.findElement(By.id("addTask"))
              .click();

        By taskItems = By.cssSelector("#taskList li");

        // Find the task to delete
        List<WebElement> tasks =
            driver.findElements(taskItems);

        WebElement targetTask = null;

        for (int i = 0; i < tasks.size(); i++) {

            String text = tasks.get(i).getText();

            if (text.contains(taskName)) {

                targetTask = tasks.get(i);

                break;
            }
        }

        Assert.assertNotNull(
            targetTask,
            "Task not found"
        );

        // Delete selected task
        targetTask.findElement(
            By.cssSelector(".deleteTask")
        ).click();

        // Wait until selected task disappears
        wait.until(d -> {

            List<WebElement> remaining =
                d.findElements(taskItems);

            for (int i = 0; i < remaining.size(); i++) {

                if (remaining.get(i).getText()
                    .contains(taskName)) {

                    return false;
                }
            }

            return true;
        });

        System.out.println(
            "TC04: Task deleted successfully"
        );
    }

    // TC05: Add Multiple Tasks
    @Test(priority = 5)
    public void addMultipleTasks() {

        initializeWait();

        String[] tasks = {
            "Learn Java",
            "Practice Selenium",
            "Complete TestNG"
        };

        int initialCount = driver.findElements(
            By.cssSelector("#taskList li")
        ).size();

        System.out.println(
            "Initial Task Count: " + initialCount
        );

        for (int i = 0; i < tasks.length; i++) {

            WebElement input =
                driver.findElement(By.id("taskInput"));

            input.clear();

            input.sendKeys(tasks[i]);

            driver.findElement(By.id("addTask"))
                  .click();
        }

        int actualCount = driver.findElements(
            By.cssSelector("#taskList li")
        ).size();

        System.out.println(
            "Final Task Count: " + actualCount
        );

        Assert.assertEquals(
            actualCount - initialCount,
            3,
            "Three new tasks should be added"
        );

        System.out.println(
            "TC05: Multiple tasks added successfully"
        );
    }

    // TC06: Empty Task Validation
    @Test(priority = 6)
    public void emptyTaskValidation() {

        initializeWait();

        driver.findElement(By.id("addTask"))
              .click();

        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("message")
            )
        );

        Assert.assertEquals(
            message.getText(),
            "Please enter a task"
        );

        System.out.println(
            "TC06: Empty task validation passed"
        );
    }
}
