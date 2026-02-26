package androidx.navigation;

import android.os.Bundle;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.navigation.c */
/* loaded from: classes3.dex */
public final class C2230c {

    /* renamed from: a */
    public final int f8141a;

    /* renamed from: b */
    public C2259n f8142b;

    /* renamed from: c */
    public Bundle f8143c;

    public C2230c(int i11, C2259n c2259n, Bundle bundle) {
        this.f8141a = i11;
        this.f8142b = c2259n;
        this.f8143c = bundle;
    }

    /* renamed from: a */
    public final Bundle m10738a() {
        return this.f8143c;
    }

    /* renamed from: b */
    public final int m10739b() {
        return this.f8141a;
    }

    /* renamed from: c */
    public final C2259n m10740c() {
        return this.f8142b;
    }

    /* renamed from: d */
    public final void m10741d(Bundle bundle) {
        this.f8143c = bundle;
    }

    /* renamed from: e */
    public final void m10742e(C2259n c2259n) {
        this.f8142b = c2259n;
    }

    public boolean equals(Object obj) {
        Set<String> setKeySet;
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C2230c)) {
            C2230c c2230c = (C2230c) obj;
            if (this.f8141a == c2230c.f8141a && Intrinsics.areEqual(this.f8142b, c2230c.f8142b)) {
                if (!Intrinsics.areEqual(this.f8143c, c2230c.f8143c)) {
                    Bundle bundle = this.f8143c;
                    if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                        if (!setKeySet.isEmpty()) {
                            for (String str : setKeySet) {
                                Bundle bundle2 = this.f8143c;
                                Object obj2 = bundle2 != null ? bundle2.get(str) : null;
                                Bundle bundle3 = c2230c.f8143c;
                                if (!Intrinsics.areEqual(obj2, bundle3 != null ? bundle3.get(str) : null)) {
                                }
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Set<String> setKeySet;
        int i11 = this.f8141a * 31;
        C2259n c2259n = this.f8142b;
        int iHashCode = i11 + (c2259n != null ? c2259n.hashCode() : 0);
        Bundle bundle = this.f8143c;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            for (String str : setKeySet) {
                int i12 = iHashCode * 31;
                Bundle bundle2 = this.f8143c;
                Object obj = bundle2 != null ? bundle2.get(str) : null;
                iHashCode = i12 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C2230c.class.getSimpleName());
        sb2.append("(0x");
        sb2.append(Integer.toHexString(this.f8141a));
        sb2.append(")");
        if (this.f8142b != null) {
            sb2.append(" navOptions=");
            sb2.append(this.f8142b);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public /* synthetic */ C2230c(int i11, C2259n c2259n, Bundle bundle, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? null : c2259n, (i12 & 4) != 0 ? null : bundle);
    }
}
