package androidx.view;

import android.os.Bundle;
import androidx.view.C2768c;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class SavedStateHandlesProvider implements C2768c.c {

    /* renamed from: a */
    public final C2768c f7773a;

    /* renamed from: b */
    public boolean f7774b;

    /* renamed from: c */
    public Bundle f7775c;

    /* renamed from: d */
    public final Lazy f7776d;

    public SavedStateHandlesProvider(C2768c savedStateRegistry, final InterfaceC2179v0 viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.f7773a = savedStateRegistry;
        this.f7776d = LazyKt.lazy(new Function0<C2157k0>() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2157k0 invoke() {
                return SavedStateHandleSupport.m10306e(viewModelStoreOwner);
            }
        });
    }

    @Override // androidx.view.C2768c.c
    /* renamed from: a */
    public Bundle mo1208a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f7775c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : m10308c().m10385R().entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo1208a = ((C2155j0) entry.getValue()).m10372f().mo1208a();
            if (!Intrinsics.areEqual(bundleMo1208a, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleMo1208a);
            }
        }
        this.f7774b = false;
        return bundle;
    }

    /* renamed from: b */
    public final Bundle m10307b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m10309d();
        Bundle bundle = this.f7775c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f7775c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f7775c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f7775c = null;
        }
        return bundle2;
    }

    /* renamed from: c */
    public final C2157k0 m10308c() {
        return (C2157k0) this.f7776d.getValue();
    }

    /* renamed from: d */
    public final void m10309d() {
        if (this.f7774b) {
            return;
        }
        this.f7775c = this.f7773a.m13074b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        this.f7774b = true;
        m10308c();
    }
}
