package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C15548Cd;
import io.appmetrica.analytics.impl.C15564D4;
import io.appmetrica.analytics.impl.C15714J4;
import io.appmetrica.analytics.impl.C16086Yh;
import io.appmetrica.analytics.impl.C16254fb;
import io.appmetrica.analytics.impl.C16313hk;
import io.appmetrica.analytics.impl.C16579sb;
import io.appmetrica.analytics.impl.C16624u6;
import io.appmetrica.analytics.impl.InterfaceC16216dn;

/* loaded from: classes6.dex */
public final class NumberAttribute {

    /* renamed from: a */
    private final C16624u6 f49159a;

    public NumberAttribute(String str, C16254fb c16254fb, C16579sb c16579sb) {
        this.f49159a = new C16624u6(str, c16254fb, c16579sb);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValue(double d11) {
        return new UserProfileUpdate<>(new C15548Cd(this.f49159a.f48690c, d11, new C16254fb(), new C15714J4(new C16579sb(new C15564D4(100)))));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValueIfUndefined(double d11) {
        return new UserProfileUpdate<>(new C15548Cd(this.f49159a.f48690c, d11, new C16254fb(), new C16313hk(new C16579sb(new C15564D4(100)))));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValueReset() {
        return new UserProfileUpdate<>(new C16086Yh(1, this.f49159a.f48690c, new C16254fb(), new C16579sb(new C15564D4(100))));
    }
}
