package okio;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.i */
/* loaded from: classes6.dex */
public abstract class AbstractC19789i implements Closeable {

    /* renamed from: a */
    public final boolean f58471a;

    /* renamed from: b */
    public boolean f58472b;

    /* renamed from: c */
    public int f58473c;

    /* renamed from: d */
    public final ReentrantLock f58474d = AbstractC19808n0.m63987b();

    /* renamed from: okio.i$a */
    public static final class a implements InterfaceC19790i0 {

        /* renamed from: a */
        public final AbstractC19789i f58475a;

        /* renamed from: b */
        public long f58476b;

        /* renamed from: c */
        public boolean f58477c;

        public a(AbstractC19789i fileHandle, long j11) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.f58475a = fileHandle;
            this.f58476b = j11;
        }

        @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f58477c) {
                return;
            }
            this.f58477c = true;
            ReentrantLock reentrantLockM63867h = this.f58475a.m63867h();
            reentrantLockM63867h.lock();
            try {
                AbstractC19789i abstractC19789i = this.f58475a;
                abstractC19789i.f58473c--;
                if (this.f58475a.f58473c == 0 && this.f58475a.f58472b) {
                    Unit unit = Unit.INSTANCE;
                    reentrantLockM63867h.unlock();
                    this.f58475a.mo63868i();
                }
            } finally {
                reentrantLockM63867h.unlock();
            }
        }

        @Override // okio.InterfaceC19790i0, java.io.Flushable
        public void flush() {
            if (this.f58477c) {
                throw new IllegalStateException("closed");
            }
            this.f58475a.mo63869j();
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: l0 */
        public void mo16242l0(C19781e source, long j11) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f58477c) {
                throw new IllegalStateException("closed");
            }
            this.f58475a.m63866I(this.f58476b, source, j11);
            this.f58476b += j11;
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: o */
        public C19804l0 mo60811o() {
            return C19804l0.f58522e;
        }
    }

    /* renamed from: okio.i$b */
    public static final class b implements InterfaceC19802k0 {

        /* renamed from: a */
        public final AbstractC19789i f58478a;

        /* renamed from: b */
        public long f58479b;

        /* renamed from: c */
        public boolean f58480c;

        public b(AbstractC19789i fileHandle, long j11) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.f58478a = fileHandle;
            this.f58479b = j11;
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.f58480c) {
                throw new IllegalStateException("closed");
            }
            long jM63873s = this.f58478a.m63873s(this.f58479b, sink, j11);
            if (jM63873s != -1) {
                this.f58479b += jM63873s;
            }
            return jM63873s;
        }

        @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f58480c) {
                return;
            }
            this.f58480c = true;
            ReentrantLock reentrantLockM63867h = this.f58478a.m63867h();
            reentrantLockM63867h.lock();
            try {
                AbstractC19789i abstractC19789i = this.f58478a;
                abstractC19789i.f58473c--;
                if (this.f58478a.f58473c == 0 && this.f58478a.f58472b) {
                    Unit unit = Unit.INSTANCE;
                    reentrantLockM63867h.unlock();
                    this.f58478a.mo63868i();
                }
            } finally {
                reentrantLockM63867h.unlock();
            }
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: o */
        public C19804l0 mo60810o() {
            return C19804l0.f58522e;
        }
    }

    public AbstractC19789i(boolean z11) {
        this.f58471a = z11;
    }

    /* renamed from: E */
    public static /* synthetic */ InterfaceC19790i0 m63859E(AbstractC19789i abstractC19789i, long j11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i11 & 1) != 0) {
            j11 = 0;
        }
        return abstractC19789i.m63874t(j11);
    }

    /* renamed from: G */
    public final InterfaceC19802k0 m63865G(long j11) {
        ReentrantLock reentrantLock = this.f58474d;
        reentrantLock.lock();
        try {
            if (this.f58472b) {
                throw new IllegalStateException("closed");
            }
            this.f58473c++;
            reentrantLock.unlock();
            return new b(this, j11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: I */
    public final void m63866I(long j11, C19781e c19781e, long j12) {
        AbstractC19775b.m63719b(c19781e.size(), 0L, j12);
        long j13 = j11 + j12;
        long j14 = j11;
        while (j14 < j13) {
            C19786g0 c19786g0 = c19781e.f58437a;
            Intrinsics.checkNotNull(c19786g0);
            int iMin = (int) Math.min(j13 - j14, c19786g0.f58458c - c19786g0.f58457b);
            mo63872n(j14, c19786g0.f58456a, c19786g0.f58457b, iMin);
            c19786g0.f58457b += iMin;
            long j15 = iMin;
            j14 += j15;
            c19781e.m63821i0(c19781e.size() - j15);
            if (c19786g0.f58457b == c19786g0.f58458c) {
                c19781e.f58437a = c19786g0.m63849b();
                C19788h0.m63856b(c19786g0);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f58474d;
        reentrantLock.lock();
        try {
            if (this.f58472b) {
                return;
            }
            this.f58472b = true;
            if (this.f58473c != 0) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            mo63868i();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void flush() {
        if (!this.f58471a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f58474d;
        reentrantLock.lock();
        try {
            if (this.f58472b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            mo63869j();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: h */
    public final ReentrantLock m63867h() {
        return this.f58474d;
    }

    /* renamed from: i */
    public abstract void mo63868i();

    /* renamed from: j */
    public abstract void mo63869j();

    /* renamed from: k */
    public abstract int mo63870k(long j11, byte[] bArr, int i11, int i12);

    /* renamed from: m */
    public abstract long mo63871m();

    /* renamed from: n */
    public abstract void mo63872n(long j11, byte[] bArr, int i11, int i12);

    /* renamed from: s */
    public final long m63873s(long j11, C19781e c19781e, long j12) {
        if (j12 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j12).toString());
        }
        long j13 = j12 + j11;
        long j14 = j11;
        while (true) {
            if (j14 >= j13) {
                break;
            }
            C19786g0 c19786g0M63833s0 = c19781e.m63833s0(1);
            int iMo63870k = mo63870k(j14, c19786g0M63833s0.f58456a, c19786g0M63833s0.f58458c, (int) Math.min(j13 - j14, 8192 - r7));
            if (iMo63870k == -1) {
                if (c19786g0M63833s0.f58457b == c19786g0M63833s0.f58458c) {
                    c19781e.f58437a = c19786g0M63833s0.m63849b();
                    C19788h0.m63856b(c19786g0M63833s0);
                }
                if (j11 == j14) {
                    return -1L;
                }
            } else {
                c19786g0M63833s0.f58458c += iMo63870k;
                long j15 = iMo63870k;
                j14 += j15;
                c19781e.m63821i0(c19781e.size() + j15);
            }
        }
        return j14 - j11;
    }

    public final long size() {
        ReentrantLock reentrantLock = this.f58474d;
        reentrantLock.lock();
        try {
            if (this.f58472b) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return mo63871m();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: t */
    public final InterfaceC19790i0 m63874t(long j11) {
        if (!this.f58471a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f58474d;
        reentrantLock.lock();
        try {
            if (this.f58472b) {
                throw new IllegalStateException("closed");
            }
            this.f58473c++;
            reentrantLock.unlock();
            return new a(this, j11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
