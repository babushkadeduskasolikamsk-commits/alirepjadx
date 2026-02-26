package fusion.p228ds.atom;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.collection.AbstractC1391h;
import androidx.collection.C1403q;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8667k;
import com.fusion.nodes.attribute.InterfaceC8816f;
import da0.AbstractC13994a;
import fusion.p228ds.parser.node.old.RadioButtonNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22298b;
import uy.C22300d;
import uy.InterfaceC22299c;

/* renamed from: fusion.ds.atom.f */
/* loaded from: classes3.dex */
public final class C14597f extends ViewRendering {

    /* renamed from: d */
    public static final C14597f f43129d = new C14597f();

    /* renamed from: S */
    public static final void m51281S(List list, C1403q c1403q, RadioButtonNode radioButtonNode, C1403q c1403q2, List list2) {
        InterfaceC22299c interfaceC22299cM71148b;
        C22298b c22298bM71147a;
        Long lM71150a;
        int iMo71154a = 0;
        list.add(new int[0]);
        C22297a c22297aM33359g = radioButtonNode.m33359g();
        c1403q.m5573e((c22297aM33359g == null || (c22298bM71147a = c22297aM33359g.m71147a()) == null || (lM71150a = c22298bM71147a.m71150a()) == null) ? 0 : (int) lM71150a.longValue());
        C22297a c22297aM33359g2 = radioButtonNode.m33359g();
        if (c22297aM33359g2 != null && (interfaceC22299cM71148b = c22297aM33359g2.m71148b()) != null) {
            iMo71154a = (int) interfaceC22299cM71148b.mo71154a();
        }
        c1403q2.m5573e(iMo71154a);
        list2.add(new AbstractC22301e.b.C23849b(2.0d));
    }

    /* renamed from: U */
    private final int[] m51282U(long j11) {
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

    /* renamed from: P */
    public final Drawable m51283P(Context context, List states, AbstractC1391h colors, C22300d c22300d, List borderWidths, AbstractC1391h borderColors) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(borderWidths, "borderWidths");
        Intrinsics.checkNotNullParameter(borderColors, "borderColors");
        if (c22300d == null) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        int size = states.size();
        for (int i11 = 0; i11 < size; i11++) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            AbstractC8667k.m32814a(gradientDrawable, context, c22300d);
            gradientDrawable.setColor(colors.m5524a(i11));
            AbstractC22301e.b bVar = (AbstractC22301e.b) borderWidths.get(i11);
            stateListDrawable.addState((int[]) states.get(i11), new InsetDrawable((Drawable) gradientDrawable, bVar != null ? AbstractC8661e.m32804f(bVar, context) : 0));
        }
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        int size2 = states.size();
        for (int i12 = 0; i12 < size2; i12++) {
            int[] iArr = (int[]) states.get(i12);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            AbstractC8667k.m32814a(gradientDrawable2, context, c22300d);
            AbstractC22301e.b bVar2 = (AbstractC22301e.b) borderWidths.get(i12);
            gradientDrawable2.setStroke(bVar2 != null ? AbstractC8661e.m32804f(bVar2, context) : 0, borderColors.m5524a(i12));
            Unit unit = Unit.INSTANCE;
            stateListDrawable2.addState(iArr, gradientDrawable2);
        }
        return new LayerDrawable(new StateListDrawable[]{stateListDrawable2, stateListDrawable});
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public C14598g mo22295B(FusionView fusionView, RadioButtonNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C14598g(context);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public void mo32623C(C14598g view, RadioButtonNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.mo33039q().m33389b().mo33159c() || node.m51499B().mo33159c() || node.mo33039q().m33394g().mo33159c()) {
            Context context = view.getContext();
            List arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            C1403q c1403q2 = new C1403q(0, 1, null);
            List arrayList2 = new ArrayList();
            List<RadioButtonNode.C14631a> list = (List) node.m51499B().getValue();
            if (list != null) {
                for (RadioButtonNode.C14631a c14631a : list) {
                    arrayList.add(f43129d.m51282U(c14631a.m51505d()));
                    Long lM51503b = c14631a.m51503b();
                    c1403q.m5573e(lM51503b != null ? (int) lM51503b.longValue() : 0);
                    Long lM51502a = c14631a.m51502a();
                    c1403q2.m5573e(lM51502a != null ? (int) lM51502a.longValue() : 0);
                    AbstractC22301e.b bVarM51504c = c14631a.m51504c();
                    if (bVarM51504c == null) {
                        bVarM51504c = new AbstractC22301e.b.C23849b(2.0d);
                    }
                    arrayList2.add(bVarM51504c);
                }
            }
            m51281S(arrayList, c1403q, node, c1403q2, arrayList2);
            if (arrayList.size() != c1403q.m5525b()) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & border colors (" + c1403q.m5525b() + "\n               sizes must be the same\n            ").toString());
            }
            if (arrayList.size() != arrayList2.size()) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & border widths (" + arrayList2.size() + ")\n               sizes must be the same\n            ").toString());
            }
            if (arrayList.size() == c1403q2.m5525b()) {
                Intrinsics.checkNotNull(context);
                C22297a c22297aM33359g = node.m33359g();
                view.setBackground(m51283P(context, arrayList, c1403q2, c22297aM33359g != null ? c22297aM33359g.m71149c() : null, arrayList2, c1403q));
                return;
            }
            throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & background colors (" + c1403q.m5525b() + ")\n               sizes must be the same\n            ").toString());
        }
    }

    /* renamed from: T */
    public final void m51286T(C14598g c14598g, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            c14598g.setChecked((RadioButtonNode.IsChecked) interfaceC8816f.getValue());
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public void mo32580V(C14598g view, RadioButtonNode node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        m51286T(view, node.m51500C());
    }
}
