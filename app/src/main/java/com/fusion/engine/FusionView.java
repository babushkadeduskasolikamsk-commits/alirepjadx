package com.fusion.engine;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.fusion.FusionContext;
import com.fusion.engine.render.Rendering;
import com.fusion.engine.utils.AbstractC8671o;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import ea0.C14208h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kw.C18799i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p534qw.C20536a;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0014J7\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u0014J\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u0012J\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0012J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010/\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R@\u00108\u001a\u0010\u0012\u0004\u0012\u000201\u0018\u000100j\u0004\u0018\u0001`22\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u000201\u0018\u000100j\u0004\u0018\u0001`28\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010?\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010*\u001a\u0004\b=\u0010,\"\u0004\b>\u0010.R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020A0@8\u0006¢\u0006\f\n\u0004\b%\u0010B\u001a\u0004\bC\u0010DR\u0013\u0010I\u001a\u0004\u0018\u00010F8F¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006J"}, m57991d2 = {"Lcom/fusion/engine/FusionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/fusion/engine/FusionEngine;", "fusionEngine", "Lcom/fusion/FusionContext;", "fusionContext", "", "j", "(Lcom/fusion/engine/FusionEngine;Lcom/fusion/FusionContext;)V", "i", "(Lcom/fusion/FusionContext;)V", "k", "()V", "onAttachedToWindow", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "onDetachedFromWindow", "l", "m", "Lcom/fusion/engine/c;", "entry", "e", "(Lcom/fusion/engine/c;)V", "f", "a", "Lcom/fusion/engine/c;", "rootEntry", "b", "Z", "g", "()Z", "setAutoMeasureEnabled", "(Z)V", "isAutoMeasureEnabled", "Lea0/h;", "Lea0/g;", "Lcom/fusion/FusionLogger;", "<set-?>", "c", "Lea0/h;", "getLogger", "()Lea0/h;", "logger", "Landroid/view/View;", "d", "Landroid/view/View;", "view", "h", "setTestIdsGenerationEnabled", "isTestIdsGenerationEnabled", "Lkw/i;", "Landroidx/core/view/WindowInsetsCompat;", "Lkw/i;", "getObservableInsets", "()Lkw/i;", "observableInsets", "", "getMoleculeName", "()Ljava/lang/String;", "moleculeName", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFusionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FusionView.kt\ncom/fusion/engine/FusionView\n+ 2 FusionExtensionRegistry.kt\ncom/fusion/FusionExtensionRegistryKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n50#2:216\n50#2:218\n1#3:217\n*S KotlinDebug\n*F\n+ 1 FusionView.kt\ncom/fusion/engine/FusionView\n*L\n97#1:216\n172#1:218\n*E\n"})
/* loaded from: classes.dex */
public class FusionView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public C8635c rootEntry;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isAutoMeasureEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    public C14208h logger;

    /* renamed from: d, reason: from kotlin metadata */
    public View view;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isTestIdsGenerationEnabled;

    /* renamed from: f, reason: from kotlin metadata */
    public final C18799i observableInsets;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FusionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: b */
    public static final WindowInsetsCompat m32561b(FusionView this$0, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        this$0.observableInsets.m60491c(insets);
        return insets;
    }

    /* renamed from: e */
    public final void m32564e(C8635c entry) {
        FusionContext fusionContextM32736a = entry.m32736a();
        fusionContextM32736a.mo32413d(Reflection.getOrCreateKotlinClass(Activity.class), AbstractC8676t.m32853d(this));
        fusionContextM32736a.m32405K(new Function0<Unit>() { // from class: com.fusion.engine.FusionView$attachController$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FusionContext fusionContextM32736a2;
                C8635c c8635c = this.this$0.rootEntry;
                if (c8635c == null || (fusionContextM32736a2 = c8635c.m32736a()) == null) {
                    return;
                }
                this.this$0.m32572m(fusionContextM32736a2);
            }
        });
        AbstractC8638f.m32740a(fusionContextM32736a, this);
        if (isAttachedToWindow()) {
            fusionContextM32736a.m32408N(this);
        }
    }

    /* renamed from: f */
    public final void m32565f(C8635c entry) {
        FusionContext fusionContextM32736a = entry.m32736a();
        fusionContextM32736a.m32405K(new Function0<Unit>() { // from class: com.fusion.engine.FusionView$detachController$1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
        fusionContextM32736a.m32409O(this);
        AbstractC8638f.m32742c(fusionContextM32736a, this);
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsAutoMeasureEnabled() {
        return this.isAutoMeasureEnabled;
    }

    @Nullable
    public final C14208h getLogger() {
        return this.logger;
    }

    @Nullable
    public final String getMoleculeName() {
        FusionContext fusionContextM32736a;
        C8635c c8635c = this.rootEntry;
        if (c8635c == null || (fusionContextM32736a = c8635c.m32736a()) == null) {
            return null;
        }
        return fusionContextM32736a.mo32416g();
    }

    @NotNull
    public final C18799i getObservableInsets() {
        return this.observableInsets;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsTestIdsGenerationEnabled() {
        return this.isTestIdsGenerationEnabled;
    }

    /* renamed from: i */
    public final void m32568i(FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        this.logger = fusionContext.getLogger();
        m32571l(fusionContext);
        m32572m(fusionContext);
    }

    /* renamed from: j */
    public final void m32569j(FusionEngine fusionEngine, FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(fusionEngine, "fusionEngine");
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        m32568i(fusionContext);
    }

    /* renamed from: k */
    public final void m32570k() {
        FusionContext fusionContextM32736a;
        C8635c c8635c = this.rootEntry;
        if (c8635c == null || (fusionContextM32736a = c8635c.m32736a()) == null) {
            return;
        }
        m32572m(fusionContextM32736a);
    }

    /* renamed from: l */
    public final void m32571l(FusionContext fusionContext) {
        C8635c c8635c = this.rootEntry;
        if (Intrinsics.areEqual(c8635c != null ? c8635c.m32736a() : null, fusionContext)) {
            C8635c c8635c2 = this.rootEntry;
            if (c8635c2 != null) {
                m32564e(c8635c2);
                return;
            }
            return;
        }
        fusionContext.mo32413d(Reflection.getOrCreateKotlinClass(Activity.class), AbstractC8676t.m32853d(this));
        C8635c c8635c3 = this.rootEntry;
        if (c8635c3 != null) {
            m32565f(c8635c3);
        }
        C8635c c8635c4 = new C8635c(fusionContext);
        m32564e(c8635c4);
        this.rootEntry = c8635c4;
        this.view = null;
    }

    /* renamed from: m */
    public final void m32572m(FusionContext fusionContext) {
        FusionView fusionView;
        View viewM32770a;
        fusionContext.m32407M(fusionContext.m32433z() + 1);
        AbstractC8671o.m32820b(this, fusionContext.mo32416g());
        ViewNodeFactory viewNodeFactoryM32402H = fusionContext.m32402H();
        if (viewNodeFactoryM32402H != null) {
            fusionView = this;
            viewM32770a = Rendering.f26812a.m32770a(this.view, fusionView, fusionContext, null, viewNodeFactoryM32402H, new Function2<View, AbstractC8853p, Unit>() { // from class: com.fusion.engine.FusionView$updateView$view$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(View view, AbstractC8853p abstractC8853p) {
                    invoke2(view, abstractC8853p);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull View view, @NotNull AbstractC8853p node) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(node, "node");
                    C20536a.f60374d.mo32577S(view, node);
                }
            });
        } else {
            fusionView = this;
            viewM32770a = null;
        }
        if (viewM32770a != fusionView.view) {
            removeAllViews();
            if (viewM32770a != null) {
                addView(viewM32770a);
            }
            fusionView.view = viewM32770a;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C8635c c8635c = this.rootEntry;
        if (c8635c != null) {
            m32564e(c8635c);
        }
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8635c c8635c = this.rootEntry;
        if (c8635c != null) {
            m32565f(c8635c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        FusionContext fusionContextM32736a;
        C8635c c8635c = this.rootEntry;
        if (c8635c != null && (fusionContextM32736a = c8635c.m32736a()) != null) {
            fusionContextM32736a.m32404J();
        }
        super.onLayout(changed, left, top, right, bottom);
    }

    public final void setAutoMeasureEnabled(boolean z11) {
        this.isAutoMeasureEnabled = z11;
    }

    public final void setTestIdsGenerationEnabled(boolean z11) {
        this.isTestIdsGenerationEnabled = z11;
    }

    public /* synthetic */ FusionView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FusionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.observableInsets = new C18799i(WindowInsetsCompat.f6353b);
        ViewCompat.m7230R0(this, new InterfaceC1706u() { // from class: com.fusion.engine.e
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                return FusionView.m32561b(this.f26795a, view, windowInsetsCompat);
            }
        });
    }
}
