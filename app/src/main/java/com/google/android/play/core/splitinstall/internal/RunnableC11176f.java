package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import t20.InterfaceC21721z;

/* renamed from: com.google.android.play.core.splitinstall.internal.f */
/* loaded from: classes5.dex */
public final class RunnableC11176f implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ List f34866a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC21721z f34867b;

    /* renamed from: c */
    public final /* synthetic */ C11178g f34868c;

    public RunnableC11176f(C11178g c11178g, List list, InterfaceC21721z interfaceC21721z) {
        this.f34868c = c11178g;
        this.f34866a = list;
        this.f34867b = interfaceC21721z;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            if (this.f34868c.f34871c.m40481b(this.f34866a)) {
                C11178g.m40462d(this.f34868c, this.f34867b);
            } else {
                C11178g.m40461c(this.f34868c, this.f34866a, this.f34867b);
            }
        } catch (Exception e11) {
            Log.e("SplitCompat", "Error checking verified files.", e11);
            this.f34867b.mo69508a(-11);
        }
    }
}
