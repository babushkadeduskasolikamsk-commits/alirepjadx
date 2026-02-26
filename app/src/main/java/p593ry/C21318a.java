package p593ry;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;
import p536qy.AbstractC20555a;
import p592rx.C21313d;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: ry.a */
/* loaded from: classes.dex */
public final class C21318a implements InterfaceC8556a {

    /* renamed from: a */
    public static final C21318a f63272a = new C21318a();

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: a */
    public C21313d mo32446a(C21313d c21313d) {
        return InterfaceC8556a.a.m32451a(this, c21313d);
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: b */
    public C22840a mo32447b(C22840a original) {
        Intrinsics.checkNotNullParameter(original, "original");
        C22295a c22295a = C22295a.f66207d;
        return Intrinsics.areEqual(original, c22295a.m71066j()) ? c22295a.m71116z1() : Intrinsics.areEqual(original, c22295a.m71064i0()) ? c22295a.m71116z1() : Intrinsics.areEqual(original, c22295a.m71020P()) ? c22295a.m71022Q() : original;
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: c */
    public AbstractC20555a mo32448c(AbstractC20555a abstractC20555a) {
        return InterfaceC8556a.a.m32452b(this, abstractC20555a);
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: d */
    public InterfaceC8820b.c mo32449d(InterfaceC8820b.c cVar) {
        return InterfaceC8556a.a.m32453c(this, cVar);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof C21318a);
    }

    public int hashCode() {
        return -2132566421;
    }

    public String toString() {
        return "BackwardCompatibilityExpressionReplacer";
    }
}
