package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.z7 */
/* loaded from: classes6.dex */
public final class C16750z7 {

    /* renamed from: a */
    public final InterfaceC15520Ba f48922a;

    /* renamed from: b */
    public String f48923b = "";

    public C16750z7(InterfaceC15520Ba interfaceC15520Ba) {
        this.f48922a = interfaceC15520Ba;
    }

    /* renamed from: a */
    public final void m55612a(String str, boolean z11) {
        if (str != null) {
            if ((str.length() > 0 ? str : null) == null || Intrinsics.areEqual(this.f48923b, str)) {
                return;
            }
            this.f48923b = str;
            this.f48922a.mo53671a(str, z11);
        }
    }
}
