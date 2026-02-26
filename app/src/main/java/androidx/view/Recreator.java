package androidx.view;

import android.os.Bundle;
import androidx.view.C2768c;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u000f\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, m57991d2 = {"Landroidx/savedstate/Recreator;", "Landroidx/lifecycle/s;", "Landroidx/savedstate/e;", "owner", "<init>", "(Landroidx/savedstate/e;)V", "Landroidx/lifecycle/v;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "", "g", "(Landroidx/lifecycle/v;Landroidx/lifecycle/Lifecycle$Event;)V", "", "className", "a", "(Ljava/lang/String;)V", "Landroidx/savedstate/e;", "b", "savedstate_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class Recreator implements InterfaceC2172s {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2770e owner;

    /* renamed from: androidx.savedstate.Recreator$b */
    /* loaded from: classes3.dex */
    public static final class C2763b implements C2768c.c {

        /* renamed from: a */
        public final Set f9927a;

        public C2763b(C2768c registry) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            this.f9927a = new LinkedHashSet();
            registry.m13079h("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.view.C2768c.c
        /* renamed from: a */
        public Bundle mo1208a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f9927a));
            return bundle;
        }

        /* renamed from: b */
        public final void m13071b(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f9927a.add(className);
        }
    }

    public Recreator(InterfaceC2770e owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.owner = owner;
    }

    /* renamed from: a */
    public final void m13070a(String className) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(className, false, Recreator.class.getClassLoader()).asSubclass(C2768c.a.class);
            Intrinsics.checkNotNullExpressionValue(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n                constr…wInstance()\n            }");
                    ((C2768c.a) objNewInstance).mo10256a(this.owner);
                } catch (Exception e11) {
                    throw new RuntimeException("Failed to instantiate " + className, e11);
                }
            } catch (NoSuchMethodException e12) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e12);
            }
        } catch (ClassNotFoundException e13) {
            throw new RuntimeException("Class " + className + " wasn't found", e13);
        }
    }

    @Override // androidx.view.InterfaceC2172s
    /* renamed from: g */
    public void mo1155g(InterfaceC2178v source, Lifecycle.Event event) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.mo1133U1().mo10260d(this);
        Bundle bundleM13074b = this.owner.mo1138e0().m13074b("androidx.savedstate.Restarter");
        if (bundleM13074b == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleM13074b.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            m13070a(it.next());
        }
    }
}
