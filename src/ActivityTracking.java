public class ActivityTracking {
    private float duration;
    private int heartRate;
    private int distanceCovered;
    private float caloriesBurned;
    private String ActivityName;

    public ActivityTracking(String activity) {
        switch (activity.toLowerCase()) {
            case "swimming":
                this.ActivityName = activity;
                this.duration = 2.30f;
                this.caloriesBurned = 230;
                this.distanceCovered = 1500;
                this.heartRate = 73;
                break;

            case "running":
                this.ActivityName = activity;
                this.duration = 1.30f;
                this.caloriesBurned = 180;
                this.distanceCovered = 1000;
                this.heartRate = 75;
                break;

            case "walking":
                this.ActivityName = activity;
                this.duration = 0.50f;
                this.caloriesBurned = 150;
                this.distanceCovered = 800;
                this.heartRate = 72;
                break;

            case "cycling":
                this.ActivityName = activity;
                this.duration = 3.00f;
                this.caloriesBurned = 280;
                this.distanceCovered = 2000;
                this.heartRate = 76;
                break;

            default:
                System.out.println("Unknown activity: " + activity);
                this.ActivityName = "Unknown";
                this.duration = 0;
                this.caloriesBurned = 0;
                this.distanceCovered = 0;
                this.heartRate = 0;
        }
    }

    public void display() {
        System.out.println("Activity: " + ActivityName);
        System.out.println("Duration: " + duration + " hrs");
        System.out.println("Calories Burned: " + caloriesBurned);
        System.out.println("Distance Covered: " + distanceCovered + " m");
        System.out.println("Heart Rate: " + heartRate + " bpm");
    }
}
