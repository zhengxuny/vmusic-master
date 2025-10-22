package com.niit.util;

import org.apache.shiro.SecurityUtils;

import com.niit.shiro.AccountProfile;

public class ShiroUtil {

    public static AccountProfile getProfile() {
        return (AccountProfile) SecurityUtils.getSubject().getPrincipal();
    }

}
