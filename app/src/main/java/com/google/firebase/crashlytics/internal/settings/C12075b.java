package com.google.firebase.crashlytics.internal.settings;

import com.adjust.sdk.Constants;
import com.google.firebase.crashlytics.internal.common.InterfaceC11990d0;
import com.google.firebase.crashlytics.internal.settings.C12077d;
import org.json.JSONObject;

/* renamed from: com.google.firebase.crashlytics.internal.settings.b */
/* loaded from: classes.dex */
public class C12075b implements InterfaceC12081h {
    /* renamed from: b */
    public static C12077d m43409b(InterfaceC11990d0 interfaceC11990d0) {
        return new C12077d(interfaceC11990d0.mo43182a() + Constants.ONE_HOUR, new C12077d.b(8, 4), new C12077d.a(true, false, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.InterfaceC12081h
    /* renamed from: a */
    public C12077d mo43410a(InterfaceC11990d0 interfaceC11990d0, JSONObject jSONObject) {
        return m43409b(interfaceC11990d0);
    }
}
