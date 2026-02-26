package com.p129ut.mini.core.sign;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17462l;
import p326j9.AbstractC17468r;

/* loaded from: classes5.dex */
public class UTBaseRequestAuthentication implements IUTRequestAuthentication {
    private String mAppSecret;
    private String mAppkey;
    private byte[] mDefaultAppAppSecret;
    private boolean mEncode;

    public UTBaseRequestAuthentication(String str, String str2) {
        this.mEncode = false;
        this.mDefaultAppAppSecret = null;
        this.mAppkey = str;
        this.mAppSecret = str2;
    }

    public static String calcHmac(byte[] bArr, byte[] bArr2) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(bArr, mac.getAlgorithm()));
        return AbstractC17462l.m57066c(mac.doFinal(bArr2));
    }

    private byte[] getDefaultAppAppSecret() {
        if (this.mDefaultAppAppSecret == null) {
            this.mDefaultAppAppSecret = AbstractC17468r.m57084c(new byte[]{66, 37, 42, -119, 118, -104, -30, 4, -95, 15, -26, -12, -75, -102, 71, 23, -3, -120, -1, -57, 42, 99, -16, -101, 103, -74, 93, -114, 112, -26, -24, -24});
        }
        return this.mDefaultAppAppSecret;
    }

    public String getAppSecret() {
        return this.mAppSecret;
    }

    @Override // com.p129ut.mini.core.sign.IUTRequestAuthentication
    public String getAppkey() {
        return this.mAppkey;
    }

    @Override // com.p129ut.mini.core.sign.IUTRequestAuthentication
    public String getSign(String str) {
        String str2;
        if (this.mAppkey == null || (str2 = this.mAppSecret) == null) {
            AbstractC17461k.m57052i("UTBaseRequestAuthentication", "There is no appkey,please check it!");
            return null;
        }
        if (str == null) {
            return null;
        }
        try {
            return this.mEncode ? calcHmac(str2.getBytes(), str.getBytes()) : calcHmac(getDefaultAppAppSecret(), str.getBytes());
        } catch (Exception unused) {
            return "";
        }
    }

    public boolean isEncode() {
        return this.mEncode;
    }

    public UTBaseRequestAuthentication(String str, String str2, boolean z11) {
        this.mDefaultAppAppSecret = null;
        this.mAppkey = str;
        this.mAppSecret = str2;
        this.mEncode = z11;
    }
}
