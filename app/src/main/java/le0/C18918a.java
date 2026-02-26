package le0;

import com.fusion.FusionContext;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.LazyListNode;
import com.fusion.parser.atom.standard.InterfaceC8860e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import ne0.AbstractC19433b;
import p536qy.AbstractC20555a;
import p592rx.C21316g;
import ru.aliexpress.mixer.fusion.identifiers.atoms.MixerAtomTypes;

/* renamed from: le0.a */
/* loaded from: classes3.dex */
public final class C18918a extends AbstractC20555a implements InterfaceC8860e {

    /* renamed from: d */
    public final C8810a f55251d;

    public C18918a(int i11, int i12) {
        super(i11, i12);
        this.f55251d = new C8810a(MixerAtomTypes.f62220d.m67188e());
    }

    @Override // com.fusion.parser.atom.standard.InterfaceC8860e
    /* renamed from: a */
    public List mo33487a(FusionContext context, FusionScope fusionScope, int i11, LazyListNode node) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        List listM60817k = m60817k(context);
        ArrayList arrayList = null;
        if (listM60817k != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listM60817k.iterator();
            while (it.hasNext()) {
                String strM60513h = AbstractC18807q.m60513h(it.next());
                LazyListNode lazyListNodeMo32859a = strM60513h != null ? AbstractC19433b.m62333b(context).mo32859a(strM60513h) : null;
                List listM33221M = lazyListNodeMo32859a != null ? lazyListNodeMo32859a.m33221M(strM60513h, node) : null;
                if (listM33221M == null) {
                    listM33221M = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList2, listM33221M);
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    @Override // com.fusion.parser.atom.standard.InterfaceC8860e
    /* renamed from: b */
    public void mo33488b(FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List listM60817k = m60817k(context);
        if (listM60817k != null) {
            Iterator it = listM60817k.iterator();
            while (it.hasNext()) {
                String strM60513h = AbstractC18807q.m60513h(it.next());
                if (strM60513h != null) {
                    AbstractC19433b.m62333b(context).mo32860b(strM60513h);
                }
            }
        }
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f55251d.m33149f(attributeId, node);
    }

    /* renamed from: k */
    public final List m60817k(FusionContext fusionContext) {
        Object objM65737d = m65737d(this.f55251d, MixerAtomTypes.f62220d.m67188e().m67196j(), fusionContext, null);
        if (objM65737d instanceof List) {
            return (List) objM65737d;
        }
        return null;
    }
}
