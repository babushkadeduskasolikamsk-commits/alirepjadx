package com.taobao.tao.remotebusiness.auth;

import ya0.AbstractC23171c;

/* loaded from: classes5.dex */
public class AuthParam {
    public String apiInfo;
    public String bizParam;
    public String failInfo;
    public String openAppKey;
    public boolean showAuthUI;

    public AuthParam(String str, String str2, boolean z11) {
        this.openAppKey = "DEFAULT_AUTH";
        if (AbstractC23171c.m73458e(str)) {
            this.openAppKey = str;
        }
        this.bizParam = str2;
        this.showAuthUI = z11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("AuthParam{ openAppKey=");
        sb2.append(this.openAppKey);
        sb2.append(", bizParam=");
        sb2.append(this.bizParam);
        sb2.append(", showAuthUI=");
        sb2.append(this.showAuthUI);
        sb2.append(", apiInfo=");
        sb2.append(this.apiInfo);
        sb2.append(", failInfo=");
        sb2.append(this.failInfo);
        sb2.append("}");
        return sb2.toString();
    }
}
