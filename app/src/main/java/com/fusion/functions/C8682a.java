package com.fusion.functions;

/* renamed from: com.fusion.functions.a */
/* loaded from: classes.dex */
public final class C8682a {

    /* renamed from: a */
    public final int f26833a;

    /* renamed from: b */
    public final int f26834b;

    public C8682a(int i11, int i12) {
        this.f26833a = i11;
        this.f26834b = i12;
    }

    /* renamed from: a */
    public final int m32878a() {
        return this.f26834b;
    }

    /* renamed from: b */
    public final int m32879b() {
        return this.f26833a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8682a)) {
            return false;
        }
        C8682a c8682a = (C8682a) obj;
        return this.f26833a == c8682a.f26833a && this.f26834b == c8682a.f26834b;
    }

    public int hashCode() {
        return (this.f26833a * 31) + this.f26834b;
    }

    public String toString() {
        return "ArrayAddition(startIndex=" + this.f26833a + ", size=" + this.f26834b + ")";
    }
}
