package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.PreloadInfo;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Qe */
/* loaded from: classes6.dex */
public final class C15892Qe {

    /* renamed from: a */
    public final C15796Me f46741a;

    public C15892Qe(PreloadInfo preloadInfo, C16408lf c16408lf, boolean z11) {
        if (preloadInfo != null) {
            if (!TextUtils.isEmpty(preloadInfo.getTrackingId())) {
                this.f46741a = new C15796Me(preloadInfo.getTrackingId(), new JSONObject(preloadInfo.getAdditionalParams()), true, z11, EnumC15861P7.f46652c);
            } else if (c16408lf.m54089b()) {
                c16408lf.m54082a("Required field \"PreloadInfo.trackingId\" is empty!\nThis preload info will be skipped.");
            }
        }
    }
}
