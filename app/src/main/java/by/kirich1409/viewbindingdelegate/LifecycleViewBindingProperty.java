package by.kirich1409.viewbindingdelegate;

import android.os.Handler;
import android.os.Looper;
import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import p321j4.InterfaceC17429a;

/* loaded from: classes3.dex */
public abstract class LifecycleViewBindingProperty implements InterfaceC3469f {

    /* renamed from: a */
    public InterfaceC17429a f12059a;

    /* renamed from: b */
    public final Function1 f12060b;

    @Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\u000bB\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m57991d2 = {"Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty$ClearOnDestroyLifecycleObserver;", "Landroidx/lifecycle/i;", "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "property", "<init>", "(Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;)V", "Landroidx/lifecycle/v;", "owner", "", "onDestroy", "(Landroidx/lifecycle/v;)V", "a", "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "c", "com.github.kirich1409.ViewBindingPropertyDelegate.noreflection"}, m57992k = 1, m57993mv = {1, 4, 2})
    public static final class ClearOnDestroyLifecycleObserver implements InterfaceC2152i {

        /* renamed from: a, reason: from kotlin metadata */
        public final LifecycleViewBindingProperty property;

        /* renamed from: b */
        public static final Handler f12061b = new Handler(Looper.getMainLooper());

        /* renamed from: by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty$ClearOnDestroyLifecycleObserver$b */
        public static final class RunnableC3463b implements Runnable {
            public RunnableC3463b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ClearOnDestroyLifecycleObserver.this.property.m15357a();
            }
        }

        public ClearOnDestroyLifecycleObserver(LifecycleViewBindingProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.property = property;
        }

        @Override // androidx.view.InterfaceC2152i
        /* renamed from: b */
        public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10350a(this, interfaceC2178v);
        }

        @Override // androidx.view.InterfaceC2152i
        public void onDestroy(InterfaceC2178v owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (f12061b.post(new RunnableC3463b())) {
                return;
            }
            this.property.m15357a();
        }

        @Override // androidx.view.InterfaceC2152i
        public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10352c(this, interfaceC2178v);
        }

        @Override // androidx.view.InterfaceC2152i
        public /* synthetic */ void onResume(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10353d(this, interfaceC2178v);
        }

        @Override // androidx.view.InterfaceC2152i
        public /* synthetic */ void onStart(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10354e(this, interfaceC2178v);
        }

        @Override // androidx.view.InterfaceC2152i
        public /* synthetic */ void onStop(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10355f(this, interfaceC2178v);
        }
    }

    public LifecycleViewBindingProperty(Function1 viewBinder) {
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
        this.f12060b = viewBinder;
    }

    /* renamed from: a */
    public void m15357a() {
        this.f12059a = null;
    }

    /* renamed from: b */
    public abstract InterfaceC2178v mo15358b(Object obj);

    @Override // kotlin.properties.ReadOnlyProperty
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC17429a getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC17429a interfaceC17429a = this.f12059a;
        if (interfaceC17429a != null) {
            return interfaceC17429a;
        }
        Lifecycle lifecycleMo1133U1 = mo15358b(thisRef).mo1133U1();
        Intrinsics.checkNotNullExpressionValue(lifecycleMo1133U1, "getLifecycleOwner(thisRef).lifecycle");
        InterfaceC17429a interfaceC17429a2 = (InterfaceC17429a) this.f12060b.invoke(thisRef);
        if (lifecycleMo1133U1.mo10258b() == Lifecycle.State.DESTROYED) {
            return interfaceC17429a2;
        }
        lifecycleMo1133U1.mo10257a(new ClearOnDestroyLifecycleObserver(this));
        this.f12059a = interfaceC17429a2;
        return interfaceC17429a2;
    }
}
