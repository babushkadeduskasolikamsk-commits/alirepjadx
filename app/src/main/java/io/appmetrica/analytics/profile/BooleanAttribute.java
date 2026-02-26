package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C15714J4;
import io.appmetrica.analytics.impl.C16086Yh;
import io.appmetrica.analytics.impl.C16313hk;
import io.appmetrica.analytics.impl.C16624u6;
import io.appmetrica.analytics.impl.C16696x3;
import io.appmetrica.analytics.impl.InterfaceC16216dn;
import io.appmetrica.analytics.impl.InterfaceC16545r2;
import io.appmetrica.analytics.impl.InterfaceC16566rn;

/* loaded from: classes6.dex */
public class BooleanAttribute {

    /* renamed from: a */
    private final C16624u6 f49154a;

    public BooleanAttribute(String str, InterfaceC16566rn interfaceC16566rn, InterfaceC16545r2 interfaceC16545r2) {
        this.f49154a = new C16624u6(str, interfaceC16566rn, interfaceC16545r2);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValue(boolean z11) {
        C16624u6 c16624u6 = this.f49154a;
        return new UserProfileUpdate<>(new C16696x3(c16624u6.f48690c, z11, c16624u6.f48688a, new C15714J4(c16624u6.f48689b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValueIfUndefined(boolean z11) {
        C16624u6 c16624u6 = this.f49154a;
        return new UserProfileUpdate<>(new C16696x3(c16624u6.f48690c, z11, c16624u6.f48688a, new C16313hk(c16624u6.f48689b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValueReset() {
        C16624u6 c16624u6 = this.f49154a;
        return new UserProfileUpdate<>(new C16086Yh(3, c16624u6.f48690c, c16624u6.f48688a, c16624u6.f48689b));
    }
}
