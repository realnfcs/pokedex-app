package com.example.practice_two.models;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class Pokemon implements Serializable {

    private String name;
    private int height;
    private int weight;

    private Sprites sprites;
    private List<TypeWrapper> types;
    private List<StatWrapper> stats;

    public Pokemon(String name, int height, int weight) {
        this.name = name;
        this.height = height;
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Sprites getSprites() {
        return sprites;
    }

    public List<TypeWrapper> getTypes() {
        return types;
    }

    public List<StatWrapper> getStats() {
        return stats;
    }

    public static class Sprites implements Serializable {
        @SerializedName("front_default")
        private String frontDefault;
        private OtherSprites other;
        public OtherSprites getOther() {
            return other;
        }

        public String getFrontDefault() {
            return frontDefault;
        }
    }

    public static class OtherSprites implements Serializable {
        private Home home;
        public Home getHome() {
            return home;
        }
    }

    public static class Home implements Serializable {
        @SerializedName("front_default")
        private String frontDefault;
        public String getFrontDefault() {
            return frontDefault;
        }
    }

    public static class TypeWrapper implements Serializable {
        private Type type;
        public Type getType() {
            return type;
        }
    }

    public static class Type implements Serializable {
        private String name;
        public String getName() {
            return name;
        }
    }

    public static class StatWrapper implements Serializable {
        @SerializedName("base_stat")
        private int baseStat;
        private Stat stat;

        public int getBaseStat() { return baseStat; }
        public Stat getStat() { return stat; }
    }

    public static class Stat implements Serializable {
        private String name;
        public String getName() { return name; }
    }
}

