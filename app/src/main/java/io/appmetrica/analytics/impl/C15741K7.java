package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* renamed from: io.appmetrica.analytics.impl.K7 */
/* loaded from: classes6.dex */
public final class C15741K7 {

    /* renamed from: a */
    public final Context f46383a;

    /* renamed from: b */
    public final C15972U f46384b;

    /* renamed from: c */
    public final C16270g2 f46385c;

    public C15741K7(Context context, C15972U c15972u, C16270g2 c16270g2) {
        this.f46383a = context;
        this.f46384b = c15972u;
        this.f46385c = c16270g2;
    }

    /* renamed from: a */
    public final String m53943a() {
        byte[] bArrDigest;
        AdTrackingInfoResult yandex = this.f46384b.mo54304a(this.f46383a, new C15707Im(5, 500)).getYandex();
        if (!yandex.isValid()) {
            String id2 = this.f46385c.getAppSetId().getId();
            if (id2 != null && id2.length() != 0) {
                try {
                    UUID.fromString(id2);
                    if (!Intrinsics.areEqual(id2, "00000000-0000-0000-0000-000000000000")) {
                        return StringsKt.replace$default(id2, "-", "", false, 4, (Object) null);
                    }
                } catch (Throwable unused) {
                }
            }
            return StringsKt.replace$default(UUID.randomUUID().toString(), "-", "", false, 4, (Object) null).toLowerCase(Locale.US);
        }
        AdTrackingInfo adTrackingInfo = yandex.mAdTrackingInfo;
        Intrinsics.checkNotNull(adTrackingInfo);
        String str = adTrackingInfo.advId;
        Intrinsics.checkNotNull(str);
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(Charsets.UTF_8));
        } catch (NoSuchAlgorithmException unused2) {
            bArrDigest = new byte[0];
        }
        return StringUtils.toHexString(bArrDigest);
    }

    public C15741K7(Context context) {
        this(context, C16278ga.m54855h().m54877v(), C16278ga.m54855h().m54858b());
    }
}
