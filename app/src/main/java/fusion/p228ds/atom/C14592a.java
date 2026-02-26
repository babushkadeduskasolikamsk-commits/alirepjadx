package fusion.p228ds.atom;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8658b;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8674r;
import com.fusion.engine.utils.AbstractC8675s;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8851n;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import fusion.p228ds.parser.node.old.C14633b;
import kotlin.jvm.internal.Intrinsics;
import u90.C22059a;
import u90.C22061c;
import u90.C22062d;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22298b;
import uy.C22300d;
import uy.C22303g;
import uy.InterfaceC22299c;
import wd0.AbstractC22736d;
import xd0.C22974a;

/* renamed from: fusion.ds.atom.a */
/* loaded from: classes3.dex */
public final class C14592a extends ViewRendering {

    /* renamed from: d */
    public static final C14592a f43118d = new C14592a();

    /* renamed from: U */
    public static /* synthetic */ void m51254U(C14592a c14592a, View view, C14633b c14633b, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        c14592a.m51259T(view, c14633b, z11);
    }

    /* renamed from: P */
    public final boolean m51255P(C14633b c14633b) {
        return ((Boolean) c14633b.m51538O().getValue()).booleanValue() && c14633b.m51535L().getValue() != null;
    }

    /* renamed from: Q */
    public final boolean m51256Q(C14633b c14633b) {
        return c14633b.m51538O().mo33159c() || c14633b.m51535L().mo33159c();
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public ButtonView mo22295B(FusionView fusionView, C14633b node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        View viewInflate = LayoutInflater.from(fusionView.getContext()).inflate(AbstractC22736d.f67556a, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type fusion.ds.atom.ButtonView");
        ButtonView buttonView = (ButtonView) viewInflate;
        TextView textView = buttonView.getViews().f68222g;
        Intrinsics.checkNotNull(textView);
        AbstractC8675s.m32849n(textView, null, null);
        return buttonView;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo32623C(ButtonView view, C14633b node) {
        C22298b c22298bM71147a;
        C22298b c22298bM71147a2;
        C22298b c22298bM71147a3;
        Long lM71150a;
        C22298b c22298bM71147a4;
        InterfaceC22299c interfaceC22299cM71148b;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.mo33039q().m33389b().mo33159c() || node.m51534K().mo33159c() || node.m51529F().mo33159c()) {
            C22297a c22297aM33359g = node.m33359g();
            AbstractC22301e.b bVarM71151b = null;
            Long lValueOf = (c22297aM33359g == null || (interfaceC22299cM71148b = c22297aM33359g.m71148b()) == null) ? null : Long.valueOf(interfaceC22299cM71148b.mo71154a());
            C22061c c22061c = (C22061c) node.m51534K().getValue();
            Long lM70333a = c22061c != null ? c22061c.m70333a() : null;
            C22061c c22061c2 = (C22061c) node.m51529F().getValue();
            ColorStateList colorStateListM51260V = m51260V(lValueOf, lM70333a, c22061c2 != null ? c22061c2.m70333a() : null);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C22297a c22297aM33359g2 = node.m33359g();
            C22300d c22300dM71149c = c22297aM33359g2 != null ? c22297aM33359g2.m71149c() : null;
            C22297a c22297aM33359g3 = node.m33359g();
            AbstractC22301e.b bVarM71153d = (c22297aM33359g3 == null || (c22298bM71147a4 = c22297aM33359g3.m71147a()) == null) ? null : c22298bM71147a4.m71153d();
            C22297a c22297aM33359g4 = node.m33359g();
            ColorStateList colorStateListM32793a = (c22297aM33359g4 == null || (c22298bM71147a3 = c22297aM33359g4.m71147a()) == null || (lM71150a = c22298bM71147a3.m71150a()) == null) ? null : AbstractC8658b.m32793a(lM71150a);
            C22297a c22297aM33359g5 = node.m33359g();
            AbstractC22301e.b bVarM71152c = (c22297aM33359g5 == null || (c22298bM71147a2 = c22297aM33359g5.m71147a()) == null) ? null : c22298bM71147a2.m71152c();
            C22297a c22297aM33359g6 = node.m33359g();
            if (c22297aM33359g6 != null && (c22298bM71147a = c22297aM33359g6.m71147a()) != null) {
                bVarM71151b = c22298bM71147a.m71151b();
            }
            view.setBackground(m32782t(context, colorStateListM51260V, c22300dM71149c, bVarM71153d, colorStateListM32793a, bVarM71152c, bVarM71151b));
            view.setClipToOutline(false);
        }
    }

    /* renamed from: T */
    public final void m51259T(View view, C14633b c14633b, boolean z11) {
        view.setVisibility(m51255P(c14633b) ? 4 : 0);
    }

    /* renamed from: V */
    public final ColorStateList m51260V(Long l11, Long l12, Long l13) {
        if (l11 == null && l12 == null && l13 == null) {
            return null;
        }
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_pressed}, new int[0]};
        int iLongValue = l11 != null ? (int) l11.longValue() : 0;
        return new ColorStateList(iArr, new int[]{l13 != null ? (int) l13.longValue() : iLongValue, l12 != null ? (int) l12.longValue() : iLongValue, iLongValue});
    }

