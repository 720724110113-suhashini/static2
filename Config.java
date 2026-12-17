
class Config {

    static String appName;
    static String version;
    static int maxUsers;

    // Static Block
    static {
        appName = "Student Application";
        version = "1.0";
        maxUsers = 100;

        System.out.println("Configuration Loaded");
    }

    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }
}

class Main {
    public static void main(String[] args) {

        Config.display();

        Config.checkVersion("1.0");
        Config.checkVersion("2.0");
    }
}
