package com.google.android.gms.common.api;

import b00.C3206t;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.common.api.g */
/* loaded from: classes5.dex */
public abstract class AbstractC8913g {
    /* renamed from: a */
    public static AbstractC8912f m34069a(InterfaceC8914h interfaceC8914h, AbstractC8910d abstractC8910d) {
        AbstractC13910m.m49336m(interfaceC8914h, "Result must not be null");
        AbstractC13910m.m49325b(!interfaceC8914h.getStatus().m34007Q0(), "Status code must not be SUCCESS");
        C8915i c8915i = new C8915i(abstractC8910d, interfaceC8914h);
        c8915i.m34076i(interfaceC8914h);
        return c8915i;
    }

    /* renamed from: b */
    public static AbstractC8912f m34070b(Status status, AbstractC8910d abstractC8910d) {
        AbstractC13910m.m49336m(status, "Result must not be null");
        C3206t c3206t = new C3206t(abstractC8910d);
        c3206t.m34076i(status);
        return c3206t;
    }
}
