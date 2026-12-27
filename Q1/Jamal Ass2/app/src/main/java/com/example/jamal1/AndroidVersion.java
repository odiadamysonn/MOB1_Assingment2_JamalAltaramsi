package com.example.jamal1;

public class AndroidVersion {
    private final int imageResId;
    private final String codeName;
    private final String version;

    public AndroidVersion(int imageResId, String codeName, String version) {
        this.imageResId = imageResId;
        this.codeName = codeName;
        this.version = version;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getCodeName() {
        return codeName;
    }

    public String getVersion() {
        return version;
    }

    public double getNumericVersion() {
        try {
            return Double.parseDouble(version.split("-")[0].trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}