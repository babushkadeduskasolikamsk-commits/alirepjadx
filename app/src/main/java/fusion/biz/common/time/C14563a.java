package fusion.biz.common.time;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.nodes.InterfaceC8820b;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import p536qy.AbstractC20555a;
import p592rx.C21313d;
import p724wx.C22840a;

/* renamed from: fusion.biz.common.time.a */
/* loaded from: classes3.dex */
public final class C14563a implements InterfaceC8556a {

    /* renamed from: a */
    public static final C14563a f42988a = new C14563a();

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: a */
    public C21313d mo32446a(C21313d c21313d) {
        return InterfaceC8556a.a.m32451a(this, c21313d);
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: b */
    public C22840a mo32447b(C22840a original) {
        Intrinsics.checkNotNullParameter(original, "original");
        C14569a c14569a = C14569a.f43033d;
        if (Intrinsics.areEqual(original, c14569a.m51169i())) {
            return c14569a.m51168h();
        }
        return null;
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
}
