package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import androidx.core.app.C1552z;
import androidx.navigation.C2252g;
import androidx.navigation.C2259n;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.view.AbstractC0472t;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p252h.AbstractC14982b;
import p315j$.util.Objects;

/* loaded from: classes3.dex */
public abstract class NavController {

    /* renamed from: H */
    public static final C2217a f8044H = new C2217a(null);

    /* renamed from: I */
    public static boolean f8045I = true;

    /* renamed from: A */
    public Function1 f8046A;

    /* renamed from: B */
    public final Map f8047B;

    /* renamed from: C */
    public int f8048C;

    /* renamed from: D */
    public final List f8049D;

    /* renamed from: E */
    public final Lazy f8050E;

    /* renamed from: F */
    public final InterfaceC18367v0 f8051F;

    /* renamed from: G */
    public final InterfaceC18294d f8052G;

    /* renamed from: a */
    public final Context f8053a;

    /* renamed from: b */
    public Activity f8054b;

    /* renamed from: c */
    public C2258m f8055c;

    /* renamed from: d */
    public NavGraph f8056d;

    /* renamed from: e */
    public Bundle f8057e;

    /* renamed from: f */
    public Parcelable[] f8058f;

    /* renamed from: g */
    public boolean f8059g;

    /* renamed from: h */
    public final ArrayDeque f8060h;

    /* renamed from: i */
    public final InterfaceC18369w0 f8061i;

    /* renamed from: j */
    public final InterfaceC18308h1 f8062j;

    /* renamed from: k */
    public final InterfaceC18369w0 f8063k;

    /* renamed from: l */
    public final InterfaceC18308h1 f8064l;

    /* renamed from: m */
    public final Map f8065m;

    /* renamed from: n */
    public final Map f8066n;

    /* renamed from: o */
    public final Map f8067o;

    /* renamed from: p */
    public final Map f8068p;

    /* renamed from: q */
    public InterfaceC2178v f8069q;

    /* renamed from: r */
    public C2252g f8070r;

    /* renamed from: s */
    public final CopyOnWriteArrayList f8071s;

    /* renamed from: t */
    public Lifecycle.State f8072t;

    /* renamed from: u */
    public final InterfaceC2176u f8073u;

    /* renamed from: v */
    public final AbstractC0472t f8074v;

    /* renamed from: w */
    public boolean f8075w;

    /* renamed from: x */
    public C2264s f8076x;

    /* renamed from: y */
    public final Map f8077y;

    /* renamed from: z */
    public Function1 f8078z;

    public final class NavControllerNavigatorState extends AbstractC2265t {

        /* renamed from: g */
        public final Navigator f8079g;

        /* renamed from: h */
        public final /* synthetic */ NavController f8080h;

        public NavControllerNavigatorState(NavController navController, Navigator navigator) {
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            this.f8080h = navController;
            this.f8079g = navigator;
        }

        @Override // androidx.navigation.AbstractC2265t
        /* renamed from: a */
        public NavBackStackEntry mo10626a(NavDestination destination, Bundle bundle) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return NavBackStackEntry.C2212a.m10553b(NavBackStackEntry.f8023o, this.f8080h.m10580A(), destination, bundle, this.f8080h.m10585F(), this.f8080h.f8070r, null, null, 96, null);
        }

