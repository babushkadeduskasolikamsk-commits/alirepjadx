package androidx.collection;

import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: androidx.collection.j0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1396j0 {

    /* renamed from: androidx.collection.j0$a */
    public static final class a extends IntIterator {

        /* renamed from: a */
        public int f4823a;

        /* renamed from: b */
        public final /* synthetic */ C1392h0 f4824b;

        public a(C1392h0 c1392h0) {
            this.f4824b = c1392h0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4823a < this.f4824b.m5538p();
        }

        @Override // kotlin.collections.IntIterator
        public int nextInt() {
            C1392h0 c1392h0 = this.f4824b;
            int i11 = this.f4823a;
            this.f4823a = i11 + 1;
            return c1392h0.m5534l(i11);
        }
    }

    /* renamed from: androidx.collection.j0$b */
    public static final class b implements Iterator, KMappedMarker {

        /* renamed from: a */
        public int f4825a;

        /* renamed from: b */
        public final /* synthetic */ C1392h0 f4826b;

        public b(C1392h0 c1392h0) {
            this.f4826b = c1392h0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4825a < this.f4826b.m5538p();
        }

        @Override // java.util.Iterator
        public Object next() {
            C1392h0 c1392h0 = this.f4826b;
            int i11 = this.f4825a;
            this.f4825a = i11 + 1;
            return c1392h0.m5539q(i11);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: a */
    public static final IntIterator m5551a(C1392h0 c1392h0) {
        Intrinsics.checkNotNullParameter(c1392h0, "<this>");
        return new a(c1392h0);
    }

    /* renamed from: b */
    public static final Iterator m5552b(C1392h0 c1392h0) {
        Intrinsics.checkNotNullParameter(c1392h0, "<this>");
        return new b(c1392h0);
    }
}
