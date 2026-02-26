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
import androidx.collection.AbstractC1391h;
import androidx.collection.C1403q;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8659c;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8667k;
import com.fusion.engine.utils.AbstractC8672p;
import com.fusion.engine.utils.AbstractC8675s;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8851n;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import da0.AbstractC13994a;
import fusion.p228ds.parser.node.laimonFresh.LFRadioButtonNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22298b;
import uy.C22300d;
import uy.C22303g;
import uy.InterfaceC22299c;
import wd0.AbstractC22736d;

/* renamed from: fusion.ds.atom.laimonFresh.e */
/* loaded from: classes3.dex */
public final class C14609e extends ViewRendering {

    /* renamed from: d */
    public static final C14609e f43162d = new C14609e();

    /* renamed from: P */
    private final Drawable m51338P(Context context, List list, AbstractC1391h abstractC1391h, C22300d c22300d, List list2, AbstractC1391h abstractC1391h2) {
        if (c22300d == null) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            AbstractC8667k.m32814a(gradientDrawable, context, c22300d);
            gradientDrawable.setColor(abstractC1391h.m5524a(i11));
            stateListDrawable.addState((int[]) list.get(i11), gradientDrawable);
        }
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            int[] iArr = (int[]) list.get(i12);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            AbstractC8667k.m32814a(gradientDrawable2, context, c22300d);
            m51339Q(gradientDrawable2, list2, context, abstractC1391h2, i12);
            Unit unit = Unit.INSTANCE;
            stateListDrawable2.addState(iArr, gradientDrawable2);
        }
        return new LayerDrawable(new StateListDrawable[]{stateListDrawable, stateListDrawable2});
    }

    /* renamed from: Q */
    public static final void m51339Q(GradientDrawable gradientDrawable, List list, Context context, AbstractC1391h abstractC1391h, int i11) {
        AbstractC22301e.b bVar = (AbstractC22301e.b) list.get(i11);
        if (bVar != null) {
            gradientDrawable.setStroke(AbstractC8661e.m32804f(bVar, context), abstractC1391h.m5524a(i11));
        }
    }

    /* renamed from: T */
    public static final void m51340T(List list, C1403q c1403q, C1403q c1403q2) {
        list.add(new int[0]);
        c1403q.m5573e(0);
        c1403q2.m5573e(0);
    }

    /* renamed from: V */
    private final int[] m51341V(long j11) {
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

    /* renamed from: X */
    public static final void m51342X(List list, C1403q c1403q, LFRadioButtonNode lFRadioButtonNode) {
        long jLongValue;
        list.add(new int[0]);
        Long lM33264b = ((TextNode.C8834a) lFRadioButtonNode.m51451C().getValue()).m33264b();
        if (lM33264b != null) {
            jLongValue = lM33264b.longValue();
        } else {
            Long lM33264b2 = TextNode.C8834a.f27436f.m33269a().m33264b();
            Intrinsics.checkNotNull(lM33264b2);
            jLongValue = lM33264b2.longValue();
        }
        c1403q.m5573e((int) jLongValue);
    }

    /* renamed from: Z */
    public static final void m51343Z(List list, C1403q c1403q, LFRadioButtonNode lFRadioButtonNode, C1403q c1403q2, List list2) {
        InterfaceC22299c interfaceC22299cM71148b;
        C22298b c22298bM71147a;
        Long lM71150a;
        int iMo71154a = 0;
        list.add(new int[0]);
        C22297a c22297aM33359g = lFRadioButtonNode.m33359g();
        c1403q.m5573e((c22297aM33359g == null || (c22298bM71147a = c22297aM33359g.m71147a()) == null || (lM71150a = c22298bM71147a.m71150a()) == null) ? 0 : (int) lM71150a.longValue());
        C22297a c22297aM33359g2 = lFRadioButtonNode.m33359g();
        if (c22297aM33359g2 != null && (interfaceC22299cM71148b = c22297aM33359g2.m71148b()) != null) {
            iMo71154a = (int) interfaceC22299cM71148b.mo71154a();
        }
        c1403q2.m5573e(iMo71154a);
        list2.add(new AbstractC22301e.b.C23849b(1.0d));
    }

    /* renamed from: c0 */
    public static final void m51344c0(List list, C1403q c1403q, LFRadioButtonNode lFRadioButtonNode) {
        list.add(new int[0]);
        Long lM33264b = ((TextNode.C8834a) lFRadioButtonNode.m51458J().getValue()).m33264b();
        if (lM33264b == null) {
            lM33264b = TextNode.C8834a.f27436f.m33269a().m33264b();
            Intrinsics.checkNotNull(lM33264b);
        }
        c1403q.m5573e((int) lM33264b.longValue());
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public LFRadioButtonView mo22295B(FusionView fusionView, LFRadioButtonNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        View viewInflate = LayoutInflater.from(fusionView.getContext()).inflate(AbstractC22736d.f67559d, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type fusion.ds.atom.laimonFresh.LFRadioButtonView");
        return (LFRadioButtonView) viewInflate;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo32623C(LFRadioButtonView view, LFRadioButtonNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.m51456H().mo33159c()) {
            ArrayList arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            C1403q c1403q2 = new C1403q(0, 1, null);
            Context context = view.getContext();
            List<LFRadioButtonNode.C14624a> list = (List) node.m51456H().getValue();
            if (list != null) {
                for (LFRadioButtonNode.C14624a c14624a : list) {
                    arrayList.add(f43162d.m51341V(c14624a.m51469h()));
                    Long lM51463b = c14624a.m51463b();
                    c1403q.m5573e(lM51463b != null ? (int) lM51463b.longValue() : 0);
                    Long lM51462a = c14624a.m51462a();
                    c1403q2.m5573e(lM51462a != null ? (int) lM51462a.longValue() : 0);
                }
            }
            m51340T(arrayList, c1403q, c1403q2);
            StateListDrawable stateListDrawable = new StateListDrawable();
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                Intrinsics.checkNotNull(context);
                C22297a c22297aM33359g = node.m33359g();
                AbstractC8667k.m32814a(gradientDrawable, context, c22297aM33359g != null ? c22297aM33359g.m71149c() : null);
                gradientDrawable.setColor(c1403q2.m5524a(i11));
                stateListDrawable.addState((int[]) arrayList.get(i11), gradientDrawable);
            }
            view.setBackground(stateListDrawable);
        }
    }

    /* renamed from: U */
    public final void m51347U(RadioView radioView, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            radioView.setChecked((LFRadioButtonNode.IsChecked) interfaceC8816f.getValue());
        }
    }

    /* renamed from: W */
    public final void m51348W(TextView textView, LFRadioButtonNode lFRadioButtonNode) {
        long jLongValue;
        CharSequence charSequence = (CharSequence) lFRadioButtonNode.m51450B().getValue();
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(8);
            return;
        }
        if (lFRadioButtonNode.m51456H().mo33159c() || lFRadioButtonNode.m51451C().mo33159c() || lFRadioButtonNode.m51450B().mo33159c()) {
            if (AbstractC8851n.m33352a((TextValue) lFRadioButtonNode.m51457I().getValue())) {
                throw new IllegalArgumentException("Description can only be with title");
            }
            ArrayList arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            List<LFRadioButtonNode.C14624a> list = (List) lFRadioButtonNode.m51456H().getValue();
            if (list != null) {
                for (LFRadioButtonNode.C14624a c14624a : list) {
                    arrayList.add(f43162d.m51341V(c14624a.m51469h()));
                    Long lM51464c = c14624a.m51464c();
                    if (lM51464c == null && (lM51464c = ((TextNode.C8834a) lFRadioButtonNode.m51451C().getValue()).m33264b()) == null) {
                        Long lM33264b = TextNode.C8834a.f27436f.m33269a().m33264b();
                        Intrinsics.checkNotNull(lM33264b);
                        jLongValue = lM33264b.longValue();
                    } else {
                        jLongValue = lM51464c.longValue();
                    }
                    c1403q.m5573e((int) jLongValue);
                }
            }
            m51342X(arrayList, c1403q, lFRadioButtonNode);
            ColorStateList colorStateList = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q));
            AbstractC8675s.m32841f(textView, lFRadioButtonNode.m51450B(), lFRadioButtonNode.m51451C());
            AbstractC8675s.m32847l(textView, ((TextNode.C8834a) lFRadioButtonNode.m51451C().getValue()).m33266d(), ((TextNode.C8834a) lFRadioButtonNode.m51451C().getValue()).m33265c(), colorStateList, null);
        }
    }

    /* renamed from: Y */
    public final void m51349Y(RadioView radioView, LFRadioButtonNode lFRadioButtonNode) {
        if (lFRadioButtonNode.mo33039q().m33389b().mo33159c() || lFRadioButtonNode.m51456H().mo33159c() || lFRadioButtonNode.m51453E().mo33159c()) {
            Context context = radioView.getContext();
            List arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            C1403q c1403q2 = new C1403q(0, 1, null);
            List arrayList2 = new ArrayList();
            StateListDrawable stateListDrawable = new StateListDrawable();
            List<LFRadioButtonNode.C14624a> list = (List) lFRadioButtonNode.m51456H().getValue();
            if (list != null) {
                for (LFRadioButtonNode.C14624a c14624a : list) {
                    int[] iArrM51341V = f43162d.m51341V(c14624a.m51469h());
                    arrayList.add(iArrM51341V);
                    Long lM51466e = c14624a.m51466e();
                    c1403q.m5573e(lM51466e != null ? (int) lM51466e.longValue() : 0);
                    Long lM51465d = c14624a.m51465d();
                    c1403q2.m5573e(lM51465d != null ? (int) lM51465d.longValue() : 0);
                    AbstractC22301e.b bVarM51467f = c14624a.m51467f();
                    if (bVarM51467f == null) {
                        bVarM51467f = new AbstractC22301e.b.C23849b(0.0d);
                    }
                    arrayList2.add(bVarM51467f);
                    Long lM51468g = c14624a.m51468g();
                    if (lM51468g != null) {
                        long jLongValue = lM51468g.longValue();
                        Intrinsics.checkNotNull(context);
                        Drawable drawableM32795b = AbstractC8659c.m32795b(context, (String) lFRadioButtonNode.m51452D().getValue());
                        if (drawableM32795b != null) {
                            drawableM32795b.setTint((int) jLongValue);
                        } else {
                            drawableM32795b = null;
                        }
                        stateListDrawable.addState(iArrM51341V, drawableM32795b);
                    }
                }
            }
            m51343Z(arrayList, c1403q, lFRadioButtonNode, c1403q2, arrayList2);
            if (arrayList.size() != c1403q.m5525b()) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & border colors (" + c1403q.m5525b() + "\n               sizes must be the same\n            ").toString());
            }
            if (arrayList.size() != arrayList2.size()) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & border widths (" + arrayList2.size() + ")\n               sizes must be the same\n            ").toString());
            }
            if (arrayList.size() == c1403q2.m5525b()) {
                AbstractC8676t.m32856g(radioView, (AbstractC22301e) lFRadioButtonNode.m51455G().getValue(), (AbstractC22301e) lFRadioButtonNode.m51455G().getValue());
                AbstractC22301e.b bVar = (AbstractC22301e.b) lFRadioButtonNode.m51453E().getValue();
                Intrinsics.checkNotNull(context);
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{m51338P(context, arrayList, c1403q2, new C22300d(bVar, bVar, bVar, bVar), arrayList2, c1403q), stateListDrawable});
                if (lFRadioButtonNode.m51454F().mo33159c()) {
                    AbstractC22301e.b bVar2 = (AbstractC22301e.b) lFRadioButtonNode.m51454F().getValue();
                    AbstractC8672p.m32821a(layerDrawable, context, 1, new C22303g(bVar2, bVar2, bVar2, bVar2));
                }
                radioView.setBackground(layerDrawable);
                return;
            }
            throw new IllegalArgumentException(StringsKt.trimIndent("\n               States (" + arrayList.size() + ") & background colors (" + c1403q.m5525b() + ")\n               sizes must be the same\n            ").toString());
        }
    }

    /* renamed from: a0 */
    public final void m51350a0(LFRadioButtonView lFRadioButtonView, LFRadioButtonNode lFRadioButtonNode) {
        if (lFRadioButtonNode.m51460L().mo33159c()) {
            ViewGroup.LayoutParams layoutParams = lFRadioButtonView.getViews().f68243e.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) layoutParams;
            ViewGroup.LayoutParams layoutParams2 = lFRadioButtonView.getViews().f68241c.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.C1493b c1493b2 = (ConstraintLayout.C1493b) layoutParams2;
            int i11 = (int) (4 * lFRadioButtonView.getContext().getResources().getDisplayMetrics().density);
            if (Intrinsics.areEqual(lFRadioButtonNode.m51460L().getValue(), Boolean.TRUE)) {
                c1493b.f5750q = 0;
                c1493b.f5751r = lFRadioButtonView.getViews().f68241c.getId();
                c1493b.setMarginStart(0);
                c1493b.setMarginEnd(i11);
                c1493b2.f5759z = 1.0f;
            } else {
                c1493b.f5749p = lFRadioButtonView.getViews().f68241c.getId();
                c1493b.f5752s = 0;
                c1493b.setMarginStart(i11);
                c1493b.setMarginEnd(0);
                c1493b2.f5759z = 0.0f;
            }
            lFRadioButtonView.getViews().f68243e.setLayoutParams(c1493b);
            lFRadioButtonView.getViews().f68241c.setLayoutParams(c1493b2);
        }
    }

    /* renamed from: b0 */
    public final void m51351b0(TextView textView, LFRadioButtonNode lFRadioButtonNode) {
        long jLongValue;
        if (AbstractC8851n.m33352a((TextValue) lFRadioButtonNode.m51457I().getValue())) {
            textView.setVisibility(8);
            return;
        }
        if (lFRadioButtonNode.m51456H().mo33159c() || lFRadioButtonNode.m51458J().mo33159c() || lFRadioButtonNode.m51457I().mo33159c()) {
            ArrayList arrayList = new ArrayList();
            C1403q c1403q = new C1403q(0, 1, null);
            List<LFRadioButtonNode.C14624a> list = (List) lFRadioButtonNode.m51456H().getValue();
            if (list != null) {
                for (LFRadioButtonNode.C14624a c14624a : list) {
                    arrayList.add(f43162d.m51341V(c14624a.m51469h()));
                    Long lM51470i = c14624a.m51470i();
                    if (lM51470i == null && (lM51470i = ((TextNode.C8834a) lFRadioButtonNode.m51458J().getValue()).m33264b()) == null) {
                        Long lM33264b = TextNode.C8834a.f27436f.m33269a().m33264b();
                        Intrinsics.checkNotNull(lM33264b);
                        jLongValue = lM33264b.longValue();
                    } else {
                        jLongValue = lM51470i.longValue();
                    }
                    c1403q.m5573e((int) jLongValue);
                }
            }
            m51344c0(arrayList, c1403q, lFRadioButtonNode);
            ColorStateList colorStateList = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), AbstractC13994a.m49553a(c1403q));
            AbstractC8675s.m32844i(textView, lFRadioButtonNode.m51457I(), lFRadioButtonNode.m51458J(), null, 4, null);
            AbstractC8675s.m32847l(textView, ((TextNode.C8834a) lFRadioButtonNode.m51458J().getValue()).m33266d(), ((TextNode.C8834a) lFRadioButtonNode.m51458J().getValue()).m33265c(), colorStateList, null);
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void mo32580V(LFRadioButtonView view, LFRadioButtonNode node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        RadioView icon = view.getViews().f68241c;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        m51347U(icon, node.m51459K());
        m51350a0(view, node);
        RadioView icon2 = view.getViews().f68241c;
        Intrinsics.checkNotNullExpressionValue(icon2, "icon");
        m51349Y(icon2, node);
        TextView title = view.getViews().f68244f;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        m51351b0(title, node);
        TextView description = view.getViews().f68240b;
        Intrinsics.checkNotNullExpressionValue(description, "description");
        m51348W(description, node);
    }
}
