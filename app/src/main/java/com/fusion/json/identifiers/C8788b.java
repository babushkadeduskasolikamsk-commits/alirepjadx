package com.fusion.json.identifiers;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.json.identifiers.b */
/* loaded from: classes4.dex */
public final class C8788b {

    /* renamed from: a */
    public final Map f27198a;

    /* renamed from: b */
    public final InterfaceC8787a f27199b;

    public C8788b(Map structs, InterfaceC8787a root) {
        Intrinsics.checkNotNullParameter(structs, "structs");
        Intrinsics.checkNotNullParameter(root, "root");
        this.f27198a = structs;
        this.f27199b = root;
    }

    /* renamed from: a */
    public final InterfaceC8787a m33004a() {
        return this.f27199b;
    }

    /* renamed from: b */
    public final Map m33005b() {
        return this.f27198a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8788b)) {
            return false;
        }
        C8788b c8788b = (C8788b) obj;
        return Intrinsics.areEqual(this.f27198a, c8788b.f27198a) && Intrinsics.areEqual(this.f27199b, c8788b.f27199b);
    }

    public int hashCode() {
        return (this.f27198a.hashCode() * 31) + this.f27199b.hashCode();
    }

    public String toString() {
        return "FAnySchemaInfo(structs=" + this.f27198a + ", root=" + this.f27199b + ")";
    }
}
