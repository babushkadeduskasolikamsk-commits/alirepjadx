package me0;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.standard.C8859d;
import kotlin.jvm.internal.Intrinsics;
import le0.C18918a;
import p536qy.AbstractC20555a;
import p592rx.C21313d;
import p592rx.C21316g;
import p724wx.C22840a;
import ru.aliexpress.mixer.fusion.identifiers.atoms.MixerAtomTypes;

/* renamed from: me0.c */
/* loaded from: classes3.dex */
public final class C19107c implements InterfaceC8556a {

    /* renamed from: a */
    public static final C19107c f55811a = new C19107c();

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
    public AbstractC20555a mo32448c(AbstractC20555a original) {
        InterfaceC8820b interfaceC8820bM33490l;
        Intrinsics.checkNotNullParameter(original, "original");
        C8859d c8859d = original instanceof C8859d ? (C8859d) original : null;
        if (c8859d == null) {
            return null;
        }
        AtomTypes atomTypes = AtomTypes.f27163d;
        C21316g c21316gM65656o = atomTypes.m32982n().m65656o();
        C21316g c21316gM65651j = atomTypes.m32982n().m65651j();
        if (!m61445e(c8859d.m33490l(c21316gM65656o)) || (interfaceC8820bM33490l = c8859d.m33490l(c21316gM65651j)) == null) {
            return null;
        }
        C18918a c18918a = new C18918a(original.m65738e(), original.m65739f());
        c18918a.m65741j(original.m65740g());
        c18918a.mo33020h(MixerAtomTypes.f62220d.m67188e().m67196j(), interfaceC8820bM33490l);
        return c18918a;
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: d */
    public InterfaceC8820b.c mo32449d(InterfaceC8820b.c cVar) {
        return InterfaceC8556a.a.m32453c(this, cVar);
    }

    /* renamed from: e */
    public final boolean m61445e(InterfaceC8820b interfaceC8820b) {
        InterfaceC8820b.b.l lVar = interfaceC8820b instanceof InterfaceC8820b.b.l ? (InterfaceC8820b.b.l) interfaceC8820b : null;
        return Intrinsics.areEqual(lVar != null ? lVar.getValue() : null, "inlineMixerPartType");
    }
}
