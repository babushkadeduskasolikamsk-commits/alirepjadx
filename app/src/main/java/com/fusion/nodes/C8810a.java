package com.fusion.nodes;

import com.fusion.FusionContext;
import kotlin.jvm.internal.Intrinsics;
import p200ey.AbstractC14313b;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: com.fusion.nodes.a */
/* loaded from: classes.dex */
public final class C8810a {

    /* renamed from: a */
    public final AbstractC21312c f27322a;

    /* renamed from: b */
    public InterfaceC8820b[] f27323b;

    public C8810a(AbstractC21312c structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        this.f27322a = structure;
    }

    /* renamed from: a */
    public final Object m33144a(int i11, C21316g attributeId, FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC8820b interfaceC8820bM33146c = m33146c(attributeId);
        if (interfaceC8820bM33146c == null) {
            return null;
        }
        AbstractC14313b.m50469d(context, i11, attributeId, fusionScope);
        Object objMo33178a = interfaceC8820bM33146c.mo33178a(context, fusionScope);
        AbstractC14313b.m50468c(context, i11, attributeId, objMo33178a, fusionScope);
        return objMo33178a;
    }

    /* renamed from: b */
    public final C21313d m33145b() {
        return this.f27322a.mo493g();
    }

    /* renamed from: c */
    public final InterfaceC8820b m33146c(C21316g attributeId) {
        InterfaceC8820b[] interfaceC8820bArrM33147d;
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        int iM68517f = this.f27322a.m68517f();
        int iM68542b = attributeId.m68542b();
        if (iM68542b < 0 || iM68542b > iM68517f || (interfaceC8820bArrM33147d = m33147d()) == null) {
            return null;
        }
        return interfaceC8820bArrM33147d[attributeId.m68542b()];
    }

    /* renamed from: d */
    public final InterfaceC8820b[] m33147d() {
        return this.f27323b;
    }

    /* renamed from: e */
    public final boolean m33148e(C21316g attributeId) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        return m33146c(attributeId) != null;
    }

    /* renamed from: f */
    public final void m33149f(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        if (Intrinsics.areEqual(m33145b(), attributeId.m68541a())) {
            int iM68517f = this.f27322a.m68517f();
            int iM68542b = attributeId.m68542b();
            if (iM68542b < 0 || iM68542b > iM68517f) {
                return;
            }
            if (this.f27323b == null) {
                int iM68517f2 = this.f27322a.m68517f() + 1;
                InterfaceC8820b[] interfaceC8820bArr = new InterfaceC8820b[iM68517f2];
                for (int i11 = 0; i11 < iM68517f2; i11++) {
                    interfaceC8820bArr[i11] = null;
                }
                this.f27323b = interfaceC8820bArr;
            }
            InterfaceC8820b[] interfaceC8820bArr2 = this.f27323b;
            Intrinsics.checkNotNull(interfaceC8820bArr2);
            interfaceC8820bArr2[attributeId.m68542b()] = node;
        }
    }
}
