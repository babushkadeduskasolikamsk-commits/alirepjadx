package oa0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: oa0.a */
/* loaded from: classes6.dex */
public final class C19615a implements Comparable {

    /* renamed from: a */
    public final int f57542a;

    /* renamed from: b */
    public final int f57543b;

    public C19615a(int i11, int i12) {
        this.f57542a = i11;
        this.f57543b = i12;
        if (i12 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Digits must be non-negative, but was " + i12).toString());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C19615a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iMax = Math.max(this.f57543b, other.f57543b);
        return Intrinsics.compare(m62635b(iMax), other.m62635b(iMax));
    }

    /* renamed from: b */
    public final int m62635b(int i11) {
        int i12 = this.f57543b;
        return i11 == i12 ? this.f57542a : i11 > i12 ? this.f57542a * AbstractC19620f.m62643b()[i11 - this.f57543b] : this.f57542a / AbstractC19620f.m62643b()[this.f57543b - i11];
    }

    public boolean equals(Object obj) {
        return (obj instanceof C19615a) && compareTo((C19615a) obj) == 0;
    }

    public int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = AbstractC19620f.m62643b()[this.f57543b];
        sb2.append(this.f57542a / i11);
        sb2.append('.');
        sb2.append(StringsKt.removePrefix(String.valueOf(i11 + (this.f57542a % i11)), (CharSequence) "1"));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
