package com.alibaba.sky.auth.snsuser.bean;

import com.alibaba.fastjson.JSON;
import com.aliexpress.service.utils.AbstractC8190i;

/* loaded from: classes4.dex */
public class SnsLoginInfo {
    public AuthInfo authInfo;
    public boolean newRegister;
    public SnsBindResult snsBindResult;
    public UserInfo userInfo;

    public static class AuthInfo {
        public String accessToken;
        public long accessTokenTimeOut;
        public long authorizedTimeLocal;
        public String refreshToken;
        public long refreshTokenTimeOut;
    }

    public static class SnsBindResult {
        public String bindEmail;
        public String stateCode;
    }

    public static class UserInfo {
        public String adminSeq;
        public String aliId;
        public long companyId;
        public String email;
        public String encryptedTrackerContext;
        public String firstName;
        public String gender;
        public boolean guestAccount;
        public String isAdmin;
        public boolean isJv;
        public String lastName;
        public String loginId;
        public long memberSeq;
        public String portraitUrl;
    }

    public String toString() {
        try {
            return JSON.toJSONString(this);
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("SnsLoginInfo", th2, new Object[0]);
            return "";
        }
    }
}
