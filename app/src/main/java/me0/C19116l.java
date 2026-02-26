package me0;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;
import p536qy.AbstractC20555a;
import p592rx.C21313d;
import p724wx.C22840a;
import pe0.C20172a;
import pe0.C20173b;

/* renamed from: me0.l */
/* loaded from: classes3.dex */
public final class C19116l implements InterfaceC8556a {

    /* renamed from: a */
    public static final C19116l f55819a = new C19116l();

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: a */
    public C21313d mo32446a(C21313d c21313d) {
        return InterfaceC8556a.a.m32451a(this, c21313d);
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: b */
    public C22840a mo32447b(C22840a c22840a) {
        return InterfaceC8556a.a.m32454d(this, c22840a);
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: c */
    public AbstractC20555a mo32448c(AbstractC20555a abstractC20555a) {
        return InterfaceC8556a.a.m32452b(this, abstractC20555a);
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: d */
    public InterfaceC8820b.c mo32449d(InterfaceC8820b.c original) {
        Intrinsics.checkNotNullParameter(original, "original");
        String strM61438a = AbstractC19105a.m61438a(original.m33193c(), 3);
        if (Intrinsics.areEqual(strM61438a, "safeAreaInsets")) {
            return AbstractC19114j.m61446a(original, C20173b.f59131a, "mixer", "root", "safeAreaInsets");
        }
        if (Intrinsics.areEqual(strM61438a, "globalSafeAreaInsets")) {
            return AbstractC19114j.m61446a(original, C20172a.f59128a, "mixer", "root", "globalSafeAreaInsets");
        }
        return null;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof C19116l);
    }

    public int hashCode() {
        return -507092893;
    }

    public String toString() {
        return "ReplaceSafeAreaFromBackend";
    }
}
