package com.bms.bms_core.utilities;

import com.bms.bms_core.config.Constants;
import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtility {
    public static String encryptPassword(String password){
        return BCrypt.hashpw(password, BCrypt.gensalt(Constants.passwordSaltLength));
    }

    public static boolean checkPassword(String plainPassword, String hashedPassword){
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
