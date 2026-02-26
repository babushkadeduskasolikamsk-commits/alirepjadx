package mtopsdk.mtop.util;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: mtopsdk.mtop.util.f */
/* loaded from: classes3.dex */
public abstract class AbstractC19232f {

    /* renamed from: a */
    public static final AtomicLong f56285a = new AtomicLong();

    /* renamed from: a */
    public static String m61707a() {
        return "r_" + f56285a.incrementAndGet();
    }
}
