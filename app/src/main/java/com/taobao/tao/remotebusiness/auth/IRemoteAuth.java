package com.taobao.tao.remotebusiness.auth;

/* loaded from: classes5.dex */
public interface IRemoteAuth {
    void authorize(String str, String str2, String str3, boolean z11, AuthListener authListener);

    String getAuthToken();

    boolean isAuthInfoValid();

    boolean isAuthorizing();
}
