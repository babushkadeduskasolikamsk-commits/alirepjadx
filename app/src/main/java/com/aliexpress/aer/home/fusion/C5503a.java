package com.aliexpress.aer.home.fusion;

import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.aer.home.fusion.HomeFragment;
import kotlin.text.StringsKt;
import p364kf.C17759a;

/* renamed from: com.aliexpress.aer.home.fusion.a */
/* loaded from: classes.dex */
public final class C5503a {

    /* renamed from: a */
    public static final C5503a f18897a = new C5503a();

    /* renamed from: a */
    public final boolean m22206a() {
        return StringsKt.equals$default(C17759a.m57826V(), "test", false, 2, null);
    }

    /* renamed from: b */
    public final MixerArgs.Builder m22207b() {
        String str;
        if (m22206a()) {
            str = "/mobile-layout/" + C5294f.m21552e().m21517b();
        } else {
            str = "/mobile-layout/" + C5294f.m21553f().m21517b();
        }
        MixerArgs.Builder builder = new MixerArgs.Builder(str);
        builder.m20727h(new MixerArgs.Builder.C4989a("Home", true));
        return builder;
    }

    /* renamed from: c */
    public final AbstractC4774e m22208c() {
        return HomeFragment.Companion.m22204b(HomeFragment.INSTANCE, m22207b().m20722b(), false, 2, null);
    }
}
