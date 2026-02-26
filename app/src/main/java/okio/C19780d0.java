package okio;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.d0 */
/* loaded from: classes6.dex */
public final class C19780d0 implements InterfaceC19802k0 {

    /* renamed from: a */
    public final InterfaceC19785g f58431a;

    /* renamed from: b */
    public final C19781e f58432b;

    /* renamed from: c */
    public C19786g0 f58433c;

    /* renamed from: d */
    public int f58434d;

    /* renamed from: e */
    public boolean f58435e;

    /* renamed from: f */
    public long f58436f;

    public C19780d0(InterfaceC19785g upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.f58431a = upstream;
        C19781e c19781eMo63815f = upstream.mo63815f();
        this.f58432b = c19781eMo63815f;
        C19786g0 c19786g0 = c19781eMo63815f.f58437a;
        this.f58433c = c19786g0;
        this.f58434d = c19786g0 != null ? c19786g0.f58457b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.f58457b) goto L15;
     */
    @Override // okio.InterfaceC19802k0
    /* renamed from: Q1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo16137Q1(okio.C19781e r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L74
            boolean r3 = r8.f58435e
            if (r3 != 0) goto L6c
            okio.g0 r3 = r8.f58433c
            if (r3 == 0) goto L2b
            okio.e r4 = r8.f58432b
            okio.g0 r4 = r4.f58437a
            if (r3 != r4) goto L23
            int r3 = r8.f58434d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.f58457b
            if (r3 != r4) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            okio.g r0 = r8.f58431a
            long r1 = r8.f58436f
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            okio.g0 r0 = r8.f58433c
            if (r0 != 0) goto L51
            okio.e r0 = r8.f58432b
            okio.g0 r0 = r0.f58437a
            if (r0 == 0) goto L51
            r8.f58433c = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.f58457b
            r8.f58434d = r0
        L51:
            okio.e r0 = r8.f58432b
            long r0 = r0.size()
            long r2 = r8.f58436f
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            okio.e r2 = r8.f58432b
            long r4 = r8.f58436f
            r3 = r9
            r2.m63822j(r3, r4, r6)
            long r9 = r8.f58436f
            long r9 = r9 + r6
            r8.f58436f = r9
            return r6
        L6c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L74:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C19780d0.mo16137Q1(okio.e, long):long");
    }

    @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f58435e = true;
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: o */
    public C19804l0 mo60810o() {
        return this.f58431a.mo60810o();
    }
}
