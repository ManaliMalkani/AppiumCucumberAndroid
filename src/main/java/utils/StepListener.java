package utils;


import io.cucumber.plugin.EventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestStepStarted;

public class StepListener implements EventListener {

    private static String currentStepName = "";

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestStepStarted.class, event -> {
            String stepText = event.getTestStep().toString();
            // Clean up the step text to match how you want it
            if (stepText.contains("Step")) {
                stepText = stepText.substring(stepText.indexOf(" ") + 1);
            }
            currentStepName = stepText;
        });
    }

    public static String getCurrentStepName() {
        return currentStepName;
    }
}
