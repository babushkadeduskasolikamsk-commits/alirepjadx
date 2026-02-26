package fusion.p228ds.atom;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import androidx.collection.C1403q;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.nodes.attribute.InterfaceC8816f;
import da0.AbstractC13994a;
import fusion.p228ds.parser.node.old.SwitchNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22298b;
import uy.C22300d;
import uy.InterfaceC22299c;

/* renamed from: fusion.ds.atom.h */
/* loaded from: classes3.dex */
public final class C14599h extends ViewRendering {

    /* renamed from: d */
    public static final C14599h f43134d = new C14599h();

    /* renamed from: R */
    public static final void m51288R(List list, C1403q c1403q, SwitchNode switchNode, C1403q c1403q2, C1403q c1403q3) {
        InterfaceC22299c interfaceC22299cM71148b;
        C22298b c22298bM71147a;
        Long lM71150a;
        list.add(new int[0]);
        C22297a c22297aM33359g = switchNode.m33359g();
        c1403q.m5573e((c22297aM33359g == null || (c22298bM71147a = c22297aM33359g.m71147a()) == null || (lM71150a = c22298bM71147a.m71150a()) == null) ? 0 : (int) lM71150a.longValue());
        C22297a c22297aM33359g2 = switchNode.m33359g();
        c1403q2.m5573e((c22297aM33359g2 == null || (interfaceC22299cM71148b = c22297aM33359g2.m71148b()) == null) ? 0 : (int) interfaceC22299cM71148b.mo71154a());
        Long l11 = (Long) switchNode.m51511D().getValue();
        c1403q3.m5573e(l11 != null ? (int) l11.longValue() : 0);
    }

    /* renamed from: T */
    private final int[] m51289T(long j11) {
        C1403q c1403q = new C1403q(0, 1, null);
        if ((4 & j11) != 0) {
            c1403q.m5573e(R.attr.state_checked);
        }
        if ((1 & j11) != 0) {
            c1403q.m5573e(-16842910);
        }
        if ((j11 & 2) != 0) {
            c1403q.m5573e(R.attr.state_pressed);
        }
        return AbstractC13994a.m49553a(c1403q);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C14600i mo22295B(FusionView fusionView, SwitchNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C14600i(context);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo32623C(C14600i view, SwitchNode node) {
        C22298b c22298bM71147a;
        C22298b c22298bM71147a2;
        C22298b c22298bM71147a3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.mo33039q().m33389b().mo33159c() || node.m51509B().mo33159c() || node.m51511D().mo33159c() || node.m51510C().mo33159c()) {
            Context context = view.getContext();
            ArrayList arrayList = new ArrayList();
            AbstractC22301e.b bVarM71151b = null;
            C1403q c1403q = new C1403q(0, 1, null);
            C1403q c1403q2 = new C1403q(0, 1, null);
            C1403q c1403q3 = new C1403q(0, 1, null);
            List<SwitchNode.StatePalette> list = (List) node.m51509B().getValue();
            if (list != null) {
                for (SwitchNode.StatePalette statePalette : list) {
                    arrayList.add(f43134d.m51289T(statePalette.m51515c()));
                    Long lM51514b = statePalette.m51514b();
                    c1403q.m5573e(lM51514b != null ? (int) lM51514b.longValue() : 0);
                    Long lM51513a = statePalette.m51513a();
                    c1403q2.m5573e(lM51513a != null ? (int) lM51513a.longValue() : 0);
                    Long lM51516d = statePalette.m51516d();
                    c1403q3.m5573e(lM51516d != null ? (int) lM51516d.longValue() : 0);
                }
            }
            m51288R(arrayList, c1403q, node, c1403q2, c1403q3);
            ColorStateList colorStateList = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q));
            ColorStateList colorStateList2 = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q2));
            Intrinsics.checkNotNull(context);
            C22297a c22297aM33359g = node.m33359g();
            C22300d c22300dM71149c = c22297aM33359g != null ? c22297aM33359g.m71149c() : null;
            C22297a c22297aM33359g2 = node.m33359g();
            AbstractC22301e.b bVarM71153d = (c22297aM33359g2 == null || (c22298bM71147a3 = c22297aM33359g2.m71147a()) == null) ? null : c22298bM71147a3.m71153d();
            C22297a c22297aM33359g3 = node.m33359g();
            AbstractC22301e.b bVarM71152c = (c22297aM33359g3 == null || (c22298bM71147a2 = c22297aM33359g3.m71147a()) == null) ? null : c22298bM71147a2.m71152c();
            C22297a c22297aM33359g4 = node.m33359g();
            if (c22297aM33359g4 != null && (c22298bM71147a = c22297aM33359g4.m71147a()) != null) {
                bVarM71151b = c22298bM71147a.m71151b();
            }
            view.setBackground(m32782t(context, colorStateList2, c22300dM71149c, bVarM71153d, colorStateList, bVarM71152c, bVarM71151b));
            view.m51294a((String) node.m51510C().getValue(), new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q3)));
        }
    }

    /* renamed from: S */
    public final void m51292S(C14600i c14600i, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            c14600i.setSwitched(((Boolean) interfaceC8816f.getValue()).booleanValue());
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public void mo32580V(C14600i view, SwitchNode node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        m51292S(view, node.m51512E());
    }
}
