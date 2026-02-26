package p315j$.util.stream;

import java.util.concurrent.atomic.AtomicLong;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.C3 */
/* loaded from: classes2.dex */
public abstract class AbstractC17114C3 {

    /* renamed from: a */
    public final Spliterator f49911a;

    /* renamed from: b */
    public final boolean f49912b;

    /* renamed from: c */
    public final int f49913c;

    /* renamed from: d */
    public final long f49914d;

    /* renamed from: e */
    public final AtomicLong f49915e;

    /* renamed from: b */
    public abstract Spliterator mo56347b(Spliterator spliterator);

    public AbstractC17114C3(Spliterator spliterator, long j11, long j12) {
        this.f49911a = spliterator;
        this.f49912b = j12 < 0;
        this.f49914d = j12 >= 0 ? j12 : 0L;
        this.f49913c = 128;
        this.f49915e = new AtomicLong(j12 >= 0 ? j11 + j12 : j11);
    }

    public AbstractC17114C3(Spliterator spliterator, AbstractC17114C3 abstractC17114C3) {
        this.f49911a = spliterator;
        this.f49912b = abstractC17114C3.f49912b;
        this.f49915e = abstractC17114C3.f49915e;
        this.f49914d = abstractC17114C3.f49914d;
        this.f49913c = abstractC17114C3.f49913c;
    }

    /* renamed from: a */
    public final long m56357a(long j11) {
        long j12;
        boolean z11;
        long jMin;
        do {
            j12 = this.f49915e.get();
            z11 = this.f49912b;
            if (j12 != 0) {
                jMin = Math.min(j12, j11);
                if (jMin <= 0) {
                    break;
                }
            } else {
                if (z11) {
                    return j11;
                }
                return 0L;
            }
        } while (!this.f49915e.compareAndSet(j12, j12 - jMin));
        if (z11) {
            return Math.max(j11 - jMin, 0L);
        }
        long j13 = this.f49914d;
        return j12 > j13 ? Math.max(jMin - (j12 - j13), 0L) : jMin;
    }

    /* renamed from: f */
    public final EnumC17109B3 m56358f() {
        if (this.f49915e.get() > 0) {
            return EnumC17109B3.MAYBE_MORE;
        }
        return this.f49912b ? EnumC17109B3.UNLIMITED : EnumC17109B3.NO_MORE;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final Spliterator m74308trySplit() {
        Spliterator spliteratorTrySplit;
        if (this.f49915e.get() == 0 || (spliteratorTrySplit = this.f49911a.trySplit()) == null) {
            return null;
        }
        return mo56347b(spliteratorTrySplit);
    }

    public final long estimateSize() {
        return this.f49911a.estimateSize();
    }

    public final int characteristics() {
        return this.f49911a.characteristics() & (-16465);
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC17033K m74307trySplit() {
        return (InterfaceC17033K) m74308trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC17027E m74305trySplit() {
        return (InterfaceC17027E) m74308trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC17030H m74306trySplit() {
        return (InterfaceC17030H) m74308trySplit();
    }

    public /* bridge */ /* synthetic */ InterfaceC17024B trySplit() {
        return (InterfaceC17024B) m74308trySplit();
    }
}
