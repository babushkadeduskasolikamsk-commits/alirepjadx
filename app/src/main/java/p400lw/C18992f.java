package p400lw;

import com.fusion.functions.C8682a;
import com.fusion.nodes.attribute.C8811a;
import com.fusion.nodes.standard.LazyListNode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: lw.f */
/* loaded from: classes4.dex */
public final class C18992f {

    /* renamed from: a */
    public final LazyListNode f55353a;

    /* renamed from: b */
    public final C8682a f55354b;

    /* renamed from: c */
    public final int f55355c;

    public /* synthetic */ C18992f(LazyListNode lazyListNode, C8682a c8682a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyListNode, c8682a, i11);
    }

    /* renamed from: a */
    public final C8682a m60943a() {
        return this.f55354b;
    }

    /* renamed from: b */
    public final LazyListNode m60944b() {
        return this.f55353a;
    }

    /* renamed from: c */
    public final int m60945c() {
        return this.f55355c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18992f)) {
            return false;
        }
        C18992f c18992f = (C18992f) obj;
        return Intrinsics.areEqual(this.f55353a, c18992f.f55353a) && Intrinsics.areEqual(this.f55354b, c18992f.f55354b) && C8811a.m33153d(this.f55355c, c18992f.f55355c);
    }

    public int hashCode() {
        return (((this.f55353a.hashCode() * 31) + this.f55354b.hashCode()) * 31) + C8811a.m33154e(this.f55355c);
    }

    public String toString() {
        return "ToArrayAddition(node=" + this.f55353a + ", addition=" + this.f55354b + ", watcherInfo=" + C8811a.m33155f(this.f55355c) + ")";
    }

    public C18992f(LazyListNode node, C8682a addition, int i11) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(addition, "addition");
        this.f55353a = node;
        this.f55354b = addition;
        this.f55355c = i11;
    }
}
