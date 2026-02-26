package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.J7 */
/* loaded from: classes6.dex */
public final class C15717J7 {

    /* renamed from: a */
    public final boolean f46314a;

    /* renamed from: b */
    public DeferredDeeplinkListener f46315b;

    /* renamed from: c */
    public DeferredDeeplinkParametersListener f46316c;

    /* renamed from: d */
    public C15667H7 f46317d;

    public C15717J7(boolean z11) {
        this.f46314a = z11;
    }

    /* renamed from: a */
    public final void m53922a(int i11) {
        C15667H7 c15667h7 = this.f46317d;
        String str = c15667h7 == null ? null : c15667h7.f46194c;
        DeferredDeeplinkListener deferredDeeplinkListener = this.f46315b;
        if (deferredDeeplinkListener != null) {
            if (i11 == 0) {
                throw null;
            }
            int i12 = i11 - 1;
            deferredDeeplinkListener.onError(i12 != 0 ? i12 != 1 ? i12 != 2 ? DeferredDeeplinkListener.Error.UNKNOWN : DeferredDeeplinkListener.Error.NO_REFERRER : DeferredDeeplinkListener.Error.PARSE_ERROR : DeferredDeeplinkListener.Error.NOT_A_FIRST_LAUNCH, (String) WrapUtils.getOrDefault(str, ""));
            this.f46315b = null;
        }
        DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.f46316c;
        if (deferredDeeplinkParametersListener != null) {
            if (i11 == 0) {
                throw null;
            }
            int i13 = i11 - 1;
            deferredDeeplinkParametersListener.onError(i13 != 0 ? i13 != 1 ? i13 != 2 ? DeferredDeeplinkParametersListener.Error.UNKNOWN : DeferredDeeplinkParametersListener.Error.NO_REFERRER : DeferredDeeplinkParametersListener.Error.PARSE_ERROR : DeferredDeeplinkParametersListener.Error.NOT_A_FIRST_LAUNCH, (String) WrapUtils.getOrDefault(str, ""));
            this.f46316c = null;
        }
    }

    /* renamed from: a */
    public final void m53921a() {
        C15667H7 c15667h7 = this.f46317d;
        if (c15667h7 != null) {
            String str = c15667h7.f46193b;
            if (str != null) {
                DeferredDeeplinkListener deferredDeeplinkListener = this.f46315b;
                if (deferredDeeplinkListener != null) {
                    deferredDeeplinkListener.onDeeplinkLoaded(str);
                    this.f46315b = null;
                }
                if (!AbstractC16391kn.m55075a(this.f46317d.f46192a)) {
                    Map<String, String> map = this.f46317d.f46192a;
                    DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.f46316c;
                    if (deferredDeeplinkParametersListener != null) {
                        deferredDeeplinkParametersListener.onParametersLoaded(map);
                        this.f46316c = null;
                        return;
                    }
                    return;
                }
                String str2 = this.f46317d.f46194c;
                DeferredDeeplinkParametersListener deferredDeeplinkParametersListener2 = this.f46316c;
                if (deferredDeeplinkParametersListener2 != null) {
                    deferredDeeplinkParametersListener2.onError(DeferredDeeplinkParametersListener.Error.PARSE_ERROR, (String) WrapUtils.getOrDefault(str2, ""));
                    this.f46316c = null;
                    return;
                }
                return;
            }
            if (c15667h7.f46194c != null) {
                m53922a(2);
            } else {
                m53922a(3);
            }
        }
    }
}
