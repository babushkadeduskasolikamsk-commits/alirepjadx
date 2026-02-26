package fusion.p228ds.atom.laimonFresh;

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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8674r;
import com.fusion.engine.utils.AbstractC8675s;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8851n;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import kotlin.jvm.internal.Intrinsics;
import u90.C22059a;
import u90.C22061c;
import u90.C22062d;
import uy.AbstractC22301e;
import uy.C22300d;
import uy.C22303g;
import v90.C22439a;
import wd0.AbstractC22736d;

/* renamed from: fusion.ds.atom.laimonFresh.a */
/* loaded from: classes3.dex */
public final class C14605a extends ViewRendering {

    /* renamed from: d */
    public static final C14605a f43157d = new C14605a();

    /* renamed from: P */
    public final boolean m51300P(C22439a c22439a) {
        return ((Boolean) c22439a.m71651R().getValue()).booleanValue() && c22439a.m71646M().getValue() != null;
    }

    /* renamed from: Q */
    public final ColorStateList m51301Q(Long l11, Long l12, Long l13) {
        if (l11 == null && l12 == null && l13 == null) {
            return null;
        }
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_pressed}, new int[0]};
        int iLongValue = l11 != null ? (int) l11.longValue() : 0;
        return new ColorStateList(iArr, new int[]{l13 != null ? (int) l13.longValue() : iLongValue, l12 != null ? (int) l12.longValue() : iLongValue, iLongValue});
    }

    /* renamed from: R */
    public final void m51302R(View view, C22439a c22439a) {
        if (view.getVisibility() == 0) {
            view.setVisibility(m51300P(c22439a) ? 4 : 0);
        }
    }

    /* renamed from: S */
    public final boolean m51303S(C22439a c22439a) {
        return c22439a.m71651R().mo33159c() || c22439a.m71646M().mo33159c();
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public LFButtonView mo22295B(FusionView fusionView, C22439a node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        View viewInflate = LayoutInflater.from(fusionView.getContext()).inflate(AbstractC22736d.f67557b, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type fusion.ds.atom.laimonFresh.LFButtonView");
        return (LFButtonView) viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e3  */
    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo32623C(fusion.p228ds.atom.laimonFresh.LFButtonView r13, v90.C22439a r14) {
        /*
            r12 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "node"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.fusion.nodes.standard.p$f r0 = r14.mo33039q()
            com.fusion.nodes.attribute.f r0 = r0.m33389b()
            boolean r0 = r0.mo33159c()
            if (r0 != 0) goto L2d
            com.fusion.nodes.attribute.f r0 = r14.m71645L()
            boolean r0 = r0.mo33159c()
            if (r0 != 0) goto L2d
            com.fusion.nodes.attribute.f r0 = r14.m71638E()
            boolean r0 = r0.mo33159c()
            if (r0 != 0) goto L2d
            return
        L2d:
            uy.a r0 = r14.m33359g()
            r1 = 0
            if (r0 == 0) goto L43
            uy.c r0 = r0.m71148b()
            if (r0 == 0) goto L43
            long r2 = r0.mo71154a()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            goto L44
        L43:
            r0 = r1
        L44:
            com.fusion.nodes.attribute.f r2 = r14.m71645L()
            java.lang.Object r2 = r2.getValue()
            u90.c r2 = (u90.C22061c) r2
            if (r2 == 0) goto L55
            java.lang.Long r2 = r2.m70333a()
            goto L56
        L55:
            r2 = r1
        L56:
            com.fusion.nodes.attribute.f r3 = r14.m71638E()
            java.lang.Object r3 = r3.getValue()
            u90.c r3 = (u90.C22061c) r3
            if (r3 == 0) goto L67
            java.lang.Long r3 = r3.m70333a()
            goto L68
        L67:
            r3 = r1
        L68:
            android.content.res.ColorStateList r6 = r12.m51301Q(r0, r2, r3)
            com.fusion.nodes.attribute.f r0 = r14.m71650Q()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8a
            uy.e$b$b r0 = new uy.e$b$b
            r2 = 4636737291354636288(0x4059000000000000, double:100.0)
            r0.<init>(r2)
            uy.d r2 = new uy.d
            r2.<init>(r0, r0, r0, r0)
        L88:
            r7 = r2
            goto L96
        L8a:
            uy.a r0 = r14.m33359g()
            if (r0 == 0) goto L95
            uy.d r2 = r0.m71149c()
            goto L88
        L95:
            r7 = r1
        L96:
            xd0.b r0 = r13.getBinding()
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f68226d
            android.content.Context r5 = r13.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            uy.a r2 = r14.m33359g()
            if (r2 == 0) goto Lb7
            uy.b r2 = r2.m71147a()
            if (r2 == 0) goto Lb7
            uy.e$b r2 = r2.m71153d()
            r8 = r2
            goto Lb8
        Lb7:
            r8 = r1
        Lb8:
            uy.a r2 = r14.m33359g()
            if (r2 == 0) goto Ld0
            uy.b r2 = r2.m71147a()
            if (r2 == 0) goto Ld0
            java.lang.Long r2 = r2.m71150a()
            if (r2 == 0) goto Ld0
            android.content.res.ColorStateList r2 = com.fusion.engine.utils.AbstractC8658b.m32793a(r2)
            r9 = r2
            goto Ld1
        Ld0:
            r9 = r1
        Ld1:
            uy.a r2 = r14.m33359g()
            if (r2 == 0) goto Le3
            uy.b r2 = r2.m71147a()
            if (r2 == 0) goto Le3
            uy.e$b r2 = r2.m71152c()
            r10 = r2
            goto Le4
        Le3:
            r10 = r1
        Le4:
            uy.a r14 = r14.m33359g()
            if (r14 == 0) goto Lf4
            uy.b r14 = r14.m71147a()
            if (r14 == 0) goto Lf4
            uy.e$b r1 = r14.m71151b()
        Lf4:
            r4 = r12
            r11 = r1
            android.graphics.drawable.Drawable r14 = r4.m32782t(r5, r6, r7, r8, r9, r10, r11)
            r0.setBackground(r14)
            r14 = 0
            r13.setClipToOutline(r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fusion.p228ds.atom.laimonFresh.C14605a.mo32623C(fusion.ds.atom.laimonFresh.LFButtonView, v90.a):void");
    }

    /* renamed from: V */
    public final void m51306V(AppCompatTextView appCompatTextView, InterfaceC8816f interfaceC8816f) {
        String strM70325i;
        C22059a c22059a = (C22059a) interfaceC8816f.getValue();
        if (c22059a == null || (strM70325i = c22059a.m70325i()) == null || strM70325i.length() == 0) {
            appCompatTextView.setVisibility(8);
            return;
        }
        appCompatTextView.setVisibility(0);
        appCompatTextView.setText(AbstractC8674r.m32825b(c22059a.m70325i(), c22059a.m70318b(), 0, 4, null));
        AbstractC8675s.m32849n(appCompatTextView, c22059a.m70318b(), null);
        AbstractC8676t.m32858i(appCompatTextView, c22059a.m70322f());
        if (Intrinsics.areEqual(c22059a.m70324h(), Boolean.FALSE)) {
            int i11 = (int) (6 * appCompatTextView.getContext().getResources().getDisplayMetrics().density);
            AbstractC8676t.m32855f(appCompatTextView, Integer.valueOf(i11), Integer.valueOf(i11));
            appCompatTextView.setText("");
        }
        AbstractC22301e abstractC22301eM70323g = c22059a.m70323g();
        AbstractC22301e.b bVar = abstractC22301eM70323g instanceof AbstractC22301e.b ? (AbstractC22301e.b) abstractC22301eM70323g : null;
        Context context = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatTextView.setBackground(ViewRendering.m32775x(this, context, c22059a.m70317a(), new C22300d(bVar, bVar, bVar, bVar), null, 8, null));
    }

    /* renamed from: W */
    public final void m51307W(LFButtonView lFButtonView, C22439a c22439a) {
        CharSequence charSequence = (CharSequence) c22439a.m71635B().getValue();
        if (charSequence == null || charSequence.length() == 0) {
            TextView details = lFButtonView.getBinding().f68227e;
            Intrinsics.checkNotNullExpressionValue(details, "details");
            details.setVisibility(8);
        } else {
            TextView textView = lFButtonView.getBinding().f68227e;
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            AbstractC8675s.m32841f(textView, c22439a.m71635B(), c22439a.m71636C());
            f43157d.m51317g0(textView, c22439a, c22439a.m71636C(), c22439a.m71637D());
        }
    }

    /* renamed from: X */
    public final void m51308X(LFButtonView lFButtonView, C22439a c22439a) {
        Number numberValueOf;
        Number numberValueOf2 = Float.valueOf(6.0f);
        InterfaceC8816f interfaceC8816fM71639F = c22439a.m71639F();
        if (interfaceC8816fM71639F.mo33159c()) {
            AppCompatTextView appCompatTextView = lFButtonView.getBinding().f68225c;
            C14605a c14605a = f43157d;
            Intrinsics.checkNotNull(appCompatTextView);
            c14605a.m51306V(appCompatTextView, interfaceC8816fM71639F);
            C22059a c22059a = (C22059a) interfaceC8816fM71639F.getValue();
            if (c22059a == null) {
                return;
            }
            Context context = lFButtonView.getBinding().f68225c.getContext();
            AbstractC22301e abstractC22301eM70320d = c22059a.m70320d();
            if (abstractC22301eM70320d != null) {
                Intrinsics.checkNotNull(context);
                numberValueOf = Integer.valueOf(AbstractC8661e.m32805g(abstractC22301eM70320d, context));
            } else {
                numberValueOf = numberValueOf2;
            }
            AbstractC22301e abstractC22301eM70321e = c22059a.m70321e();
            if (abstractC22301eM70321e != null) {
                Intrinsics.checkNotNull(context);
                numberValueOf2 = Integer.valueOf(AbstractC8661e.m32805g(abstractC22301eM70321e, context));
            }
            appCompatTextView.setTranslationX(numberValueOf.floatValue());
            appCompatTextView.setTranslationY(-numberValueOf2.floatValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m51309Y(android.widget.ImageView r20, com.fusion.nodes.attribute.InterfaceC8816f r21, v90.C22439a r22) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fusion.p228ds.atom.laimonFresh.C14605a.m51309Y(android.widget.ImageView, com.fusion.nodes.attribute.f, v90.a):void");
    }

    /* renamed from: Z */
    public final void m51310Z(LFButtonView lFButtonView, C22439a c22439a) {
        InterfaceC8816f interfaceC8816fM71640G = c22439a.m71640G();
        if (interfaceC8816fM71640G.mo33159c()) {
            AppCompatTextView appCompatTextView = lFButtonView.getBinding().f68224b;
            C14605a c14605a = f43157d;
            Intrinsics.checkNotNull(appCompatTextView);
            c14605a.m51306V(appCompatTextView, interfaceC8816fM71640G);
            c14605a.m51302R(appCompatTextView, c22439a);
        }
    }

    /* renamed from: a0 */
    public final void m51311a0(LFButtonView lFButtonView, C22439a c22439a) {
        ImageView imageView = lFButtonView.getBinding().f68228f;
        C14605a c14605a = f43157d;
        Intrinsics.checkNotNull(imageView);
        c14605a.m51309Y(imageView, c22439a.m71641H(), c22439a);
        c14605a.m51302R(imageView, c22439a);
    }

    /* renamed from: b0 */
    public final void m51312b0(LFButtonView lFButtonView, C22439a c22439a) {
        int iM32805g;
        int iM32805g2;
        Long lM70338a;
        Long lM70339b;
        Boolean boolM70342e;
        AbstractC22301e abstractC22301eM70341d;
        AbstractC22301e abstractC22301eM70340c;
        if (m51303S(c22439a)) {
            if (!m51300P(c22439a)) {
                lFButtonView.getBinding().f68231i.setClickable(true);
                ImageView progress = lFButtonView.getBinding().f68229g;
                Intrinsics.checkNotNullExpressionValue(progress, "progress");
                progress.setVisibility(8);
                lFButtonView.getBinding().f68229g.setImageDrawable(null);
                return;
            }
            lFButtonView.getBinding().f68231i.setClickable(false);
            ImageView progress2 = lFButtonView.getBinding().f68229g;
            Intrinsics.checkNotNullExpressionValue(progress2, "progress");
            progress2.setVisibility(0);
            Context context = lFButtonView.getBinding().f68229g.getContext();
            C22062d c22062d = (C22062d) c22439a.m71646M().getValue();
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
            boolean zBooleanValue = (c22062d == null || (boolM70342e = c22062d.m70342e()) == null) ? true : boolM70342e.booleanValue();
            int iLongValue = (c22062d == null || (lM70339b = c22062d.m70339b()) == null) ? 0 : (int) lM70339b.longValue();
            int iLongValue2 = (c22062d == null || (lM70338a = c22062d.m70338a()) == null) ? 0 : (int) lM70338a.longValue();
            int i11 = (iM32805g + iM32805g2) * 2;
            ImageView progress3 = lFButtonView.getBinding().f68229g;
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
            lFButtonView.getBinding().f68229g.setImageDrawable(layerDrawable);
            circularProgressDrawable.start();
        }
    }

    /* renamed from: c0 */
    public final void m51313c0(LFButtonView lFButtonView, C22439a c22439a) {
        ImageView imageView = lFButtonView.getBinding().f68230h;
        C14605a c14605a = f43157d;
        Intrinsics.checkNotNull(imageView);
        c14605a.m51309Y(imageView, c22439a.m71647N(), c22439a);
        c14605a.m51302R(imageView, c22439a);
    }

    /* renamed from: d0 */
    public final void m51314d0(LFButtonView lFButtonView, C22439a c22439a) {
        if (c22439a.mo33037j().m33376b().mo33159c() || c22439a.mo33039q().m33394g().mo33159c()) {
            AbstractC22301e abstractC22301eM33361i = c22439a.m33361i();
            if (abstractC22301eM33361i != null) {
                Context context = lFButtonView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iM32805g = AbstractC8661e.m32805g(abstractC22301eM33361i, context);
                lFButtonView.getBinding().f68226d.getLayoutParams().height = iM32805g;
                lFButtonView.getBinding().f68226d.setMinimumWidth(iM32805g);
            } else {
                lFButtonView.getBinding().f68226d.getLayoutParams().height = -2;
                lFButtonView.getBinding().f68226d.setMinimumWidth(0);
            }
            if (!(abstractC22301eM33361i instanceof AbstractC22301e.b)) {
                ConstraintLayout buttonContainer = lFButtonView.getBinding().f68226d;
                Intrinsics.checkNotNullExpressionValue(buttonContainer, "buttonContainer");
                AbstractC8676t.m32858i(buttonContainer, c22439a.m33363l());
            } else {
                ConstraintLayout buttonContainer2 = lFButtonView.getBinding().f68226d;
                Intrinsics.checkNotNullExpressionValue(buttonContainer2, "buttonContainer");
                C22303g c22303gM33363l = c22439a.m33363l();
                AbstractC22301e.b bVarM71183b = c22303gM33363l != null ? c22303gM33363l.m71183b() : null;
                C22303g c22303gM33363l2 = c22439a.m33363l();
                AbstractC8676t.m32857h(buttonContainer2, bVarM71183b, null, c22303gM33363l2 != null ? c22303gM33363l2.m71184c() : null, null);
            }
        }
    }

    /* renamed from: e0 */
    public final void m51315e0(LFButtonView lFButtonView, C22439a c22439a) {
        if (AbstractC8851n.m33352a((TextValue) c22439a.m71648O().getValue())) {
            TextView text = lFButtonView.getBinding().f68232j;
            Intrinsics.checkNotNullExpressionValue(text, "text");
            text.setVisibility(8);
        } else {
            TextView textView = lFButtonView.getBinding().f68232j;
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            AbstractC8675s.m32844i(textView, c22439a.m71648O(), c22439a.m71649P(), null, 4, null);
            AbstractC8675s.m32839d(textView, c22439a.m71643J(), c22439a.m71644K());
            f43157d.m51317g0(textView, c22439a, c22439a.m71649P(), c22439a.m71642I());
        }
    }

    /* renamed from: f0 */
    public final void m51316f0(LFButtonView lFButtonView, C22439a c22439a) {
        CharSequence charSequence;
        m51315e0(lFButtonView, c22439a);
        m51307W(lFButtonView, c22439a);
        LinearLayoutCompat linearLayoutCompat = lFButtonView.getBinding().f68233k;
        Intrinsics.checkNotNull(linearLayoutCompat);
        linearLayoutCompat.setVisibility(AbstractC8851n.m33352a((TextValue) c22439a.m71648O().getValue()) && ((charSequence = (CharSequence) c22439a.m71635B().getValue()) == null || charSequence.length() == 0) ? 8 : 0);
        f43157d.m51302R(linearLayoutCompat, c22439a);
    }

    /* renamed from: g0 */
    public final void m51317g0(TextView textView, C22439a c22439a, InterfaceC8816f interfaceC8816f, InterfaceC8816f interfaceC8816f2) {
        InterfaceC8816f interfaceC8816fM71645L = c22439a.m71645L();
        InterfaceC8816f interfaceC8816fM71638E = c22439a.m71638E();
        if (interfaceC8816f.mo33159c() || interfaceC8816fM71645L.mo33159c() || interfaceC8816fM71638E.mo33159c() || interfaceC8816f2.mo33159c()) {
            TextNode.C8834a c8834a = (TextNode.C8834a) interfaceC8816f.getValue();
            Long lM33264b = c8834a.m33264b();
            C22061c c22061c = (C22061c) interfaceC8816fM71645L.getValue();
            Long lM70335c = c22061c != null ? c22061c.m70335c() : null;
            C22061c c22061c2 = (C22061c) interfaceC8816fM71638E.getValue();
            AbstractC8675s.m32847l(textView, c8834a.m33266d(), c8834a.m33265c(), m51301Q(lM33264b, lM70335c, c22061c2 != null ? c22061c2.m70335c() : null), (AbstractC22301e.b) interfaceC8816f2.getValue());
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void mo32580V(LFButtonView view, C22439a node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        C14605a c14605a = f43157d;
        c14605a.m51314d0(view, node);
        c14605a.m51312b0(view, node);
        c14605a.m51311a0(view, node);
        c14605a.m51316f0(view, node);
        c14605a.m51313c0(view, node);
        c14605a.m51310Z(view, node);
        c14605a.m51308X(view, node);
    }
}
