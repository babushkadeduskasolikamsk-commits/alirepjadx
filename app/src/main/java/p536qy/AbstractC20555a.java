package p536qy;

import com.fusion.FusionContext;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;
import p592rx.C21316g;

/* renamed from: qy.a */
/* loaded from: classes.dex */
public abstract class AbstractC20555a {

    /* renamed from: a */
    public final int f60536a;

    /* renamed from: b */
    public final int f60537b;

    /* renamed from: c */
    public AbstractC20555a f60538c;

    public AbstractC20555a(int i11, int i12) {
        this.f60536a = i11;
        this.f60537b = i12;
    }

    /* renamed from: c */
    public void mo33420c(AbstractC20555a factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    /* renamed from: d */
    public final Object m65737d(C8810a c8810a, C21316g attributeId, FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(c8810a, "<this>");
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(context, "context");
        return c8810a.m33144a(this.f60536a, attributeId, context, fusionScope);
    }

    /* renamed from: e */
    public final int m65738e() {
        return this.f60536a;
    }

    /* renamed from: f */
    public final int m65739f() {
        return this.f60537b;
    }

    /* renamed from: g */
    public final AbstractC20555a m65740g() {
        return this.f60538c;
    }

    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
    }

    /* renamed from: i */
    public void mo33421i(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
    }

    /* renamed from: j */
    public final void m65741j(AbstractC20555a abstractC20555a) {
        this.f60538c = abstractC20555a;
    }
}
