package com.aliexpress.aer.core.navigation.presenter;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.c */
/* loaded from: classes4.dex */
public final class C5140c {

    /* renamed from: a */
    public final String f17911a;

    public C5140c(String str) {
        this.f17911a = str;
    }

    /* renamed from: a */
    public final String m20991a() {
        return this.f17911a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5140c) && Intrinsics.areEqual(this.f17911a, ((C5140c) obj).f17911a);
    }

    public int hashCode() {
        String str = this.f17911a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "BackstackEntry(tag=" + this.f17911a + ")";
    }
}
