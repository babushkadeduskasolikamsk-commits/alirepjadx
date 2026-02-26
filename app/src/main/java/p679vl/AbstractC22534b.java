package p679vl;

import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vl.b */
/* loaded from: classes4.dex */
public abstract class AbstractC22534b {
    /* renamed from: a */
    public static final InterfaceC22535c m71865a(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        LayoutInflater.Factory factoryM9576d2 = fragment.m9576d2();
        InterfaceC22535c interfaceC22535c = factoryM9576d2 instanceof InterfaceC22535c ? (InterfaceC22535c) factoryM9576d2 : null;
        if (interfaceC22535c != null) {
            return interfaceC22535c;
        }
        for (Fragment fragmentM9640z2 = fragment.m9640z2(); fragmentM9640z2 != null; fragmentM9640z2 = fragmentM9640z2.m9640z2()) {
            InterfaceC22535c interfaceC22535c2 = fragmentM9640z2 instanceof InterfaceC22535c ? (InterfaceC22535c) fragmentM9640z2 : null;
            if (interfaceC22535c2 != null) {
                return interfaceC22535c2;
            }
        }
        throw new IllegalStateException("One of parent must provide dependencies (implements DependencyProvider)");
    }

    /* renamed from: b */
    public static final C22540h m71866b(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        InterfaceC22533a interfaceC22533aMo27235J0 = m71865a(fragment).mo27235J0();
        Intrinsics.checkNotNull(interfaceC22533aMo27235J0, "null cannot be cast to non-null type com.aliexpress.aer.notifications.general.di.OnboardingDependencies");
        return (C22540h) interfaceC22533aMo27235J0;
    }

    /* renamed from: c */
    public static final C22544l m71867c(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        InterfaceC22533a interfaceC22533aMo27235J0 = m71865a(fragment).mo27235J0();
        Intrinsics.checkNotNull(interfaceC22533aMo27235J0, "null cannot be cast to non-null type com.aliexpress.aer.notifications.general.di.PermissionDependencies");
        return (C22544l) interfaceC22533aMo27235J0;
    }
}
