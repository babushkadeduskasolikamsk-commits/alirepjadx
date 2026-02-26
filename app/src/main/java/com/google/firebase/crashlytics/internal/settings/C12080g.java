package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.InterfaceC11990d0;
import org.json.JSONObject;
import t30.C21734g;

/* renamed from: com.google.firebase.crashlytics.internal.settings.g */
/* loaded from: classes.dex */
public class C12080g {

    /* renamed from: a */
    public final InterfaceC11990d0 f36412a;

    public C12080g(InterfaceC11990d0 interfaceC11990d0) {
        this.f36412a = interfaceC11990d0;
    }

    /* renamed from: a */
    public static InterfaceC12081h m43440a(int i11) {
        if (i11 == 3) {
            return new C12085l();
        }
        C21734g.m69545f().m69549d("Could not determine SettingsJsonTransform for settings version " + i11 + ". Using default settings values.");
        return new C12075b();
    }

    /* renamed from: b */
    public C12077d m43441b(JSONObject jSONObject) {
        return m43440a(jSONObject.getInt("settings_version")).mo43410a(this.f36412a, jSONObject);
    }
}
