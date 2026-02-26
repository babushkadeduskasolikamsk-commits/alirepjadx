package androidx.navigation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.navigation.NavBackStackEntry;
import androidx.view.AbstractC2136a;
import androidx.view.AbstractC2165o0;
import androidx.view.C2155j0;
import androidx.view.C2159l0;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.C2182x;
import androidx.view.C2768c;
import androidx.view.C2769d;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import androidx.view.SavedStateHandleSupport;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p483p3.C20045d;

/* loaded from: classes3.dex */
public final class NavBackStackEntry implements InterfaceC2178v, InterfaceC2179v0, InterfaceC2164o, InterfaceC2770e {

    /* renamed from: o */
    public static final C2212a f8023o = new C2212a(null);

    /* renamed from: a */
    public final Context f8024a;

    /* renamed from: b */
    public NavDestination f8025b;

    /* renamed from: c */
    public final Bundle f8026c;

    /* renamed from: d */
    public Lifecycle.State f8027d;

    /* renamed from: e */
    public final InterfaceC2263r f8028e;

    /* renamed from: f */
    public final String f8029f;

    /* renamed from: g */
    public final Bundle f8030g;

    /* renamed from: h */
    public C2182x f8031h;

    /* renamed from: i */
    public final C2769d f8032i;

    /* renamed from: j */
    public boolean f8033j;

    /* renamed from: k */
    public final Lazy f8034k;

    /* renamed from: l */
    public final Lazy f8035l;

    /* renamed from: m */
    public Lifecycle.State f8036m;

    /* renamed from: n */
    public final C2169q0.b f8037n;

    /* renamed from: androidx.navigation.NavBackStackEntry$a */
    public static final class C2212a {
        public /* synthetic */ C2212a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ NavBackStackEntry m10553b(C2212a c2212a, Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, InterfaceC2263r interfaceC2263r, String str, Bundle bundle2, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                bundle = null;
            }
            if ((i11 & 8) != 0) {
                state = Lifecycle.State.CREATED;
            }
            if ((i11 & 16) != 0) {
                interfaceC2263r = null;
            }
            if ((i11 & 32) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
            }
            if ((i11 & 64) != 0) {
                bundle2 = null;
            }
            return c2212a.m10554a(context, navDestination, bundle, state, interfaceC2263r, str, bundle2);
        }

