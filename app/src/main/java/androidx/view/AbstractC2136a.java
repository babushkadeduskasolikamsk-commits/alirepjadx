package androidx.view;

import android.os.Bundle;
import androidx.view.C2169q0;
import androidx.view.C2768c;
import androidx.view.InterfaceC2770e;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: androidx.lifecycle.a */
/* loaded from: classes3.dex */
public abstract class AbstractC2136a extends C2169q0.d implements C2169q0.b {

    /* renamed from: d */
    public static final a f7790d = new a(null);

    /* renamed from: a */
    public C2768c f7791a;

    /* renamed from: b */
    public Lifecycle f7792b;

    /* renamed from: c */
    public Bundle f7793c;

    /* renamed from: androidx.lifecycle.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public AbstractC2136a(InterfaceC2770e owner, Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f7791a = owner.mo1138e0();
        this.f7792b = owner.mo1133U1();
        this.f7793c = bundle;
    }

    /* renamed from: b */
    private final AbstractC2165o0 m10314b(String str, Class cls) throws IOException {
        C2768c c2768c = this.f7791a;
        Intrinsics.checkNotNull(c2768c);
        Lifecycle lifecycle = this.f7792b;
        Intrinsics.checkNotNull(lifecycle);
        SavedStateHandleController savedStateHandleControllerM10254b = LegacySavedStateHandleController.m10254b(c2768c, lifecycle, str, this.f7793c);
        AbstractC2165o0 abstractC2165o0Mo10316c = mo10316c(str, cls, savedStateHandleControllerM10254b.getHandle());
        abstractC2165o0Mo10316c.m10400Q("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerM10254b);
        return abstractC2165o0Mo10316c;
    }

    @Override // androidx.view.C2169q0.d
    /* renamed from: a */
    public void mo10315a(AbstractC2165o0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C2768c c2768c = this.f7791a;
        if (c2768c != null) {
            Intrinsics.checkNotNull(c2768c);
            Lifecycle lifecycle = this.f7792b;
            Intrinsics.checkNotNull(lifecycle);
            LegacySavedStateHandleController.m10253a(viewModel, c2768c, lifecycle);
        }
    }

    /* renamed from: c */
    public abstract AbstractC2165o0 mo10316c(String str, Class cls, C2155j0 c2155j0);

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass, AbstractC20042a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.mo64326a(C2169q0.c.f7872c);
        if (str != null) {
            return this.f7791a != null ? m10314b(str, modelClass) : mo10316c(str, modelClass, SavedStateHandleSupport.m10303b(extras));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            if (this.f7792b != null) {
                return m10314b(canonicalName, modelClass);
            }
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
