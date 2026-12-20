package last;

import io.cucumber.java.AfterStep;

public class Hooks {

    @AfterStep
    public void pauseAfterStep() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
