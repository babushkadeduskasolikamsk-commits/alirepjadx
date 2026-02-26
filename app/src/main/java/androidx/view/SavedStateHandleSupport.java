package androidx.view;

import android.os.Bundle;
import androidx.view.C2169q0;
import androidx.view.C2768c;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p483p3.C20044c;

/* loaded from: classes.dex */
public abstract class SavedStateHandleSupport {

    /* renamed from: a */
    public static final AbstractC20042a.b f7770a = new C2130b();

    /* renamed from: b */
    public static final AbstractC20042a.b f7771b = new C2131c();

    /* renamed from: c */
    public static final AbstractC20042a.b f7772c = new C2129a();

    /* renamed from: androidx.lifecycle.SavedStateHandleSupport$a */
    public static final class C2129a implements AbstractC20042a.b {
    }

    /* renamed from: androidx.lifecycle.SavedStateHandleSupport$b */
    public static final class C2130b implements AbstractC20042a.b {
    }

    /* renamed from: androidx.lifecycle.SavedStateHandleSupport$c */
    public static final class C2131c implements AbstractC20042a.b {
    }

    /* renamed from: a */
    public static final C2155j0 m10302a(InterfaceC2770e interfaceC2770e, InterfaceC2179v0 interfaceC2179v0, String str, Bundle bundle) {
        SavedStateHandlesProvider savedStateHandlesProviderM10305d = m10305d(interfaceC2770e);
        C2157k0 c2157k0M10306e = m10306e(interfaceC2179v0);
        C2155j0 c2155j0 = (C2155j0) c2157k0M10306e.m10385R().get(str);
        if (c2155j0 != null) {
            return c2155j0;
        }
        C2155j0 c2155j0M10374a = C2155j0.f7827f.m10374a(savedStateHandlesProviderM10305d.m10307b(str), bundle);
        c2157k0M10306e.m10385R().put(str, c2155j0M10374a);
        return c2155j0M10374a;
    }

    /* renamed from: b */
    public static final C2155j0 m10303b(AbstractC20042a abstractC20042a) {
        Intrinsics.checkNotNullParameter(abstractC20042a, "<this>");
        InterfaceC2770e interfaceC2770e = (InterfaceC2770e) abstractC20042a.mo64326a(f7770a);
        if (interfaceC2770e == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC2179v0 interfaceC2179v0 = (InterfaceC2179v0) abstractC20042a.mo64326a(f7771b);
        if (interfaceC2179v0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC20042a.mo64326a(f7772c);
        String str = (String) abstractC20042a.mo64326a(C2169q0.c.f7872c);
        if (str != null) {
            return m10302a(interfaceC2770e, interfaceC2179v0, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    /* renamed from: c */
    public static final void m10304c(InterfaceC2770e interfaceC2770e) {
        Intrinsics.checkNotNullParameter(interfaceC2770e, "<this>");
        Lifecycle.State stateMo10258b = interfaceC2770e.mo1133U1().mo10258b();
        if (stateMo10258b != Lifecycle.State.INITIALIZED && stateMo10258b != Lifecycle.State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (interfaceC2770e.mo1138e0().m13075c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(interfaceC2770e.mo1138e0(), (InterfaceC2179v0) interfaceC2770e);
            interfaceC2770e.mo1138e0().m13079h("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider);
            interfaceC2770e.mo1133U1().mo10257a(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    /* renamed from: d */
    public static final SavedStateHandlesProvider m10305d(InterfaceC2770e interfaceC2770e) {
        Intrinsics.checkNotNullParameter(interfaceC2770e, "<this>");
        C2768c.c cVarM13075c = interfaceC2770e.mo1138e0().m13075c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        SavedStateHandlesProvider savedStateHandlesProvider = cVarM13075c instanceof SavedStateHandlesProvider ? (SavedStateHandlesProvider) cVarM13075c : null;
        if (savedStateHandlesProvider != null) {
            return savedStateHandlesProvider;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    /* renamed from: e */
    public static final C2157k0 m10306e(InterfaceC2179v0 interfaceC2179v0) {
        Intrinsics.checkNotNullParameter(interfaceC2179v0, "<this>");
        C20044c c20044c = new C20044c();
        c20044c.m64328a(Reflection.getOrCreateKotlinClass(C2157k0.class), new Function1<AbstractC20042a, C2157k0>() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C2157k0 invoke(@NotNull AbstractC20042a initializer) {
                Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
                return new C2157k0();
            }
        });
        return (C2157k0) new C2169q0(interfaceC2179v0, c20044c.m64329b()).m10406b("androidx.lifecycle.internal.SavedStateHandlesVM", C2157k0.class);
    }
}
