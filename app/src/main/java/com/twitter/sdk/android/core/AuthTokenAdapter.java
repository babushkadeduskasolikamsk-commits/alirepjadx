package com.twitter.sdk.android.core;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12445k;
import com.google.gson.Gson;
import com.google.gson.InterfaceC12367g;
import com.google.gson.InterfaceC12372h;
import com.google.gson.InterfaceC12447m;
import com.google.gson.InterfaceC12448n;
import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;
import com.twitter.sdk.android.core.internal.oauth.OAuth2Token;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class AuthTokenAdapter implements InterfaceC12448n, InterfaceC12372h {

    /* renamed from: b */
    public static final Map f38588b;

    /* renamed from: a */
    public final Gson f38589a = new Gson();

    static {
        HashMap map = new HashMap();
        f38588b = map;
        map.put("oauth1a", TwitterAuthToken.class);
        map.put("oauth2", OAuth2Token.class);
        map.put("guest", GuestAuthToken.class);
    }

    /* renamed from: b */
    public static String m46647b(Class cls) {
        for (Map.Entry entry : f38588b.entrySet()) {
            if (((Class) entry.getValue()).equals(cls)) {
                return (String) entry.getKey();
            }
        }
        return "";
    }

    @Override // com.google.gson.InterfaceC12372h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AuthToken deserialize(AbstractC12373i abstractC12373i, Type type, InterfaceC12367g interfaceC12367g) {
        C12445k c12445kM44643d = abstractC12373i.m44643d();
        String strMo44626k = c12445kM44643d.m44849u("auth_type").mo44626k();
        return (AuthToken) this.f38589a.m44579h(c12445kM44643d.m44848t("auth_token"), (Class) f38588b.get(strMo44626k));
    }

    @Override // com.google.gson.InterfaceC12448n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC12373i serialize(AuthToken authToken, Type type, InterfaceC12447m interfaceC12447m) {
        C12445k c12445k = new C12445k();
        c12445k.m44847s("auth_type", m46647b(authToken.getClass()));
        c12445k.m44846r("auth_token", this.f38589a.m44574C(authToken));
        return c12445k;
    }
}
