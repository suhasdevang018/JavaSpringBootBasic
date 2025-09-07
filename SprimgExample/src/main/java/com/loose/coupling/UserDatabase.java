package com.loose.coupling;

public class UserDatabase implements UserDataProvider {
    @Override
    public String getUserDetails(){
        //we can write business logic
        return "User Details by the Application fetching from MYSQL DB!";
    }
}
