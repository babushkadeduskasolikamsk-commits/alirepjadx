package androidx.view;

import android.os.Bundle;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.Recreator;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p611t0.C21657b;

/* renamed from: androidx.savedstate.c */
/* loaded from: classes.dex */
public final class C2768c {

    /* renamed from: g */
    public static final b f9930g = new b(null);

    /* renamed from: b */
    public boolean f9932b;

    /* renamed from: c */
    public Bundle f9933c;

    /* renamed from: d */
    public boolean f9934d;

    /* renamed from: e */
    public Recreator.C2763b f9935e;

    /* renamed from: a */
    public final C21657b f9931a = new C21657b();

    /* renamed from: f */
    public boolean f9936f = true;

    /* renamed from: androidx.savedstate.c$a */
    /* loaded from: classes3.dex */
    public interface a {
        /* renamed from: a */
        void mo10256a(InterfaceC2770e interfaceC2770e);
    }

    /* renamed from: androidx.savedstate.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: androidx.savedstate.c$c */
    public interface c {
        /* renamed from: a */
        Bundle mo1208a();
    }

    /* renamed from: d */
    public static final void m13073d(C2768c this$0, InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(interfaceC2178v, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            this$0.f9936f = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            this$0.f9936f = false;
        }
    }

    /* renamed from: b */
    public final Bundle m13074b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f9934d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f9933c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f9933c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f9933c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f9933c = null;
        return bundle2;
    }

    /* renamed from: c */
    public final c m13075c(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator it = this.f9931a.iterator();
        while (it.hasNext()) {
            Map.Entry components = (Map.Entry) it.next();
            Intrinsics.checkNotNullExpressionValue(components, "components");
            String str = (String) components.getKey();
            c cVar = (c) components.getValue();
            if (Intrinsics.areEqual(str, key)) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m13076e(Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (this.f9932b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.mo10257a(new InterfaceC2172s() { // from class: androidx.savedstate.b
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public final void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                C2768c.m13073d(this.f9929a, interfaceC2178v, event);
            }
        });
        this.f9932b = true;
    }

    /* renamed from: f */
    public final void m13077f(Bundle bundle) {
        if (!this.f9932b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.f9934d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.f9933c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f9934d = true;
    }

    /* renamed from: g */
    public final void m13078g(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f9933c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        C21657b.d dVarM69404f = this.f9931a.m69404f();
        Intrinsics.checkNotNullExpressionValue(dVarM69404f, "this.components.iteratorWithAdditions()");
        while (dVarM69404f.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarM69404f.next();
            bundle.putBundle((String) entry.getKey(), ((c) entry.getValue()).mo1208a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    /* renamed from: h */
    public final void m13079h(String key, c provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (((c) this.f9931a.mo69400l(key, provider)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* renamed from: i */
    public final void m13080i(Class clazz) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!this.f9936f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        Recreator.C2763b c2763b = this.f9935e;
        if (c2763b == null) {
            c2763b = new Recreator.C2763b(this);
        }
        this.f9935e = c2763b;
        try {
            clazz.getDeclaredConstructor(null);
            Recreator.C2763b c2763b2 = this.f9935e;
            if (c2763b2 != null) {
                String name = clazz.getName();
                Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
                c2763b2.m13071b(name);
            }
        } catch (NoSuchMethodException e11) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
        }
    }
}
