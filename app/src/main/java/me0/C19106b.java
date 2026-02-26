package me0;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.InterfaceC8820b;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p536qy.AbstractC20555a;
import p592rx.C21313d;
import p661ux.C22295a;
import p724wx.C22840a;
import qe0.C20469a;

/* renamed from: me0.b */
/* loaded from: classes3.dex */
public final class C19106b implements InterfaceC8556a {

    /* renamed from: a */
    public static final C19106b f55810a = new C19106b();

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
        List listM33193c;
        Intrinsics.checkNotNullParameter(original, "original");
        FusionFunction fusionFunctionM33194d = original.m33194d();
        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) original.m33193c());
        InterfaceC8820b.c cVar = objFirstOrNull instanceof InterfaceC8820b.c ? (InterfaceC8820b.c) objFirstOrNull : null;
        InterfaceC8820b interfaceC8820b = (cVar == null || (listM33193c = cVar.m33193c()) == null) ? null : (InterfaceC8820b) CollectionsKt.getOrNull(listM33193c, 0);
        InterfaceC8820b.b.l lVar = interfaceC8820b instanceof InterfaceC8820b.b.l ? (InterfaceC8820b.b.l) interfaceC8820b : null;
        if (!m61444g(fusionFunctionM33194d) || cVar == null || !m61443f(cVar) || lVar == null) {
            return null;
        }
        return new InterfaceC8820b.c(fusionFunctionM33194d, CollectionsKt.plus((Collection) CollectionsKt.listOf(m61442e(cVar)), (Iterable) CollectionsKt.plus((Collection) CollectionsKt.listOf(lVar), (Iterable) CollectionsKt.drop(original.m33193c(), 1))));
    }

    /* renamed from: e */
    public final InterfaceC8820b.c m61442e(InterfaceC8820b.c cVar) {
        return new InterfaceC8820b.c(cVar.m33194d(), CollectionsKt.drop(cVar.m33193c(), 1));
    }

    /* renamed from: f */
    public final boolean m61443f(InterfaceC8820b.c cVar) {
        return cVar.m33194d() instanceof C20469a;
    }

    /* renamed from: g */
    public final boolean m61444g(FusionFunction fusionFunction) {
        return ArraysKt.contains(C22295a.f66207d.m70988C1(), fusionFunction.getId());
    }
}
