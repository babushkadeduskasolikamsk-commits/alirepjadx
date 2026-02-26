package kotlinx.coroutines.channels;

import ja0.AbstractC17479a;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.AbstractC18430z;

/* renamed from: kotlinx.coroutines.channels.k */
/* loaded from: classes3.dex */
public final class C18214k extends AbstractC18430z {

    /* renamed from: e */
    public final BufferedChannel f53369e;

    /* renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f53370f;

    public C18214k(long j11, C18214k c18214k, BufferedChannel bufferedChannel, int i11) {
        super(j11, c18214k, i11);
        this.f53369e = bufferedChannel;
        this.f53370f = new AtomicReferenceArray(BufferedChannelKt.f53333b * 2);
    }

    /* renamed from: A */
    public final Object m58560A(int i11) {
        return m58573z().get(i11 * 2);
    }

    /* renamed from: B */
    public final Object m58561B(int i11) {
        return m58573z().get((i11 * 2) + 1);
    }

    /* renamed from: C */
    public final void m58562C(int i11, boolean z11) {
        if (z11) {
            m58572y().m58385D1((this.f53653c * BufferedChannelKt.f53333b) + i11);
        }
        m59111t();
    }

    /* renamed from: D */
    public final Object m58563D(int i11) {
        Object objM58560A = m58560A(i11);
        m58570w(i11);
        return objM58560A;
    }

    /* renamed from: E */
    public final void m58564E(int i11, Object obj) {
        m58573z().set(i11 * 2, obj);
    }

    /* renamed from: F */
    public final void m58565F(int i11, Object obj) {
        m58573z().set((i11 * 2) + 1, obj);
    }

    /* renamed from: G */
    public final void m58566G(int i11, Object obj) {
        m58564E(i11, obj);
    }

    @Override // kotlinx.coroutines.internal.AbstractC18430z
    /* renamed from: r */
    public int mo58567r() {
        return BufferedChannelKt.f53333b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        m58570w(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0067, code lost:
    
        r4 = m58572y().f53327b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        if (r4 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
    
        kotlinx.coroutines.internal.AbstractC18426v.m59102a(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // kotlinx.coroutines.internal.AbstractC18430z
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo58568s(int r4, java.lang.Throwable r5, kotlin.coroutines.CoroutineContext r6) {
        /*
            r3 = this;
            int r5 = kotlinx.coroutines.channels.BufferedChannelKt.f53333b
            if (r4 < r5) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r4 = r4 - r5
        La:
            java.lang.Object r5 = r3.m58560A(r4)
        Le:
            java.lang.Object r1 = r3.m58561B(r4)
            boolean r2 = r1 instanceof kotlinx.coroutines.InterfaceC18190a3
            if (r2 != 0) goto L73
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.C18222s
            if (r2 == 0) goto L1b
            goto L73
        L1b:
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.m58482j()
            if (r1 == r2) goto L62
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.m58481i()
            if (r1 != r2) goto L28
            goto L62
        L28:
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.m58488p()
            if (r1 == r2) goto Le
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.m58489q()
            if (r1 != r2) goto L35
            goto Le
        L35:
            kotlinx.coroutines.internal.c0 r4 = kotlinx.coroutines.channels.BufferedChannelKt.m58478f()
            if (r1 == r4) goto L99
            kotlinx.coroutines.internal.c0 r4 = kotlinx.coroutines.channels.BufferedChannelKt.f53335d
            if (r1 != r4) goto L40
            goto L99
        L40:
            kotlinx.coroutines.internal.c0 r4 = kotlinx.coroutines.channels.BufferedChannelKt.m58498z()
            if (r1 != r4) goto L47
            goto L99
        L47:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "unexpected state: "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L62:
            r3.m58570w(r4)
            if (r0 == 0) goto L99
            kotlinx.coroutines.channels.BufferedChannel r4 = r3.m58572y()
            kotlin.jvm.functions.Function1 r4 = r4.f53327b
            if (r4 == 0) goto L99
            kotlinx.coroutines.internal.AbstractC18426v.m59102a(r4, r5, r6)
            return
        L73:
            if (r0 == 0) goto L7a
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.m58482j()
            goto L7e
        L7a:
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.m58481i()
        L7e:
            boolean r1 = r3.m58569v(r4, r1, r2)
            if (r1 == 0) goto Le
            r3.m58570w(r4)
            r1 = r0 ^ 1
            r3.m58562C(r4, r1)
            if (r0 == 0) goto L99
            kotlinx.coroutines.channels.BufferedChannel r4 = r3.m58572y()
            kotlin.jvm.functions.Function1 r4 = r4.f53327b
            if (r4 == 0) goto L99
            kotlinx.coroutines.internal.AbstractC18426v.m59102a(r4, r5, r6)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.C18214k.mo58568s(int, java.lang.Throwable, kotlin.coroutines.CoroutineContext):void");
    }

    /* renamed from: v */
    public final boolean m58569v(int i11, Object obj, Object obj2) {
        return AbstractC17479a.m57122a(m58573z(), (i11 * 2) + 1, obj, obj2);
    }

    /* renamed from: w */
    public final void m58570w(int i11) {
        m58564E(i11, null);
    }

    /* renamed from: x */
    public final Object m58571x(int i11, Object obj) {
        return m58573z().getAndSet((i11 * 2) + 1, obj);
    }

    /* renamed from: y */
    public final BufferedChannel m58572y() {
        BufferedChannel bufferedChannel = this.f53369e;
        Intrinsics.checkNotNull(bufferedChannel);
        return bufferedChannel;
    }

    /* renamed from: z */
    public final /* synthetic */ AtomicReferenceArray m58573z() {
        return this.f53370f;
    }
}
