package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C15714J4;
import io.appmetrica.analytics.impl.C16086Yh;
import io.appmetrica.analytics.impl.C16290gm;
import io.appmetrica.analytics.impl.C16313hk;
import io.appmetrica.analytics.impl.C16315hm;
import io.appmetrica.analytics.impl.C16624u6;
import io.appmetrica.analytics.impl.InterfaceC15756Km;
import io.appmetrica.analytics.impl.InterfaceC16216dn;
import io.appmetrica.analytics.impl.InterfaceC16545r2;
import io.appmetrica.analytics.impl.InterfaceC16566rn;

/* loaded from: classes6.dex */
public class StringAttribute {

    /* renamed from: a */
    private final InterfaceC15756Km f49160a;

    /* renamed from: b */
    private final C16624u6 f49161b;

    public StringAttribute(String str, C16290gm c16290gm, InterfaceC16566rn interfaceC16566rn, InterfaceC16545r2 interfaceC16545r2) {
        this.f49161b = new C16624u6(str, interfaceC16566rn, interfaceC16545r2);
        this.f49160a = c16290gm;
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValue(@NonNull String str) {
        C16624u6 c16624u6 = this.f49161b;
        return new UserProfileUpdate<>(new C16315hm(c16624u6.f48690c, str, this.f49160a, c16624u6.f48688a, new C15714J4(c16624u6.f48689b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValueIfUndefined(@NonNull String str) {
        C16624u6 c16624u6 = this.f49161b;
        return new UserProfileUpdate<>(new C16315hm(c16624u6.f48690c, str, this.f49160a, c16624u6.f48688a, new C16313hk(c16624u6.f48689b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValueReset() {
        C16624u6 c16624u6 = this.f49161b;
        return new UserProfileUpdate<>(new C16086Yh(0, c16624u6.f48690c, c16624u6.f48688a, c16624u6.f48689b));
    }
}
