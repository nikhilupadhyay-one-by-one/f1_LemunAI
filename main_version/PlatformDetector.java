public class PlatformDetector {

    public enum Platform {
        WINDOWS,
        LINUX,
        MACOS,
        OTHER
    }

    public static Platform detectPlatform() {

        String os = System.getProperty("os.name")
                          .toLowerCase();

        if (os.contains("win")) {
            return Platform.WINDOWS;
        }

        if (os.contains("mac")) {
            return Platform.MACOS;
        }

        if (os.contains("linux")) {
            return Platform.LINUX;
        }

        return Platform.OTHER;
    }

    public static void main(String[] args) {

        System.out.println(
            "Detected Platform: " + detectPlatform()
        );
    }
}