    /* renamed from: W */
    public final void m51261W(TextView textView, C14633b c14633b) {
        String strM70325i;
        Number numberValueOf;
        if (c14633b.m51525B().mo33159c()) {
            C22059a c22059a = (C22059a) c14633b.m51525B().getValue();
            if (c22059a == null || (strM70325i = c22059a.m70325i()) == null || strM70325i.length() == 0) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            textView.setText(AbstractC8674r.m32825b(c22059a.m70325i(), c22059a.m70318b(), 0, 4, null));
            AbstractC8675s.m32849n(textView, c22059a.m70318b(), null);
            AbstractC8676t.m32858i(textView, c22059a.m70322f());
            AbstractC22301e abstractC22301eM70323g = c22059a.m70323g();
            AbstractC22301e.b bVar = abstractC22301eM70323g instanceof AbstractC22301e.b ? (AbstractC22301e.b) abstractC22301eM70323g : null;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setBackground(ViewRendering.m32775x(this, context, c22059a.m70317a(), new C22300d(bVar, bVar, bVar, bVar), null, 8, null));
            AbstractC22301e abstractC22301eM70319c = c22059a.m70319c();
            if (abstractC22301eM70319c != null) {
                Context context2 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                numberValueOf = Integer.valueOf(AbstractC8661e.m32805g(abstractC22301eM70319c, context2));
            } else {
                numberValueOf = Float.valueOf(6.0f);
            }
            textView.setTranslationX(numberValueOf.floatValue());
            textView.setTranslationY(-numberValueOf.floatValue());
        }
    }

