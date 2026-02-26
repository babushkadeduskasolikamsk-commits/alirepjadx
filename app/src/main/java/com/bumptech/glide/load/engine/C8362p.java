package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;
import p197ev.InterfaceC14298b;

/* renamed from: com.bumptech.glide.load.engine.p */
/* loaded from: classes.dex */
public final class C8362p {

    /* renamed from: a */
    public final Map f25850a = new HashMap();

    /* renamed from: b */
    public final Map f25851b = new HashMap();

    /* renamed from: a */
    public C8356j m31594a(InterfaceC14298b interfaceC14298b, boolean z11) {
        return (C8356j) m31595b(z11).get(interfaceC14298b);
    }

    /* renamed from: b */
    public final Map m31595b(boolean z11) {
        return z11 ? this.f25851b : this.f25850a;
    }

    /* renamed from: c */
    public void m31596c(InterfaceC14298b interfaceC14298b, C8356j c8356j) {
        m31595b(c8356j.m31577p()).put(interfaceC14298b, c8356j);
    }

    /* renamed from: d */
    public void m31597d(InterfaceC14298b interfaceC14298b, C8356j c8356j) {
        Map mapM31595b = m31595b(c8356j.m31577p());
        if (c8356j.equals(mapM31595b.get(interfaceC14298b))) {
            mapM31595b.remove(interfaceC14298b);
        }
    }
}
