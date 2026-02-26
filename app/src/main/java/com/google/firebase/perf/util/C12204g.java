package com.google.firebase.perf.util;

import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.perf.util.g */
/* loaded from: classes.dex */
public class C12204g {

    /* renamed from: a */
    public long f36709a;

    /* renamed from: b */
    public long f36710b;

    /* renamed from: c */
    public TimeUnit f36711c;

    /* renamed from: com.google.firebase.perf.util.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36712a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f36712a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36712a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36712a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C12204g(long j11, long j12, TimeUnit timeUnit) {
        this.f36709a = j11;
        this.f36710b = j12;
        this.f36711c = timeUnit;
    }

    /* renamed from: a */
    public double m43883a() {
        int i11 = a.f36712a[this.f36711c.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? this.f36709a / this.f36711c.toSeconds(this.f36710b) : (this.f36709a / this.f36710b) * TimeUnit.SECONDS.toMillis(1L) : (this.f36709a / this.f36710b) * TimeUnit.SECONDS.toMicros(1L) : (this.f36709a / this.f36710b) * TimeUnit.SECONDS.toNanos(1L);
    }
}
