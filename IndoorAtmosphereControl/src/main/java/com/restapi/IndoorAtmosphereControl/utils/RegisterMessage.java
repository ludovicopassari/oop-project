package com.restapi.IndoorAtmosphereControl.utils;

public class RegisterMessage extends Message {


    @Override
    public String getMessage(RegisterStatus status) {
        return "Operation Complete : "+status.toString();
    }
}
