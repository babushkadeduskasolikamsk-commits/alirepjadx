package com.fusion.parser.atom.standard;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.C8849l;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import ru.aliexpress.mixer.fusion.identifiers.atoms.C20970c;
import ru.aliexpress.mixer.fusion.identifiers.atoms.MixerAtomTypes;

/* loaded from: classes.dex */
public final class MixerWidgetNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f27621g;

    public MixerWidgetNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27621g = new C8810a(MixerAtomTypes.f62220d.m67189f());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C8849l mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20970c c20970cM67189f = MixerAtomTypes.f62220d.m67189f();
        return new C8849l(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), fusionAttributesScope.m33405f(this.f27621g, c20970cM67189f.m67199l(), new Function1<Object, String>() { // from class: com.fusion.parser.atom.standard.MixerWidgetNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33405f(this.f27621g, c20970cM67189f.m67197j(), new Function1<Object, String>() { // from class: com.fusion.parser.atom.standard.MixerWidgetNodeFactory$buildNode$1$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33405f(this.f27621g, c20970cM67189f.m67198k(), new Function1<Object, Object>() { // from class: com.fusion.parser.atom.standard.MixerWidgetNodeFactory$buildNode$1$3
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@Nullable Object obj) {
                return obj;
            }
        }));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27621g.m33149f(attributeId, node);
    }
}
