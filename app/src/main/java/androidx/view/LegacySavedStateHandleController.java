package androidx.view;

import android.os.Bundle;
import androidx.view.C2768c;
import androidx.view.InterfaceC2770e;
import androidx.view.LegacySavedStateHandleController;
import androidx.view.Lifecycle;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LegacySavedStateHandleController {

    /* renamed from: a */
    public static final LegacySavedStateHandleController f7728a = new LegacySavedStateHandleController();

    /* renamed from: androidx.lifecycle.LegacySavedStateHandleController$a */
    public static final class C2120a implements C2768c.a {
        @Override // androidx.view.C2768c.a
        /* renamed from: a */
        public void mo10256a(InterfaceC2770e owner) throws NoSuchMethodException, SecurityException {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (!(owner instanceof InterfaceC2179v0)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            C2177u0 c2177u0Mo1134W = ((InterfaceC2179v0) owner).mo1134W();
            C2768c c2768cMo1138e0 = owner.mo1138e0();
            Iterator it = c2177u0Mo1134W.m10423c().iterator();
            while (it.hasNext()) {
                AbstractC2165o0 abstractC2165o0M10422b = c2177u0Mo1134W.m10422b((String) it.next());
                Intrinsics.checkNotNull(abstractC2165o0M10422b);
                LegacySavedStateHandleController.m10253a(abstractC2165o0M10422b, c2768cMo1138e0, owner.mo1133U1());
            }
            if (c2177u0Mo1134W.m10423c().isEmpty()) {
                return;
            }
            c2768cMo1138e0.m13080i(C2120a.class);
        }
    }

    /* renamed from: a */
    public static final void m10253a(AbstractC2165o0 viewModel, C2768c registry, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.m10399O("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.getIsAttached()) {
            return;
        }
        savedStateHandleController.m10299a(registry, lifecycle);
        f7728a.m10255c(registry, lifecycle);
    }

    /* renamed from: b */
    public static final SavedStateHandleController m10254b(C2768c registry, Lifecycle lifecycle, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNull(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, C2155j0.f7827f.m10374a(registry.m13074b(str), bundle));
        savedStateHandleController.m10299a(registry, lifecycle);
        f7728a.m10255c(registry, lifecycle);
        return savedStateHandleController;
    }

    /* renamed from: c */
    public final void m10255c(final C2768c c2768c, final Lifecycle lifecycle) throws NoSuchMethodException, SecurityException {
        Lifecycle.State stateMo10258b = lifecycle.mo10258b();
        if (stateMo10258b == Lifecycle.State.INITIALIZED || stateMo10258b.isAtLeast(Lifecycle.State.STARTED)) {
            c2768c.m13080i(C2120a.class);
        } else {
            lifecycle.mo10257a(new InterfaceC2172s() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.view.InterfaceC2172s
                /* renamed from: g */
                public void mo1155g(InterfaceC2178v source, Lifecycle.Event event) throws NoSuchMethodException, SecurityException {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_START) {
                        lifecycle.mo10260d(this);
                        c2768c.m13080i(LegacySavedStateHandleController.C2120a.class);
                    }
                }
            });
        }
    }
}
