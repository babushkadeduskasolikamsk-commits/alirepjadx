package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.common.util.concurrent.c */
/* loaded from: classes5.dex */
public abstract class AbstractC11757c extends AbstractFuture.AbstractC11738i {

    /* renamed from: j */
    public static final b f35739j;

    /* renamed from: k */
    public static final Logger f35740k = Logger.getLogger(AbstractC11757c.class.getName());

    /* renamed from: h */
    public volatile Set f35741h;

    /* renamed from: i */
    public volatile int f35742i;

    /* renamed from: com.google.common.util.concurrent.c$b */
    public static abstract class b {
        public b() {
        }
    }

    /* renamed from: com.google.common.util.concurrent.c$c */
    public static final class c extends b {

        /* renamed from: a */
        public final AtomicReferenceFieldUpdater f35743a;

        /* renamed from: b */
        public final AtomicIntegerFieldUpdater f35744b;

        public c(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f35743a = atomicReferenceFieldUpdater;
            this.f35744b = atomicIntegerFieldUpdater;
        }
    }

    /* renamed from: com.google.common.util.concurrent.c$d */
    public static final class d extends b {
        public d() {
            super();
        }
    }

    static {
        b dVar;
        Throwable th2 = null;
        byte b11 = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(AbstractC11757c.class, Set.class, "h"), AtomicIntegerFieldUpdater.newUpdater(AbstractC11757c.class, "i"));
        } catch (Throwable th3) {
            dVar = new d();
            th2 = th3;
        }
        f35739j = dVar;
        if (th2 != null) {
            f35740k.log(Level.SEVERE, "SafeAtomicHelper is broken!", th2);
        }
    }
}