        @Override // androidx.navigation.AbstractC2265t
        /* renamed from: e */
        public void mo10627e(NavBackStackEntry entry) {
            C2252g c2252g;
            Intrinsics.checkNotNullParameter(entry, "entry");
            boolean zAreEqual = Intrinsics.areEqual(this.f8080h.f8047B.get(entry), Boolean.TRUE);
            super.mo10627e(entry);
            this.f8080h.f8047B.remove(entry);
            if (this.f8080h.f8060h.contains(entry)) {
                if (m10918d()) {
                    return;
                }
                this.f8080h.m10613k0();
                this.f8080h.f8061i.mo58744b(CollectionsKt.toMutableList((Collection) this.f8080h.f8060h));
                this.f8080h.f8063k.mo58744b(this.f8080h.m10603a0());
                return;
            }
            this.f8080h.m10612j0(entry);
            if (entry.mo1133U1().mo10258b().isAtLeast(Lifecycle.State.CREATED)) {
                entry.m10551k(Lifecycle.State.DESTROYED);
            }
            ArrayDeque arrayDeque = this.f8080h.f8060h;
            if (!AbstractC14982b.m52392a(arrayDeque) || !arrayDeque.isEmpty()) {
                Iterator<E> it = arrayDeque.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((NavBackStackEntry) it.next()).m10546f(), entry.m10546f())) {
                        break;
                    }
                }
                if (!zAreEqual && (c2252g = this.f8080h.f8070r) != null) {
                    c2252g.m10794S(entry.m10546f());
                }
            } else if (!zAreEqual) {
                c2252g.m10794S(entry.m10546f());
            }
            this.f8080h.m10613k0();
            this.f8080h.f8063k.mo58744b(this.f8080h.m10603a0());
        }

        @Override // androidx.navigation.AbstractC2265t
        /* renamed from: h */
        public void mo10628h(final NavBackStackEntry popUpTo, final boolean z11) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            Navigator navigatorM10912d = this.f8080h.f8076x.m10912d(popUpTo.m10545e().m10690r());
            if (!Intrinsics.areEqual(navigatorM10912d, this.f8079g)) {
                Object obj = this.f8080h.f8077y.get(navigatorM10912d);
                Intrinsics.checkNotNull(obj);
                ((NavControllerNavigatorState) obj).mo10628h(popUpTo, z11);
            } else {
                Function1 function1 = this.f8080h.f8046A;
                if (function1 == null) {
                    this.f8080h.m10598T(popUpTo, new Function0<Unit>() { // from class: androidx.navigation.NavController$NavControllerNavigatorState$pop$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            super/*androidx.navigation.t*/.mo10628h(popUpTo, z11);
                        }
                    });
                } else {
                    function1.invoke(popUpTo);
                    super.mo10628h(popUpTo, z11);
                }
            }
        }

        @Override // androidx.navigation.AbstractC2265t
        /* renamed from: i */
        public void mo10629i(NavBackStackEntry popUpTo, boolean z11) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            super.mo10629i(popUpTo, z11);
            this.f8080h.f8047B.put(popUpTo, Boolean.valueOf(z11));
        }

        @Override // androidx.navigation.AbstractC2265t
        /* renamed from: j */
        public void mo10630j(NavBackStackEntry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            super.mo10630j(entry);
            if (!this.f8080h.f8060h.contains(entry)) {
                throw new IllegalStateException("Cannot transition entry that is not in the back stack");
            }
            entry.m10551k(Lifecycle.State.STARTED);
        }

        @Override // androidx.navigation.AbstractC2265t
        /* renamed from: k */
        public void mo10631k(NavBackStackEntry backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            Navigator navigatorM10912d = this.f8080h.f8076x.m10912d(backStackEntry.m10545e().m10690r());
            if (Intrinsics.areEqual(navigatorM10912d, this.f8079g)) {
                Function1 function1 = this.f8080h.f8078z;
                if (function1 == null) {
                    Objects.toString(backStackEntry.m10545e());
                    return;
                } else {
                    function1.invoke(backStackEntry);
                    m10632o(backStackEntry);
                    return;
                }
            }
            Object obj = this.f8080h.f8077y.get(navigatorM10912d);
            if (obj != null) {
                ((NavControllerNavigatorState) obj).mo10631k(backStackEntry);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.m10545e().m10690r() + " should already be created").toString());
        }

        /* renamed from: o */
        public final void m10632o(NavBackStackEntry backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            super.mo10631k(backStackEntry);
        }
    }

    /* renamed from: androidx.navigation.NavController$a */
    public static final class C2217a {
        public /* synthetic */ C2217a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2217a() {
        }
    }

    /* renamed from: androidx.navigation.NavController$b */
    public static final class C2218b extends AbstractC0472t {
        public C2218b() {
            super(false);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            NavController.this.m10595Q();
        }
    }

    public NavController(Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8053a = context;
        Iterator it = SequencesKt.generateSequence(context, new Function1<Context, Context>() { // from class: androidx.navigation.NavController$activity$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Context invoke(@NotNull Context it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                if (it2 instanceof ContextWrapper) {
                    return ((ContextWrapper) it2).getBaseContext();
                }
                return null;
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.f8054b = (Activity) next;
        this.f8060h = new ArrayDeque();
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(CollectionsKt.emptyList());
        this.f8061i = interfaceC18369w0M58842a;
        this.f8062j = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        InterfaceC18369w0 interfaceC18369w0M58842a2 = AbstractC18311i1.m58842a(CollectionsKt.emptyList());
        this.f8063k = interfaceC18369w0M58842a2;
        this.f8064l = AbstractC18300f.m58811e(interfaceC18369w0M58842a2);
        this.f8065m = new LinkedHashMap();
        this.f8066n = new LinkedHashMap();
        this.f8067o = new LinkedHashMap();
        this.f8068p = new LinkedHashMap();
        this.f8071s = new CopyOnWriteArrayList();
        this.f8072t = Lifecycle.State.INITIALIZED;
        this.f8073u = new InterfaceC2172s() { // from class: androidx.navigation.f
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public final void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                NavController.m10561L(this.f8152a, interfaceC2178v, event);
            }
        };
        this.f8074v = new C2218b();
        this.f8075w = true;
        this.f8076x = new C2264s();
        this.f8077y = new LinkedHashMap();
        this.f8047B = new LinkedHashMap();
        C2264s c2264s = this.f8076x;
        c2264s.m10910b(new C2254i(c2264s));
        this.f8076x.m10910b(new ActivityNavigator(this.f8053a));
        this.f8049D = new ArrayList();
        this.f8050E = LazyKt.lazy(new Function0<C2258m>() { // from class: androidx.navigation.NavController$navInflater$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2258m invoke() {
                C2258m c2258m = this.this$0.f8055c;
                return c2258m == null ? new C2258m(this.this$0.m10580A(), this.this$0.f8076x) : c2258m;
            }
        });
        InterfaceC18367v0 interfaceC18367v0M58764b = AbstractC18290b1.m58764b(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.f8051F = interfaceC18367v0M58764b;
        this.f8052G = AbstractC18300f.m58809d(interfaceC18367v0M58764b);
    }

    /* renamed from: L */
    public static final void m10561L(NavController this$0, InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(interfaceC2178v, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        this$0.f8072t = event.getTargetState();
        if (this$0.f8056d != null) {
            Iterator<E> it = this$0.f8060h.iterator();
            while (it.hasNext()) {
                ((NavBackStackEntry) it.next()).m10548h(event);
            }
        }
    }

    /* renamed from: X */
    public static /* synthetic */ boolean m10562X(NavController navController, int i11, boolean z11, boolean z12, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i12 & 4) != 0) {
            z12 = false;
        }
        return navController.m10600V(i11, z11, z12);
    }

    /* renamed from: Z */
    public static /* synthetic */ void m10563Z(NavController navController, NavBackStackEntry navBackStackEntry, boolean z11, ArrayDeque arrayDeque, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            arrayDeque = new ArrayDeque();
        }
        navController.m10602Y(navBackStackEntry, z11, arrayDeque);
    }

    /* renamed from: q */
    public static /* synthetic */ void m10579q(NavController navController, NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
        }
        if ((i11 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        navController.m10615p(navDestination, bundle, navBackStackEntry, list);
    }

    /* renamed from: A */
    public final Context m10580A() {
        return this.f8053a;
    }

    /* renamed from: B */
    public NavBackStackEntry m10581B() {
        return (NavBackStackEntry) this.f8060h.lastOrNull();
    }

    /* renamed from: C */
    public NavDestination m10582C() {
        NavBackStackEntry navBackStackEntryM10581B = m10581B();
        if (navBackStackEntryM10581B != null) {
            return navBackStackEntryM10581B.m10545e();
        }
        return null;
    }

    /* renamed from: D */
    public final int m10583D() {
        ArrayDeque arrayDeque = this.f8060h;
        int i11 = 0;
        if (AbstractC14982b.m52392a(arrayDeque) && arrayDeque.isEmpty()) {
            return 0;
        }
        Iterator<E> it = arrayDeque.iterator();
        while (it.hasNext()) {
            if (!(((NavBackStackEntry) it.next()).m10545e() instanceof NavGraph) && (i11 = i11 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i11;
    }

    /* renamed from: E */
    public NavGraph m10584E() {
        NavGraph navGraph = this.f8056d;
        if (navGraph == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        Intrinsics.checkNotNull(navGraph, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return navGraph;
    }

    /* renamed from: F */
    public final Lifecycle.State m10585F() {
        return this.f8069q == null ? Lifecycle.State.CREATED : this.f8072t;
    }

    /* renamed from: G */
    public C2258m m10586G() {
        return (C2258m) this.f8050E.getValue();
    }

    /* renamed from: H */
    public C2264s m10587H() {
        return this.f8076x;
    }

    /* renamed from: I */
    public boolean m10588I(Intent intent) throws Resources.NotFoundException {
        int[] intArray;
        NavDestination navDestinationM10706H;
        NavGraph navGraph;
        Bundle bundle;
        int i11 = 0;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            try {
                intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
            } catch (Exception e11) {
                Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e11);
            }
        } else {
            intArray = null;
        }
        ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        if (intArray == null || intArray.length == 0) {
            NavGraph navGraph2 = this.f8056d;
            Intrinsics.checkNotNull(navGraph2);
            NavDestination.C2225a c2225aMo10695w = navGraph2.mo10695w(new C2253h(intent));
            if (c2225aMo10695w != null) {
                NavDestination navDestinationM10702b = c2225aMo10695w.m10702b();
                int[] iArrM10679o = NavDestination.m10679o(navDestinationM10702b, null, 1, null);
                Bundle bundleM10686k = navDestinationM10702b.m10686k(c2225aMo10695w.m10703c());
                if (bundleM10686k != null) {
                    bundle2.putAll(bundleM10686k);
                }
                intArray = iArrM10679o;
                parcelableArrayList = null;
            }
        }
        if (intArray == null || intArray.length == 0) {
            return false;
        }
        if (m10622x(intArray) != null) {
            intent.toString();
            return false;
        }
        bundle2.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        int length = intArray.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i12 = 0; i12 < length; i12++) {
            Bundle bundle4 = new Bundle();
            bundle4.putAll(bundle2);
            if (parcelableArrayList != null && (bundle = (Bundle) parcelableArrayList.get(i12)) != null) {
                bundle4.putAll(bundle);
            }
            bundleArr[i12] = bundle4;
        }
        int flags = intent.getFlags();
        int i13 = 268435456 & flags;
        if (i13 != 0 && (flags & 32768) == 0) {
            intent.addFlags(32768);
            C1552z c1552zM6892d = C1552z.m6890k(this.f8053a).m6892d(intent);
            Intrinsics.checkNotNullExpressionValue(c1552zM6892d, "create(context)\n        …ntWithParentStack(intent)");
            c1552zM6892d.m6895l();
            Activity activity = this.f8054b;
            if (activity != null) {
                activity.finish();
                activity.overridePendingTransition(0, 0);
            }
            return true;
        }
        if (i13 != 0) {
            if (!this.f8060h.isEmpty()) {
                NavGraph navGraph3 = this.f8056d;
                Intrinsics.checkNotNull(navGraph3);
                m10562X(this, navGraph3.m10689q(), true, false, 4, null);
            }
            while (i11 < intArray.length) {
                int i14 = intArray[i11];
                int i15 = i11 + 1;
                Bundle bundle5 = bundleArr[i11];
                final NavDestination navDestinationM10620v = m10620v(i14);
                if (navDestinationM10620v == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + NavDestination.f8109j.m10699b(this.f8053a, i14) + " cannot be found from the current destination " + m10582C());
                }
                m10592N(navDestinationM10620v, bundle5, AbstractC2261p.m10849a(new Function1<C2260o, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C2260o c2260o) {
                        invoke2(c2260o);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull C2260o navOptions) {
                        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
                        navOptions.m10842a(new Function1<C2228a, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C2228a c2228a) {
                                invoke2(c2228a);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull C2228a anim) {
                                Intrinsics.checkNotNullParameter(anim, "$this$anim");
                                anim.m10736e(0);
                                anim.m10737f(0);
                            }
                        });
                        NavDestination navDestination = navDestinationM10620v;
                        if (navDestination instanceof NavGraph) {
                            Sequence<NavDestination> sequenceM10700c = NavDestination.f8109j.m10700c(navDestination);
                            NavController navController = this;
                            for (NavDestination navDestination2 : sequenceM10700c) {
                                NavDestination navDestinationM10582C = navController.m10582C();
                                if (Intrinsics.areEqual(navDestination2, navDestinationM10582C != null ? navDestinationM10582C.m10691s() : null)) {
                                    return;
                                }
                            }
                            if (NavController.f8045I) {
                                navOptions.m10844c(NavGraph.f8126p.m10717a(this.m10584E()).m10689q(), new Function1<C2266u, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2.2
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(C2266u c2266u) {
                                        invoke2(c2266u);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull C2266u popUpTo) {
                                        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
                                        popUpTo.m10925c(true);
                                    }
                                });
                            }
                        }
                    }
                }), null);
                i11 = i15;
            }
            this.f8059g = true;
            return true;
        }
        NavGraph navGraph4 = this.f8056d;
        int length2 = intArray.length;
        for (int i16 = 0; i16 < length2; i16++) {
            int i17 = intArray[i16];
            Bundle bundle6 = bundleArr[i16];
            if (i16 == 0) {
                navDestinationM10706H = this.f8056d;
            } else {
                Intrinsics.checkNotNull(navGraph4);
                navDestinationM10706H = navGraph4.m10706H(i17);
            }
            if (navDestinationM10706H == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + NavDestination.f8109j.m10699b(this.f8053a, i17) + " cannot be found in graph " + navGraph4);
            }
            if (i16 == intArray.length - 1) {
                C2259n.a aVar = new C2259n.a();
                NavGraph navGraph5 = this.f8056d;
                Intrinsics.checkNotNull(navGraph5);
                m10592N(navDestinationM10706H, bundle6, C2259n.a.m10832i(aVar, navGraph5.m10689q(), true, false, 4, null).m10834b(0).m10835c(0).m10833a(), null);
            } else if (navDestinationM10706H instanceof NavGraph) {
                while (true) {
                    navGraph = (NavGraph) navDestinationM10706H;
                    Intrinsics.checkNotNull(navGraph);
                    if (!(navGraph.m10706H(navGraph.m10712N()) instanceof NavGraph)) {
                        break;
                    }
                    navDestinationM10706H = navGraph.m10706H(navGraph.m10712N());
                }
                navGraph4 = navGraph;
            }
        }
        this.f8059g = true;
        return true;
    }

    /* renamed from: J */
    public final List m10589J(ArrayDeque arrayDeque) throws Resources.NotFoundException {
        NavDestination navDestinationM10584E;
        ArrayList arrayList = new ArrayList();
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.f8060h.lastOrNull();
        if (navBackStackEntry == null || (navDestinationM10584E = navBackStackEntry.m10545e()) == null) {
            navDestinationM10584E = m10584E();
        }
        if (arrayDeque != null) {
            Iterator<E> it = arrayDeque.iterator();
            while (it.hasNext()) {
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) it.next();
                NavDestination navDestinationM10621w = m10621w(navDestinationM10584E, navBackStackEntryState.getDestinationId());
                if (navDestinationM10621w == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + NavDestination.f8109j.m10699b(this.f8053a, navBackStackEntryState.getDestinationId()) + " cannot be found from the current destination " + navDestinationM10584E).toString());
                }
                arrayList.add(navBackStackEntryState.m10558c(this.f8053a, navDestinationM10621w, m10585F(), this.f8070r));
                navDestinationM10584E = navDestinationM10621w;
            }
        }
        return arrayList;
    }

    /* renamed from: K */
    public final boolean m10590K(NavDestination navDestination, Bundle bundle) {
        NavDestination navDestinationM10545e;
        int iNextIndex;
        NavBackStackEntry navBackStackEntryM10581B = m10581B();
        int iM10689q = navDestination instanceof NavGraph ? NavGraph.f8126p.m10717a((NavGraph) navDestination).m10689q() : navDestination.m10689q();
        if (navBackStackEntryM10581B == null || (navDestinationM10545e = navBackStackEntryM10581B.m10545e()) == null || iM10689q != navDestinationM10545e.m10689q()) {
            return false;
        }
        ArrayDeque<NavBackStackEntry> arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = this.f8060h;
        ListIterator<E> listIterator = arrayDeque2.listIterator(arrayDeque2.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (((NavBackStackEntry) listIterator.previous()).m10545e() == navDestination) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        while (CollectionsKt.getLastIndex(this.f8060h) >= iNextIndex) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.f8060h.removeLast();
            m10612j0(navBackStackEntry);
            arrayDeque.addFirst(new NavBackStackEntry(navBackStackEntry, navBackStackEntry.m10545e().m10686k(bundle)));
        }
        for (NavBackStackEntry navBackStackEntry2 : arrayDeque) {
            NavGraph navGraphM10691s = navBackStackEntry2.m10545e().m10691s();
            if (navGraphM10691s != null) {
                m10591M(navBackStackEntry2, m10623y(navGraphM10691s.m10689q()));
            }
            this.f8060h.add(navBackStackEntry2);
        }
        for (NavBackStackEntry navBackStackEntry3 : arrayDeque) {
            this.f8076x.m10912d(navBackStackEntry3.m10545e().m10690r()).mo10728g(navBackStackEntry3);
        }
        return true;
    }

    /* renamed from: M */
    public final void m10591M(NavBackStackEntry navBackStackEntry, NavBackStackEntry navBackStackEntry2) {
        this.f8065m.put(navBackStackEntry, navBackStackEntry2);
        if (this.f8066n.get(navBackStackEntry2) == null) {
            this.f8066n.put(navBackStackEntry2, new AtomicInteger(0));
        }
        Object obj = this.f8066n.get(navBackStackEntry2);
        Intrinsics.checkNotNull(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    /* renamed from: N */
    public final void m10592N(final NavDestination navDestination, Bundle bundle, C2259n c2259n, Navigator.InterfaceC2227a interfaceC2227a) throws Resources.NotFoundException {
        boolean z11;
        boolean z12;
        boolean zM10600V;
        Iterator it = this.f8077y.values().iterator();
        while (it.hasNext()) {
            ((NavControllerNavigatorState) it.next()).m10922m(true);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (c2259n == null) {
            z11 = false;
        } else {
            if (c2259n.m10827f() != null) {
                String strM10827f = c2259n.m10827f();
                Intrinsics.checkNotNull(strM10827f);
                zM10600V = m10601W(strM10827f, c2259n.m10828g(), c2259n.m10830i());
            } else {
                if (c2259n.m10826e() != -1) {
                    zM10600V = m10600V(c2259n.m10826e(), c2259n.m10828g(), c2259n.m10830i());
                }
                z11 = false;
            }
            z11 = zM10600V;
        }
        final Bundle bundleM10686k = navDestination.m10686k(bundle);
        if (c2259n != null && c2259n.m10831j() && this.f8067o.containsKey(Integer.valueOf(navDestination.m10689q()))) {
            booleanRef.element = m10605c0(navDestination.m10689q(), bundleM10686k, c2259n, interfaceC2227a);
            z12 = false;
        } else {
            z12 = c2259n != null && c2259n.m10829h() && m10590K(navDestination, bundle);
            if (!z12) {
                m10593O(this.f8076x.m10912d(navDestination.m10690r()), CollectionsKt.listOf(NavBackStackEntry.C2212a.m10553b(NavBackStackEntry.f8023o, this.f8053a, navDestination, bundleM10686k, m10585F(), this.f8070r, null, null, 96, null)), c2259n, interfaceC2227a, new Function1<NavBackStackEntry, Unit>() { // from class: androidx.navigation.NavController$navigate$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(NavBackStackEntry navBackStackEntry) {
                        invoke2(navBackStackEntry);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull NavBackStackEntry it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        booleanRef.element = true;
                        NavController.m10579q(this, navDestination, bundleM10686k, it2, null, 8, null);
                    }
                });
            }
        }
        m10614l0();
        Iterator it2 = this.f8077y.values().iterator();
        while (it2.hasNext()) {
            ((NavControllerNavigatorState) it2.next()).m10922m(false);
        }
        if (z11 || booleanRef.element || z12) {
            m10617s();
        } else {
            m10613k0();
        }
    }

    /* renamed from: O */
    public final void m10593O(Navigator navigator, List list, C2259n c2259n, Navigator.InterfaceC2227a interfaceC2227a, Function1 function1) {
        this.f8078z = function1;
        navigator.mo10726e(list, c2259n, interfaceC2227a);
        this.f8078z = null;
    }

    /* renamed from: P */
    public final void m10594P(Bundle bundle) throws Resources.NotFoundException {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle2 = this.f8057e;
        if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                String name = it.next();
                C2264s c2264s = this.f8076x;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                Navigator navigatorM10912d = c2264s.m10912d(name);
                Bundle bundle3 = bundle2.getBundle(name);
                if (bundle3 != null) {
                    navigatorM10912d.mo10729h(bundle3);
                }
            }
        }
        Parcelable[] parcelableArr = this.f8058f;
        if (parcelableArr != null) {
            for (Parcelable parcelable : parcelableArr) {
                Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) parcelable;
                NavDestination navDestinationM10620v = m10620v(navBackStackEntryState.getDestinationId());
                if (navDestinationM10620v == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + NavDestination.f8109j.m10699b(this.f8053a, navBackStackEntryState.getDestinationId()) + " cannot be found from the current destination " + m10582C());
                }
                NavBackStackEntry navBackStackEntryM10558c = navBackStackEntryState.m10558c(this.f8053a, navDestinationM10620v, m10585F(), this.f8070r);
                Navigator navigatorM10912d2 = this.f8076x.m10912d(navDestinationM10620v.m10690r());
                Map map = this.f8077y;
                Object navControllerNavigatorState = map.get(navigatorM10912d2);
                if (navControllerNavigatorState == null) {
                    navControllerNavigatorState = new NavControllerNavigatorState(this, navigatorM10912d2);
                    map.put(navigatorM10912d2, navControllerNavigatorState);
                }
                this.f8060h.add(navBackStackEntryM10558c);
                ((NavControllerNavigatorState) navControllerNavigatorState).m10632o(navBackStackEntryM10558c);
                NavGraph navGraphM10691s = navBackStackEntryM10558c.m10545e().m10691s();
                if (navGraphM10691s != null) {
                    m10591M(navBackStackEntryM10558c, m10623y(navGraphM10691s.m10689q()));
                }
            }
            m10614l0();
            this.f8058f = null;
        }
        Collection collectionValues = this.f8076x.m10913e().values();
        ArrayList<Navigator> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((Navigator) obj).m10725c()) {
                arrayList.add(obj);
            }
        }
        for (Navigator navigator : arrayList) {
            Map map2 = this.f8077y;
            Object navControllerNavigatorState2 = map2.get(navigator);
            if (navControllerNavigatorState2 == null) {
                navControllerNavigatorState2 = new NavControllerNavigatorState(this, navigator);
                map2.put(navigator, navControllerNavigatorState2);
            }
            navigator.mo10727f((NavControllerNavigatorState) navControllerNavigatorState2);
        }
        if (this.f8056d == null || !this.f8060h.isEmpty()) {
            m10617s();
            return;
        }
        if (!this.f8059g && (activity = this.f8054b) != null) {
            Intrinsics.checkNotNull(activity);
            if (m10588I(activity.getIntent())) {
                return;
            }
        }
        NavGraph navGraph = this.f8056d;
        Intrinsics.checkNotNull(navGraph);
        m10592N(navGraph, bundle, null, null);
    }

    /* renamed from: Q */
    public boolean m10595Q() {
        if (this.f8060h.isEmpty()) {
            return false;
        }
        NavDestination navDestinationM10582C = m10582C();
        Intrinsics.checkNotNull(navDestinationM10582C);
        return m10596R(navDestinationM10582C.m10689q(), true);
    }

    /* renamed from: R */
    public boolean m10596R(int i11, boolean z11) {
        return m10597S(i11, z11, false);
    }

    /* renamed from: S */
    public boolean m10597S(int i11, boolean z11, boolean z12) {
        return m10600V(i11, z11, z12) && m10617s();
    }

    /* renamed from: T */
    public final void m10598T(NavBackStackEntry popUpTo, Function0 onComplete) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        int iIndexOf = this.f8060h.indexOf(popUpTo);
        if (iIndexOf < 0) {
            Objects.toString(popUpTo);
            return;
        }
        int i11 = iIndexOf + 1;
        if (i11 != this.f8060h.size()) {
            m10600V(((NavBackStackEntry) this.f8060h.get(i11)).m10545e().m10689q(), true, false);
        }
        m10563Z(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        m10614l0();
        m10617s();
    }

    /* renamed from: U */
    public final void m10599U(Navigator navigator, NavBackStackEntry navBackStackEntry, boolean z11, Function1 function1) {
        this.f8046A = function1;
        navigator.mo10731j(navBackStackEntry, z11);
        this.f8046A = null;
    }

    /* renamed from: V */
    public final boolean m10600V(int i11, boolean z11, boolean z12) throws Resources.NotFoundException {
        NavDestination navDestinationM10545e;
        if (this.f8060h.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.reversed(this.f8060h).iterator();
        while (true) {
            if (!it.hasNext()) {
                navDestinationM10545e = null;
                break;
            }
            navDestinationM10545e = ((NavBackStackEntry) it.next()).m10545e();
            Navigator navigatorM10912d = this.f8076x.m10912d(navDestinationM10545e.m10690r());
            if (z11 || navDestinationM10545e.m10689q() != i11) {
                arrayList.add(navigatorM10912d);
            }
            if (navDestinationM10545e.m10689q() == i11) {
                break;
            }
        }
        if (navDestinationM10545e != null) {
            return m10618t(arrayList, navDestinationM10545e, z11, z12);
        }
        NavDestination.f8109j.m10699b(this.f8053a, i11);
        return false;
    }

    /* renamed from: W */
    public final boolean m10601W(String str, boolean z11, boolean z12) {
        Object objPrevious;
        if (this.f8060h.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = this.f8060h;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
            boolean zM10694v = navBackStackEntry.m10545e().m10694v(str, navBackStackEntry.m10543c());
            if (z11 || !zM10694v) {
                arrayList.add(this.f8076x.m10912d(navBackStackEntry.m10545e().m10690r()));
            }
            if (zM10694v) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) objPrevious;
        NavDestination navDestinationM10545e = navBackStackEntry2 != null ? navBackStackEntry2.m10545e() : null;
        if (navDestinationM10545e == null) {
            return false;
        }
        return m10618t(arrayList, navDestinationM10545e, z11, z12);
    }

    /* renamed from: Y */
    public final void m10602Y(NavBackStackEntry navBackStackEntry, boolean z11, ArrayDeque arrayDeque) {
        C2252g c2252g;
        InterfaceC18308h1 interfaceC18308h1M10917c;
        Set set;
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) this.f8060h.last();
        if (!Intrinsics.areEqual(navBackStackEntry2, navBackStackEntry)) {
            throw new IllegalStateException(("Attempted to pop " + navBackStackEntry.m10545e() + ", which is not the top of the back stack (" + navBackStackEntry2.m10545e() + ')').toString());
        }
        this.f8060h.removeLast();
        NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.f8077y.get(m10587H().m10912d(navBackStackEntry2.m10545e().m10690r()));
        boolean z12 = true;
        if ((navControllerNavigatorState == null || (interfaceC18308h1M10917c = navControllerNavigatorState.m10917c()) == null || (set = (Set) interfaceC18308h1M10917c.getValue()) == null || !set.contains(navBackStackEntry2)) && !this.f8066n.containsKey(navBackStackEntry2)) {
            z12 = false;
        }
        Lifecycle.State stateMo10258b = navBackStackEntry2.mo1133U1().mo10258b();
        Lifecycle.State state = Lifecycle.State.CREATED;
        if (stateMo10258b.isAtLeast(state)) {
            if (z11) {
                navBackStackEntry2.m10551k(state);
                arrayDeque.addFirst(new NavBackStackEntryState(navBackStackEntry2));
            }
            if (z12) {
                navBackStackEntry2.m10551k(state);
            } else {
                navBackStackEntry2.m10551k(Lifecycle.State.DESTROYED);
                m10612j0(navBackStackEntry2);
            }
        }
        if (z11 || z12 || (c2252g = this.f8070r) == null) {
            return;
        }
        c2252g.m10794S(navBackStackEntry2.m10546f());
    }

    /* renamed from: a0 */
    public final List m10603a0() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f8077y.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((NavControllerNavigatorState) it.next()).m10917c().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                if (!arrayList.contains(navBackStackEntry) && !navBackStackEntry.m10547g().isAtLeast(Lifecycle.State.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayDeque arrayDeque = this.f8060h;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayDeque) {
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj2;
            if (!arrayList.contains(navBackStackEntry2) && navBackStackEntry2.m10547g().isAtLeast(Lifecycle.State.STARTED)) {
                arrayList3.add(obj2);
            }
        }
        CollectionsKt.addAll(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((NavBackStackEntry) obj3).m10545e() instanceof NavGraph)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    /* renamed from: b0 */
    public void m10604b0(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(this.f8053a.getClassLoader());
        this.f8057e = bundle.getBundle("android-support-nav:controller:navigatorState");
        this.f8058f = bundle.getParcelableArray("android-support-nav:controller:backStack");
        this.f8068p.clear();
        int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
        if (intArray != null && stringArrayList != null) {
            int length = intArray.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                this.f8067o.put(Integer.valueOf(intArray[i11]), stringArrayList.get(i12));
                i11++;
                i12++;
            }
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
        if (stringArrayList2 != null) {
            for (String id2 : stringArrayList2) {
                Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + id2);
                if (parcelableArray != null) {
                    Map map = this.f8068p;
                    Intrinsics.checkNotNullExpressionValue(id2, "id");
                    ArrayDeque arrayDeque = new ArrayDeque(parcelableArray.length);
                    Iterator it = ArrayIteratorKt.iterator(parcelableArray);
                    while (it.hasNext()) {
                        Parcelable parcelable = (Parcelable) it.next();
                        Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        arrayDeque.add((NavBackStackEntryState) parcelable);
                    }
                    map.put(id2, arrayDeque);
                }
            }
        }
        this.f8059g = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    /* renamed from: c0 */
    public final boolean m10605c0(int i11, Bundle bundle, C2259n c2259n, Navigator.InterfaceC2227a interfaceC2227a) {
        if (!this.f8067o.containsKey(Integer.valueOf(i11))) {
            return false;
        }
        final String str = (String) this.f8067o.get(Integer.valueOf(i11));
        CollectionsKt.removeAll(this.f8067o.values(), new Function1<String, Boolean>() { // from class: androidx.navigation.NavController$restoreStateInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable String str2) {
                return Boolean.valueOf(Intrinsics.areEqual(str2, str));
            }
        });
        return m10619u(m10589J((ArrayDeque) TypeIntrinsics.asMutableMap(this.f8068p).remove(str)), bundle, c2259n, interfaceC2227a);
    }

    /* renamed from: d0 */
    public Bundle m10606d0() {
        Bundle bundle;
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : this.f8076x.m10913e().entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo10730i = ((Navigator) entry.getValue()).mo10730i();
            if (bundleMo10730i != null) {
                arrayList.add(str);
                bundle2.putBundle(str, bundleMo10730i);
            }
        }
        if (arrayList.isEmpty()) {
            bundle = null;
        } else {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        }
        if (!this.f8060h.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[this.f8060h.size()];
            Iterator<E> it = this.f8060h.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                parcelableArr[i11] = new NavBackStackEntryState((NavBackStackEntry) it.next());
                i11++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (!this.f8067o.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.f8067o.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i12 = 0;
            for (Map.Entry entry2 : this.f8067o.entrySet()) {
                int iIntValue = ((Number) entry2.getKey()).intValue();
                String str2 = (String) entry2.getValue();
                iArr[i12] = iIntValue;
                arrayList2.add(str2);
                i12++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        if (!this.f8068p.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry entry3 : this.f8068p.entrySet()) {
                String str3 = (String) entry3.getKey();
                ArrayDeque arrayDeque = (ArrayDeque) entry3.getValue();
                arrayList3.add(str3);
                Parcelable[] parcelableArr2 = new Parcelable[arrayDeque.size()];
                int i13 = 0;
                for (Object obj : arrayDeque) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    parcelableArr2[i13] = (NavBackStackEntryState) obj;
                    i13 = i14;
                }
                bundle.putParcelableArray("android-support-nav:controller:backStackStates:" + str3, parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (this.f8059g) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", this.f8059g);
        }
        return bundle;
    }

    /* renamed from: e0 */
    public void m10607e0(int i11) throws Resources.NotFoundException {
        m10609g0(m10586G().m10815b(i11), null);
    }

    /* renamed from: f0 */
    public void m10608f0(int i11, Bundle bundle) throws Resources.NotFoundException {
        m10609g0(m10586G().m10815b(i11), bundle);
    }

    /* renamed from: g0 */
    public void m10609g0(NavGraph graph, Bundle bundle) throws Resources.NotFoundException {
        NavController navController;
        Intrinsics.checkNotNullParameter(graph, "graph");
        if (!Intrinsics.areEqual(this.f8056d, graph)) {
            NavGraph navGraph = this.f8056d;
            if (navGraph != null) {
                for (Integer id2 : new ArrayList(this.f8067o.keySet())) {
                    Intrinsics.checkNotNullExpressionValue(id2, "id");
                    m10616r(id2.intValue());
                }
                navController = this;
                m10562X(navController, navGraph.m10689q(), true, false, 4, null);
            } else {
                navController = this;
            }
            navController.f8056d = graph;
            m10594P(bundle);
            return;
        }
        int iM5538p = graph.m10710L().m5538p();
        for (int i11 = 0; i11 < iM5538p; i11++) {
            NavDestination navDestination = (NavDestination) graph.m10710L().m5539q(i11);
            NavGraph navGraph2 = this.f8056d;
            Intrinsics.checkNotNull(navGraph2);
            int iM5534l = navGraph2.m10710L().m5534l(i11);
            NavGraph navGraph3 = this.f8056d;
            Intrinsics.checkNotNull(navGraph3);
            navGraph3.m10710L().m5537o(iM5534l, navDestination);
        }
        for (NavBackStackEntry navBackStackEntry : this.f8060h) {
            List<NavDestination> listAsReversed = CollectionsKt.asReversed(SequencesKt.toList(NavDestination.f8109j.m10700c(navBackStackEntry.m10545e())));
            NavDestination navDestinationM10706H = this.f8056d;
            Intrinsics.checkNotNull(navDestinationM10706H);
            for (NavDestination navDestination2 : listAsReversed) {
                if (!Intrinsics.areEqual(navDestination2, this.f8056d) || !Intrinsics.areEqual(navDestinationM10706H, graph)) {
                    if (navDestinationM10706H instanceof NavGraph) {
                        navDestinationM10706H = ((NavGraph) navDestinationM10706H).m10706H(navDestination2.m10689q());
                        Intrinsics.checkNotNull(navDestinationM10706H);
                    }
                }
            }
            navBackStackEntry.m10550j(navDestinationM10706H);
        }
    }

    /* renamed from: h0 */
    public void mo10610h0(InterfaceC2178v owner) {
        Lifecycle lifecycleMo1133U1;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (Intrinsics.areEqual(owner, this.f8069q)) {
            return;
        }
        InterfaceC2178v interfaceC2178v = this.f8069q;
        if (interfaceC2178v != null && (lifecycleMo1133U1 = interfaceC2178v.mo1133U1()) != null) {
            lifecycleMo1133U1.mo10260d(this.f8073u);
        }
        this.f8069q = owner;
        owner.mo1133U1().mo10257a(this.f8073u);
    }

    /* renamed from: i0 */
    public void mo10611i0(C2177u0 viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        C2252g c2252g = this.f8070r;
        C2252g.b bVar = C2252g.f8195e;
        if (Intrinsics.areEqual(c2252g, bVar.m10796a(viewModelStore))) {
            return;
        }
        if (!this.f8060h.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.f8070r = bVar.m10796a(viewModelStore);
    }

    /* renamed from: j0 */
    public final NavBackStackEntry m10612j0(NavBackStackEntry child) {
        Intrinsics.checkNotNullParameter(child, "child");
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.f8065m.remove(child);
        if (navBackStackEntry == null) {
            return null;
        }
        AtomicInteger atomicInteger = (AtomicInteger) this.f8066n.get(navBackStackEntry);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.f8077y.get(this.f8076x.m10912d(navBackStackEntry.m10545e().m10690r()));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.mo10627e(navBackStackEntry);
            }
            this.f8066n.remove(navBackStackEntry);
        }
        return navBackStackEntry;
    }

    /* renamed from: k0 */
    public final void m10613k0() {
        AtomicInteger atomicInteger;
        InterfaceC18308h1 interfaceC18308h1M10917c;
        Set set;
        List<NavBackStackEntry> mutableList = CollectionsKt.toMutableList((Collection) this.f8060h);
        if (mutableList.isEmpty()) {
            return;
        }
        NavDestination navDestinationM10545e = ((NavBackStackEntry) CollectionsKt.last(mutableList)).m10545e();
        ArrayList arrayList = new ArrayList();
        if (navDestinationM10545e instanceof InterfaceC2229b) {
            Iterator it = CollectionsKt.reversed(mutableList).iterator();
            while (it.hasNext()) {
                NavDestination navDestinationM10545e2 = ((NavBackStackEntry) it.next()).m10545e();
                arrayList.add(navDestinationM10545e2);
                if (!(navDestinationM10545e2 instanceof InterfaceC2229b) && !(navDestinationM10545e2 instanceof NavGraph)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (NavBackStackEntry navBackStackEntry : CollectionsKt.reversed(mutableList)) {
            Lifecycle.State stateM10547g = navBackStackEntry.m10547g();
            NavDestination navDestinationM10545e3 = navBackStackEntry.m10545e();
            if (navDestinationM10545e != null && navDestinationM10545e3.m10689q() == navDestinationM10545e.m10689q()) {
                Lifecycle.State state = Lifecycle.State.RESUMED;
                if (stateM10547g != state) {
                    NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.f8077y.get(m10587H().m10912d(navBackStackEntry.m10545e().m10690r()));
                    if (Intrinsics.areEqual((navControllerNavigatorState == null || (interfaceC18308h1M10917c = navControllerNavigatorState.m10917c()) == null || (set = (Set) interfaceC18308h1M10917c.getValue()) == null) ? null : Boolean.valueOf(set.contains(navBackStackEntry)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.f8066n.get(navBackStackEntry)) != null && atomicInteger.get() == 0)) {
                        map.put(navBackStackEntry, Lifecycle.State.STARTED);
                    } else {
                        map.put(navBackStackEntry, state);
                    }
                }
                NavDestination navDestination = (NavDestination) CollectionsKt.firstOrNull((List) arrayList);
                if (navDestination != null && navDestination.m10689q() == navDestinationM10545e3.m10689q()) {
                    CollectionsKt.removeFirst(arrayList);
                }
                navDestinationM10545e = navDestinationM10545e.m10691s();
            } else if (arrayList.isEmpty() || navDestinationM10545e3.m10689q() != ((NavDestination) CollectionsKt.first((List) arrayList)).m10689q()) {
                navBackStackEntry.m10551k(Lifecycle.State.CREATED);
            } else {
                NavDestination navDestination2 = (NavDestination) CollectionsKt.removeFirst(arrayList);
                if (stateM10547g == Lifecycle.State.RESUMED) {
                    navBackStackEntry.m10551k(Lifecycle.State.STARTED);
                } else {
                    Lifecycle.State state2 = Lifecycle.State.STARTED;
                    if (stateM10547g != state2) {
                        map.put(navBackStackEntry, state2);
                    }
                }
                NavGraph navGraphM10691s = navDestination2.m10691s();
                if (navGraphM10691s != null && !arrayList.contains(navGraphM10691s)) {
                    arrayList.add(navGraphM10691s);
                }
            }
        }
        for (NavBackStackEntry navBackStackEntry2 : mutableList) {
            Lifecycle.State state3 = (Lifecycle.State) map.get(navBackStackEntry2);
            if (state3 != null) {
                navBackStackEntry2.m10551k(state3);
            } else {
                navBackStackEntry2.m10552l();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m10614l0() {
        /*
            r3 = this;
            androidx.activity.t r0 = r3.f8074v
            boolean r1 = r3.f8075w
            if (r1 == 0) goto Le
            int r1 = r3.m10583D()
            r2 = 1
            if (r1 <= r2) goto Le
            goto Lf
        Le:
            r2 = 0
        Lf:
            r0.m1271j(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.m10614l0():void");
    }

    /* renamed from: p */
    public final void m10615p(NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list) {
        Bundle bundle2;
        ArrayDeque<NavBackStackEntry> arrayDeque;
        NavDestination navDestinationM10545e;
        List list2;
        NavBackStackEntry navBackStackEntry2;
        NavGraph navGraph;
        Object objPrevious;
        Object objPrevious2;
        List list3 = list;
        NavDestination navDestinationM10545e2 = navBackStackEntry.m10545e();
        if (!(navDestinationM10545e2 instanceof InterfaceC2229b)) {
            while (!this.f8060h.isEmpty() && (((NavBackStackEntry) this.f8060h.last()).m10545e() instanceof InterfaceC2229b) && m10562X(this, ((NavBackStackEntry) this.f8060h.last()).m10545e().m10689q(), true, false, 4, null)) {
            }
        }
        ArrayDeque arrayDeque2 = new ArrayDeque();
        Object obj = null;
        if (navDestination instanceof NavGraph) {
            NavDestination navDestination2 = navDestinationM10545e2;
            while (true) {
                Intrinsics.checkNotNull(navDestination2);
                NavGraph navGraphM10691s = navDestination2.m10691s();
                if (navGraphM10691s != null) {
                    ListIterator listIterator = list3.listIterator(list3.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            objPrevious2 = listIterator.previous();
                            if (Intrinsics.areEqual(((NavBackStackEntry) objPrevious2).m10545e(), navGraphM10691s)) {
                                break;
                            }
                        } else {
                            objPrevious2 = null;
                            break;
                        }
                    }
                    NavBackStackEntry navBackStackEntryM10553b = (NavBackStackEntry) objPrevious2;
                    if (navBackStackEntryM10553b == null) {
                        bundle2 = bundle;
                        navDestinationM10545e = navDestinationM10545e2;
                        navBackStackEntryM10553b = NavBackStackEntry.C2212a.m10553b(NavBackStackEntry.f8023o, this.f8053a, navGraphM10691s, bundle2, m10585F(), this.f8070r, null, null, 96, null);
                    } else {
                        bundle2 = bundle;
                        navDestinationM10545e = navDestinationM10545e2;
                    }
                    arrayDeque2.addFirst(navBackStackEntryM10553b);
                    if (this.f8060h.isEmpty() || ((NavBackStackEntry) this.f8060h.last()).m10545e() != navGraphM10691s) {
                        navBackStackEntry2 = navBackStackEntry;
                        list2 = list;
                        arrayDeque = arrayDeque2;
                    } else {
                        list2 = list;
                        arrayDeque = arrayDeque2;
                        navBackStackEntry2 = navBackStackEntry;
                        m10563Z(this, (NavBackStackEntry) this.f8060h.last(), false, null, 6, null);
                    }
                } else {
                    bundle2 = bundle;
                    arrayDeque = arrayDeque2;
                    navDestinationM10545e = navDestinationM10545e2;
                    list2 = list3;
                    navBackStackEntry2 = navBackStackEntry;
                }
                if (navGraphM10691s == null || navGraphM10691s == navDestination) {
                    break;
                }
                list3 = list2;
                navDestination2 = navGraphM10691s;
                arrayDeque2 = arrayDeque;
                navDestinationM10545e2 = navDestinationM10545e;
            }
        } else {
            bundle2 = bundle;
            arrayDeque = arrayDeque2;
            navDestinationM10545e = navDestinationM10545e2;
            list2 = list3;
            navBackStackEntry2 = navBackStackEntry;
        }
        NavDestination navDestinationM10545e3 = arrayDeque.isEmpty() ? navDestinationM10545e : ((NavBackStackEntry) arrayDeque.first()).m10545e();
        while (navDestinationM10545e3 != null && m10620v(navDestinationM10545e3.m10689q()) != navDestinationM10545e3) {
            NavGraph navGraphM10691s2 = navDestinationM10545e3.m10691s();
            if (navGraphM10691s2 != null) {
                Bundle bundle3 = (bundle2 == null || !bundle2.isEmpty()) ? bundle2 : null;
                ListIterator listIterator2 = list2.listIterator(list2.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        objPrevious = listIterator2.previous();
                        if (Intrinsics.areEqual(((NavBackStackEntry) objPrevious).m10545e(), navGraphM10691s2)) {
                            break;
                        }
                    } else {
                        objPrevious = null;
                        break;
                    }
                }
                NavBackStackEntry navBackStackEntryM10553b2 = (NavBackStackEntry) objPrevious;
                if (navBackStackEntryM10553b2 == null) {
                    navGraph = navGraphM10691s2;
                    navBackStackEntryM10553b2 = NavBackStackEntry.C2212a.m10553b(NavBackStackEntry.f8023o, this.f8053a, navGraph, navGraphM10691s2.m10686k(bundle3), m10585F(), this.f8070r, null, null, 96, null);
                } else {
                    navGraph = navGraphM10691s2;
                }
                arrayDeque.addFirst(navBackStackEntryM10553b2);
            } else {
                navGraph = navGraphM10691s2;
            }
            navDestinationM10545e3 = navGraph;
        }
        if (!arrayDeque.isEmpty()) {
            navDestinationM10545e = ((NavBackStackEntry) arrayDeque.first()).m10545e();
        }
        while (!this.f8060h.isEmpty() && (((NavBackStackEntry) this.f8060h.last()).m10545e() instanceof NavGraph)) {
            NavDestination navDestinationM10545e4 = ((NavBackStackEntry) this.f8060h.last()).m10545e();
            Intrinsics.checkNotNull(navDestinationM10545e4, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((NavGraph) navDestinationM10545e4).m10707I(navDestinationM10545e.m10689q(), false) != null) {
                break;
            } else {
                m10563Z(this, (NavBackStackEntry) this.f8060h.last(), false, null, 6, null);
            }
        }
        NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) this.f8060h.firstOrNull();
        if (navBackStackEntry3 == null) {
            navBackStackEntry3 = (NavBackStackEntry) arrayDeque.firstOrNull();
        }
        if (!Intrinsics.areEqual(navBackStackEntry3 != null ? navBackStackEntry3.m10545e() : null, this.f8056d)) {
            ListIterator listIterator3 = list2.listIterator(list2.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                Object objPrevious3 = listIterator3.previous();
                NavDestination navDestinationM10545e5 = ((NavBackStackEntry) objPrevious3).m10545e();
                NavGraph navGraph2 = this.f8056d;
                Intrinsics.checkNotNull(navGraph2);
                if (Intrinsics.areEqual(navDestinationM10545e5, navGraph2)) {
                    obj = objPrevious3;
                    break;
                }
            }
            NavBackStackEntry navBackStackEntryM10553b3 = (NavBackStackEntry) obj;
            if (navBackStackEntryM10553b3 == null) {
                NavBackStackEntry.C2212a c2212a = NavBackStackEntry.f8023o;
                Context context = this.f8053a;
                NavGraph navGraph3 = this.f8056d;
                Intrinsics.checkNotNull(navGraph3);
                NavGraph navGraph4 = this.f8056d;
                Intrinsics.checkNotNull(navGraph4);
                navBackStackEntryM10553b3 = NavBackStackEntry.C2212a.m10553b(c2212a, context, navGraph3, navGraph4.m10686k(bundle2), m10585F(), this.f8070r, null, null, 96, null);
            }
            arrayDeque.addFirst(navBackStackEntryM10553b3);
        }
        for (NavBackStackEntry navBackStackEntry4 : arrayDeque) {
            Object obj2 = this.f8077y.get(this.f8076x.m10912d(navBackStackEntry4.m10545e().m10690r()));
            if (obj2 == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + navDestination.m10690r() + " should already be created").toString());
            }
            ((NavControllerNavigatorState) obj2).m10632o(navBackStackEntry4);
        }
        this.f8060h.addAll(arrayDeque);
        this.f8060h.add(navBackStackEntry2);
        for (NavBackStackEntry navBackStackEntry5 : CollectionsKt.plus((Collection<? extends NavBackStackEntry>) arrayDeque, navBackStackEntry2)) {
            NavGraph navGraphM10691s3 = navBackStackEntry5.m10545e().m10691s();
            if (navGraphM10691s3 != null) {
                m10591M(navBackStackEntry5, m10623y(navGraphM10691s3.m10689q()));
            }
        }
    }

    /* renamed from: r */
    public final boolean m10616r(int i11) {
        Iterator it = this.f8077y.values().iterator();
        while (it.hasNext()) {
            ((NavControllerNavigatorState) it.next()).m10922m(true);
        }
        boolean zM10605c0 = m10605c0(i11, null, AbstractC2261p.m10849a(new Function1<C2260o, Unit>() { // from class: androidx.navigation.NavController$clearBackStackInternal$restored$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2260o c2260o) {
                invoke2(c2260o);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C2260o navOptions) {
                Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
                navOptions.m10848g(true);
            }
        }), null);
        Iterator it2 = this.f8077y.values().iterator();
        while (it2.hasNext()) {
            ((NavControllerNavigatorState) it2.next()).m10922m(false);
        }
        return zM10605c0 && m10600V(i11, true, false);
    }

    /* renamed from: s */
    public final boolean m10617s() {
        while (!this.f8060h.isEmpty() && (((NavBackStackEntry) this.f8060h.last()).m10545e() instanceof NavGraph)) {
            m10563Z(this, (NavBackStackEntry) this.f8060h.last(), false, null, 6, null);
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.f8060h.lastOrNull();
        if (navBackStackEntry != null) {
            this.f8049D.add(navBackStackEntry);
        }
        this.f8048C++;
        m10613k0();
        int i11 = this.f8048C - 1;
        this.f8048C = i11;
        if (i11 == 0) {
            List<NavBackStackEntry> mutableList = CollectionsKt.toMutableList((Collection) this.f8049D);
            this.f8049D.clear();
            for (NavBackStackEntry navBackStackEntry2 : mutableList) {
                Iterator it = this.f8071s.iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                    navBackStackEntry2.m10545e();
                    navBackStackEntry2.m10543c();
                    throw null;
                }
                this.f8051F.mo58744b(navBackStackEntry2);
            }
            this.f8061i.mo58744b(CollectionsKt.toMutableList((Collection) this.f8060h));
            this.f8063k.mo58744b(m10603a0());
        }
        return navBackStackEntry != null;
    }

    /* renamed from: t */
    public final boolean m10618t(List list, NavDestination navDestination, boolean z11, boolean z12) {
        final NavController navController;
        final boolean z13;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                navController = this;
                z13 = z12;
                break;
            }
            Navigator navigator = (Navigator) it.next();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            navController = this;
            z13 = z12;
            m10599U(navigator, (NavBackStackEntry) this.f8060h.last(), z13, new Function1<NavBackStackEntry, Unit>() { // from class: androidx.navigation.NavController$executePopOperations$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(NavBackStackEntry navBackStackEntry) {
                    invoke2(navBackStackEntry);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull NavBackStackEntry entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    booleanRef2.element = true;
                    booleanRef.element = true;
                    navController.m10602Y(entry, z13, arrayDeque);
                }
            });
            if (!booleanRef2.element) {
                break;
            }
            z12 = z13;
        }
        if (z13) {
            if (!z11) {
                for (NavDestination navDestination2 : SequencesKt.takeWhile(SequencesKt.generateSequence(navDestination, new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavController$executePopOperations$2
                    @Override // kotlin.jvm.functions.Function1
                    @Nullable
                    public final NavDestination invoke(@NotNull NavDestination destination) {
                        Intrinsics.checkNotNullParameter(destination, "destination");
                        NavGraph navGraphM10691s = destination.m10691s();
                        if (navGraphM10691s == null || navGraphM10691s.m10712N() != destination.m10689q()) {
                            return null;
                        }
                        return destination.m10691s();
                    }
                }), new Function1<NavDestination, Boolean>() { // from class: androidx.navigation.NavController$executePopOperations$3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Boolean invoke(@NotNull NavDestination destination) {
                        Intrinsics.checkNotNullParameter(destination, "destination");
                        return Boolean.valueOf(!this.this$0.f8067o.containsKey(Integer.valueOf(destination.m10689q())));
                    }
                })) {
                    Map map = navController.f8067o;
                    Integer numValueOf = Integer.valueOf(navDestination2.m10689q());
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) arrayDeque.firstOrNull();
                    map.put(numValueOf, navBackStackEntryState != null ? navBackStackEntryState.getId() : null);
                }
            }
            if (!arrayDeque.isEmpty()) {
                NavBackStackEntryState navBackStackEntryState2 = (NavBackStackEntryState) arrayDeque.first();
                Iterator it2 = SequencesKt.takeWhile(SequencesKt.generateSequence(m10620v(navBackStackEntryState2.getDestinationId()), new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavController$executePopOperations$5
                    @Override // kotlin.jvm.functions.Function1
                    @Nullable
                    public final NavDestination invoke(@NotNull NavDestination destination) {
                        Intrinsics.checkNotNullParameter(destination, "destination");
                        NavGraph navGraphM10691s = destination.m10691s();
                        if (navGraphM10691s == null || navGraphM10691s.m10712N() != destination.m10689q()) {
                            return null;
                        }
                        return destination.m10691s();
                    }
                }), new Function1<NavDestination, Boolean>() { // from class: androidx.navigation.NavController$executePopOperations$6
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Boolean invoke(@NotNull NavDestination destination) {
                        Intrinsics.checkNotNullParameter(destination, "destination");
                        return Boolean.valueOf(!this.this$0.f8067o.containsKey(Integer.valueOf(destination.m10689q())));
                    }
                }).iterator();
                while (it2.hasNext()) {
                    navController.f8067o.put(Integer.valueOf(((NavDestination) it2.next()).m10689q()), navBackStackEntryState2.getId());
                }
                if (navController.f8067o.values().contains(navBackStackEntryState2.getId())) {
                    navController.f8068p.put(navBackStackEntryState2.getId(), arrayDeque);
                }
            }
        }
        m10614l0();
        return booleanRef.element;
    }

    /* renamed from: u */
    public final boolean m10619u(final List list, final Bundle bundle, C2259n c2259n, Navigator.InterfaceC2227a interfaceC2227a) {
        NavBackStackEntry navBackStackEntry;
        NavDestination navDestinationM10545e;
        ArrayList<List> arrayList = new ArrayList();
        ArrayList<NavBackStackEntry> arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!(((NavBackStackEntry) obj).m10545e() instanceof NavGraph)) {
                arrayList2.add(obj);
            }
        }
        for (NavBackStackEntry navBackStackEntry2 : arrayList2) {
            List list2 = (List) CollectionsKt.lastOrNull((List) arrayList);
            if (Intrinsics.areEqual((list2 == null || (navBackStackEntry = (NavBackStackEntry) CollectionsKt.last(list2)) == null || (navDestinationM10545e = navBackStackEntry.m10545e()) == null) ? null : navDestinationM10545e.m10690r(), navBackStackEntry2.m10545e().m10690r())) {
                list2.add(navBackStackEntry2);
            } else {
                arrayList.add(CollectionsKt.mutableListOf(navBackStackEntry2));
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        for (List list3 : arrayList) {
            Navigator navigatorM10912d = this.f8076x.m10912d(((NavBackStackEntry) CollectionsKt.first(list3)).m10545e().m10690r());
            final Ref.IntRef intRef = new Ref.IntRef();
            m10593O(navigatorM10912d, list3, c2259n, interfaceC2227a, new Function1<NavBackStackEntry, Unit>() { // from class: androidx.navigation.NavController$executeRestoreState$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(NavBackStackEntry navBackStackEntry3) {
                    invoke2(navBackStackEntry3);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull NavBackStackEntry entry) {
                    List<NavBackStackEntry> listEmptyList;
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    booleanRef.element = true;
                    int iIndexOf = list.indexOf(entry);
                    if (iIndexOf != -1) {
                        int i11 = iIndexOf + 1;
                        listEmptyList = list.subList(intRef.element, i11);
                        intRef.element = i11;
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    this.m10615p(entry.m10545e(), bundle, entry, listEmptyList);
                }
            });
        }
        return booleanRef.element;
    }

    /* renamed from: v */
    public final NavDestination m10620v(int i11) {
        NavDestination navDestinationM10545e;
        NavGraph navGraph = this.f8056d;
        if (navGraph == null) {
            return null;
        }
        Intrinsics.checkNotNull(navGraph);
        if (navGraph.m10689q() == i11) {
            return this.f8056d;
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.f8060h.lastOrNull();
        if (navBackStackEntry == null || (navDestinationM10545e = navBackStackEntry.m10545e()) == null) {
            navDestinationM10545e = this.f8056d;
            Intrinsics.checkNotNull(navDestinationM10545e);
        }
        return m10621w(navDestinationM10545e, i11);
    }

    /* renamed from: w */
    public final NavDestination m10621w(NavDestination navDestination, int i11) {
        NavGraph navGraphM10691s;
        if (navDestination.m10689q() == i11) {
            return navDestination;
        }
        if (navDestination instanceof NavGraph) {
            navGraphM10691s = (NavGraph) navDestination;
        } else {
            navGraphM10691s = navDestination.m10691s();
            Intrinsics.checkNotNull(navGraphM10691s);
        }
        return navGraphM10691s.m10706H(i11);
    }

    /* renamed from: x */
    public final String m10622x(int[] iArr) {
        NavGraph navGraph;
        NavGraph navGraph2 = this.f8056d;
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            NavDestination navDestinationM10706H = null;
            if (i11 >= length) {
                return null;
            }
            int i12 = iArr[i11];
            if (i11 == 0) {
                NavGraph navGraph3 = this.f8056d;
                Intrinsics.checkNotNull(navGraph3);
                if (navGraph3.m10689q() == i12) {
                    navDestinationM10706H = this.f8056d;
                }
            } else {
                Intrinsics.checkNotNull(navGraph2);
                navDestinationM10706H = navGraph2.m10706H(i12);
            }
            if (navDestinationM10706H == null) {
                return NavDestination.f8109j.m10699b(this.f8053a, i12);
            }
            if (i11 != iArr.length - 1 && (navDestinationM10706H instanceof NavGraph)) {
                while (true) {
                    navGraph = (NavGraph) navDestinationM10706H;
                    Intrinsics.checkNotNull(navGraph);
                    if (!(navGraph.m10706H(navGraph.m10712N()) instanceof NavGraph)) {
                        break;
                    }
                    navDestinationM10706H = navGraph.m10706H(navGraph.m10712N());
                }
                navGraph2 = navGraph;
            }
            i11++;
        }
    }

    /* renamed from: y */
    public NavBackStackEntry m10623y(int i11) {
        Object objPrevious;
        ArrayDeque arrayDeque = this.f8060h;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((NavBackStackEntry) objPrevious).m10545e().m10689q() == i11) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
        if (navBackStackEntry != null) {
            return navBackStackEntry;
        }
        throw new IllegalArgumentException(("No destination with ID " + i11 + " is on the NavController's back stack. The current destination is " + m10582C()).toString());
    }

    /* renamed from: z */
    public final NavBackStackEntry m10624z(String route) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(route, "route");
        ArrayDeque arrayDeque = this.f8060h;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
            if (navBackStackEntry.m10545e().m10694v(route, navBackStackEntry.m10543c())) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) objPrevious;
        if (navBackStackEntry2 != null) {
            return navBackStackEntry2;
        }
        throw new IllegalArgumentException(("No destination with route " + route + " is on the NavController's back stack. The current destination is " + m10582C()).toString());
    }
}
