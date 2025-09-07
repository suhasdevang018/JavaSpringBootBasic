package com.ioc.coupling;

public class UserWebService implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "User Details by Web Service team";
    }
}