        /* renamed from: a */
        public final NavBackStackEntry m10554a(Context context, NavDestination destination, Bundle bundle, Lifecycle.State hostLifecycleState, InterfaceC2263r interfaceC2263r, String id2, Bundle bundle2) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(hostLifecycleState, "hostLifecycleState");
            Intrinsics.checkNotNullParameter(id2, "id");
            return new NavBackStackEntry(context, destination, bundle, hostLifecycleState, interfaceC2263r, id2, bundle2, null);
        }

        public C2212a() {
        }
    }

    /* renamed from: androidx.navigation.NavBackStackEntry$b */
    public static final class C2213b extends AbstractC2136a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2213b(InterfaceC2770e owner) {
            super(owner, null);
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        @Override // androidx.view.AbstractC2136a
        /* renamed from: c */
        public AbstractC2165o0 mo10316c(String key, Class modelClass, C2155j0 handle) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(handle, "handle");
            return new C2214c(handle);
        }
    }

    /* renamed from: androidx.navigation.NavBackStackEntry$c */
    public static final class C2214c extends AbstractC2165o0 {

        /* renamed from: d */
        public final C2155j0 f8038d;

        public C2214c(@NotNull C2155j0 handle) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            this.f8038d = handle;
        }

        /* renamed from: R */
        public final C2155j0 m10555R() {
            return this.f8038d;
        }
    }

    public /* synthetic */ NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, InterfaceC2263r interfaceC2263r, String str, Bundle bundle2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, navDestination, bundle, state, interfaceC2263r, str, bundle2);
    }

    @Override // androidx.view.InterfaceC2178v
    /* renamed from: U1 */
    public Lifecycle mo1133U1() {
        return this.f8031h;
    }

    @Override // androidx.view.InterfaceC2179v0
    /* renamed from: W */
    public C2177u0 mo1134W() {
        if (!this.f8033j) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (mo1133U1().mo10258b() == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        InterfaceC2263r interfaceC2263r = this.f8028e;
        if (interfaceC2263r != null) {
            return interfaceC2263r.mo10795d(this.f8029f);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    @Override // androidx.view.InterfaceC2164o
    /* renamed from: b1 */
    public C2169q0.b mo1136b1() {
        return this.f8037n;
    }

    /* renamed from: c */
    public final Bundle m10543c() {
        if (this.f8026c == null) {
            return null;
        }
        return new Bundle(this.f8026c);
    }

    @Override // androidx.view.InterfaceC2164o
    /* renamed from: c1 */
    public AbstractC20042a mo1137c1() {
        C20045d c20045d = new C20045d(null, 1, null);
        Context context = this.f8024a;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            c20045d.m64330c(C2169q0.a.f7867g, application);
        }
        c20045d.m64330c(SavedStateHandleSupport.f7770a, this);
        c20045d.m64330c(SavedStateHandleSupport.f7771b, this);
        Bundle bundleM10543c = m10543c();
        if (bundleM10543c != null) {
            c20045d.m64330c(SavedStateHandleSupport.f7772c, bundleM10543c);
        }
        return c20045d;
    }

    /* renamed from: d */
    public final C2159l0 m10544d() {
        return (C2159l0) this.f8034k.getValue();
    }

    /* renamed from: e */
    public final NavDestination m10545e() {
        return this.f8025b;
    }

    @Override // androidx.view.InterfaceC2770e
    /* renamed from: e0 */
    public C2768c mo1138e0() {
        return this.f8032i.m13082b();
    }

    public boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof NavBackStackEntry)) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
            if (Intrinsics.areEqual(this.f8029f, navBackStackEntry.f8029f) && Intrinsics.areEqual(this.f8025b, navBackStackEntry.f8025b) && Intrinsics.areEqual(mo1133U1(), navBackStackEntry.mo1133U1()) && Intrinsics.areEqual(mo1138e0(), navBackStackEntry.mo1138e0())) {
                if (Intrinsics.areEqual(this.f8026c, navBackStackEntry.f8026c)) {
                    return true;
                }
                Bundle bundle = this.f8026c;
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    if (setKeySet.isEmpty()) {
                        return true;
                    }
                    for (String str : setKeySet) {
                        Object obj2 = this.f8026c.get(str);
                        Bundle bundle2 = navBackStackEntry.f8026c;
                        if (!Intrinsics.areEqual(obj2, bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m10546f() {
        return this.f8029f;
    }

    /* renamed from: g */
    public final Lifecycle.State m10547g() {
        return this.f8036m;
    }

    /* renamed from: h */
    public final void m10548h(Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f8027d = event.getTargetState();
        m10552l();
    }

    public int hashCode() {
        Set<String> setKeySet;
        int iHashCode = (this.f8029f.hashCode() * 31) + this.f8025b.hashCode();
        Bundle bundle = this.f8026c;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i11 = iHashCode * 31;
                Object obj = this.f8026c.get((String) it.next());
                iHashCode = i11 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((iHashCode * 31) + mo1133U1().hashCode()) * 31) + mo1138e0().hashCode();
    }

    /* renamed from: i */
    public final void m10549i(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.f8032i.m13085e(outBundle);
    }

    /* renamed from: j */
    public final void m10550j(NavDestination navDestination) {
        Intrinsics.checkNotNullParameter(navDestination, "<set-?>");
        this.f8025b = navDestination;
    }

    /* renamed from: k */
    public final void m10551k(Lifecycle.State maxState) {
        Intrinsics.checkNotNullParameter(maxState, "maxState");
        this.f8036m = maxState;
        m10552l();
    }

    /* renamed from: l */
    public final void m10552l() {
        if (!this.f8033j) {
            this.f8032i.m13083c();
            this.f8033j = true;
            if (this.f8028e != null) {
                SavedStateHandleSupport.m10304c(this);
            }
            this.f8032i.m13084d(this.f8030g);
        }
        if (this.f8027d.ordinal() < this.f8036m.ordinal()) {
            this.f8031h.m10437o(this.f8027d);
        } else {
            this.f8031h.m10437o(this.f8036m);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(NavBackStackEntry.class.getSimpleName());
        sb2.append('(' + this.f8029f + ')');
        sb2.append(" destination=");
        sb2.append(this.f8025b);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, InterfaceC2263r interfaceC2263r, String str, Bundle bundle2) {
        this.f8024a = context;
        this.f8025b = navDestination;
        this.f8026c = bundle;
        this.f8027d = state;
        this.f8028e = interfaceC2263r;
        this.f8029f = str;
        this.f8030g = bundle2;
        this.f8031h = new C2182x(this);
        this.f8032i = C2769d.f9937d.m13086a(this);
        this.f8034k = LazyKt.lazy(new Function0<C2159l0>() { // from class: androidx.navigation.NavBackStackEntry$defaultFactory$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2159l0 invoke() {
                Context context2 = this.this$0.f8024a;
                Context applicationContext = context2 != null ? context2.getApplicationContext() : null;
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                NavBackStackEntry navBackStackEntry = this.this$0;
                return new C2159l0(application, navBackStackEntry, navBackStackEntry.m10543c());
            }
        });
        this.f8035l = LazyKt.lazy(new Function0<C2155j0>() { // from class: androidx.navigation.NavBackStackEntry$savedStateHandle$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2155j0 invoke() {
                if (!this.this$0.f8033j) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                }
                if (this.this$0.mo1133U1().mo10258b() != Lifecycle.State.DESTROYED) {
                    return ((NavBackStackEntry.C2214c) new C2169q0(this.this$0, new NavBackStackEntry.C2213b(this.this$0)).m10405a(NavBackStackEntry.C2214c.class)).m10555R();
                }
                throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
            }
        });
        this.f8036m = Lifecycle.State.INITIALIZED;
        this.f8037n = m10544d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavBackStackEntry(NavBackStackEntry entry, Bundle bundle) {
        this(entry.f8024a, entry.f8025b, bundle, entry.f8027d, entry.f8028e, entry.f8029f, entry.f8030g);
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.f8027d = entry.f8027d;
        m10551k(entry.f8036m);
    }
}
