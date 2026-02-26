package androidx.view;

import android.app.Application;
import android.os.Bundle;
import androidx.view.C2169q0;
import androidx.view.C2768c;
import androidx.view.InterfaceC2770e;
import java.io.IOException;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: androidx.lifecycle.l0 */
/* loaded from: classes.dex */
public final class C2159l0 extends C2169q0.d implements C2169q0.b {

    /* renamed from: a */
    public Application f7839a;

    /* renamed from: b */
    public final C2169q0.b f7840b;

    /* renamed from: c */
    public Bundle f7841c;

    /* renamed from: d */
    public Lifecycle f7842d;

    /* renamed from: e */
    public C2768c f7843e;

    public C2159l0(Application application, InterfaceC2770e owner, Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f7843e = owner.mo1138e0();
        this.f7842d = owner.mo1133U1();
        this.f7841c = bundle;
        this.f7839a = application;
        this.f7840b = application != null ? C2169q0.a.f7865e.m10411b(application) : new C2169q0.a();
    }

    @Override // androidx.view.C2169q0.d
    /* renamed from: a */
    public void mo10315a(AbstractC2165o0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.f7842d != null) {
            C2768c c2768c = this.f7843e;
            Intrinsics.checkNotNull(c2768c);
            Lifecycle lifecycle = this.f7842d;
            Intrinsics.checkNotNull(lifecycle);
            LegacySavedStateHandleController.m10253a(viewModel, c2768c, lifecycle);
        }
    }

    /* renamed from: b */
    public final AbstractC2165o0 m10386b(String key, Class modelClass) throws IOException {
        AbstractC2165o0 abstractC2165o0M10390d;
        Application application;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Lifecycle lifecycle = this.f7842d;
        if (lifecycle == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC2138b.class.isAssignableFrom(modelClass);
        Constructor constructorM10389c = (!zIsAssignableFrom || this.f7839a == null) ? AbstractC2161m0.m10389c(modelClass, AbstractC2161m0.f7846b) : AbstractC2161m0.m10389c(modelClass, AbstractC2161m0.f7845a);
        if (constructorM10389c == null) {
            return this.f7839a != null ? this.f7840b.create(modelClass) : C2169q0.c.f7870a.m10414a().create(modelClass);
        }
        C2768c c2768c = this.f7843e;
        Intrinsics.checkNotNull(c2768c);
        SavedStateHandleController savedStateHandleControllerM10254b = LegacySavedStateHandleController.m10254b(c2768c, lifecycle, key, this.f7841c);
        if (!zIsAssignableFrom || (application = this.f7839a) == null) {
            abstractC2165o0M10390d = AbstractC2161m0.m10390d(modelClass, constructorM10389c, savedStateHandleControllerM10254b.getHandle());
        } else {
            Intrinsics.checkNotNull(application);
            abstractC2165o0M10390d = AbstractC2161m0.m10390d(modelClass, constructorM10389c, application, savedStateHandleControllerM10254b.getHandle());
        }
        abstractC2165o0M10390d.m10400Q("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerM10254b);
        return abstractC2165o0M10390d;
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass, AbstractC20042a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.mo64326a(C2169q0.c.f7872c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.mo64326a(SavedStateHandleSupport.f7770a) == null || extras.mo64326a(SavedStateHandleSupport.f7771b) == null) {
            if (this.f7842d != null) {
                return m10386b(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.mo64326a(C2169q0.a.f7867g);
        boolean zIsAssignableFrom = AbstractC2138b.class.isAssignableFrom(modelClass);
        Constructor constructorM10389c = (!zIsAssignableFrom || application == null) ? AbstractC2161m0.m10389c(modelClass, AbstractC2161m0.f7846b) : AbstractC2161m0.m10389c(modelClass, AbstractC2161m0.f7845a);
        return constructorM10389c == null ? this.f7840b.create(modelClass, extras) : (!zIsAssignableFrom || application == null) ? AbstractC2161m0.m10390d(modelClass, constructorM10389c, SavedStateHandleSupport.m10303b(extras)) : AbstractC2161m0.m10390d(modelClass, constructorM10389c, application, SavedStateHandleSupport.m10303b(extras));
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return m10386b(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
