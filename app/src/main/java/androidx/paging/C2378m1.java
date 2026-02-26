package androidx.paging;

import androidx.paging.AbstractC2396o1;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: androidx.paging.m1 */
/* loaded from: classes3.dex */
public final class C2378m1 {

    /* renamed from: a */
    public final int[] f8531a;

    /* renamed from: b */
    public final List f8532b;

    /* renamed from: c */
    public final int f8533c;

    /* renamed from: d */
    public final List f8534d;

    /* renamed from: f */
    public static final a f8530f = new a(null);

    /* renamed from: e */
    public static final C2378m1 f8529e = new C2378m1(0, CollectionsKt.emptyList());

    /* renamed from: androidx.paging.m1$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final C2378m1 m11227a() {
            return C2378m1.f8529e;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C2378m1(int[] originalPageOffsets, List data, int i11, List list) {
        Intrinsics.checkNotNullParameter(originalPageOffsets, "originalPageOffsets");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f8531a = originalPageOffsets;
        this.f8532b = data;
        this.f8533c = i11;
        this.f8534d = list;
        if (originalPageOffsets.length == 0) {
            throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage");
        }
        if (list == null || list.size() == data.size()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("If originalIndices (size = ");
        Intrinsics.checkNotNull(list);
        sb2.append(list.size());
        sb2.append(") is provided,");
        sb2.append(" it must be same length as data (size = ");
        sb2.append(data.size());
        sb2.append(')');
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    /* renamed from: b */
    public final List m11222b() {
        return this.f8532b;
    }

    /* renamed from: c */
    public final List m11223c() {
        return this.f8534d;
    }

    /* renamed from: d */
    public final int m11224d() {
        return this.f8533c;
    }

    /* renamed from: e */
    public final int[] m11225e() {
        return this.f8531a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C2378m1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.TransformablePage<*>");
        }
        C2378m1 c2378m1 = (C2378m1) obj;
        return Arrays.equals(this.f8531a, c2378m1.f8531a) && Intrinsics.areEqual(this.f8532b, c2378m1.f8532b) && this.f8533c == c2378m1.f8533c && Intrinsics.areEqual(this.f8534d, c2378m1.f8534d);
    }

    /* renamed from: f */
    public final AbstractC2396o1.a m11226f(int i11, int i12, int i13, int i14, int i15) {
        IntRange indices;
        int i16 = this.f8533c;
        List list = this.f8534d;
        if (list != null && (indices = CollectionsKt.getIndices(list)) != null && indices.contains(i11)) {
            i11 = ((Number) this.f8534d.get(i11)).intValue();
        }
        return new AbstractC2396o1.a(i16, i11, i12, i13, i14, i15);
    }

    public int hashCode() {
        int iHashCode = ((((Arrays.hashCode(this.f8531a) * 31) + this.f8532b.hashCode()) * 31) + this.f8533c) * 31;
        List list = this.f8534d;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TransformablePage(originalPageOffsets=" + Arrays.toString(this.f8531a) + ", data=" + this.f8532b + ", hintOriginalPageOffset=" + this.f8533c + ", hintOriginalIndices=" + this.f8534d + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2378m1(int i11, List data) {
        this(new int[]{i11}, data, i11, null);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
