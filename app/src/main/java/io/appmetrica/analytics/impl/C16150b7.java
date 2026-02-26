package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.b7 */
/* loaded from: classes6.dex */
public final class C16150b7 {

    /* renamed from: a */
    public final InterfaceC15716J6 f47380a;

    /* renamed from: b */
    public final ArrayList f47381b;

    public C16150b7() {
        ArrayList arrayList = new ArrayList();
        this.f47381b = arrayList;
        if (AndroidUtils.isApiAchieved(21)) {
            this.f47380a = new C15841Ob(new C15812N6());
            arrayList.add(new C15841Ob(new C15648Gd()));
        } else {
            this.f47380a = new C16482oe(new C16507pe());
            arrayList.add(new C16482oe(new C15648Gd()));
        }
    }
}
