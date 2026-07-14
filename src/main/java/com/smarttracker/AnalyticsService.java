package com.smarttracker;

public class AnalyticsService {
    public AnalyticsService() {
    }
    public String runABTest(String dataA, String dataB) {
        try {
            //Laver processen
            ProcessBuilder pb = new ProcessBuilder(
                    "docker", "run", "--rm", "smarttrackeranalytics", dataA, dataB
            );

            //Starter processen
            Process process = pb.start();

            //Læser alle bytes fra R-scriptet og laver det til en string
            String result = new String(process.getInputStream().readAllBytes());

            //Venter på at docker-containeren er helt færdig
            process.waitFor();

            //Vi returnerer resultatet
            return result;

        } catch (Exception e) {
            return "Error with running Docker: " + e.getMessage();
        }
    }
}
