package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.Queue;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.c */
/* loaded from: classes.dex */
public abstract class AbstractC8338c {

    /* renamed from: a */
    public final Queue f25703a = AbstractC21946l.m70061g(20);

    /* renamed from: a */
    public abstract InterfaceC8347l mo31451a();

    /* renamed from: b */
    public InterfaceC8347l m31452b() {
        InterfaceC8347l interfaceC8347l = (InterfaceC8347l) this.f25703a.poll();
        return interfaceC8347l == null ? mo31451a() : interfaceC8347l;
    }

    /* renamed from: c */
    public void m31453c(InterfaceC8347l interfaceC8347l) {
        if (this.f25703a.size() < 20) {
            this.f25703a.offer(interfaceC8347l);
        }
    }
}
