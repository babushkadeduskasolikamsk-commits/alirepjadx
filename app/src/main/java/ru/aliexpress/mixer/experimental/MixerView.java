package ru.aliexpress.mixer.experimental;

import ae0.C0203a;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ge0.AbstractC14822d;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;
import ue0.C22213a;
import ue0.C22214b;

@Metadata(m57990d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\f0\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\f2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0019J!\u0010#\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J#\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020%2\b\u0010+\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010\u0019J\u000f\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u0019J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u0019R(\u0010:\u001a\u0002028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u00104\u0012\u0004\b9\u0010\u0019\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010>\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u00106\"\u0004\b=\u00108R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010F\u001a\n C*\u0004\u0018\u00010B0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010K\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bH\u0010I\u0012\u0004\bJ\u0010\u0019R\u0018\u0010M\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010RR\u0014\u0010W\u001a\u00020T8&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006X"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/MixerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/ViewGroup;", "parent", "", "g", "(Landroid/view/ViewGroup;)V", "Lkotlin/Function1;", "Lae0/a;", "action", "o", "(Lkotlin/jvm/functions/Function1;)V", "Lge0/d;", "templateLoadingResult", "f", "(Lge0/d;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "n", "template", "oldTemplate", "i", "(Lae0/a;Lae0/a;)V", "Lfe0/a;", "oldWidget", "newWidget", "j", "(Lfe0/a;Lfe0/a;)V", "rootWidget", "oldRootWidget", "Landroid/view/View;", "m", "(Lfe0/a;Lfe0/a;)Landroid/view/View;", "l", "r", "q", "", "a", "Z", "getUseExactSizeForRender", "()Z", "setUseExactSizeForRender", "(Z)V", "getUseExactSizeForRender$annotations", "useExactSizeForRender", "b", "h", "setAutoMeasureEnabled", "isAutoMeasureEnabled", "c", "Landroid/util/SparseArray;", "restoredState", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "d", "Landroid/view/LayoutInflater;", "inflater", "Lue0/a;", "e", "Lue0/a;", "getBinding$annotations", "binding", "Lae0/a;", "lastTemplate", "Lkotlinx/coroutines/v1;", "Lkotlinx/coroutines/v1;", "templateJob", "loadingStateJob", "Landroid/view/View;", "currentRootView", "Lru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel;", "getViewModel", "()Lru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel;", "viewModel", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMixerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixerView.kt\nru/aliexpress/mixer/experimental/MixerView\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,240:1\n48#2:241\n48#2:242\n*S KotlinDebug\n*F\n+ 1 MixerView.kt\nru/aliexpress/mixer/experimental/MixerView\n*L\n154#1:241\n199#1:242\n*E\n"})
/* loaded from: classes3.dex */
public abstract class MixerView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean useExactSizeForRender;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isAutoMeasureEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    public SparseArray restoredState;

    /* renamed from: d, reason: from kotlin metadata */
    public final LayoutInflater inflater;

    /* renamed from: e, reason: from kotlin metadata */
    public final C22213a binding;

    /* renamed from: f, reason: from kotlin metadata */
    public C0203a lastTemplate;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC18512v1 templateJob;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC18512v1 loadingStateJob;

    /* renamed from: i, reason: from kotlin metadata */
    public View currentRootView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MixerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.useExactSizeForRender = true;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.inflater = layoutInflaterFrom;
        C22213a c22213aM70852c = C22213a.m70852c(layoutInflaterFrom, this, true);
        Intrinsics.checkNotNullExpressionValue(c22213aM70852c, "inflate(...)");
        this.binding = c22213aM70852c;
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC20908c(this));
    }

    private static /* synthetic */ void getBinding$annotations() {
    }

    @Deprecated(message = "An old thing we don't know what it's for. No longer in use")
    public static /* synthetic */ void getUseExactSizeForRender$annotations() {
    }

    /* renamed from: k */
    public static final void m66929k(View view) {
        view.requestLayout();
    }

    /* renamed from: p */
    public static /* synthetic */ void m66930p(MixerView mixerView, Function1 function1, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeOnTemplateState");
        }
        if ((i11 & 1) != 0) {
            function1 = new Function1<C0203a, Unit>() { // from class: ru.aliexpress.mixer.experimental.MixerView$subscribeOnTemplateState$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C0203a c0203a) {
                    invoke2(c0203a);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable C0203a c0203a) {
                }
            };
        }
        mixerView.m66938o(function1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray container) {
        try {
            super.dispatchRestoreInstanceState(container);
        } catch (Exception e11) {
            Log.e("Mixer", "Cannot restore state", e11);
            container = null;
        }
        this.restoredState = container;
    }

    /* renamed from: f */
    public void m66931f(AbstractC14822d templateLoadingResult) {
        Intrinsics.checkNotNullParameter(templateLoadingResult, "templateLoadingResult");
    }

    /* renamed from: g */
    public void mo20771g(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C22214b.m70855c(this.inflater, parent, true);
    }

    public final boolean getUseExactSizeForRender() {
        return this.useExactSizeForRender;
    }

    @NotNull
    public abstract NewMixerViewModel getViewModel();

    /* renamed from: h, reason: from getter */
    public final boolean getIsAutoMeasureEnabled() {
        return this.isAutoMeasureEnabled;
    }

    /* renamed from: i */
    public final void m66933i(C0203a template, C0203a oldTemplate) {
        m66934j(oldTemplate != null ? oldTemplate.m668f() : null, template.m668f());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m66934j(fe0.InterfaceC14474a r5, fe0.InterfaceC14474a r6) {
        /*
            r4 = this;
            android.view.View r0 = r4.m66936m(r6, r5)
            ue0.a r1 = r4.binding
            android.widget.FrameLayout r1 = r1.f65909b
            java.lang.String r2 = "contentContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            kotlin.sequences.Sequence r1 = androidx.core.view.ViewGroupKt.m7411a(r1)
            java.lang.Object r1 = kotlin.sequences.SequencesKt.firstOrNull(r1)
            android.view.View r1 = (android.view.View) r1
            ue0.a r3 = r4.binding
            android.widget.FrameLayout r3 = r3.f65909b
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            int r2 = r3.getChildCount()
            if (r2 != 0) goto L25
            goto L35
        L25:
            ru.aliexpress.mixer.experimental.data.models.WidgetType r2 = r6.mo50956a()
            if (r5 == 0) goto L30
            ru.aliexpress.mixer.experimental.data.models.WidgetType r5 = r5.mo50956a()
            goto L31
        L30:
            r5 = 0
        L31:
            if (r2 != r5) goto L35
            if (r1 == r0) goto L49
        L35:
            android.widget.FrameLayout$LayoutParams r5 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r5.<init>(r1, r1)
            ue0.a r1 = r4.binding
            android.widget.FrameLayout r1 = r1.f65909b
            r1.removeAllViews()
            ue0.a r1 = r4.binding
            android.widget.FrameLayout r1 = r1.f65909b
            r1.addView(r0, r5)
        L49:
            if (r0 == 0) goto L6c
            be0.a r5 = be0.C3375a.f11905a
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel r1 = r4.getViewModel()
            r5.m15182a(r0, r4, r1, r6)
            r4.m66935l()
            ru.aliexpress.mixer.experimental.f r5 = new ru.aliexpress.mixer.experimental.f
            r5.<init>()
            r0.post(r5)
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel r5 = r4.getViewModel()
            ge0.d r5 = r5.m67095M0()
            if (r5 == 0) goto L6c
            r4.m66931f(r5)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.MixerView.m66934j(fe0.a, fe0.a):void");
    }

    /* renamed from: l */
    public final void m66935l() {
        SparseArray sparseArray = this.restoredState;
        if (sparseArray != null) {
            dispatchRestoreInstanceState(sparseArray);
        }
        this.restoredState = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m66936m(fe0.InterfaceC14474a r4, fe0.InterfaceC14474a r5) {
        /*
            r3 = this;
            android.view.View r0 = r3.currentRootView
            if (r0 == 0) goto L21
            ru.aliexpress.mixer.experimental.data.models.WidgetType r1 = r4.mo50956a()
            if (r5 == 0) goto Lf
            ru.aliexpress.mixer.experimental.data.models.WidgetType r2 = r5.mo50956a()
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r1 != r2) goto L21
            java.lang.String r1 = r4.mo50957b()
            java.lang.String r5 = r5.mo50957b()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 == 0) goto L21
            goto L2b
        L21:
            be0.a r5 = be0.C3375a.f11905a
            ru.aliexpress.mixer.experimental.data.models.WidgetType r4 = r4.mo50956a()
            android.view.View r0 = r5.m15183b(r3, r3, r4)
        L2b:
            r3.currentRootView = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.MixerView.m66936m(fe0.a, fe0.a):android.view.View");
    }

    /* renamed from: n */
    public final void m66937n() {
        this.loadingStateJob = getViewModel().m67106Y0(new Function1<Boolean, Unit>() { // from class: ru.aliexpress.mixer.experimental.MixerView$subscribeOnLoadingState$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z11) {
                FrameLayout progressView = this.this$0.binding.f65910c;
                Intrinsics.checkNotNullExpressionValue(progressView, "progressView");
                progressView.setVisibility(z11 ? 0 : 8);
                FrameLayout contentContainer = this.this$0.binding.f65909b;
                Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
                contentContainer.setVisibility(z11 ? 8 : 0);
            }
        });
    }

    /* renamed from: o */
    public void m66938o(final Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.templateJob = getViewModel().m67107Z0(new Function1<C0203a, Unit>() { // from class: ru.aliexpress.mixer.experimental.MixerView$subscribeOnTemplateState$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0203a c0203a) {
                invoke2(c0203a);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable C0203a c0203a) {
                if (c0203a != null) {
                    MixerView mixerView = this.this$0;
                    mixerView.m66933i(c0203a, mixerView.lastTemplate);
                }
                this.this$0.lastTemplate = c0203a;
                action.invoke(c0203a);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        FrameLayout progressView = this.binding.f65910c;
        Intrinsics.checkNotNullExpressionValue(progressView, "progressView");
        if (progressView.getChildCount() == 0) {
            FrameLayout progressView2 = this.binding.f65910c;
            Intrinsics.checkNotNullExpressionValue(progressView2, "progressView");
            mo20771g(progressView2);
        }
        m66930p(this, null, 1, null);
        m66937n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m66940r();
        m66939q();
    }

    /* renamed from: q */
    public final void m66939q() {
        InterfaceC18512v1 interfaceC18512v1 = this.loadingStateJob;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.loadingStateJob = null;
    }

    /* renamed from: r */
    public final void m66940r() {
        InterfaceC18512v1 interfaceC18512v1 = this.templateJob;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.templateJob = null;
    }

    public final void setAutoMeasureEnabled(boolean z11) {
        this.isAutoMeasureEnabled = z11;
    }

    public final void setUseExactSizeForRender(boolean z11) {
        this.useExactSizeForRender = z11;
    }
}
