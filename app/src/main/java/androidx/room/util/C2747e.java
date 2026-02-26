package androidx.room.util;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.util.e */
/* loaded from: classes3.dex */
public final class C2747e implements Comparable {

    /* renamed from: a */
    public final int f9914a;

    /* renamed from: b */
    public final int f9915b;

    /* renamed from: c */
    public final String f9916c;

    /* renamed from: d */
    public final String f9917d;

    public C2747e(int i11, int i12, String from, String to2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        this.f9914a = i11;
        this.f9915b = i12;
        this.f9916c = from;
        this.f9917d = to2;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2747e other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i11 = this.f9914a - other.f9914a;
        return i11 == 0 ? this.f9915b - other.f9915b : i11;
    }

    /* renamed from: b */
    public final int m13029b() {
        return this.f9914a;
    }

    /* renamed from: c */
    public final String m13030c() {
        return this.f9917d;
    }

    public final String getFrom() {
        return this.f9916c;
    }
}
