package okio;

import java.io.RandomAccessFile;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.t */
/* loaded from: classes6.dex */
public final class C19814t extends AbstractC19789i {

    /* renamed from: e */
    public final RandomAccessFile f58551e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19814t(boolean z11, RandomAccessFile randomAccessFile) {
        super(z11);
        Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        this.f58551e = randomAccessFile;
    }

    @Override // okio.AbstractC19789i
    /* renamed from: i */
    public synchronized void mo63868i() {
        this.f58551e.close();
    }

    @Override // okio.AbstractC19789i
    /* renamed from: j */
    public synchronized void mo63869j() {
        this.f58551e.getFD().sync();
    }

    @Override // okio.AbstractC19789i
    /* renamed from: k */
    public synchronized int mo63870k(long j11, byte[] array, int i11, int i12) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f58551e.seek(j11);
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                break;
            }
            int i14 = this.f58551e.read(array, i11, i12 - i13);
            if (i14 != -1) {
                i13 += i14;
            } else if (i13 == 0) {
                return -1;
            }
        }
        return i13;
    }

    @Override // okio.AbstractC19789i
    /* renamed from: m */
    public synchronized long mo63871m() {
        return this.f58551e.length();
    }

    @Override // okio.AbstractC19789i
    /* renamed from: n */
    public synchronized void mo63872n(long j11, byte[] array, int i11, int i12) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f58551e.seek(j11);
        this.f58551e.write(array, i11, i12);
    }
}
