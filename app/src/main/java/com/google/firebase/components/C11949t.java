package com.google.firebase.components;

import android.support.v4.media.AbstractC0272a;
import h40.AbstractC15040a;
import h40.InterfaceC15041b;
import h40.InterfaceC15042c;
import h40.InterfaceC15043d;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.firebase.components.t */
/* loaded from: classes.dex */
public class C11949t implements InterfaceC15043d, InterfaceC15042c {

    /* renamed from: a */
    public final Map f36114a = new HashMap();

    /* renamed from: b */
    public Queue f36115b = new ArrayDeque();

    /* renamed from: c */
    public final Executor f36116c;

    public C11949t(Executor executor) {
        this.f36116c = executor;
    }

    @Override // h40.InterfaceC15043d
    /* renamed from: a */
    public void mo43055a(Class cls, InterfaceC15041b interfaceC15041b) {
        mo43056b(cls, this.f36116c, interfaceC15041b);
    }

    @Override // h40.InterfaceC15043d
    /* renamed from: b */
    public synchronized void mo43056b(Class cls, Executor executor, InterfaceC15041b interfaceC15041b) {
        try {
            AbstractC11929a0.m42956b(cls);
            AbstractC11929a0.m42956b(interfaceC15041b);
            AbstractC11929a0.m42956b(executor);
            if (!this.f36114a.containsKey(cls)) {
                this.f36114a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f36114a.get(cls)).put(interfaceC15041b, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // h40.InterfaceC15043d
    /* renamed from: c */
    public synchronized void mo43057c(Class cls, InterfaceC15041b interfaceC15041b) {
        AbstractC11929a0.m42956b(cls);
        AbstractC11929a0.m42956b(interfaceC15041b);
        if (this.f36114a.containsKey(cls)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f36114a.get(cls);
            concurrentHashMap.remove(interfaceC15041b);
            if (concurrentHashMap.isEmpty()) {
                this.f36114a.remove(cls);
            }
        }
    }

    /* renamed from: e */
    public void m43058e() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f36115b;
                if (queue != null) {
                    this.f36115b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                m43060g(null);
            }
        }
    }

    /* renamed from: f */
    public final synchronized Set m43059f(AbstractC15040a abstractC15040a) {
        throw null;
    }

    /* renamed from: g */
    public void m43060g(final AbstractC15040a abstractC15040a) {
        AbstractC11929a0.m42956b(abstractC15040a);
        synchronized (this) {
            try {
                Queue queue = this.f36115b;
                if (queue != null) {
                    queue.add(abstractC15040a);
                    return;
                }
                for (final Map.Entry entry : m43059f(abstractC15040a)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, abstractC15040a) { // from class: com.google.firebase.components.s

                        /* renamed from: a */
                        public final /* synthetic */ Map.Entry f36113a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((InterfaceC15041b) this.f36113a.getKey()).mo43670a(null);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
