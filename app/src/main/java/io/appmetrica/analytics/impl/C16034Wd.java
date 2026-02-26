package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.AndroidUtils;

/* renamed from: io.appmetrica.analytics.impl.Wd */
/* loaded from: classes6.dex */
public final class C16034Wd extends C16480oc {
    public C16034Wd() {
        super(EnumC16131ae.UNDEFINED);
        m55209a(1, EnumC16131ae.WIFI);
        m55209a(0, EnumC16131ae.CELL);
        m55209a(7, EnumC16131ae.BLUETOOTH);
        m55209a(9, EnumC16131ae.ETHERNET);
        m55209a(4, EnumC16131ae.MOBILE_DUN);
        m55209a(5, EnumC16131ae.MOBILE_HIPRI);
        m55209a(2, EnumC16131ae.MOBILE_MMS);
        m55209a(3, EnumC16131ae.MOBILE_SUPL);
        m55209a(6, EnumC16131ae.WIMAX);
        if (AndroidUtils.isApiAchieved(21)) {
            m55209a(17, EnumC16131ae.VPN);
        }
    }
}
