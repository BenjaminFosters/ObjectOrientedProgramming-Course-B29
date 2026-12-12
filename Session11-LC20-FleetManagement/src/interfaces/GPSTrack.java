package interfaces;

public interface GPSTrack {
    String PROTOCOL = "GPS-v2.4";

    abstract String getCoordinate();

    default void showSignalStatus() {
        System.out.printf("[%s] Satellite Signal is Active and Stable%n", PROTOCOL);
    }
}
