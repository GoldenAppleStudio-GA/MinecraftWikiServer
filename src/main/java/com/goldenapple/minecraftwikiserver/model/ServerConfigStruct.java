package com.goldenapple.minecraftwikiserver.model;

public class ServerConfigStruct {
    ServerConfigStruct(String BootParam){
        this.BootParam = new StringBuilder(BootParam);
    };
    private final StringBuilder BootParam;
}
