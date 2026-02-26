package p315j$.time.format;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.TemporalField;

/* renamed from: j$.time.format.a */
/* loaded from: classes2.dex */
public final class C16953a extends C16947A {

    /* renamed from: d */
    public final /* synthetic */ C16978z f49526d;

    public C16953a(C16978z c16978z) {
        this.f49526d = c16978z;
    }

    @Override // p315j$.time.format.C16947A
    /* renamed from: c */
    public final String mo56140c(InterfaceC16927j interfaceC16927j, TemporalField temporalField, long j11, EnumC16951E enumC16951E, Locale locale) {
        return this.f49526d.m56201a(j11, enumC16951E);
    }

    @Override // p315j$.time.format.C16947A
    /* renamed from: d */
    public final String mo56141d(TemporalField temporalField, long j11, EnumC16951E enumC16951E, Locale locale) {
        return this.f49526d.m56201a(j11, enumC16951E);
    }

    @Override // p315j$.time.format.C16947A
    /* renamed from: e */
    public final Iterator mo56142e(InterfaceC16927j interfaceC16927j, TemporalField temporalField, EnumC16951E enumC16951E, Locale locale) {
        List list = (List) ((HashMap) this.f49526d.f49592b).get(enumC16951E);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }

    @Override // p315j$.time.format.C16947A
    /* renamed from: f */
    public final Iterator mo56143f(TemporalField temporalField, EnumC16951E enumC16951E, Locale locale) {
        List list = (List) ((HashMap) this.f49526d.f49592b).get(enumC16951E);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
