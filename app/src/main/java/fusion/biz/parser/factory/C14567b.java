package fusion.biz.parser.factory;

import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.jvm.internal.Intrinsics;
import l90.C18901e;

/* renamed from: fusion.biz.parser.factory.b */
/* loaded from: classes3.dex */
public final class C14567b extends ViewNodeFactory {
    public C14567b(int i11, int i12) {
        super(i11, i12);
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C18901e mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return new C18901e(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope));
    }
}
