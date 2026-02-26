package androidx.navigation.fragment;

import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavBackStackEntry;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p315j$.util.Objects;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Landroidx/navigation/NavBackStackEntry;", "entry", "Landroidx/lifecycle/s;", "invoke", "(Landroidx/navigation/NavBackStackEntry;)Landroidx/lifecycle/s;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class FragmentNavigator$fragmentViewObserver$1 extends Lambda implements Function1<NavBackStackEntry, InterfaceC2172s> {
    final /* synthetic */ FragmentNavigator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentNavigator$fragmentViewObserver$1(FragmentNavigator fragmentNavigator) {
        super(1);
        this.this$0 = fragmentNavigator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(FragmentNavigator this$0, NavBackStackEntry entry, InterfaceC2178v owner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(entry, "$entry");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME && ((List) this$0.m10724b().m10916b().getValue()).contains(entry)) {
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(entry);
                Objects.toString(owner);
            }
            this$0.m10724b().mo10627e(entry);
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(entry);
                Objects.toString(owner);
            }
            this$0.m10724b().mo10627e(entry);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final InterfaceC2172s invoke(@NotNull final NavBackStackEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        final FragmentNavigator fragmentNavigator = this.this$0;
        return new InterfaceC2172s() { // from class: androidx.navigation.fragment.e
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public final void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                FragmentNavigator$fragmentViewObserver$1.invoke$lambda$0(fragmentNavigator, entry, interfaceC2178v, event);
            }
        };
    }
}
