package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.InterfaceC2067k0;
import androidx.navigation.AbstractC2265t;
import androidx.navigation.C2259n;
import androidx.navigation.InterfaceC2229b;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

@Navigator.Name("dialog")
@Metadata(m57990d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006*\u00012\b\u0007\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00029:B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0018\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\u001cJ\u0017\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00103R \u00107\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020'058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00106¨\u0006;"}, m57991d2 = {"Landroidx/navigation/fragment/DialogFragmentNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/DialogFragmentNavigator$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "Landroidx/navigation/NavBackStackEntry;", "popUpTo", "", "savedState", "", "j", "(Landroidx/navigation/NavBackStackEntry;Z)V", "o", "()Landroidx/navigation/fragment/DialogFragmentNavigator$b;", "", "entries", "Landroidx/navigation/n;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "e", "(Ljava/util/List;Landroidx/navigation/n;Landroidx/navigation/Navigator$a;)V", "backStackEntry", "g", "(Landroidx/navigation/NavBackStackEntry;)V", "Landroidx/navigation/t;", "state", "f", "(Landroidx/navigation/t;)V", "", "popUpToIndex", "s", "(ILandroidx/navigation/NavBackStackEntry;Z)V", "entry", "q", "Landroidx/fragment/app/k;", "p", "(Landroidx/navigation/NavBackStackEntry;)Landroidx/fragment/app/k;", "c", "Landroid/content/Context;", "d", "Landroidx/fragment/app/FragmentManager;", "", "", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "androidx/navigation/fragment/DialogFragmentNavigator$observer$1", "Landroidx/navigation/fragment/DialogFragmentNavigator$observer$1;", "observer", "", "Ljava/util/Map;", "transitioningFragments", "h", "a", "b", "navigation-fragment_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class DialogFragmentNavigator extends Navigator {

    /* renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public final FragmentManager fragmentManager;

    /* renamed from: e, reason: from kotlin metadata */
    public final Set restoredTagsAwaitingAttach;

    /* renamed from: f, reason: from kotlin metadata */
    public final DialogFragmentNavigator$observer$1 observer;

    /* renamed from: g, reason: from kotlin metadata */
    public final Map transitioningFragments;

    /* renamed from: androidx.navigation.fragment.DialogFragmentNavigator$b */
    public static class C2235b extends NavDestination implements InterfaceC2229b {

        /* renamed from: l */
        public String f8159l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2235b(Navigator fragmentNavigator) {
            super(fragmentNavigator);
            Intrinsics.checkNotNullParameter(fragmentNavigator, "fragmentNavigator");
        }

        /* renamed from: F */
        public final String m10761F() {
            String str = this.f8159l;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        /* renamed from: H */
        public final C2235b m10762H(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f8159l = className;
            return this;
        }

        @Override // androidx.navigation.NavDestination
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof C2235b) && super.equals(obj) && Intrinsics.areEqual(this.f8159l, ((C2235b) obj).f8159l);
        }

        @Override // androidx.navigation.NavDestination
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.f8159l;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.NavDestination
        /* renamed from: y */
        public void mo10540y(Context context, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.mo10540y(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, AbstractC2251i.f8189a);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…ntNavigator\n            )");
            String string = typedArrayObtainAttributes.getString(AbstractC2251i.f8190b);
            if (string != null) {
                m10762H(string);
            }
            typedArrayObtainAttributes.recycle();
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.navigation.fragment.DialogFragmentNavigator$observer$1] */
    public DialogFragmentNavigator(Context context, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.restoredTagsAwaitingAttach = new LinkedHashSet();
        this.observer = new InterfaceC2172s() { // from class: androidx.navigation.fragment.DialogFragmentNavigator$observer$1

            /* renamed from: androidx.navigation.fragment.DialogFragmentNavigator$observer$1$a */
            public /* synthetic */ class C2236a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f8161a;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f8161a = iArr;
                }
            }

            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public void mo1155g(InterfaceC2178v source, Lifecycle.Event event) {
                int iNextIndex;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                int i11 = C2236a.f8161a[event.ordinal()];
                if (i11 == 1) {
                    DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k = (DialogInterfaceOnCancelListenerC2066k) source;
                    Iterable iterable = (Iterable) this.f8160a.m10724b().m10916b().getValue();
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((NavBackStackEntry) it.next()).m10546f(), dialogInterfaceOnCancelListenerC2066k.m9543P2())) {
                                return;
                            }
                        }
                    }
                    dialogInterfaceOnCancelListenerC2066k.mo9955P4();
                    return;
                }
                Object obj = null;
                if (i11 == 2) {
                    DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k2 = (DialogInterfaceOnCancelListenerC2066k) source;
                    for (Object obj2 : (Iterable) this.f8160a.m10724b().m10917c().getValue()) {
                        if (Intrinsics.areEqual(((NavBackStackEntry) obj2).m10546f(), dialogInterfaceOnCancelListenerC2066k2.m9543P2())) {
                            obj = obj2;
                        }
                    }
                    NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                    if (navBackStackEntry != null) {
                        this.f8160a.m10724b().mo10627e(navBackStackEntry);
                        return;
                    }
                    return;
                }
                if (i11 != 3) {
                    if (i11 != 4) {
                        return;
                    }
                    DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k3 = (DialogInterfaceOnCancelListenerC2066k) source;
                    for (Object obj3 : (Iterable) this.f8160a.m10724b().m10917c().getValue()) {
                        if (Intrinsics.areEqual(((NavBackStackEntry) obj3).m10546f(), dialogInterfaceOnCancelListenerC2066k3.m9543P2())) {
                            obj = obj3;
                        }
                    }
                    NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj;
                    if (navBackStackEntry2 != null) {
                        this.f8160a.m10724b().mo10627e(navBackStackEntry2);
                    }
                    dialogInterfaceOnCancelListenerC2066k3.mo1133U1().mo10260d(this);
                    return;
                }
                DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k4 = (DialogInterfaceOnCancelListenerC2066k) source;
                if (dialogInterfaceOnCancelListenerC2066k4.m9964Z4().isShowing()) {
                    return;
                }
                List list = (List) this.f8160a.m10724b().m10916b().getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (Intrinsics.areEqual(((NavBackStackEntry) listIterator.previous()).m10546f(), dialogInterfaceOnCancelListenerC2066k4.m9543P2())) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) CollectionsKt.getOrNull(list, iNextIndex);
                if (!Intrinsics.areEqual(CollectionsKt.lastOrNull(list), navBackStackEntry3)) {
                    dialogInterfaceOnCancelListenerC2066k4.toString();
                }
                if (navBackStackEntry3 != null) {
                    this.f8160a.m10760s(iNextIndex, navBackStackEntry3, false);
                }
            }
        };
        this.transitioningFragments = new LinkedHashMap();
    }

    /* renamed from: r */
    public static final void m10756r(DialogFragmentNavigator this$0, FragmentManager fragmentManager, Fragment childFragment) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(fragmentManager, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(childFragment, "childFragment");
        Set set = this$0.restoredTagsAwaitingAttach;
        if (TypeIntrinsics.asMutableCollection(set).remove(childFragment.m9543P2())) {
            childFragment.mo1133U1().mo10257a(this$0.observer);
        }
        Map map = this$0.transitioningFragments;
        TypeIntrinsics.asMutableMap(map).remove(childFragment.m9543P2());
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: e */
    public void mo10726e(List entries, C2259n navOptions, Navigator.InterfaceC2227a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (this.fragmentManager.m9757a1()) {
            return;
        }
        Iterator it = entries.iterator();
        while (it.hasNext()) {
            m10759q((NavBackStackEntry) it.next());
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: f */
    public void mo10727f(AbstractC2265t state) {
        Lifecycle lifecycleMo1133U1;
        Intrinsics.checkNotNullParameter(state, "state");
        super.mo10727f(state);
        for (NavBackStackEntry navBackStackEntry : (List) state.m10916b().getValue()) {
            DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k = (DialogInterfaceOnCancelListenerC2066k) this.fragmentManager.m9792q0(navBackStackEntry.m10546f());
            if (dialogInterfaceOnCancelListenerC2066k == null || (lifecycleMo1133U1 = dialogInterfaceOnCancelListenerC2066k.mo1133U1()) == null) {
                this.restoredTagsAwaitingAttach.add(navBackStackEntry.m10546f());
            } else {
                lifecycleMo1133U1.mo10257a(this.observer);
            }
        }
        this.fragmentManager.m9780m(new InterfaceC2067k0() { // from class: androidx.navigation.fragment.a
            @Override // androidx.fragment.app.InterfaceC2067k0
            /* renamed from: a */
            public final void mo9662a(FragmentManager fragmentManager, Fragment fragment) {
                DialogFragmentNavigator.m10756r(this.f8180a, fragmentManager, fragment);
            }
        });
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: g */
    public void mo10728g(NavBackStackEntry backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (this.fragmentManager.m9757a1()) {
            return;
        }
        DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k = (DialogInterfaceOnCancelListenerC2066k) this.transitioningFragments.get(backStackEntry.m10546f());
        if (dialogInterfaceOnCancelListenerC2066k == null) {
            Fragment fragmentM9792q0 = this.fragmentManager.m9792q0(backStackEntry.m10546f());
            dialogInterfaceOnCancelListenerC2066k = fragmentM9792q0 instanceof DialogInterfaceOnCancelListenerC2066k ? (DialogInterfaceOnCancelListenerC2066k) fragmentM9792q0 : null;
        }
        if (dialogInterfaceOnCancelListenerC2066k != null) {
            dialogInterfaceOnCancelListenerC2066k.mo1133U1().mo10260d(this.observer);
            dialogInterfaceOnCancelListenerC2066k.mo9955P4();
        }
        m10758p(backStackEntry).mo75d5(this.fragmentManager, backStackEntry.m10546f());
        m10724b().m10920g(backStackEntry);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: j */
    public void mo10731j(NavBackStackEntry popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        if (this.fragmentManager.m9757a1()) {
            return;
        }
        List list = (List) m10724b().m10916b().getValue();
        int iIndexOf = list.indexOf(popUpTo);
        Iterator it = CollectionsKt.reversed(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentM9792q0 = this.fragmentManager.m9792q0(((NavBackStackEntry) it.next()).m10546f());
            if (fragmentM9792q0 != null) {
                ((DialogInterfaceOnCancelListenerC2066k) fragmentM9792q0).mo9955P4();
            }
        }
        m10760s(iIndexOf, popUpTo, savedState);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C2235b mo10524a() {
        return new C2235b(this);
    }

    /* renamed from: p */
    public final DialogInterfaceOnCancelListenerC2066k m10758p(NavBackStackEntry entry) {
        NavDestination navDestinationM10545e = entry.m10545e();
        Intrinsics.checkNotNull(navDestinationM10545e, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        C2235b c2235b = (C2235b) navDestinationM10545e;
        String strM10761F = c2235b.m10761F();
        if (strM10761F.charAt(0) == '.') {
            strM10761F = this.context.getPackageName() + strM10761F;
        }
        Fragment fragmentMo9822a = this.fragmentManager.m9699D0().mo9822a(this.context.getClassLoader(), strM10761F);
        Intrinsics.checkNotNullExpressionValue(fragmentMo9822a, "fragmentManager.fragment…ader, className\n        )");
        if (DialogInterfaceOnCancelListenerC2066k.class.isAssignableFrom(fragmentMo9822a.getClass())) {
            DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k = (DialogInterfaceOnCancelListenerC2066k) fragmentMo9822a;
            dialogInterfaceOnCancelListenerC2066k.m9642z4(entry.m10543c());
            dialogInterfaceOnCancelListenerC2066k.mo1133U1().mo10257a(this.observer);
            this.transitioningFragments.put(entry.m10546f(), dialogInterfaceOnCancelListenerC2066k);
            return dialogInterfaceOnCancelListenerC2066k;
        }
        throw new IllegalArgumentException(("Dialog destination " + c2235b.m10761F() + " is not an instance of DialogFragment").toString());
    }

    /* renamed from: q */
    public final void m10759q(NavBackStackEntry entry) {
        m10758p(entry).mo75d5(this.fragmentManager, entry.m10546f());
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.lastOrNull((List) m10724b().m10916b().getValue());
        boolean zContains = CollectionsKt.contains((Iterable) m10724b().m10917c().getValue(), navBackStackEntry);
        m10724b().m10921l(entry);
        if (navBackStackEntry == null || zContains) {
            return;
        }
        m10724b().mo10627e(navBackStackEntry);
    }

    /* renamed from: s */
    public final void m10760s(int popUpToIndex, NavBackStackEntry popUpTo, boolean savedState) {
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.getOrNull((List) m10724b().m10916b().getValue(), popUpToIndex - 1);
        boolean zContains = CollectionsKt.contains((Iterable) m10724b().m10917c().getValue(), navBackStackEntry);
        m10724b().mo10629i(popUpTo, savedState);
        if (navBackStackEntry == null || zContains) {
            return;
        }
        m10724b().mo10627e(navBackStackEntry);
    }
}
