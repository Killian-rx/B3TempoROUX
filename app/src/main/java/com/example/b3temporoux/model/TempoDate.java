package com.example.b3temporoux.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import javax.annotation.processing.Generated;

public class TempoDate {
    @Generated("jsonschema2pojo")
    public static class Calendrier {
        @SerializedName("dateApplication")
        @Expose
        public String dateApplication;
        @SerializedName("statut")
        @Expose
        public String statut;
    }
}
