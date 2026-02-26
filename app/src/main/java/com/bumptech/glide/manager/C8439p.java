package com.bumptech.glide.manager;

import android.util.Log;
import com.bumptech.glide.request.InterfaceC8445d;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.manager.p */
/* loaded from: classes.dex */
public class C8439p {

    /* renamed from: a */
    public final Set f26013a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public final Set f26014b = new HashSet();

    /* renamed from: c */
    public boolean f26015c;

    /* renamed from: a */
    public boolean m31780a(InterfaceC8445d interfaceC8445d) {
        boolean z11 = true;
        if (interfaceC8445d == null) {
            return true;
        }
        boolean zRemove = this.f26013a.remove(interfaceC8445d);
        if (!this.f26014b.remove(interfaceC8445d) && !zRemove) {
            z11 = false;
        }
        if (z11) {
            interfaceC8445d.clear();
        }
        return z11;
    }

    /* renamed from: b */
    public void m31781b() {
        Iterator it = AbstractC21946l.m70065k(this.f26013a).iterator();
        while (it.hasNext()) {
            m31780a((InterfaceC8445d) it.next());
        }
        this.f26014b.clear();
    }

    /* renamed from: c */
    public void m31782c() {
        this.f26015c = true;
        for (InterfaceC8445d interfaceC8445d : AbstractC21946l.m70065k(this.f26013a)) {
            if (interfaceC8445d.isRunning() || interfaceC8445d.isComplete()) {
                interfaceC8445d.clear();
                this.f26014b.add(interfaceC8445d);
            }
        }
    }

    /* renamed from: d */
    public void m31783d() {
        this.f26015c = true;
        for (InterfaceC8445d interfaceC8445d : AbstractC21946l.m70065k(this.f26013a)) {
            if (interfaceC8445d.isRunning()) {
                interfaceC8445d.pause();
                this.f26014b.add(interfaceC8445d);
            }
        }
    }

    /* renamed from: e */
    public void m31784e() {
        for (InterfaceC8445d interfaceC8445d : AbstractC21946l.m70065k(this.f26013a)) {
            if (!interfaceC8445d.isComplete() && !interfaceC8445d.mo31816e()) {
                interfaceC8445d.clear();
                if (this.f26015c) {
                    this.f26014b.add(interfaceC8445d);
                } else {
                    interfaceC8445d.mo31819h();
                }
            }
        }
    }

    /* renamed from: f */
    public void m31785f() {
        this.f26015c = false;
        for (InterfaceC8445d interfaceC8445d : AbstractC21946l.m70065k(this.f26013a)) {
            if (!interfaceC8445d.isComplete() && !interfaceC8445d.isRunning()) {
                interfaceC8445d.mo31819h();
            }
        }
        this.f26014b.clear();
    }

    /* renamed from: g */
    public void m31786g(InterfaceC8445d interfaceC8445d) {
        this.f26013a.add(interfaceC8445d);
        if (!this.f26015c) {
            interfaceC8445d.mo31819h();
            return;
        }
        interfaceC8445d.clear();
        Log.isLoggable("RequestTracker", 2);
        this.f26014b.add(interfaceC8445d);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f26013a.size() + ", isPaused=" + this.f26015c + "}";
    }
}
