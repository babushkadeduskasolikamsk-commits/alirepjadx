package fusion.biz.parser.factory;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import l90.C18902f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import q90.C20411i;

/* loaded from: classes3.dex */
public final class PdpVideoNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43013g;

    public PdpVideoNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43013g = new C8810a(BizAtomTypes.f43015d.m51161l());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C18902f mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20411i c20411iM51161l = BizAtomTypes.f43015d.m51161l();
        return new C18902f(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), fusionAttributesScope.m33404e(this.f43013g, c20411iM51161l.m65339s(), new Function1<Object, String>() { // from class: fusion.biz.parser.factory.PdpVideoNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33404e(this.f43013g, c20411iM51161l.m65338r(), new Function1<Object, String>() { // from class: fusion.biz.parser.factory.PdpVideoNodeFactory$buildNode$1$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33404e(this.f43013g, c20411iM51161l.m65337q(), new Function1<Object, String>() { // from class: fusion.biz.parser.factory.PdpVideoNodeFactory$buildNode$1$3
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33404e(this.f43013g, c20411iM51161l.m65331k(), new Function1<Object, String>() { // from class: fusion.biz.parser.factory.PdpVideoNodeFactory$buildNode$1$4
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33404e(this.f43013g, c20411iM51161l.m65340t(), new Function1<Object, Boolean>() { // from class: fusion.biz.parser.factory.PdpVideoNodeFactory$buildNode$1$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), fusionAttributesScope.m33404e(this.f43013g, c20411iM51161l.m65341u(), new Function1<Object, Boolean>() { // from class: fusion.biz.parser.factory.PdpVideoNodeFactory$buildNode$1$6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), fusionAttributesScope.m33404e(this.f43013g, c20411iM51161l.m65330j(), new Function1<Object, Double>() { // from class: fusion.biz.parser.factory.PdpVideoNodeFactory$buildNode$1$7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Double invoke(@Nullable Object obj) {
                return AbstractC18807q.m60511f(obj);
            }
        }), fusionAttributesScope.m33412m(this.f43013g, c20411iM51161l.m65332l()), fusionAttributesScope.m33412m(this.f43013g, c20411iM51161l.m65333m()), fusionAttributesScope.m33412m(this.f43013g, c20411iM51161l.m65334n()));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43013g.m33149f(attributeId, node);
    }
}
