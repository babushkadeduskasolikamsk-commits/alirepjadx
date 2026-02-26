package com.alibaba.snsauth.user.ins.sdk.model;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p739xb.AbstractC22955a;
import p739xb.AbstractC22956b;

/* loaded from: classes4.dex */
public class InsAccessToken {
    public static final String ACCESS_INS_TOKEN_KEY = "access_ins_token_key";
    public static final String ACCESS_TOKEN = "access_token";
    public static final String CREATED = "created";
    public static final String EXPIRES_IN = "expires_in";
    public static final String USER_ID = "user_id";
    private static volatile InsAccessToken sCurrentToken;
    public String accessToken;
    public String userId;
    public long expiresIn = 0;
    public long created = 0;

    public static InsAccessToken currentToken() {
        if (sCurrentToken == null) {
            synchronized (InsAccessToken.class) {
                try {
                    if (sCurrentToken == null) {
                        sCurrentToken = tokenFromSharedPreferences(AbstractC22955a.m72774a(), ACCESS_INS_TOKEN_KEY);
                    }
                } finally {
                }
            }
        }
        return sCurrentToken;
    }

    public static void removeTokenAtKey(Context context, String str) {
        context.getSharedPreferences("INSTAGRAM_PREFERENCES", 0).edit().remove(str).apply();
    }

    public static void replaceToken(InsAccessToken insAccessToken) {
        sCurrentToken = insAccessToken;
        if (sCurrentToken != null) {
            sCurrentToken.save();
        } else {
            removeTokenAtKey(AbstractC22955a.m72774a(), ACCESS_INS_TOKEN_KEY);
        }
    }

    private String serialize() {
        return AbstractC22956b.m72778c(tokenParams());
    }

    public static InsAccessToken tokenFromParameters(Map<String, String> map) {
        if (map != null && map.size() > 0) {
            InsAccessToken insAccessToken = new InsAccessToken();
            insAccessToken.accessToken = map.get(ACCESS_TOKEN);
            insAccessToken.userId = map.get(USER_ID);
            insAccessToken.expiresIn = Long.parseLong(map.get(EXPIRES_IN));
            insAccessToken.created = Long.parseLong(map.get(CREATED));
            if (insAccessToken.accessToken != null) {
                return insAccessToken;
            }
        }
        return null;
    }

    private static InsAccessToken tokenFromSharedPreferences(Context context, String str) {
        return tokenFromString(context.getSharedPreferences("INSTAGRAM_PREFERENCES", 0).getString(str, null));
    }

    private static InsAccessToken tokenFromString(String str) {
        if (str != null) {
            return tokenFromParameters(AbstractC22956b.m72776a(str));
        }
        return null;
    }

    private Map<String, String> tokenParams() {
        HashMap map = new HashMap();
        map.put(ACCESS_TOKEN, this.accessToken);
        map.put(USER_ID, this.userId);
        map.put(CREATED, String.valueOf(this.created));
        map.put(EXPIRES_IN, String.valueOf(this.expiresIn));
        return map;
    }

    public boolean isExpired() {
        return this.created + (this.expiresIn * 1000) < System.currentTimeMillis();
    }

    public void save() {
        saveTokenToSharedPreferences(AbstractC22955a.m72774a(), ACCESS_INS_TOKEN_KEY);
    }

    public void saveTokenToSharedPreferences(Context context, String str) {
        if (context != null) {
            context.getSharedPreferences("INSTAGRAM_PREFERENCES", 0).edit().putString(str, serialize()).apply();
        }
    }
}
