package androidx.paging;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* renamed from: androidx.paging.o1 */
/* loaded from: classes3.dex */
public abstract class AbstractC2396o1 {

    /* renamed from: a */
    public final int f8577a;

    /* renamed from: b */
    public final int f8578b;

    /* renamed from: c */
    public final int f8579c;

    /* renamed from: d */
    public final int f8580d;

    /* renamed from: androidx.paging.o1$a */
    public static final class a extends AbstractC2396o1 {

        /* renamed from: e */
        public final int f8581e;

        /* renamed from: f */
        public final int f8582f;

        public a(int i11, int i12, int i13, int i14, int i15, int i16) {
            super(i13, i14, i15, i16, null);
            this.f8581e = i11;
            this.f8582f = i12;
        }

        /* renamed from: e */
        public final int m11304e() {
            return this.f8582f;
        }

        @Override // androidx.paging.AbstractC2396o1
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8581e == aVar.f8581e && this.f8582f == aVar.f8582f && m11303d() == aVar.m11303d() && m11302c() == aVar.m11302c() && m11300a() == aVar.m11300a() && m11301b() == aVar.m11301b();
        }

        /* renamed from: f */
        public final int m11305f() {
            return this.f8581e;
        }

        @Override // androidx.paging.AbstractC2396o1
        public int hashCode() {
            return super.hashCode() + this.f8581e + this.f8582f;
        }

        public String toString() {
            return StringsKt.trimMargin$default("ViewportHint.Access(\n            |    pageOffset=" + this.f8581e + ",\n            |    indexInPage=" + this.f8582f + ",\n            |    presentedItemsBefore=" + m11303d() + ",\n            |    presentedItemsAfter=" + m11302c() + ",\n            |    originalPageOffsetFirst=" + m11300a() + ",\n            |    originalPageOffsetLast=" + m11301b() + ",\n            |)", null, 1, null);
        }
    }

    /* renamed from: androidx.paging.o1$b */
    public static final class b extends AbstractC2396o1 {
        public b(int i11, int i12, int i13, int i14) {
            super(i11, i12, i13, i14, null);
        }

        public String toString() {
            return StringsKt.trimMargin$default("ViewportHint.Initial(\n            |    presentedItemsBefore=" + m11303d() + ",\n            |    presentedItemsAfter=" + m11302c() + ",\n            |    originalPageOffsetFirst=" + m11300a() + ",\n            |    originalPageOffsetLast=" + m11301b() + ",\n            |)", null, 1, null);
        }
    }

    public AbstractC2396o1(int i11, int i12, int i13, int i14) {
        this.f8577a = i11;
        this.f8578b = i12;
        this.f8579c = i13;
        this.f8580d = i14;
    }

    /* renamed from: a */
    public final int m11300a() {
        return this.f8579c;
    }

    /* renamed from: b */
    public final int m11301b() {
        return this.f8580d;
    }

    /* renamed from: c */
    public final int m11302c() {
        return this.f8578b;
    }

    /* renamed from: d */
    public final int m11303d() {
        return this.f8577a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC2396o1)) {
            return false;
        }
        AbstractC2396o1 abstractC2396o1 = (AbstractC2396o1) obj;
        return this.f8577a == abstractC2396o1.f8577a && this.f8578b == abstractC2396o1.f8578b && this.f8579c == abstractC2396o1.f8579c && this.f8580d == abstractC2396o1.f8580d;
    }

    public int hashCode() {
        return this.f8577a + this.f8578b + this.f8579c + this.f8580d;
    }

    public /* synthetic */ AbstractC2396o1(int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, i14);
    }
}
