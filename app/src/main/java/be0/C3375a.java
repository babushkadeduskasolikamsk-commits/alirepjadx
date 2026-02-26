package be0;

import android.view.View;
import android.view.ViewGroup;
import fe0.InterfaceC14474a;
import ie0.C15383b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.MixerView;
import ru.aliexpress.mixer.experimental.components.fusion.AbstractC20911a;
import ru.aliexpress.mixer.experimental.components.fusion.C20914d;
import ru.aliexpress.mixer.experimental.components.fusion.FusionComponent;
import ru.aliexpress.mixer.experimental.data.models.WidgetType;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;

/* renamed from: be0.a */
/* loaded from: classes3.dex */
public final class C3375a {

    /* renamed from: a */
    public static final C3375a f11905a = new C3375a();

    /* renamed from: b */
    public static final C15383b f11906b = NewMixerViewModel.f62088F.m67122a();

    /* renamed from: c */
    public static FusionComponent f11907c;

    /* renamed from: d */
    public static AbstractC20911a f11908d;

    /* renamed from: be0.a$a */
    /* loaded from: classes6.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11909a;

        static {
            int[] iArr = new int[WidgetType.values().length];
            try {
                iArr[WidgetType.FUSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WidgetType.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WidgetType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11909a = iArr;
        }
    }

    /* renamed from: a */
    public final void m15182a(View view, MixerView mixerView, NewMixerViewModel viewModel, InterfaceC14474a widget) {
        AbstractC20911a abstractC20911a;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(widget, "widget");
        int i11 = a.f11909a[widget.mo50956a().ordinal()];
        if (i11 != 1) {
            if (i11 == 2 && (abstractC20911a = f11908d) != null) {
                abstractC20911a.m66982a(view, widget.mo50957b());
                return;
            }
            return;
        }
        if (!(view instanceof C20914d)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        FusionComponent fusionComponent = f11907c;
        if (fusionComponent != null) {
            fusionComponent.m66966e((C20914d) view, mixerView, viewModel, widget);
        }
    }

    /* renamed from: b */
    public final View m15183b(ViewGroup parent, MixerView mixerView, WidgetType widgetType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        int i11 = a.f11909a[widgetType.ordinal()];
        if (i11 == 1) {
            FusionComponent fusionComponent = f11907c;
            if (fusionComponent != null) {
                return fusionComponent.m66967f(parent, mixerView);
            }
            return null;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC20911a abstractC20911a = f11908d;
        if (abstractC20911a != null) {
            return abstractC20911a.m66983b(parent, mixerView);
        }
        return null;
    }

    /* renamed from: c */
    public final FusionComponent m15184c() {
        return f11907c;
    }

    /* renamed from: d */
    public final void m15185d(AbstractC20911a component) {
        Intrinsics.checkNotNullParameter(component, "component");
        f11908d = component;
    }

    /* renamed from: e */
    public final void m15186e(FusionComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        f11907c = component;
        f11906b.m53428b(component.m66970j());
    }
}
