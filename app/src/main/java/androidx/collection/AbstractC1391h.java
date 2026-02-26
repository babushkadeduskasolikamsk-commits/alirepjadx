package androidx.collection;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* renamed from: androidx.collection.h */
/* loaded from: classes.dex */
public abstract class AbstractC1391h {

    /* renamed from: a */
    public int[] f4810a;

    /* renamed from: b */
    public int f4811b;

    public /* synthetic */ AbstractC1391h(int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11);
    }

    /* renamed from: d */
    public static /* synthetic */ String m5523d(AbstractC1391h abstractC1391h, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i12 & 1) != 0) {
            charSequence = AVFSCacheConstants.COMMA_SEP;
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return abstractC1391h.m5526c(charSequence, charSequence2, charSequence6, i11, charSequence5);
    }

    /* renamed from: a */
    public final int m5524a(int i11) {
        if (i11 >= 0 && i11 < this.f4811b) {
            return this.f4810a[i11];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i11);
        sb2.append(" must be in 0..");
        sb2.append(this.f4811b - 1);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    /* renamed from: b */
    public final int m5525b() {
        return this.f4811b;
    }

    /* renamed from: c */
    public final String m5526c(CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        int[] iArr = this.f4810a;
        int i12 = this.f4811b;
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                sb2.append(postfix);
                break;
            }
            int i14 = iArr[i13];
            if (i13 == i11) {
                sb2.append(truncated);
                break;
            }
            if (i13 != 0) {
                sb2.append(separator);
            }
            sb2.append(i14);
            i13++;
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC1391h) {
            AbstractC1391h abstractC1391h = (AbstractC1391h) obj;
            int i11 = abstractC1391h.f4811b;
            int i12 = this.f4811b;
            if (i11 == i12) {
                int[] iArr = this.f4810a;
                int[] iArr2 = abstractC1391h.f4810a;
                IntRange intRangeUntil = RangesKt.until(0, i12);
                int first = intRangeUntil.getFirst();
                int last = intRangeUntil.getLast();
                if (first > last) {
                    return true;
                }
                while (iArr[first] == iArr2[first]) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        int[] iArr = this.f4810a;
        int i11 = this.f4811b;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 += iArr[i13] * 31;
        }
        return i12;
    }

    public String toString() {
        return m5523d(this, null, "[", "]", 0, null, 25, null);
    }

    public AbstractC1391h(int i11) {
        this.f4810a = i11 == 0 ? AbstractC1398l.m5557a() : new int[i11];
    }
}
