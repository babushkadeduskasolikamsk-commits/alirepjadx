package ru.aliexpress.mobile.performance;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mobile.performance.j */
/* loaded from: classes3.dex */
public final class C21000j {

    /* renamed from: a */
    public final String f62321a;

    /* renamed from: b */
    public final String f62322b;

    /* renamed from: c */
    public final List f62323c;

    public C21000j(String name, String str, List labels) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(labels, "labels");
        this.f62321a = name;
        this.f62322b = str;
        this.f62323c = labels;
    }

    /* renamed from: a */
    public final List m67309a() {
        return this.f62323c;
    }

    /* renamed from: b */
    public final String m67310b() {
        return this.f62321a;
    }

    /* renamed from: c */
    public final String m67311c() {
        return this.f62322b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21000j)) {
            return false;
        }
        C21000j c21000j = (C21000j) obj;
        return Intrinsics.areEqual(this.f62321a, c21000j.f62321a) && Intrinsics.areEqual(this.f62322b, c21000j.f62322b) && Intrinsics.areEqual(this.f62323c, c21000j.f62323c);
    }

    public int hashCode() {
        int iHashCode = this.f62321a.hashCode() * 31;
        String str = this.f62322b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f62323c.hashCode();
    }

    public String toString() {
        return "HistogramKey(name=" + this.f62321a + ", pageName=" + this.f62322b + ", labels=" + this.f62323c + ")";
    }
}
