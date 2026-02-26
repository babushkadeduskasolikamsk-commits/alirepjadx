package fusion.biz.video;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import q90.C20412j;

/* loaded from: classes3.dex */
public final class VideoNodeFactory extends ViewNodeFactory {

    /* renamed from: h */
    public static final C14570a f43056h = new C14570a(null);

    /* renamed from: i */
    public static final C20412j f43057i = BizAtomTypes.f43015d.m51162m();

    /* renamed from: g */
    public final C8810a f43058g;

    /* renamed from: fusion.biz.video.VideoNodeFactory$a */
    public static final class C14570a {
        public /* synthetic */ C14570a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C14570a() {
        }
    }

    public VideoNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43058g = new C8810a(f43057i);
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C14571a mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return new C14571a(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), fusionAttributesScope.m33404e(this.f43058g, f43057i.m65342j(), new Function1<Object, String>() { // from class: fusion.biz.video.VideoNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43058g.m33149f(attributeId, node);
    }
}
