package test;

import TodoListApp.TodoListApp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestTodoListApp {
    private TodoListApp todoListApp;

    @BeforeEach
    public void setup() {
        TodoListApp todoListApp = new TodoListApp();
    }

   @Test

    public void testThatUserEnterDescriptionAndTitle(){
       String title = "Greetings";
       String description = "Hello World!";
       assertEquals("Greetings", title, todoListApp.getUserInput(title, description));
   }

   @Test
    public void testThatAppDisplayAllTasks(){
       int uniqueIdNumber = 0;
       String title = "Greetings";
       String description = "Hello World!";
       boolean completedTask = true;
       assertEquals("Greetings", title, todoListApp.ViewTask(title, description, uniqueIdNumber,completedTask));
    }

    @Test
    public void testThatUserEnterAUniqueIdNumber(){
        int uniqueIdNumber = 3;
        assertEquals(3,uniqueIdNumber, todoListApp.CompleteTask(uniqueIdNumber));
    }

    @Test
    public void testThatUserTaskIsDeleted(){
       int uniqueIdNumber = 0;
       assertEquals(0,todoListApp.DeleteTask(uniqueIdNumber));
    }
}



