package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.AbstractC16120a3;
import io.appmetrica.analytics.impl.C15680Hk;
import io.appmetrica.analytics.impl.C15714J4;
import io.appmetrica.analytics.impl.C16052X7;
import io.appmetrica.analytics.impl.C16076Y7;
import io.appmetrica.analytics.impl.C16086Yh;
import io.appmetrica.analytics.impl.C16313hk;
import io.appmetrica.analytics.impl.C16315hm;
import io.appmetrica.analytics.impl.C16624u6;
import io.appmetrica.analytics.impl.InterfaceC16216dn;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* loaded from: classes6.dex */
public class BirthDateAttribute {

    /* renamed from: a */
    private final C16624u6 f49153a = new C16624u6("appmetrica_birth_date", new C16076Y7(), new C15680Hk());

    /* renamed from: a */
    public final UserProfileUpdate m55682a(Calendar calendar, String str, AbstractC16120a3 abstractC16120a3) {
        return new UserProfileUpdate(new C16315hm(this.f49153a.f48690c, new SimpleDateFormat(str).format(calendar.getTime()), new C16052X7(), new C16076Y7(), abstractC16120a3));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withAge(int i11) {
        int i12 = Calendar.getInstance(Locale.US).get(1) - i11;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i12);
        return m55682a(gregorianCalendar, "yyyy", new C15714J4(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withAgeIfUndefined(int i11) {
        int i12 = Calendar.getInstance(Locale.US).get(1) - i11;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i12);
        return m55682a(gregorianCalendar, "yyyy", new C16313hk(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withBirthDate(@NonNull Calendar calendar) {
        return m55682a(calendar, "yyyy-MM-dd", new C15714J4(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withBirthDateIfUndefined(@NonNull Calendar calendar) {
        return m55682a(calendar, "yyyy-MM-dd", new C16313hk(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withValueReset() {
        return new UserProfileUpdate<>(new C16086Yh(0, this.f49153a.f48690c, new C16076Y7(), new C15680Hk()));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withBirthDate(int i11) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i11);
        return m55682a(gregorianCalendar, "yyyy", new C15714J4(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withBirthDateIfUndefined(int i11) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i11);
        return m55682a(gregorianCalendar, "yyyy", new C16313hk(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withBirthDate(int i11, int i12) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i11);
        gregorianCalendar.set(2, i12 - 1);
        gregorianCalendar.set(5, 1);
        return m55682a(gregorianCalendar, "yyyy-MM", new C15714J4(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withBirthDateIfUndefined(int i11, int i12) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i11);
        gregorianCalendar.set(2, i12 - 1);
        gregorianCalendar.set(5, 1);
        return m55682a(gregorianCalendar, "yyyy-MM", new C16313hk(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withBirthDate(int i11, int i12, int i13) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i11);
        gregorianCalendar.set(2, i12 - 1);
        gregorianCalendar.set(5, i13);
        return m55682a(gregorianCalendar, "yyyy-MM-dd", new C15714J4(this.f49153a.f48689b));
    }

    public UserProfileUpdate<? extends InterfaceC16216dn> withBirthDateIfUndefined(int i11, int i12, int i13) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i11);
        gregorianCalendar.set(2, i12 - 1);
        gregorianCalendar.set(5, i13);
        return m55682a(gregorianCalendar, "yyyy-MM-dd", new C16313hk(this.f49153a.f48689b));
    }
}
