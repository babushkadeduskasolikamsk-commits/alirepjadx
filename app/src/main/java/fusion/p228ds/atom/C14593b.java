package fusion.p228ds.atom;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.collection.C1403q;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8659c;
import com.fusion.engine.utils.AbstractC8672p;
import com.fusion.nodes.attribute.InterfaceC8816f;
import da0.AbstractC13994a;
import fusion.p228ds.parser.node.old.CheckboxNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22298b;
import uy.C22300d;
import uy.InterfaceC22299c;
import wd0.AbstractC22733a;

/* renamed from: fusion.ds.atom.b */
/* loaded from: classes3.dex */
public final class C14593b extends ViewRendering {

    /* renamed from: d */
    public static final C14593b f43119d = new C14593b();

    /* renamed from: R */
    public static final void m51269R(List list, C1403q c1403q, CheckboxNode checkboxNode, C1403q c1403q2) {
        InterfaceC22299c interfaceC22299cM71148b;
        C22298b c22298bM71147a;
        Long lM71150a;
        int iMo71154a = 0;
        list.add(new int[0]);
        C22297a c22297aM33359g = checkboxNode.m33359g();
        c1403q.m5573e((c22297aM33359g == null || (c22298bM71147a = c22297aM33359g.m71147a()) == null || (lM71150a = c22298bM71147a.m71150a()) == null) ? 0 : (int) lM71150a.longValue());
        C22297a c22297aM33359g2 = checkboxNode.m33359g();
        if (c22297aM33359g2 != null && (interfaceC22299cM71148b = c22297aM33359g2.m71148b()) != null) {
            iMo71154a = (int) interfaceC22299cM71148b.mo71154a();
        }
        c1403q2.m5573e(iMo71154a);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C14594c mo22295B(FusionView fusionView, CheckboxNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C14594c(context);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo32623C(C14594c view, CheckboxNode node) {
        C22298b c22298bM71147a;
        C22298b c22298bM71147a2;
        C22298b c22298bM71147a3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.mo33039q().m33389b().mo33159c() || node.m51474B().mo33159c() || node.mo33039q().m33394g().mo33159c()) {
            Context context = view.getContext();
            ArrayList arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            C1403q c1403q2 = new C1403q(0, 1, null);
            StateListDrawable stateListDrawable = new StateListDrawable();
            List<CheckboxNode.C14626a> list = (List) node.m51474B().getValue();
            if (list != null) {
                for (CheckboxNode.C14626a c14626a : list) {
                    int[] iArrM51273T = f43119d.m51273T(c14626a.m51481e());
                    arrayList.add(iArrM51273T);
                    Long lM51478b = c14626a.m51478b();
                    c1403q.m5573e(lM51478b != null ? (int) lM51478b.longValue() : 0);
                    Long lM51477a = c14626a.m51477a();
                    c1403q2.m5573e(lM51477a != null ? (int) lM51477a.longValue() : 0);
                    Intrinsics.checkNotNull(context);
                    Drawable drawableM32795b = AbstractC8659c.m32795b(context, c14626a.m51479c());
                    if (drawableM32795b != null) {
                        Long lM51480d = c14626a.m51480d();
                        if (lM51480d != null) {
                            drawableM32795b.setTint((int) lM51480d.longValue());
                        }
                    } else {
                        drawableM32795b = null;
                    }
                    stateListDrawable.addState(iArrM51273T, drawableM32795b);
                }
            }
            m51269R(arrayList, c1403q, node, c1403q2);
            if (arrayList.size() != c1403q.m5525b()) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & border colors (" + c1403q.m5525b() + ") \n               sizes must be the same\n            ").toString());
            }
            if (arrayList.size() != c1403q2.m5525b()) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & background colors (" + c1403q.m5525b() + ") \n               sizes must be the same\n            ").toString());
            }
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
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{m32782t(context, colorStateList2, c22300dM71149c, bVarM71153d, colorStateList, bVarM71152c, (c22297aM33359g4 == null || (c22298bM71147a = c22297aM33359g4.m71147a()) == null) ? null : c22298bM71147a.m71151b()), stateListDrawable});
            AbstractC8672p.m32821a(layerDrawable, context, 1, node.m33363l());
            view.setBackground(layerDrawable);
        }
    }

    /* renamed from: S */
    public final void m51272S(C14594c c14594c, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            c14594c.setChecked((CheckboxNode.IsChecked) interfaceC8816f.getValue());
        }
    }

    /* renamed from: T */
    public final int[] m51273T(long j11) {
        C1403q c1403q = new C1403q(0, 1, null);
        if ((8 & j11) != 0) {
            c1403q.m5573e(R.attr.state_checked);
        }
        if ((1 & j11) != 0) {
            c1403q.m5573e(-16842910);
        }
        if ((2 & j11) != 0) {
            c1403q.m5573e(R.attr.state_pressed);
        }
        if ((j11 & 4) != 0) {
            c1403q.m5573e(AbstractC22733a.f67538a);
        }
        return AbstractC13994a.m49553a(c1403q);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public void mo32580V(C14594c view, CheckboxNode node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        m51272S(view, node.m51475C());
    }
}
