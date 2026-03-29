// ... existing code ...
public class HumanFactory {
    public static Human createHuman(String type) {
        if (type == null) {
            return null;
        }

        switch (type.toUpperCase()) {
            case "M":
                return new Man();
            case "W":
                return new Woman();
            default:
                return null;
        }
    }
}

