package com.fusion.engine.render;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.Toast;
import androidx.collection.AbstractC1380b0;
import androidx.collection.C1407u;
import androidx.core.content.ContextCompat;
import com.fusion.FusionContext;
import com.fusion.engine.C8596a;
import com.fusion.engine.FusionView;
import com.fusion.engine.utils.AbstractC8658b;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8667k;
import com.fusion.engine.utils.AbstractC8668l;
import com.fusion.engine.utils.AbstractC8671o;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rw.InterfaceC21309a;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22298b;
import uy.C22300d;
import uy.C22302f;
import uy.C22303g;
import uy.C22304h;
import uy.InterfaceC22299c;

/* loaded from: classes.dex */
public abstract class ViewRendering extends Rendering {

    /* renamed from: b */
    public static final C8651a f26814b = new C8651a(null);

    /* renamed from: c */
    public static final C1407u f26815c = AbstractC1380b0.m5489a();

    /* renamed from: com.fusion.engine.render.ViewRendering$a */
    public static final class C8651a {
        public /* synthetic */ C8651a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C8651a() {
        }
    }

    /* renamed from: com.fusion.engine.render.ViewRendering$b */
    public static final class C8652b {

        /* renamed from: a */
        public final String f26816a;

        /* renamed from: b */
        public final String f26817b;

        /* renamed from: c */
        public final int f26818c;

