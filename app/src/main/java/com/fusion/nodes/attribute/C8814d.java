package com.fusion.nodes.attribute;

import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.attribute.d */
/* loaded from: classes.dex */
public final class C8814d implements InterfaceC8816f {

    /* renamed from: a */
    public final Function0 f27326a;

    /* renamed from: b */
    public AbstractC8853p f27327b;

    /* renamed from: c */
    public Object f27328c;

    /* renamed from: d */
    public int f27329d;

    public C8814d(Function0 valueProvider) {
        Intrinsics.checkNotNullParameter(valueProvider, "valueProvider");
        this.f27326a = valueProvider;
        this.f27329d = -1;
    }

    @Override // com.fusion.nodes.attribute.InterfaceC8816f
    /* renamed from: a */
    public void mo33160a() {
    }

    /* renamed from: b */
    public final AbstractC8853p m33161b() {
        AbstractC8853p abstractC8853p = this.f27327b;
        if (abstractC8853p != null) {
            return abstractC8853p;
        }
        Intrinsics.throwUninitializedPropertyAccessException("node");
        return null;
    }

    @Override // com.fusion.nodes.attribute.InterfaceC8816f
    /* renamed from: c */
    public boolean mo33159c() {
        if (this.f27329d == -1) {
            this.f27328c = this.f27326a.invoke();
            this.f27329d = m33161b().m33366p();
        }
        return this.f27329d == m33161b().m33366p();
    }

    /* renamed from: d */
    public final void m33162d(AbstractC8853p abstractC8853p) {
        Intrinsics.checkNotNullParameter(abstractC8853p, "<set-?>");
        this.f27327b = abstractC8853p;
    }

    @Override // com.fusion.nodes.attribute.InterfaceC8816f
    public Object getValue() {
        if (this.f27329d == -1) {
            this.f27328c = this.f27326a.invoke();
            this.f27329d = m33161b().m33366p();
        }
        return this.f27328c;
    }

    public String toString() {
        return "Attr(" + getValue() + ")";
    }
}
