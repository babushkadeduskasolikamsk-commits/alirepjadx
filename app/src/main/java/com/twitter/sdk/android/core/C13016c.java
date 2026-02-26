package com.twitter.sdk.android.core;

import android.text.TextUtils;
import c60.InterfaceC3620d;
import com.google.gson.C12364d;
import com.google.gson.Gson;
import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;

/* renamed from: com.twitter.sdk.android.core.c */
/* loaded from: classes5.dex */
public class C13016c extends Session {

    /* renamed from: com.twitter.sdk.android.core.c$a */
    public static class a implements InterfaceC3620d {

        /* renamed from: a */
        public final Gson f38595a = new C12364d().m44620e(GuestAuthToken.class, new AuthTokenAdapter()).m44618c();

        @Override // c60.InterfaceC3620d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C13016c mo15757a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                return (C13016c) this.f38595a.m44585n(str, C13016c.class);
            } catch (Exception e11) {
                C13051p.m46776g().mo46667d("Twitter", "Failed to deserialize session " + e11.getMessage());
                return null;
            }
        }

        @Override // c60.InterfaceC3620d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo15758b(C13016c c13016c) {
            if (c13016c == null || c13016c.m46650a() == null) {
                return "";
            }
            try {
                return this.f38595a.m44593w(c13016c);
            } catch (Exception e11) {
                C13051p.m46776g().mo46667d("Twitter", "Failed to serialize session " + e11.getMessage());
                return "";
            }
        }
    }

    public C13016c(GuestAuthToken guestAuthToken) {
        super(guestAuthToken, 0L);
    }
}
