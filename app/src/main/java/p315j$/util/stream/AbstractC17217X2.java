package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.X2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17217X2 implements Spliterator {

    /* renamed from: a */
    public final boolean f50096a;

    /* renamed from: b */
    public final AbstractC17229a f50097b;

    /* renamed from: c */
    public Supplier f50098c;

    /* renamed from: d */
    public Spliterator f50099d;

    /* renamed from: e */
    public InterfaceC17278j2 f50100e;

    /* renamed from: f */
    public BooleanSupplier f50101f;

    /* renamed from: g */
    public long f50102g;

    /* renamed from: h */
    public AbstractC17240c f50103h;

    /* renamed from: i */
    public boolean f50104i;

    /* renamed from: d */
    public abstract void mo56372d();

    /* renamed from: e */
    public abstract AbstractC17217X2 mo56373e(Spliterator spliterator);

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    public AbstractC17217X2(AbstractC17229a abstractC17229a, Supplier supplier, boolean z11) {
        this.f50097b = abstractC17229a;
        this.f50098c = supplier;
        this.f50099d = null;
        this.f50096a = z11;
    }

    public AbstractC17217X2(AbstractC17229a abstractC17229a, Spliterator spliterator, boolean z11) {
        this.f50097b = abstractC17229a;
        this.f50098c = null;
        this.f50099d = spliterator;
        this.f50096a = z11;
    }

    /* renamed from: c */
    public final void m56436c() {
        if (this.f50099d == null) {
            this.f50099d = (Spliterator) this.f50098c.get();
            this.f50098c = null;
        }
    }

    /* renamed from: a */
    public final boolean m56434a() {
        AbstractC17240c abstractC17240c = this.f50103h;
        if (abstractC17240c == null) {
            if (this.f50104i) {
                return false;
            }
            m56436c();
            mo56372d();
            this.f50102g = 0L;
            this.f50100e.mo56346c(this.f50099d.getExactSizeIfKnown());
            return m56435b();
        }
        long j11 = this.f50102g + 1;
        this.f50102g = j11;
        boolean z11 = j11 < abstractC17240c.count();
        if (z11) {
            return z11;
        }
        this.f50102g = 0L;
        this.f50103h.clear();
        return m56435b();
    }

    @Override // p315j$.util.Spliterator
    public Spliterator trySplit() {
        if (!this.f50096a || this.f50103h != null || this.f50104i) {
            return null;
        }
        m56436c();
        Spliterator spliteratorTrySplit = this.f50099d.trySplit();
        if (spliteratorTrySplit == null) {
            return null;
        }
        return mo56373e(spliteratorTrySplit);
    }

    /* renamed from: b */
    public final boolean m56435b() {
        while (this.f50103h.count() == 0) {
            if (this.f50100e.mo56350e() || !this.f50101f.getAsBoolean()) {
                if (this.f50104i) {
                    return false;
                }
                this.f50100e.end();
                this.f50104i = true;
            }
        }
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        m56436c();
        return this.f50099d.estimateSize();
    }

    @Override // p315j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        m56436c();
        if (EnumC17207V2.SIZED.m56428m(this.f50097b.f50123m)) {
            return this.f50099d.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        m56436c();
        int i11 = this.f50097b.f50123m;
        int i12 = i11 & ((~i11) >> 1) & EnumC17207V2.f50069j & EnumC17207V2.f50065f;
        return (i12 & 64) != 0 ? (i12 & (-16449)) | (this.f50099d.characteristics() & 16448) : i12;
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC16906a.m55961r(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    public final String toString() {
        return String.format("%s[%s]", getClass().getName(), this.f50099d);
    }
}
