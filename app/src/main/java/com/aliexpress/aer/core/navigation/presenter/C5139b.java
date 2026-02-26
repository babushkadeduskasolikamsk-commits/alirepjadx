package com.aliexpress.aer.core.navigation.presenter;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.b */
/* loaded from: classes.dex */
public final class C5139b {

    /* renamed from: a */
    public final String f17909a;

    /* renamed from: b */
    public final List f17910b;

    public C5139b(String str, List entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f17909a = str;
        this.f17910b = entries;
    }

    /* renamed from: a */
    public final List m20989a() {
        return this.f17910b;
    }

    /* renamed from: b */
    public final String m20990b() {
        return this.f17909a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5139b)) {
            return false;
        }
        C5139b c5139b = (C5139b) obj;
        return Intrinsics.areEqual(this.f17909a, c5139b.f17909a) && Intrinsics.areEqual(this.f17910b, c5139b.f17910b);
    }

    public int hashCode() {
        String str = this.f17909a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.f17910b.hashCode();
    }

    public String toString() {
        return "Backstack(tag=" + this.f17909a + ", entries=" + this.f17910b + ")";
    }
}