    /* renamed from: X */
    public final void m51262X(TextView textView, C14633b c14633b) {
        CharSequence charSequence = (CharSequence) c14633b.m51526C().getValue();
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(8);
            return;
        }
        m51259T(textView, c14633b, c14633b.m51526C().mo33159c());
        AbstractC8675s.m32841f(textView, c14633b.m51526C(), c14633b.m51527D());
        m51267c0(textView, c14633b, c14633b.m51527D(), c14633b.m51528E());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m51263Y(android.widget.ImageView r20, fusion.p228ds.parser.node.old.C14633b r21) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fusion.p228ds.atom.C14592a.m51263Y(android.widget.ImageView, fusion.ds.parser.node.old.b):void");
    }

    /* renamed from: Z */
    public final void m51264Z(C22974a c22974a, C14633b c14633b) {
        int iM32805g;
        int iM32805g2;
        Long lM70338a;
        Long lM70339b;
        Boolean boolM70342e;
        AbstractC22301e abstractC22301eM70341d;
        AbstractC22301e abstractC22301eM70340c;
        if (m51256Q(c14633b)) {
            if (!m51255P(c14633b)) {
                c22974a.getRoot().setClickable(true);
                ImageView progress = c22974a.f68221f;
                Intrinsics.checkNotNullExpressionValue(progress, "progress");
                progress.setVisibility(8);
                c22974a.f68221f.setImageDrawable(null);
                return;
            }
            c22974a.getRoot().setClickable(false);
            ImageView progress2 = c22974a.f68221f;
            Intrinsics.checkNotNullExpressionValue(progress2, "progress");
            progress2.setVisibility(0);
            Context context = c22974a.f68221f.getContext();
            C22062d c22062d = (C22062d) c14633b.m51535L().getValue();
            if (c22062d == null || (abstractC22301eM70340c = c22062d.m70340c()) == null) {
                iM32805g = 0;
            } else {
                Intrinsics.checkNotNull(context);
                iM32805g = AbstractC8661e.m32805g(abstractC22301eM70340c, context);
            }
            if (c22062d == null || (abstractC22301eM70341d = c22062d.m70341d()) == null) {
                iM32805g2 = 0;
            } else {
                Intrinsics.checkNotNull(context);
                iM32805g2 = AbstractC8661e.m32805g(abstractC22301eM70341d, context);
            }
            boolean zBooleanValue = (c22062d == null || (boolM70342e = c22062d.m70342e()) == null) ? false : boolM70342e.booleanValue();
            int iLongValue = (c22062d == null || (lM70339b = c22062d.m70339b()) == null) ? 0 : (int) lM70339b.longValue();
            int iLongValue2 = (c22062d == null || (lM70338a = c22062d.m70338a()) == null) ? 0 : (int) lM70338a.longValue();
            int i11 = (iM32805g + iM32805g2) * 2;
            ImageView progress3 = c22974a.f68221f;
            Intrinsics.checkNotNullExpressionValue(progress3, "progress");
            AbstractC8676t.m32855f(progress3, Integer.valueOf(i11), Integer.valueOf(i11));
            CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(context);
            circularProgressDrawable.setColorSchemeColors(iLongValue);
            float f11 = iM32805g;
            circularProgressDrawable.setCenterRadius(f11);
            float f12 = iM32805g2;
            circularProgressDrawable.setStrokeWidth(f12);
            if (zBooleanValue) {
                circularProgressDrawable.setStrokeCap(Paint.Cap.ROUND);
            }
            CircularProgressDrawable circularProgressDrawable2 = new CircularProgressDrawable(context);
            circularProgressDrawable2.setColorSchemeColors(iLongValue2);
            circularProgressDrawable2.setAlpha(Color.alpha(iLongValue2));
            circularProgressDrawable2.setCenterRadius(f11);
            circularProgressDrawable2.setStrokeWidth(f12);
            circularProgressDrawable2.m13184e(0.0f, 1.0f);
            LayerDrawable layerDrawable = new LayerDrawable(new CircularProgressDrawable[]{circularProgressDrawable2, circularProgressDrawable});
            layerDrawable.setBounds(0, 0, i11, i11);
            c22974a.f68221f.setImageDrawable(layerDrawable);
            circularProgressDrawable.start();
        }
    }

    /* renamed from: a0 */
    public final void m51265a0(ButtonView buttonView, C14633b c14633b) {
        if (c14633b.mo33037j().m33376b().mo33159c() || c14633b.mo33039q().m33394g().mo33159c()) {
            AbstractC22301e abstractC22301eM33361i = c14633b.m33361i();
            if (abstractC22301eM33361i != null) {
                Context context = buttonView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iM32805g = AbstractC8661e.m32805g(abstractC22301eM33361i, context);
                buttonView.getViews().f68218c.getLayoutParams().height = iM32805g;
                buttonView.getViews().f68218c.setMinWidth(iM32805g);
            } else {
                buttonView.getViews().f68218c.getLayoutParams().height = -2;
                buttonView.getViews().f68218c.setMinWidth(0);
            }
            if (!(abstractC22301eM33361i instanceof AbstractC22301e.b)) {
                ConstraintLayout button = buttonView.getViews().f68218c;
                Intrinsics.checkNotNullExpressionValue(button, "button");
                AbstractC8676t.m32858i(button, c14633b.m33363l());
            } else {
                ConstraintLayout button2 = buttonView.getViews().f68218c;
                Intrinsics.checkNotNullExpressionValue(button2, "button");
                C22303g c22303gM33363l = c14633b.m33363l();
                AbstractC22301e.b bVarM71183b = c22303gM33363l != null ? c22303gM33363l.m71183b() : null;
                C22303g c22303gM33363l2 = c14633b.m33363l();
                AbstractC8676t.m32857h(button2, bVarM71183b, null, c22303gM33363l2 != null ? c22303gM33363l2.m71184c() : null, null);
            }
        }
    }

    /* renamed from: b0 */
    public final void m51266b0(TextView textView, C14633b c14633b) {
        if (AbstractC8851n.m33352a((TextValue) c14633b.m51536M().getValue())) {
            textView.setVisibility(8);
            return;
        }
        m51259T(textView, c14633b, c14633b.m51536M().mo33159c());
        AbstractC8675s.m32844i(textView, c14633b.m51536M(), c14633b.m51537N(), null, 4, null);
        AbstractC8675s.m32839d(textView, c14633b.m51532I(), c14633b.m51533J());
        m51267c0(textView, c14633b, c14633b.m51537N(), c14633b.m51531H());
    }

    /* renamed from: c0 */
    public final void m51267c0(TextView textView, C14633b c14633b, InterfaceC8816f interfaceC8816f, InterfaceC8816f interfaceC8816f2) {
        if (interfaceC8816f.mo33159c() || c14633b.m51534K().mo33159c() || c14633b.m51529F().mo33159c() || interfaceC8816f2.mo33159c()) {
            TextNode.C8834a c8834a = (TextNode.C8834a) interfaceC8816f.getValue();
            Long lM33264b = c8834a.m33264b();
            C22061c c22061c = (C22061c) c14633b.m51534K().getValue();
            Long lM70335c = c22061c != null ? c22061c.m70335c() : null;
            C22061c c22061c2 = (C22061c) c14633b.m51529F().getValue();
            AbstractC8675s.m32847l(textView, c8834a.m33266d(), c8834a.m33265c(), m51260V(lM33264b, lM70335c, c22061c2 != null ? c22061c2.m70335c() : null), (AbstractC22301e.b) interfaceC8816f2.getValue());
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void mo32580V(ButtonView view, C14633b node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        m51265a0(view, node);
        C22974a views = view.getViews();
        Intrinsics.checkNotNullExpressionValue(views, "<get-views>(...)");
        m51264Z(views, node);
        TextView text = view.getViews().f68222g;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        m51266b0(text, node);
        TextView details = view.getViews().f68219d;
        Intrinsics.checkNotNullExpressionValue(details, "details");
        m51262X(details, node);
        ImageView icon = view.getViews().f68220e;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        m51263Y(icon, node);
        BadgeView badge = view.getViews().f68217b;
        Intrinsics.checkNotNullExpressionValue(badge, "badge");
        m51261W(badge, node);
    }
}