        public C8652b(String moleculeName, String moleculeVersion, int i11) {
            Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
            Intrinsics.checkNotNullParameter(moleculeVersion, "moleculeVersion");
            this.f26816a = moleculeName;
            this.f26817b = moleculeVersion;
            this.f26818c = i11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C8652b)) {
                return false;
            }
            C8652b c8652b = (C8652b) obj;
            return Intrinsics.areEqual(this.f26816a, c8652b.f26816a) && Intrinsics.areEqual(this.f26817b, c8652b.f26817b) && this.f26818c == c8652b.f26818c;
        }

        public int hashCode() {
            return (((this.f26816a.hashCode() * 31) + this.f26817b.hashCode()) * 31) + this.f26818c;
        }

        public String toString() {
            return "ViewIdKey(moleculeName=" + this.f26816a + ", moleculeVersion=" + this.f26817b + ", factoryId=" + this.f26818c + ")";
        }
    }

    /* renamed from: G */
    public static final boolean m32771G(C22302f c22302f, View view) {
        c22302f.m71179b();
        return true;
    }

    /* renamed from: J */
    public static final void m32772J(C22302f c22302f, ViewRendering this$0, View view, View view2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        c22302f.m71179b();
        this$0.m32781N(view);
    }

    /* renamed from: x */
    public static /* synthetic */ Drawable m32775x(ViewRendering viewRendering, Context context, Long l11, C22300d c22300d, C22298b c22298b, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDrawable");
        }
        if ((i11 & 8) != 0) {
            c22298b = null;
        }
        return viewRendering.m32783u(context, l11, c22300d, c22298b);
    }

    /* renamed from: y */
    public static final void m32776y(GradientDrawable gradientDrawable, AbstractC22301e.b bVar, Context context, ColorStateList colorStateList, AbstractC22301e.b bVar2, AbstractC22301e.b bVar3) {
        if (bVar != null) {
            gradientDrawable.setStroke(AbstractC8661e.m32804f(bVar, context), colorStateList, bVar2 != null ? AbstractC8661e.m32804f(bVar2, context) : 0.0f, bVar3 != null ? AbstractC8661e.m32804f(bVar3, context) : 0.0f);
        }
    }

    /* renamed from: A */
    public void mo22294A(View view, AbstractC8853p node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        mo32707L(view, node.mo33038n());
    }

    /* renamed from: B */
    public abstract View mo22295B(FusionView fusionView, AbstractC8853p abstractC8853p);

    /* renamed from: C */
    public void mo32623C(View view, AbstractC8853p node) {
        InterfaceC22299c interfaceC22299cM71148b;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.mo33039q().m33389b().mo33159c()) {
            C22297a c22297aM33359g = node.m33359g();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackground(m32785w(context, c22297aM33359g != null ? c22297aM33359g.m71148b() : null, c22297aM33359g != null ? c22297aM33359g.m71149c() : null, c22297aM33359g != null ? c22297aM33359g.m71147a() : null));
            boolean z11 = true;
            if (c22297aM33359g == null || (interfaceC22299cM71148b = c22297aM33359g.m71148b()) == null || !interfaceC22299cM71148b.mo71155b()) {
                if ((c22297aM33359g != null ? c22297aM33359g.m71149c() : null) == null) {
                    if ((c22297aM33359g != null ? c22297aM33359g.m71147a() : null) == null) {
                        z11 = false;
                    }
                }
            }
            view.setClipToOutline(z11);
        }
    }

    /* renamed from: D */
    public void mo32705D(View view, InterfaceC8816f isEnabled) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        if (isEnabled.mo33159c()) {
            Boolean bool = (Boolean) isEnabled.getValue();
            view.setEnabled(bool != null ? bool.booleanValue() : true);
        }
    }

    /* renamed from: E */
    public void mo32624E(View view, AbstractC8853p node) {
        int i11;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        C8652b c8652bM32786z = m32786z(node, node.m33360h());
        C1407u c1407u = f26815c;
        int iM5474a = c1407u.m5474a(c8652bM32786z);
        if (iM5474a >= 0) {
            i11 = c1407u.f4782c[iM5474a];
        } else {
            int iGenerateViewId = View.generateViewId();
            c1407u.m5598n(c8652bM32786z, iGenerateViewId);
            i11 = iGenerateViewId;
        }
        view.setId(i11);
    }

    /* renamed from: F */
    public final void m32777F(View view, final C22302f c22302f) {
        if (c22302f != null) {
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.fusion.engine.render.d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return ViewRendering.m32771G(c22302f, view2);
                }
            });
        } else {
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
        }
    }

    /* renamed from: H */
    public void mo32706H(View view, C22302f c22302f) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* renamed from: I */
    public final void m32778I(final View view, final C22302f c22302f) {
        if (c22302f != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.fusion.engine.render.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewRendering.m32772J(c22302f, this, view, view2);
                }
            });
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    /* renamed from: K */
    public final void m32779K(View view, AbstractC8853p abstractC8853p) {
        if (abstractC8853p.mo33039q().m33396i().mo33159c()) {
            C22304h c22304h = (C22304h) abstractC8853p.mo33039q().m33396i().getValue();
            AbstractC8671o.m32820b(view, c22304h != null ? c22304h.m71187b() : null);
            view.setContentDescription(c22304h != null ? c22304h.m71186a() : null);
        }
    }

    /* renamed from: L */
    public void mo32707L(View view, AbstractC8853p.e tapAttributes) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        m32778I(view, tapAttributes.m33387c());
        m32777F(view, tapAttributes.m33385a());
        mo32706H(view, tapAttributes.m33386b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: M */
    public final void m32780M(View view, AbstractC8853p abstractC8853p) {
        Integer numValueOf;
        AbstractC22301e.b bVar;
        AbstractC22301e.b bVar2;
        AbstractC8853p.f fVarMo33039q = abstractC8853p.mo33039q();
        InterfaceC8816f interfaceC8816fM33394g = fVarMo33039q.m33394g();
        if (interfaceC8816fM33394g.mo33159c()) {
            AbstractC8676t.m32858i(view, (C22303g) interfaceC8816fM33394g.getValue());
        }
        InterfaceC8816f interfaceC8816fM33388a = fVarMo33039q.m33388a();
        if (interfaceC8816fM33388a.mo33159c()) {
            Float f11 = (Float) interfaceC8816fM33388a.getValue();
            view.setAlpha(f11 != null ? f11.floatValue() : 1.0f);
        }
        InterfaceC8816f interfaceC8816fM33395h = fVarMo33039q.m33395h();
        if (interfaceC8816fM33395h.mo33159c()) {
            Double d11 = (Double) interfaceC8816fM33395h.getValue();
            view.setRotation(d11 != null ? (float) d11.doubleValue() : 0.0f);
        }
        InterfaceC8816f interfaceC8816fM33393f = fVarMo33039q.m33393f();
        if (interfaceC8816fM33393f.mo33159c() && (bVar2 = (AbstractC22301e.b) interfaceC8816fM33393f.getValue()) != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setMinimumWidth(AbstractC8661e.m32804f(bVar2, context));
        }
        InterfaceC8816f interfaceC8816fM33392e = fVarMo33039q.m33392e();
        if (interfaceC8816fM33392e.mo33159c() && (bVar = (AbstractC22301e.b) interfaceC8816fM33392e.getValue()) != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view.setMinimumHeight(AbstractC8661e.m32804f(bVar, context2));
        }
        boolean z11 = view instanceof InterfaceC21309a;
        Integer numValueOf2 = null;
        if (z11 && fVarMo33039q.m33391d().mo33159c()) {
            AbstractC22301e.b bVar3 = (AbstractC22301e.b) fVarMo33039q.m33391d().getValue();
            if (bVar3 != null) {
                Context context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                numValueOf = Integer.valueOf(AbstractC8661e.m32804f(bVar3, context3));
            } else {
                numValueOf = null;
            }
            ((InterfaceC21309a) view).setMaximumWidth(numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
        }
        if (z11 && fVarMo33039q.m33390c().mo33159c()) {
            AbstractC22301e.b bVar4 = (AbstractC22301e.b) fVarMo33039q.m33390c().getValue();
            if (bVar4 != null) {
                Context context4 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                numValueOf2 = Integer.valueOf(AbstractC8661e.m32804f(bVar4, context4));
            }
            ((InterfaceC21309a) view).setMaximumHeight(numValueOf2 != null ? numValueOf2.intValue() : Integer.MAX_VALUE);
        }
    }

    /* renamed from: N */
    public final Object m32781N(View view) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (C8596a.m32573a()) {
                String strM32819a = AbstractC8671o.m32819a(view);
                if (strM32819a == null) {
                    strM32819a = "null";
                }
                Toast.makeText(view.getContext(), strM32819a, 0).show();
                ClipboardManager clipboardManager = (ClipboardManager) ContextCompat.m6908l(view.getContext(), ClipboardManager.class);
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("testId", strM32819a));
                }
            }
            return Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* renamed from: O */
    public void mo32580V(View view, AbstractC8853p node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        m32780M(view, node);
        mo32705D(view, node.mo33039q().m33397j());
        mo32623C(view, node);
        mo32624E(view, node);
        m32779K(view, node);
    }

    @Override // com.fusion.engine.render.Rendering
    /* renamed from: l */
    public final View mo32764l(FusionView fusionView, AbstractC8853p node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        InterfaceC8816f interfaceC8816fM33398k = node.mo33039q().m33398k();
        if (interfaceC8816fM33398k.mo33159c() && Intrinsics.areEqual((Boolean) interfaceC8816fM33398k.getValue(), Boolean.FALSE)) {
            return null;
        }
        View viewMo22295B = mo22295B(fusionView, node);
        mo22294A(viewMo22295B, node);
        return viewMo22295B;
    }

    @Override // com.fusion.engine.render.Rendering
    /* renamed from: q */
    public final void mo32769q(View view, AbstractC8853p node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        InterfaceC8816f interfaceC8816fM33399l = node.mo33039q().m33399l();
        if (interfaceC8816fM33399l.mo33159c()) {
            Boolean bool = (Boolean) interfaceC8816fM33399l.getValue();
            view.setVisibility(bool != null ? bool.booleanValue() : true ? 0 : 8);
        }
        if (view.getVisibility() == 0) {
            mo32580V(view, node, fusionView);
        }
    }

    /* renamed from: t */
    public final Drawable m32782t(Context context, final ColorStateList colorStateList, C22300d c22300d, AbstractC22301e.b bVar, ColorStateList colorStateList2, AbstractC22301e.b bVar2, AbstractC22301e.b bVar3) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (colorStateList == null && c22300d == null && bVar == null && colorStateList2 == null) {
            return null;
        }
        return m32784v(context, new Function1<GradientDrawable, Unit>() { // from class: com.fusion.engine.render.ViewRendering$createDrawable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GradientDrawable gradientDrawable) {
                invoke2(gradientDrawable);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull GradientDrawable createDrawable) {
                Intrinsics.checkNotNullParameter(createDrawable, "$this$createDrawable");
                createDrawable.setColor(colorStateList);
            }
        }, c22300d, bVar, colorStateList2, bVar2, bVar3);
    }

    /* renamed from: u */
    public final Drawable m32783u(Context context, Long l11, C22300d c22300d, C22298b c22298b) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m32782t(context, AbstractC8658b.m32793a(l11), c22300d, c22298b != null ? c22298b.m71153d() : null, AbstractC8658b.m32793a(c22298b != null ? c22298b.m71150a() : null), c22298b != null ? c22298b.m71152c() : null, c22298b != null ? c22298b.m71151b() : null);
    }

    /* renamed from: v */
    public final Drawable m32784v(Context context, Function1 function1, C22300d c22300d, AbstractC22301e.b bVar, ColorStateList colorStateList, AbstractC22301e.b bVar2, AbstractC22301e.b bVar3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        AbstractC8667k.m32814a(gradientDrawable, context, c22300d);
        function1.invoke(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        AbstractC8667k.m32814a(gradientDrawable2, context, c22300d);
        m32776y(gradientDrawable2, bVar, context, colorStateList, bVar2, bVar3);
        return new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
    }

    /* renamed from: w */
    public final Drawable m32785w(Context context, final InterfaceC22299c interfaceC22299c, C22300d c22300d, C22298b c22298b) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (interfaceC22299c == null && c22298b == null && c22300d == null) {
            return null;
        }
        return m32784v(context, new Function1<GradientDrawable, Unit>() { // from class: com.fusion.engine.render.ViewRendering$createDrawable$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GradientDrawable gradientDrawable) {
                invoke2(gradientDrawable);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull GradientDrawable createDrawable) {
                Intrinsics.checkNotNullParameter(createDrawable, "$this$createDrawable");
                InterfaceC22299c interfaceC22299c2 = interfaceC22299c;
                if (interfaceC22299c2 instanceof InterfaceC22299c.d) {
                    createDrawable.setColor(AbstractC8658b.m32793a(Long.valueOf(((InterfaceC22299c.d) interfaceC22299c2).m71167c())));
                } else if (interfaceC22299c2 instanceof InterfaceC22299c.c.C23848c) {
                    createDrawable.setColors(AbstractC8668l.m32815a((InterfaceC22299c.c.C23848c) interfaceC22299c2));
                    createDrawable.setOrientation(AbstractC8668l.m32816b((InterfaceC22299c.c.C23848c) interfaceC22299c));
                }
            }
        }, c22300d, c22298b != null ? c22298b.m71153d() : null, AbstractC8658b.m32793a(c22298b != null ? c22298b.m71150a() : null), c22298b != null ? c22298b.m71152c() : null, c22298b != null ? c22298b.m71151b() : null);
    }

    /* renamed from: z */
    public final C8652b m32786z(AbstractC8853p abstractC8853p, FusionContext fusionContext) {
        return new C8652b(fusionContext.mo32416g(), fusionContext.mo32415f(), abstractC8853p.m33362k().m33382c().m65738e());
    }
}
