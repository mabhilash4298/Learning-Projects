package com.Learning.designPatterns;

public class BuilderCar {
    // Fields should be private
    private String name;
    private int doorNo;
    private String paintColor;

    // Private constructor to restrict direct object creation
    private BuilderCar(Builder builder) {
        this.name = builder.name;
        this.doorNo = builder.doorNo;
        this.paintColor = builder.paintColor;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getDoorNo() {
        return doorNo;
    }

    public String getPaintColor() {
        return paintColor;
    }


    public static class Builder {
        private String name;
        private int doorNo;
        private String paintColor;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setDoorNo(int doorNo) {
            this.doorNo = doorNo;
            return this;
        }

        public Builder setPaintColor(String paintColor) {
            this.paintColor = paintColor;
            return this;
        }

        public BuilderCar build() {
            return new BuilderCar(this);
        }
    }
}
