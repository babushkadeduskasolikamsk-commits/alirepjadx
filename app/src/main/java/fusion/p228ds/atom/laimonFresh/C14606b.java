package fusion.p228ds.atom.laimonFresh;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.C1403q;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8659c;
import com.fusion.engine.utils.AbstractC8667k;
import com.fusion.engine.utils.AbstractC8675s;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.TextNode;
import da0.AbstractC13994a;
import fusion.p228ds.parser.node.laimonFresh.LFCheckboxNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22300d;
import uy.InterfaceC22299c;
import wd0.AbstractC22733a;
import wd0.AbstractC22734b;
import wd0.AbstractC22736d;

/* renamed from: fusion.ds.atom.laimonFresh.b */
/* loaded from: classes3.dex */
public final class C14606b extends ViewRendering {

    /* renamed from: d */
    public static final C14606b f43158d = new C14606b();

    /* renamed from: R */
    public static final void m51319R(List list, C1403q c1403q, C1403q c1403q2) {
        list.add(new int[0]);
        c1403q.m5573e(0);
        c1403q2.m5573e(0);
    }

    /* renamed from: T */
    private final int[] m51320T(long j11) {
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

    /* renamed from: V */
    public static final void m51321V(List list, C1403q c1403q, LFCheckboxNode lFCheckboxNode) {
        long jLongValue;
        list.add(new int[0]);
        Long lM33264b = ((TextNode.C8834a) lFCheckboxNode.m51432C().getValue()).m33264b();
        if (lM33264b != null) {
            jLongValue = lM33264b.longValue();
        } else {
            Long lM33264b2 = TextNode.C8834a.f27436f.m33269a().m33264b();
            Intrinsics.checkNotNull(lM33264b2);
            jLongValue = lM33264b2.longValue();
        }
        c1403q.m5573e((int) jLongValue);
    }

    /* renamed from: X */
    public static final void m51322X(List list, C1403q c1403q, LFCheckboxNode lFCheckboxNode, C1403q c1403q2, Context context) {
        InterfaceC22299c interfaceC22299cM71148b;
        int iMo71154a = 0;
        list.add(new int[0]);
        C22297a c22297aM33359g = lFCheckboxNode.m33359g();
        if (c22297aM33359g != null && (interfaceC22299cM71148b = c22297aM33359g.m71148b()) != null) {
            iMo71154a = (int) interfaceC22299cM71148b.mo71154a();
        }
        c1403q.m5573e(iMo71154a);
        c1403q2.m5573e(ContextCompat.m6900d(context, AbstractC22734b.f67539a));
    }

    /* renamed from: a0 */
    public static final void m51323a0(List list, C1403q c1403q, LFCheckboxNode lFCheckboxNode) {
        list.add(new int[0]);
        Long lM33264b = ((TextNode.C8834a) lFCheckboxNode.m51435F().getValue()).m33264b();
        if (lM33264b == null) {
            lM33264b = TextNode.C8834a.f27436f.m33269a().m33264b();
            Intrinsics.checkNotNull(lM33264b);
        }
        c1403q.m5573e((int) lM33264b.longValue());
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public LFCheckBoxView mo22295B(FusionView fusionView, LFCheckboxNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        View viewInflate = LayoutInflater.from(fusionView.getContext()).inflate(AbstractC22736d.f67558c, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type fusion.ds.atom.laimonFresh.LFCheckBoxView");
        return (LFCheckBoxView) viewInflate;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo32623C(LFCheckBoxView view, LFCheckboxNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.m51433D().mo33159c()) {
            ArrayList arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            C1403q c1403q2 = new C1403q(0, 1, null);
            Context context = view.getContext();
            List<LFCheckboxNode.C14622a> list = (List) node.m51433D().getValue();
            if (list != null) {
                for (LFCheckboxNode.C14622a c14622a : list) {
                    arrayList.add(f43158d.m51320T(c14622a.m51445g()));
                    c1403q.m5573e(0);
                    Long lM51439a = c14622a.m51439a();
                    c1403q2.m5573e(lM51439a != null ? (int) lM51439a.longValue() : 0);
                }
            }
            m51319R(arrayList, c1403q, c1403q2);
            AbstractC22301e.b.C23849b c23849b = new AbstractC22301e.b.C23849b(4.0d);
            C22300d c22300d = new C22300d(c23849b, c23849b, c23849b, c23849b);
            StateListDrawable stateListDrawable = new StateListDrawable();
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                Intrinsics.checkNotNull(context);
                AbstractC8667k.m32814a(gradientDrawable, context, c22300d);
                gradientDrawable.setColor(c1403q2.m5524a(i11));
                stateListDrawable.addState((int[]) arrayList.get(i11), gradientDrawable);
            }
            view.setBackground(stateListDrawable);
        }
    }

    /* renamed from: S */
    public final void m51326S(CheckView checkView, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            checkView.setChecked((LFCheckboxNode.IsChecked) interfaceC8816f.getValue());
        }
    }

    /* renamed from: U */
    public final void m51327U(LFCheckBoxView lFCheckBoxView, LFCheckboxNode lFCheckboxNode) {
        long jLongValue;
        CharSequence charSequence = (CharSequence) lFCheckboxNode.m51431B().getValue();
        if (charSequence == null || charSequence.length() == 0) {
            TextView description = lFCheckBoxView.getViews().f68235b;
            Intrinsics.checkNotNullExpressionValue(description, "description");
            description.setVisibility(8);
            return;
        }
        if (lFCheckboxNode.m51433D().mo33159c() || lFCheckboxNode.m51432C().mo33159c() || lFCheckboxNode.m51431B().mo33159c()) {
            CharSequence charSequence2 = (CharSequence) lFCheckboxNode.m51434E().getValue();
            if (charSequence2 == null || charSequence2.length() == 0) {
                throw new IllegalArgumentException("Description can only be with title");
            }
            ArrayList arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            List<LFCheckboxNode.C14622a> list = (List) lFCheckboxNode.m51433D().getValue();
            if (list != null) {
                for (LFCheckboxNode.C14622a c14622a : list) {
                    arrayList.add(f43158d.m51320T(c14622a.m51445g()));
                    Long lM51440b = c14622a.m51440b();
                    if (lM51440b == null && (lM51440b = ((TextNode.C8834a) lFCheckboxNode.m51432C().getValue()).m33264b()) == null) {
                        Long lM33264b = TextNode.C8834a.f27436f.m33269a().m33264b();
                        Intrinsics.checkNotNull(lM33264b);
                        jLongValue = lM33264b.longValue();
                    } else {
                        jLongValue = lM51440b.longValue();
                    }
                    c1403q.m5573e((int) jLongValue);
                }
            }
            m51321V(arrayList, c1403q, lFCheckboxNode);
            ColorStateList colorStateList = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q));
            TextView description2 = lFCheckBoxView.getViews().f68235b;
            Intrinsics.checkNotNullExpressionValue(description2, "description");
            AbstractC8675s.m32841f(description2, lFCheckboxNode.m51431B(), lFCheckboxNode.m51432C());
            TextView description3 = lFCheckBoxView.getViews().f68235b;
            Intrinsics.checkNotNullExpressionValue(description3, "description");
            AbstractC8675s.m32847l(description3, ((TextNode.C8834a) lFCheckboxNode.m51432C().getValue()).m33266d(), ((TextNode.C8834a) lFCheckboxNode.m51432C().getValue()).m33265c(), colorStateList, null);
        }
    }

    /* renamed from: W */
    public final void m51328W(LFCheckBoxView lFCheckBoxView, LFCheckboxNode lFCheckboxNode) {
        if (lFCheckboxNode.mo33039q().m33389b().mo33159c() || lFCheckboxNode.m51433D().mo33159c()) {
            Context context = lFCheckBoxView.getViews().f68236c.getContext();
            ArrayList arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            C1403q c1403q2 = new C1403q(0, 1, null);
            StateListDrawable stateListDrawable = new StateListDrawable();
            List<LFCheckboxNode.C14622a> list = (List) lFCheckboxNode.m51433D().getValue();
            if (list != null) {
                for (LFCheckboxNode.C14622a c14622a : list) {
                    int[] iArrM51320T = f43158d.m51320T(c14622a.m51445g());
                    arrayList.add(iArrM51320T);
                    Long lM51442d = c14622a.m51442d();
                    c1403q2.m5573e(lM51442d != null ? (int) lM51442d.longValue() : 0);
                    Long lM51443e = c14622a.m51443e();
                    c1403q.m5573e(lM51443e != null ? (int) lM51443e.longValue() : 0);
                    Long lM51444f = c14622a.m51444f();
                    if (lM51444f != null) {
                        long jLongValue = lM51444f.longValue();
                        Intrinsics.checkNotNull(context);
                        Drawable drawableM32795b = AbstractC8659c.m32795b(context, c14622a.m51441c());
                        if (drawableM32795b != null) {
                            drawableM32795b.setTint((int) jLongValue);
                        } else {
                            drawableM32795b = null;
                        }
                        stateListDrawable.addState(iArrM51320T, drawableM32795b);
                    }
                }
            }
            m51322X(arrayList, c1403q2, lFCheckboxNode, c1403q, context);
            if (arrayList.size() != c1403q.m5525b()) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & border colors (" + c1403q.m5525b() + "\n               sizes must be the same\n            ").toString());
            }
            if (arrayList.size() != c1403q2.m5525b()) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & background colors (" + c1403q.m5525b() + ")\n               sizes must be the same\n            ").toString());
            }
            int i11 = (int) (16 * context.getResources().getDisplayMetrics().density);
            CheckView icon = lFCheckBoxView.getViews().f68236c;
            Intrinsics.checkNotNullExpressionValue(icon, "icon");
            AbstractC8676t.m32855f(icon, Integer.valueOf(i11), Integer.valueOf(i11));
            AbstractC22301e.b.C23849b c23849b = new AbstractC22301e.b.C23849b(4.0d);
            C22300d c22300d = new C22300d(c23849b, c23849b, c23849b, c23849b);
            ColorStateList colorStateList = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q));
            ColorStateList colorStateList2 = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q2));
            Intrinsics.checkNotNull(context);
            lFCheckBoxView.getViews().f68236c.setBackground(new LayerDrawable(new Drawable[]{m32782t(context, colorStateList2, c22300d, new AbstractC22301e.b.C23849b(1.0d), colorStateList, null, null), stateListDrawable}));
        }
    }

    /* renamed from: Y */
    public final void m51329Y(LFCheckBoxView lFCheckBoxView, LFCheckboxNode lFCheckboxNode) {
        if (lFCheckboxNode.m51437H().mo33159c()) {
            ViewGroup.LayoutParams layoutParams = lFCheckBoxView.getViews().f68238e.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) layoutParams;
            ViewGroup.LayoutParams layoutParams2 = lFCheckBoxView.getViews().f68236c.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.C1493b c1493b2 = (ConstraintLayout.C1493b) layoutParams2;
            int i11 = (int) (4 * lFCheckBoxView.getContext().getResources().getDisplayMetrics().density);
            if (Intrinsics.areEqual(lFCheckboxNode.m51437H().getValue(), Boolean.TRUE)) {
                c1493b.f5750q = 0;
                c1493b.f5751r = lFCheckBoxView.getViews().f68236c.getId();
                c1493b.setMarginStart(0);
                c1493b.setMarginEnd(i11);
                c1493b2.f5759z = 1.0f;
            } else {
                c1493b.f5749p = lFCheckBoxView.getViews().f68236c.getId();
                c1493b.f5752s = 0;
                c1493b.setMarginStart(i11);
                c1493b.setMarginEnd(0);
                c1493b2.f5759z = 0.0f;
            }
            lFCheckBoxView.getViews().f68238e.setLayoutParams(c1493b);
            lFCheckBoxView.getViews().f68236c.setLayoutParams(c1493b2);
        }
    }

    /* renamed from: Z */
    public final void m51330Z(LFCheckBoxView lFCheckBoxView, LFCheckboxNode lFCheckboxNode) {
        long jLongValue;
        CharSequence charSequence = (CharSequence) lFCheckboxNode.m51434E().getValue();
        if (charSequence == null || charSequence.length() == 0) {
            TextView title = lFCheckBoxView.getViews().f68238e;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            title.setVisibility(8);
            return;
        }
        if (lFCheckboxNode.m51433D().mo33159c() || lFCheckboxNode.m51435F().mo33159c() || lFCheckboxNode.m51434E().mo33159c()) {
            ArrayList arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            List<LFCheckboxNode.C14622a> list = (List) lFCheckboxNode.m51433D().getValue();
            if (list != null) {
                for (LFCheckboxNode.C14622a c14622a : list) {
                    arrayList.add(f43158d.m51320T(c14622a.m51445g()));
                    Long lM51446h = c14622a.m51446h();
                    if (lM51446h == null && (lM51446h = ((TextNode.C8834a) lFCheckboxNode.m51435F().getValue()).m33264b()) == null) {
                        Long lM33264b = TextNode.C8834a.f27436f.m33269a().m33264b();
                        Intrinsics.checkNotNull(lM33264b);
                        jLongValue = lM33264b.longValue();
                    } else {
                        jLongValue = lM51446h.longValue();
                    }
                    c1403q.m5573e((int) jLongValue);
                }
            }
            m51323a0(arrayList, c1403q, lFCheckboxNode);
            ColorStateList colorStateList = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q));
            TextView title2 = lFCheckBoxView.getViews().f68238e;
            Intrinsics.checkNotNullExpressionValue(title2, "title");
            AbstractC8675s.m32841f(title2, lFCheckboxNode.m51434E(), lFCheckboxNode.m51435F());
            TextView title3 = lFCheckBoxView.getViews().f68238e;
            Intrinsics.checkNotNullExpressionValue(title3, "title");
            AbstractC8675s.m32847l(title3, ((TextNode.C8834a) lFCheckboxNode.m51435F().getValue()).m33266d(), ((TextNode.C8834a) lFCheckboxNode.m51435F().getValue()).m33265c(), colorStateList, null);
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void mo32580V(LFCheckBoxView view, LFCheckboxNode node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        CheckView icon = view.getViews().f68236c;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        m51326S(icon, node.m51436G());
        C14606b c14606b = f43158d;
        c14606b.m51330Z(view, node);
        c14606b.m51327U(view, node);
        c14606b.m51328W(view, node);
        c14606b.m51329Y(view, node);
    }
}
