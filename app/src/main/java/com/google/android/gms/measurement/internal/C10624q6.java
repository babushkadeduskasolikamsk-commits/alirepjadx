package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC9223ac;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.q6 */
/* loaded from: classes5.dex */
public final class C10624q6 implements InterfaceC9223ac {

    /* renamed from: a */
    public final /* synthetic */ String f32068a;

    /* renamed from: b */
    public final /* synthetic */ C10704v6 f32069b;

    public C10624q6(C10704v6 c10704v6, String str) {
        this.f32068a = str;
        Objects.requireNonNull(c10704v6);
        this.f32069b = c10704v6;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9223ac
    /* renamed from: a */
    public final String mo34727a(String str) {
        Map map = (Map) this.f32069b.m37626p().get(this.f32068a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
