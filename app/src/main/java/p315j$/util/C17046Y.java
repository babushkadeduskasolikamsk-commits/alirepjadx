package p315j$.util;

import com.p125uc.webview.export.extension.UCExtension;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.Y */
/* loaded from: classes2.dex */
public class C17046Y implements Spliterator {

    /* renamed from: a */
    public final Collection f49759a;

    /* renamed from: b */
    public Iterator f49760b;

    /* renamed from: c */
    public final int f49761c;

    /* renamed from: d */
    public long f49762d;

    /* renamed from: e */
    public int f49763e;

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    public C17046Y(Collection collection, int i11) {
        this.f49759a = collection;
        this.f49760b = null;
        this.f49761c = (i11 & 4096) == 0 ? i11 | 16448 : i11;
    }

    public C17046Y(Iterator it, int i11) {
        this.f49759a = null;
        this.f49760b = it;
        this.f49762d = LongCompanionObject.MAX_VALUE;
        this.f49761c = i11 & (-16449);
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        long size;
        Iterator it = this.f49760b;
        if (it == null) {
            it = this.f49759a.iterator();
            this.f49760b = it;
            size = this.f49759a.size();
            this.f49762d = size;
        } else {
            size = this.f49762d;
        }
        if (size <= 1 || !it.hasNext()) {
            return null;
        }
        int i11 = this.f49763e + 1024;
        if (i11 > size) {
            i11 = (int) size;
        }
        if (i11 > 33554432) {
            i11 = UCExtension.EXTEND_INPUT_TYPE_IDCARD;
        }
        Object[] objArr = new Object[i11];
        int i12 = 0;
        do {
            objArr[i12] = it.next();
            i12++;
            if (i12 >= i11) {
                break;
            }
        } while (it.hasNext());
        this.f49763e = i12;
        long j11 = this.f49762d;
        if (j11 != LongCompanionObject.MAX_VALUE) {
            this.f49762d = j11 - i12;
        }
        return new C17039Q(objArr, 0, i12, this.f49761c);
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        Iterator it = this.f49760b;
        if (it == null) {
            it = this.f49759a.iterator();
            this.f49760b = it;
            this.f49762d = this.f49759a.size();
        }
        if (it instanceof InterfaceC17090j) {
            ((InterfaceC17090j) it).forEachRemaining(consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        if (this.f49760b == null) {
            this.f49760b = this.f49759a.iterator();
            this.f49762d = this.f49759a.size();
        }
        if (!this.f49760b.hasNext()) {
            return false;
        }
        consumer.accept(this.f49760b.next());
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        if (this.f49760b == null) {
            this.f49760b = this.f49759a.iterator();
            long size = this.f49759a.size();
            this.f49762d = size;
            return size;
        }
        return this.f49762d;
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return this.f49761c;
    }

    @Override // p315j$.util.Spliterator
    public Comparator getComparator() {
        if (AbstractC16906a.m55961r(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
