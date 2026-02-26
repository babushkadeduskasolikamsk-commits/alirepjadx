package fi0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import p030b2.AbstractC3269r;

/* renamed from: fi0.a */
/* loaded from: classes6.dex */
public final class C14502a {

    /* renamed from: h */
    public static final a f42867h = new a(null);

    /* renamed from: a */
    public final long f42868a;

    /* renamed from: b */
    public final long f42869b;

    /* renamed from: c */
    public final long f42870c;

    /* renamed from: d */
    public final long f42871d;

    /* renamed from: e */
    public final Function0 f42872e;

    /* renamed from: f */
    public final Handler f42873f;

    /* renamed from: g */
    public final AtomicReference f42874g;

    /* renamed from: fi0.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: fi0.a$b */
    public static final class b {

        /* renamed from: c */
        public static final a f42875c = new a(null);

        /* renamed from: d */
        public static final b f42876d = new b(LongCompanionObject.MAX_VALUE, 0);

        /* renamed from: a */
        public final long f42877a;

        /* renamed from: b */
        public final int f42878b;

        /* renamed from: fi0.a$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final b m51045a() {
                return b.f42876d;
            }

            public a() {
            }
        }

        public b(long j11, int i11) {
            this.f42877a = j11;
            this.f42878b = i11;
        }

        /* renamed from: b */
        public final int m51043b() {
            return this.f42878b;
        }

        /* renamed from: c */
        public final long m51044c() {
            return this.f42877a;
        }
    }

    /* renamed from: fi0.a$c */
    public final class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            C14502a.this.f42874g.set(b.f42875c.m51045a());
            C14502a.this.f42872e.invoke();
            return true;
        }
    }

    public C14502a(Looper looper, long j11, long j12, long j13, long j14, Function0 block) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(block, "block");
        this.f42868a = j11;
        this.f42869b = j12;
        this.f42870c = j13;
        this.f42871d = j14;
        this.f42872e = block;
        if (j11 < 0) {
            throw new IllegalArgumentException("minDelayMillis < 0");
        }
        if (j12 < j11) {
            throw new IllegalArgumentException("maxDelayMillis < minDelayMillis");
        }
        if (j13 < 1) {
            throw new IllegalArgumentException("minAmount < 1");
        }
        if (j14 < j13) {
            throw new IllegalArgumentException("maxAmount < minAmount");
        }
        this.f42873f = new Handler(looper, new c());
        this.f42874g = new AtomicReference(b.f42875c.m51045a());
    }

    /* renamed from: d */
    public static /* synthetic */ void m51040d(C14502a c14502a, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 1;
        }
        c14502a.m51041c(i11);
    }

    /* renamed from: c */
    public final void m51041c(int i11) {
        long jElapsedRealtime;
        b bVar;
        long jM51044c;
        int i12;
        long j11;
        long j12;
        if (i11 < 0) {
            throw new IllegalArgumentException("amount < 0");
        }
        if (i11 == 0) {
            return;
        }
        do {
            jElapsedRealtime = SystemClock.elapsedRealtime();
            bVar = (b) this.f42874g.get();
            int iM51043b = bVar.m51043b();
            jM51044c = bVar.m51044c();
            long j13 = iM51043b;
            long j14 = this.f42871d;
            if (j13 > j14) {
                return;
            }
            i12 = iM51043b + i11;
            if (iM51043b != 0) {
                if (jM51044c < LongCompanionObject.MAX_VALUE) {
                    j11 = jM51044c;
                } else {
                    long j15 = this.f42869b;
                    if (j15 < LongCompanionObject.MAX_VALUE) {
                        j11 = j15 + jElapsedRealtime;
                    }
                    j11 = Long.MAX_VALUE;
                    j12 = Long.MAX_VALUE;
                }
                j12 = Long.MAX_VALUE;
            } else {
                j11 = Long.MAX_VALUE;
                j12 = Long.MAX_VALUE;
            }
            long j16 = i12;
            if (j16 > j14) {
                jM51044c = jElapsedRealtime;
            } else if (j16 >= this.f42870c) {
                jM51044c = Math.min(this.f42868a + jElapsedRealtime, jM51044c);
            }
        } while (!AbstractC3269r.m14909a(this.f42874g, bVar, new b(j11, i12)));
        this.f42873f.removeMessages(0);
        if (jM51044c < j12) {
            this.f42873f.sendEmptyMessageDelayed(0, jM51044c - jElapsedRealtime);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ C14502a(android.os.Looper r13, long r14, long r16, long r18, long r20, kotlin.jvm.functions.Function0 r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r12 = this;
            r0 = r23 & 1
            if (r0 == 0) goto Ld
            android.os.Looper r13 = android.os.Looper.getMainLooper()
            java.lang.String r0 = "getMainLooper()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r0)
        Ld:
            r2 = r13
            r13 = r23 & 4
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r13 == 0) goto L19
            r5 = r0
            goto L1b
        L19:
            r5 = r16
        L1b:
            r13 = r23 & 8
            if (r13 == 0) goto L23
            r3 = 1
            r7 = r3
            goto L25
        L23:
            r7 = r18
        L25:
            r13 = r23 & 16
            if (r13 == 0) goto L2f
            r9 = r0
            r3 = r14
            r11 = r22
            r1 = r12
            goto L35
        L2f:
            r9 = r20
            r1 = r12
            r3 = r14
            r11 = r22
        L35:
            r1.<init>(r2, r3, r5, r7, r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fi0.C14502a.<init>(android.os.Looper, long, long, long, long, kotlin.jvm.functions.Function0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
