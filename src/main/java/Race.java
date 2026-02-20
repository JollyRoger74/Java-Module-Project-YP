public class Race {
    private String leaderName;
    private int leaderDistance;

    public Race() {
        this.leaderName = "";
        this.leaderDistance = 0;
    }

    public void updateLeader(Car car) {
        int distance = 24 * car.getSpeed();

        if (distance > leaderDistance) {
            leaderName = car.getName();
            leaderDistance = distance;
        }
    }

    public String getLeaderName() {
        return leaderName;
    }
}
