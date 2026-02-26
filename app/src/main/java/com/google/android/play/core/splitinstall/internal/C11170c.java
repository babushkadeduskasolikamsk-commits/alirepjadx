package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.AbstractC0272a;
import i10.C15270j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import t20.C21708p;

/* renamed from: com.google.android.play.core.splitinstall.internal.c */
/* loaded from: classes5.dex */
public final class C11170c {

    /* renamed from: l */
    public static final Map f34854l = new HashMap();

    /* renamed from: a */
    public final Context f34855a;

    /* renamed from: b */
    public final C11166a1 f34856b;

    /* renamed from: g */
    public final Intent f34861g;

    /* renamed from: k */
    public final C21708p f34865k;

    /* renamed from: d */
    public final List f34858d = new ArrayList();

    /* renamed from: e */
    public final Set f34859e = new HashSet();

    /* renamed from: f */
    public final Object f34860f = new Object();

    /* renamed from: i */
    public final IBinder.DeathRecipient f34863i = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.splitinstall.internal.b1
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C11170c.m40453a(this.f34853a);
        }
    };

    /* renamed from: j */
    public final AtomicInteger f34864j = new AtomicInteger(0);

    /* renamed from: c */
    public final String f34857c = "SplitInstallService";

    /* renamed from: h */
    public final WeakReference f34862h = new WeakReference(null);

    public C11170c(Context context, C11166a1 c11166a1, String str, Intent intent, C21708p c21708p, InterfaceC11167b interfaceC11167b) {
        this.f34855a = context;
        this.f34856b = c11166a1;
        this.f34861g = intent;
        this.f34865k = c21708p;
    }

    /* renamed from: a */
    public static /* synthetic */ void m40453a(C11170c c11170c) {
        c11170c.f34856b.m40447c("reportBinderDeath", new Object[0]);
        AbstractC0272a.m854a(c11170c.f34862h.get());
        c11170c.f34856b.m40447c("%s : Binder has died.", c11170c.f34857c);
        Iterator it = c11170c.f34858d.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            c11170c.m40454b();
            throw null;
        }
        c11170c.f34858d.clear();
        synchronized (c11170c.f34860f) {
            c11170c.m40455c();
        }
    }

    /* renamed from: b */
    public final RemoteException m40454b() {
        return new RemoteException(String.valueOf(this.f34857c).concat(" : Binder has died."));
    }

    /* renamed from: c */
    public final void m40455c() {
        Iterator it = this.f34859e.iterator();
        while (it.hasNext()) {
            ((C15270j) it.next()).m53170d(m40454b());
        }
        this.f34859e.clear();
    }
}
