package com.aliexpress.aer.passport;

import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import va0.AbstractC22453h;
import va0.C22471z;

/* renamed from: com.aliexpress.aer.passport.c */
/* loaded from: classes4.dex */
public abstract class AbstractC7186c {
    /* renamed from: a */
    public static final String m27395a(String str) {
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71697c(c22471z, "countryCode", "RU");
        if (str != null) {
            AbstractC22453h.m71697c(c22471z, "persDataId", str);
        }
        String string = c22471z.m71745a().toString();
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/passportFormLime");
        builder.m20727h(new MixerArgs.Builder.C4989a("Passport_Form_Email_Notification", true));
        builder.m20734o(string);
        builder.m20733n(MapsKt.mapOf(TuplesKt.m57998to("isFullscreen", Boolean.TRUE)));
        return builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN);
    }
}
