package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C15680Hk;
import io.appmetrica.analytics.impl.C15714J4;
import io.appmetrica.analytics.impl.C16052X7;
import io.appmetrica.analytics.impl.C16076Y7;
import io.appmetrica.analytics.impl.C16086Yh;
import io.appmetrica.analytics.impl.C16313hk;
import io.appmetrica.analytics.impl.C16315hm;
import io.appmetrica.analytics.impl.C16624u6;
import io.appmetrica.analytics.impl.InterfaceC16216dn;

/* loaded from: classes6.dex */
public class GenderAttribute {

    /* renamed from: a */
    private final C16624u6 f49156a = new C16624u6("appmetrica_gender", new C16076Y7(), new C15680Hk());

    public enum Gender {
        MALE("M"),
        FEMALE("F"),
        OTHER("O");


        /* renamed from: a */
        private final String f49158a;

        Gender(String str) {
            this.f49158a = str;
        }

        public String getStringValue() {
            return this.f49158a;
        }
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValue(@NonNull Gender gender) {
        String str = this.f49156a.f48690c;
        String stringValue = gender.getStringValue();
        C16052X7 c16052x7 = new C16052X7();
        C16624u6 c16624u6 = this.f49156a;
        return new UserProfileUpdate<>(new C16315hm(str, stringValue, c16052x7, c16624u6.f48688a, new C15714J4(c16624u6.f48689b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValueIfUndefined(@NonNull Gender gender) {
        String str = this.f49156a.f48690c;
        String stringValue = gender.getStringValue();
        C16052X7 c16052x7 = new C16052X7();
        C16624u6 c16624u6 = this.f49156a;
        return new UserProfileUpdate<>(new C16315hm(str, stringValue, c16052x7, c16624u6.f48688a, new C16313hk(c16624u6.f48689b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withValueReset() {
        C16624u6 c16624u6 = this.f49156a;
        return new UserProfileUpdate<>(new C16086Yh(0, c16624u6.f48690c, c16624u6.f48688a, c16624u6.f48689b));
    }
}
