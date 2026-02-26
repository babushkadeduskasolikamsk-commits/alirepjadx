package me0;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;
import p536qy.AbstractC20555a;
import p592rx.C21313d;
import p724wx.C22840a;
import ru.aliexpress.mixer.fusion.functions.C20945b;

/* renamed from: me0.g */
/* loaded from: classes3.dex */
public final class C19111g implements InterfaceC8556a {

    /* renamed from: a */
    public static final C19111g f55815a = new C19111g();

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
        return AbstractC19114j.m61447b(original, "instanceParams", C20945b.f62157a);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof C19111g);
    }

    public int hashCode() {
        return -1984345406;
    }

    public String toString() {
        return "ReplaceInstanceParamsFromBackend";
    }
}
