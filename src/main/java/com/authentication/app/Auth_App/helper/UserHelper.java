package com.authentication.app.Auth_App.helper;

import java.util.UUID;

public class UserHelper {
    public static UUID parselUUID(String userId){
        return UUID.fromString(userId);
    }
}
