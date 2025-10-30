import java.util.*;

class SoilAnalysis {
    private String farmerId;
    private String districtName;
    private double nitrogenLevel;
    private double phosphorusLevel;
    private double potassiumLevel;
    private String cropType;
    private boolean valid;

    public SoilAnalysis(String farmerId, String districtName, double nitrogenLevel,
                        double phosphorusLevel, double potassiumLevel, String cropType) {
        this.farmerId = farmerId;
        this.districtName = districtName;
        this.nitrogenLevel = nitrogenLevel;
        this.phosphorusLevel = phosphorusLevel;
        this.potassiumLevel = potassiumLevel;
        this.cropType = cropType;

        // Validate nutrient levels
        this.valid = nitrogenLevel >= 0 && phosphorusLevel >= 0 && potassiumLevel >= 0;
    }

    public String getFarmerId() { return farmerId; }
    public String getDistrictName() { return districtName; }
    public double getNitrogenLevel() { return nitrogenLevel; }
    public double getPhosphorusLevel() { return phosphorusLevel; }
    public double getPotassiumLevel() { return potassiumLevel; }
    public String getCropType() { return cropType; }
    public boolean isValid() { return valid; }

    public boolean isBalanced() {
        return nitrogenLevel >= 20 && nitrogenLevel <= 100 &&
                phosphorusLevel >= 20 && phosphorusLevel <= 100 &&
                potassiumLevel >= 20 && potassiumLevel <= 100;
    }

    public String calculateFertilizerNeeded() {
        if (!valid) {
            return "DEFICIENT - Invalid nutrient reading";
        }

        if (isBalanced()) {
            return "OPTIMAL - Maintenance fertilizer only";
        }

        if (nitrogenLevel > 100 || phosphorusLevel > 100 || potassiumLevel > 100) {
            return "EXCESS - Reduce Nitrogen application";
        }

        StringBuilder advice = new StringBuilder("DEFICIENT - High application needed for ");
        if (nitrogenLevel < 20) advice.append("Nitrogen ");
        if (phosphorusLevel < 20) advice.append("Phosphorus ");
        if (potassiumLevel < 20) advice.append("Potassium ");
        return advice.toString().trim();
    }
}

public class FertilizerAdvisorySystem {
    public static void processSamples(SoilAnalysis[] samples) {
        int balanced = 0, deficient = 0, excess = 0;

        for (SoilAnalysis sample : samples) {
            String recommendation = sample.calculateFertilizerNeeded();
            System.out.println("Farmer ID: " + sample.getFarmerId());
            System.out.println("District: " + sample.getDistrictName());
            System.out.println("Crop Type: " + sample.getCropType());
            System.out.println("Recommendation: " + recommendation + "\n");

            if (recommendation.contains("OPTIMAL")) balanced++;
            else if (recommendation.contains("DEFICIENT")) deficient++;
            else if (recommendation.contains("EXCESS")) excess++;
        }

        System.out.println("SUMMARY REPORT");
        System.out.println("Balanced Samples: " + balanced);
        System.out.println("Deficient Samples: " + deficient);
        System.out.println("Excess Samples: " + excess);
    }

    public static void main(String[] args) {
        SoilAnalysis[] samples = {
                new SoilAnalysis("F002", "Kiruh", 50, 60, 70, "Rice"),
                new SoilAnalysis("F003", "Nyagata", 10, 40, 50, "Rice"),
                new SoilAnalysis("F004", "Bugesera", 120, 60, 70, "Rice"),
                new SoilAnalysis("F005", "Huye", -5, 30, 40, "Rice"),
                new SoilAnalysis("F006", "Nyagata", 10, 10, 10, "Rice")
        };

        processSamples(samples);
    }
}
