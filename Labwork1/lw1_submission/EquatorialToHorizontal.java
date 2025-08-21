public class EquatorialToHorizontal {
    public static void main(String[] args) {
        double phi = Math.toRadians(Double.parseDouble(args[0])); // latitude
        double delta = Math.toRadians(Double.parseDouble(args[1])); // declination
        double H = Math.toRadians(Double.parseDouble(args[2])); // hour angle

        double altitude = Math.asin(Math.sin(phi)*Math.sin(delta) + Math.cos(phi)*Math.cos(delta)*Math.cos(H));
        double azimuth = Math.acos((Math.cos(phi)*Math.sin(delta) - Math.sin(phi)*Math.cos(delta)*Math.cos(H)) / Math.cos(altitude));

        System.out.println("Altitude = " + Math.toDegrees(altitude));
        System.out.println("Azimuth = " + Math.toDegrees(azimuth));
    }
}
