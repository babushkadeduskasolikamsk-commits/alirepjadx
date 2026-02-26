package com.fusion.parser.binary;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.AbstractC8821c;
import com.fusion.nodes.InterfaceC8820b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p345jw.InterfaceC17557g;
import p724wx.C22840a;
import uy.AbstractC22301e;

/* renamed from: com.fusion.parser.binary.d */
/* loaded from: classes.dex */
public final class C8867d {

    /* renamed from: a */
    public final InterfaceC17557g f27639a;

    /* renamed from: b */
    public final List f27640b;

    /* renamed from: c */
    public final InterfaceC8556a f27641c;

    /* renamed from: d */
    public final List f27642d;

    public C8867d(InterfaceC17557g registry, List constantsLoaders, InterfaceC8556a interfaceC8556a) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(constantsLoaders, "constantsLoaders");
        this.f27639a = registry;
        this.f27640b = constantsLoaders;
        this.f27641c = interfaceC8556a;
        this.f27642d = new ArrayList();
    }

    /* renamed from: a */
    public final InterfaceC8820b.c m33507a(FusionFunction fusionFunction, InterfaceC8820b[] interfaceC8820bArr) {
        InterfaceC8820b.c cVar = new InterfaceC8820b.c(fusionFunction, interfaceC8820bArr);
        InterfaceC8556a interfaceC8556a = this.f27641c;
        InterfaceC8820b.c cVarMo32449d = interfaceC8556a != null ? interfaceC8556a.mo32449d(cVar) : null;
        return cVarMo32449d == null ? cVar : cVarMo32449d;
    }

    /* renamed from: b */
    public final void m33508b(C8868e reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.m33521A();
        int iM33538q = reader.m33538q();
        for (int i11 = 0; i11 < iM33538q; i11++) {
            this.f27642d.add(m33514h(reader));
        }
    }

    /* renamed from: c */
    public final InterfaceC8820b.b.a m33509c(C8868e c8868e) {
        return new InterfaceC8820b.b.a(new AbstractC22301e.b.a(c8868e.m33534m()));
    }

    /* renamed from: d */
    public final InterfaceC8820b.b.d m33510d(C8868e c8868e) {
        return new InterfaceC8820b.b.d(c8868e.m33530i());
    }

    /* renamed from: e */
    public final InterfaceC8820b.b.e m33511e(C8868e c8868e) {
        return new InterfaceC8820b.b.e(c8868e.m33541t());
    }

    /* renamed from: f */
    public final InterfaceC8820b.b.g m33512f(C8868e c8868e) {
        return new InterfaceC8820b.b.g(c8868e.m33534m());
    }

    /* renamed from: g */
    public final InterfaceC8820b m33513g(byte b11, C8868e reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Iterator it = this.f27640b.iterator();
        while (it.hasNext()) {
            InterfaceC8820b.b bVarMo33499f = ((ConstantsLoader) it.next()).mo33499f(b11, reader);
            if (bVarMo33499f != null) {
                return bVarMo33499f;
            }
        }
        if (b11 == 0) {
            return m33518l(reader);
        }
        if (b11 == 1) {
            return m33519m(reader);
        }
        if (b11 == 2) {
            return m33512f(reader);
        }
        if (b11 == 4) {
            return m33510d(reader);
        }
        if (b11 == 5) {
            return AbstractC8821c.m33195a(reader.m33529h());
        }
        if (b11 == 6) {
            return m33511e(reader);
        }
        if (b11 == 7) {
            return m33509c(reader);
        }
        if (b11 == 8) {
            return m33520n(reader);
        }
        if (b11 == 9) {
            return InterfaceC8820b.b.k.f27359b;
        }
        if (b11 == 12 || b11 == 10) {
            return m33515i(reader);
        }
        throw new IllegalStateException(("Invalid type " + ((int) b11)).toString());
    }

    /* renamed from: h */
    public final InterfaceC8820b m33514h(C8868e c8868e) {
        byte bM33537p = c8868e.m33537p();
        return c8868e.m33523b(bM33537p) ? m33516j(c8868e, m33517k(c8868e)) : m33513g(bM33537p, c8868e);
    }

    /* renamed from: i */
    public final InterfaceC8820b m33515i(C8868e c8868e) {
        int iM33536o = c8868e.m33536o();
        InterfaceC8820b interfaceC8820b = (InterfaceC8820b) CollectionsKt.getOrNull(this.f27642d, iM33536o);
        if (interfaceC8820b != null) {
            return interfaceC8820b;
        }
        throw new IllegalArgumentException(("Expression " + iM33536o + " not found").toString());
    }

    /* renamed from: j */
    public final InterfaceC8820b m33516j(C8868e c8868e, C22840a c22840a) {
        InterfaceC8820b[] interfaceC8820bArrM33179a;
        FusionFunction fusionFunctionMo57335b = this.f27639a.mo57335b(c22840a);
        int iM33535n = c8868e.m33535n();
        if (iM33535n > 0) {
            interfaceC8820bArrM33179a = new InterfaceC8820b[iM33535n];
            for (int i11 = 0; i11 < iM33535n; i11++) {
                interfaceC8820bArrM33179a[i11] = m33514h(c8868e);
            }
        } else {
            interfaceC8820bArrM33179a = InterfaceC8820b.f27347a.m33179a();
        }
        return fusionFunctionMo57335b != null ? m33507a(fusionFunctionMo57335b, interfaceC8820bArrM33179a) : InterfaceC8820b.d.f27366b;
    }

    /* renamed from: k */
    public final C22840a m33517k(C8868e c8868e) {
        C22840a c22840aM33539r = c8868e.m33539r();
        InterfaceC8556a interfaceC8556a = this.f27641c;
        C22840a c22840aMo32447b = interfaceC8556a != null ? interfaceC8556a.mo32447b(c22840aM33539r) : null;
        return c22840aMo32447b == null ? c22840aM33539r : c22840aMo32447b;
    }

    /* renamed from: l */
    public final InterfaceC8820b.b.h m33518l(C8868e c8868e) {
        return new InterfaceC8820b.b.h(c8868e.m33540s());
    }

    /* renamed from: m */
    public final InterfaceC8820b.b.i m33519m(C8868e c8868e) {
        return new InterfaceC8820b.b.i(c8868e.m33541t());
    }

    /* renamed from: n */
    public final InterfaceC8820b.b.j m33520n(C8868e c8868e) {
        return new InterfaceC8820b.b.j(new AbstractC22301e.b.C23849b(c8868e.m33534m()));
    }
}
