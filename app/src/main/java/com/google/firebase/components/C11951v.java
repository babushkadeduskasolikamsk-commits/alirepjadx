package com.google.firebase.components;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import k40.InterfaceC17676b;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.firebase.components.v */
/* loaded from: classes.dex */
public class C11951v implements InterfaceC17676b {

    /* renamed from: b */
    public volatile Set f36121b = null;

    /* renamed from: a */
    public volatile Set f36120a = Collections.newSetFromMap(new ConcurrentHashMap());

    public C11951v(Collection collection) {
        this.f36120a.addAll(collection);
    }

    /* renamed from: b */
    public static C11951v m43061b(Collection collection) {
        return new C11951v((Set) collection);
    }

    /* renamed from: a */
    public synchronized void m43062a(InterfaceC17676b interfaceC17676b) {
        try {
            if (this.f36121b == null) {
                this.f36120a.add(interfaceC17676b);
            } else {
                this.f36121b.add(interfaceC17676b.get());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // k40.InterfaceC17676b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f36121b == null) {
            synchronized (this) {
                try {
                    if (this.f36121b == null) {
                        this.f36121b = Collections.newSetFromMap(new ConcurrentHashMap());
                        m43064d();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f36121b);
    }

    /* renamed from: d */
    public final synchronized void m43064d() {
        try {
            Iterator it = this.f36120a.iterator();
            while (it.hasNext()) {
                this.f36121b.add(((InterfaceC17676b) it.next()).get());
            }
            this.f36120a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
