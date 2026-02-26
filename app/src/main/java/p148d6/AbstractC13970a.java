package p148d6;

import java.util.concurrent.atomic.AtomicBoolean;
import p322j5.C17433b;

/* renamed from: d6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC13970a {

    /* renamed from: a */
    public static AtomicBoolean f41451a = new AtomicBoolean(false);

    /* renamed from: a */
    public static synchronized void m49473a() {
        if (f41451a.compareAndSet(false, true)) {
            C17433b.m56968f().m56971i();
        }
    }
}
