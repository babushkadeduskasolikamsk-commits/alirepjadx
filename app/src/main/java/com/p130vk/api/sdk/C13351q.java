package com.p130vk.api.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.p130vk.api.sdk.InterfaceC13332n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.q */
/* loaded from: classes.dex */
public final class C13351q implements InterfaceC13332n {

    /* renamed from: b */
    public static final a f39763b = new a(null);

    /* renamed from: a */
    public final SharedPreferences f39764a;

    /* renamed from: com.vk.api.sdk.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C13351q(Context context, String prefsName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefsName, "prefsName");
        this.f39764a = context.getSharedPreferences(prefsName, 0);
    }

    @Override // com.p130vk.api.sdk.InterfaceC13332n
    /* renamed from: a */
    public void mo47573a(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f39764a.edit().putString(key, value).apply();
    }

    @Override // com.p130vk.api.sdk.InterfaceC13332n
    /* renamed from: b */
    public void mo47574b(String str, String str2) {
        InterfaceC13332n.a.m47575a(this, str, str2);
    }

    @Override // com.p130vk.api.sdk.InterfaceC13332n
    public String get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f39764a.getString(key, null);
    }

    @Override // com.p130vk.api.sdk.InterfaceC13332n
    public void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f39764a.edit().remove(key).apply();
    }

    public /* synthetic */ C13351q(Context context, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? "com.vkontakte.android_pref_name" : str);
    }
}
