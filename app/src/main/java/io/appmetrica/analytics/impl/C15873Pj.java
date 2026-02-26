package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt;

/* renamed from: io.appmetrica.analytics.impl.Pj */
/* loaded from: classes6.dex */
public final class C15873Pj {

    /* renamed from: a */
    public final C15968Tj f46689a;

    /* renamed from: b */
    public final Map f46690b;

    public C15873Pj(Context context, C16173c5 c16173c5) {
        String strM54652a = c16173c5.m54652a();
        if (strM54652a != null) {
            AbstractC16391kn.m55068a(strM54652a);
        }
        C15968Tj c15968Tj = new C15968Tj(context, c16173c5);
        this.f46689a = c15968Tj;
        this.f46690b = MapsKt.toMutableMap(c15968Tj.m54298a());
    }
}
