package com.p129ut.mini.core.sign;

/* loaded from: classes.dex */
public class UTSecurityThridRequestAuthentication implements IUTRequestAuthentication {
    private static final String TAG = "UTSecurityThridRequestAuthentication";
    private String mAppkey;
    private String mAuthcode;
    private SecuritySDK mSecuritySDK;

    public UTSecurityThridRequestAuthentication(String str, String str2) {
        this.mSecuritySDK = null;
        this.mAppkey = str;
        this.mAuthcode = str2;
        this.mSecuritySDK = new SecuritySDK(str, str2);
    }

    @Override // com.p129ut.mini.core.sign.IUTRequestAuthentication
    public String getAppkey() {
        return this.mAppkey;
    }

    public String getAuthcode() {
        return this.mAuthcode;
    }

    @Override // com.p129ut.mini.core.sign.IUTRequestAuthentication
    public String getSign(String str) {
        return this.mSecuritySDK.getSign(str);
    }
}
