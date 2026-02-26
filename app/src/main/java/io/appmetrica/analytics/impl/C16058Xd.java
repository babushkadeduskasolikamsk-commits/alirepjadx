package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.AndroidUtils;

/* renamed from: io.appmetrica.analytics.impl.Xd */
/* loaded from: classes6.dex */
public final class C16058Xd extends C16480oc {
    public C16058Xd() {
        super(EnumC16131ae.UNDEFINED);
        m55209a(1, EnumC16131ae.WIFI);
        m55209a(0, EnumC16131ae.CELL);
        m55209a(3, EnumC16131ae.ETHERNET);
        m55209a(2, EnumC16131ae.BLUETOOTH);
        m55209a(4, EnumC16131ae.VPN);
        if (AndroidUtils.isApiAchieved(27)) {
            m55209a(6, EnumC16131ae.LOWPAN);
        }
        if (AndroidUtils.isApiAchieved(26)) {
            m55209a(5, EnumC16131ae.WIFI_AWARE);
        }
    }
}
