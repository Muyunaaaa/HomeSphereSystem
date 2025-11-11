package service;

import exception.InvalidUserException;
import model.*;

public class LogService{
    public boolean log(HomeSphereSystem homeSphereSystem, String username, String password)
            throws InvalidUserException{
        try{
            boolean isLogin = homeSphereSystem.login(username, password);
            return isLogin;
        } catch (InvalidUserException e) {
            throw e;
        }
    }
}
