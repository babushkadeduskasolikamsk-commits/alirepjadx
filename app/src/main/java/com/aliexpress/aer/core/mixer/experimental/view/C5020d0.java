package com.aliexpress.aer.core.mixer.experimental.view;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.d0 */
/* loaded from: classes.dex */
public final class C5020d0 {

    /* renamed from: a */
    public final String f17736a;

    public C5020d0(String str) {
        this.f17736a = str;
    }

    /* renamed from: a */
    public final Map m20836a() {
        return MapsKt.mapOf(TuplesKt.m57998to("path", this.f17736a));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5020d0) && Intrinsics.areEqual(this.f17736a, ((C5020d0) obj).f17736a);
    }

    public int hashCode() {
        String str = this.f17736a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "BackstackEntry(path=" + this.f17736a + ")";
    }
}
