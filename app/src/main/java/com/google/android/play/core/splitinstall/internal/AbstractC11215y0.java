package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import q20.InterfaceC20351a;

/* renamed from: com.google.android.play.core.splitinstall.internal.y0 */
/* loaded from: classes.dex */
public abstract class AbstractC11215y0 {

    /* renamed from: a */
    public final C11166a1 f34898a;

    /* renamed from: b */
    public final IntentFilter f34899b;

    /* renamed from: c */
    public final Context f34900c;

    /* renamed from: d */
    public final Set f34901d = new HashSet();

    /* renamed from: e */
    public C11213x0 f34902e = null;

    /* renamed from: f */
    public volatile boolean f34903f = false;

    public AbstractC11215y0(C11166a1 c11166a1, IntentFilter intentFilter, Context context) {
        this.f34898a = c11166a1;
        this.f34899b = intentFilter;
        this.f34900c = AbstractC11183i0.m40484a(context);
    }

    /* renamed from: a */
    public abstract void mo40524a(Context context, Intent intent);

    /* renamed from: b */
    public final synchronized void m40525b(InterfaceC20351a interfaceC20351a) {
        this.f34898a.m40447c("registerListener", new Object[0]);
        AbstractC11191m0.m40490a(interfaceC20351a, "Registered Play Core listener should not be null.");
        this.f34901d.add(interfaceC20351a);
        m40528e();
    }

    /* renamed from: c */
    public final synchronized void m40526c(boolean z11) {
        this.f34903f = true;
        m40528e();
    }

    /* renamed from: d */
    public final synchronized void m40527d(Object obj) {
        Iterator it = new HashSet(this.f34901d).iterator();
        while (it.hasNext()) {
            ((InterfaceC20351a) it.next()).mo16903a(obj);
        }
    }

    /* renamed from: e */
    public final void m40528e() {
        C11213x0 c11213x0;
        if ((this.f34903f || !this.f34901d.isEmpty()) && this.f34902e == null) {
            C11213x0 c11213x02 = new C11213x0(this, null);
            this.f34902e = c11213x02;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f34900c.registerReceiver(c11213x02, this.f34899b, 2);
            } else {
                this.f34900c.registerReceiver(c11213x02, this.f34899b);
            }
        }
        if (this.f34903f || !this.f34901d.isEmpty() || (c11213x0 = this.f34902e) == null) {
            return;
        }
        this.f34900c.unregisterReceiver(c11213x0);
        this.f34902e = null;
    }
}
