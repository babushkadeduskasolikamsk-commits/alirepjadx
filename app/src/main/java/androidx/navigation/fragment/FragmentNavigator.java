package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.AbstractC2059g0;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.InterfaceC2067k0;
import androidx.navigation.AbstractC2265t;
import androidx.navigation.C2259n;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.view.AbstractC2165o0;
import androidx.view.BackEventCompat;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2143d0;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import p315j$.util.Objects;
import p483p3.AbstractC20042a;
import p483p3.C20044c;

@Navigator.Name("fragment")
@Metadata(m57990d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003NO:B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J1\u0010%\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0#2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u00100J!\u00102\u001a\u0002012\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b2\u00103J+\u00108\u001a\u00020\u00112\u0006\u00105\u001a\u0002042\b\b\u0002\u00106\u001a\u00020\u001d2\b\b\u0002\u00107\u001a\u00020\u001dH\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u0002040?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010@R,\u0010G\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u001d0C0B8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010IR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020H0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010L¨\u0006P"}, m57991d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/FragmentNavigator$c;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "Landroidx/navigation/NavBackStackEntry;", "entry", "Landroidx/navigation/n;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "", "x", "(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/n;Landroidx/navigation/Navigator$a;)V", "Landroidx/navigation/t;", "state", "f", "(Landroidx/navigation/t;)V", "Landroidx/fragment/app/Fragment;", "fragment", "r", "(Landroidx/fragment/app/Fragment;Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/t;)V", "popUpTo", "", "savedState", "j", "(Landroidx/navigation/NavBackStackEntry;Z)V", "t", "()Landroidx/navigation/fragment/FragmentNavigator$c;", "", "entries", "e", "(Ljava/util/List;Landroidx/navigation/n;Landroidx/navigation/Navigator$a;)V", "backStackEntry", "g", "(Landroidx/navigation/NavBackStackEntry;)V", "Landroid/os/Bundle;", "i", "()Landroid/os/Bundle;", "h", "(Landroid/os/Bundle;)V", "s", "(Landroidx/navigation/NavBackStackEntry;Landroidx/fragment/app/Fragment;)V", "Landroidx/fragment/app/o0;", "u", "(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/n;)Landroidx/fragment/app/o0;", "", "id", "isPop", "deduplicate", "p", "(Ljava/lang/String;ZZ)V", "c", "Landroid/content/Context;", "d", "Landroidx/fragment/app/FragmentManager;", "I", "", "Ljava/util/Set;", "savedIds", "", "Lkotlin/Pair;", "Ljava/util/List;", "w", "()Ljava/util/List;", "pendingOps", "Landroidx/lifecycle/s;", "Landroidx/lifecycle/s;", "fragmentObserver", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "fragmentViewObserver", "a", "b", "navigation-fragment_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,719:1\n31#2:720\n63#2,2:721\n766#3:723\n857#3,2:724\n1855#3,2:726\n518#3,7:728\n533#3,6:735\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator\n*L\n253#1:720\n253#1:721,2\n333#1:723\n333#1:724,2\n340#1:726,2\n90#1:728,7\n141#1:735,6\n*E\n"})
/* loaded from: classes3.dex */
public class FragmentNavigator extends Navigator {

    /* renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public final FragmentManager fragmentManager;

    /* renamed from: e, reason: from kotlin metadata */
    public final int containerId;

    /* renamed from: f, reason: from kotlin metadata */
    public final Set savedIds;

    /* renamed from: g, reason: from kotlin metadata */
    public final List pendingOps;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC2172s fragmentObserver;

    /* renamed from: i, reason: from kotlin metadata */
    public final Function1 fragmentViewObserver;

    /* renamed from: androidx.navigation.fragment.FragmentNavigator$a */
    public static final class C2237a extends AbstractC2165o0 {

        /* renamed from: d */
        public WeakReference f8170d;

        @Override // androidx.view.AbstractC2165o0
        /* renamed from: P */
        public void mo9939P() {
            super.mo9939P();
            Function0 function0 = (Function0) m10777R().get();
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* renamed from: R */
        public final WeakReference m10777R() {
            WeakReference weakReference = this.f8170d;
            if (weakReference != null) {
                return weakReference;
            }
            Intrinsics.throwUninitializedPropertyAccessException("completeTransition");
            return null;
        }

        /* renamed from: S */
        public final void m10778S(WeakReference weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.f8170d = weakReference;
        }
    }

    /* renamed from: androidx.navigation.fragment.FragmentNavigator$c */
    public static class C2239c extends NavDestination {

        /* renamed from: l */
        public String f8171l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2239c(Navigator fragmentNavigator) {
            super(fragmentNavigator);
            Intrinsics.checkNotNullParameter(fragmentNavigator, "fragmentNavigator");
        }

        /* renamed from: F */
        public final String m10779F() {
            String str = this.f8171l;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        /* renamed from: H */
        public final C2239c m10780H(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f8171l = className;
            return this;
        }

        @Override // androidx.navigation.NavDestination
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof C2239c) && super.equals(obj) && Intrinsics.areEqual(this.f8171l, ((C2239c) obj).f8171l);
        }

        @Override // androidx.navigation.NavDestination
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.f8171l;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.NavDestination
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            sb2.append(" class=");
            String str = this.f8171l;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        }

        @Override // androidx.navigation.NavDestination
        /* renamed from: y */
        public void mo10540y(Context context, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.mo10540y(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, AbstractC2251i.f8191c);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…leable.FragmentNavigator)");
            String string = typedArrayObtainAttributes.getString(AbstractC2251i.f8192d);
            if (string != null) {
                m10780H(string);
            }
            Unit unit = Unit.INSTANCE;
            typedArrayObtainAttributes.recycle();
        }
    }

    /* renamed from: androidx.navigation.fragment.FragmentNavigator$d */
    public static final class C2240d implements FragmentManager.InterfaceC2030n {

        /* renamed from: a */
        public final /* synthetic */ AbstractC2265t f8172a;

        /* renamed from: b */
        public final /* synthetic */ FragmentNavigator f8173b;

        public C2240d(AbstractC2265t abstractC2265t, FragmentNavigator fragmentNavigator) {
            this.f8172a = abstractC2265t;
            this.f8173b = fragmentNavigator;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        /* renamed from: a */
        public /* synthetic */ void mo9845a(BackEventCompat backEventCompat) {
            AbstractC2059g0.m9934c(this, backEventCompat);
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        /* renamed from: b */
        public void mo9846b(Fragment fragment, boolean z11) {
            Object obj;
            Object objPrevious;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            List listPlus = CollectionsKt.plus((Collection) this.f8172a.m10916b().getValue(), (Iterable) this.f8172a.m10917c().getValue());
            ListIterator listIterator = listPlus.listIterator(listPlus.size());
            while (true) {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (Intrinsics.areEqual(((NavBackStackEntry) objPrevious).m10546f(), fragment.m9543P2())) {
                        break;
                    }
                }
            }
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
            boolean z12 = z11 && this.f8173b.getPendingOps().isEmpty() && fragment.m9580e3();
            Iterator it = this.f8173b.getPendingOps().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Pair) next).getFirst(), fragment.m9543P2())) {
                    obj = next;
                    break;
                }
            }
            Pair pair = (Pair) obj;
            if (pair != null) {
                this.f8173b.getPendingOps().remove(pair);
            }
            if (!z12 && FragmentManager.m9674T0(2)) {
                Objects.toString(fragment);
                Objects.toString(navBackStackEntry);
            }
            boolean z13 = pair != null && ((Boolean) pair.getSecond()).booleanValue();
            if (!z11 && !z13 && navBackStackEntry == null) {
                throw new IllegalArgumentException(("The fragment " + fragment + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
            }
            if (navBackStackEntry != null) {
                this.f8173b.m10772r(fragment, navBackStackEntry, this.f8172a);
                if (z12) {
                    if (FragmentManager.m9674T0(2)) {
                        Objects.toString(fragment);
                        navBackStackEntry.toString();
                    }
                    this.f8172a.mo10629i(navBackStackEntry, false);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        /* renamed from: c */
        public void mo9847c(Fragment fragment, boolean z11) {
            Object objPrevious;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (z11) {
                List list = (List) this.f8172a.m10916b().getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    } else {
                        objPrevious = listIterator.previous();
                        if (Intrinsics.areEqual(((NavBackStackEntry) objPrevious).m10546f(), fragment.m9543P2())) {
                            break;
                        }
                    }
                }
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
                if (FragmentManager.m9674T0(2)) {
                    Objects.toString(fragment);
                    Objects.toString(navBackStackEntry);
                }
                if (navBackStackEntry != null) {
                    this.f8172a.mo10630j(navBackStackEntry);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        /* renamed from: d */
        public /* synthetic */ void mo9848d() {
            AbstractC2059g0.m9932a(this);
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        public void onBackStackChanged() {
        }
    }

    /* renamed from: androidx.navigation.fragment.FragmentNavigator$e */
    public static final class C2241e implements InterfaceC2143d0, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f8174a;

        public C2241e(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f8174a = function;
        }

        @Override // androidx.view.InterfaceC2143d0
        /* renamed from: a */
        public final /* synthetic */ void mo3238a(Object obj) {
            this.f8174a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC2143d0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.f8174a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public FragmentNavigator(Context context, FragmentManager fragmentManager, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.containerId = i11;
        this.savedIds = new LinkedHashSet();
        this.pendingOps = new ArrayList();
        this.fragmentObserver = new InterfaceC2172s() { // from class: androidx.navigation.fragment.c
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public final void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                FragmentNavigator.m10768v(this.f8181a, interfaceC2178v, event);
            }
        };
        this.fragmentViewObserver = new FragmentNavigator$fragmentViewObserver$1(this);
    }

    /* renamed from: q */
    public static /* synthetic */ void m10767q(FragmentNavigator fragmentNavigator, String str, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        fragmentNavigator.m10771p(str, z11, z12);
    }

    /* renamed from: v */
    public static final void m10768v(FragmentNavigator this$0, InterfaceC2178v source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            Fragment fragment = (Fragment) source;
            Object obj = null;
            for (Object obj2 : (Iterable) this$0.m10724b().m10917c().getValue()) {
                if (Intrinsics.areEqual(((NavBackStackEntry) obj2).m10546f(), fragment.m9543P2())) {
                    obj = obj2;
                }
            }
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
            if (navBackStackEntry != null) {
                if (FragmentManager.m9674T0(2)) {
                    navBackStackEntry.toString();
                    Objects.toString(source);
                }
                this$0.m10724b().mo10627e(navBackStackEntry);
            }
        }
    }

    /* renamed from: x */
    private final void m10769x(NavBackStackEntry entry, C2259n navOptions, Navigator.InterfaceC2227a navigatorExtras) {
        boolean zIsEmpty = ((List) m10724b().m10916b().getValue()).isEmpty();
        if (navOptions != null && !zIsEmpty && navOptions.m10831j() && this.savedIds.remove(entry.m10546f())) {
            this.fragmentManager.m9815y1(entry.m10546f());
            m10724b().m10921l(entry);
            return;
        }
        AbstractC2075o0 abstractC2075o0M10775u = m10775u(entry, navOptions);
        if (!zIsEmpty) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.lastOrNull((List) m10724b().m10916b().getValue());
            if (navBackStackEntry != null) {
                m10767q(this, navBackStackEntry.m10546f(), false, false, 6, null);
            }
            m10767q(this, entry.m10546f(), false, false, 6, null);
            abstractC2075o0M10775u.m10022g(entry.m10546f());
        }
        abstractC2075o0M10775u.mo9919h();
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(entry);
        }
        m10724b().m10921l(entry);
    }

    /* renamed from: y */
    public static final void m10770y(AbstractC2265t state, FragmentNavigator this$0, FragmentManager fragmentManager, Fragment fragment) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(state, "$state");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(fragmentManager, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        List list = (List) state.m10916b().getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (Intrinsics.areEqual(((NavBackStackEntry) objPrevious).m10546f(), fragment.m9543P2())) {
                    break;
                }
            }
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(fragment);
            Objects.toString(navBackStackEntry);
            Objects.toString(this$0.fragmentManager);
        }
        if (navBackStackEntry != null) {
            this$0.m10773s(navBackStackEntry, fragment);
            this$0.m10772r(fragment, navBackStackEntry, state);
        }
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
            m10769x((NavBackStackEntry) it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: f */
    public void mo10727f(final AbstractC2265t state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.mo10727f(state);
        FragmentManager.m9674T0(2);
        this.fragmentManager.m9780m(new InterfaceC2067k0() { // from class: androidx.navigation.fragment.d
            @Override // androidx.fragment.app.InterfaceC2067k0
            /* renamed from: a */
            public final void mo9662a(FragmentManager fragmentManager, Fragment fragment) {
                FragmentNavigator.m10770y(state, this, fragmentManager, fragment);
            }
        });
        this.fragmentManager.m9783n(new C2240d(state, this));
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: g */
    public void mo10728g(NavBackStackEntry backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (this.fragmentManager.m9757a1()) {
            return;
        }
        AbstractC2075o0 abstractC2075o0M10775u = m10775u(backStackEntry, null);
        List list = (List) m10724b().m10916b().getValue();
        if (list.size() > 1) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.getOrNull(list, CollectionsKt.getLastIndex(list) - 1);
            if (navBackStackEntry != null) {
                m10767q(this, navBackStackEntry.m10546f(), false, false, 6, null);
            }
            m10767q(this, backStackEntry.m10546f(), true, false, 4, null);
            this.fragmentManager.m9776k1(backStackEntry.m10546f(), 1);
            m10767q(this, backStackEntry.m10546f(), false, false, 2, null);
            abstractC2075o0M10775u.m10022g(backStackEntry.m10546f());
        }
        abstractC2075o0M10775u.mo9919h();
        m10724b().m10919f(backStackEntry);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: h */
    public void mo10729h(Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.savedIds.clear();
            CollectionsKt.addAll(this.savedIds, stringArrayList);
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: i */
    public Bundle mo10730i() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return AbstractC1586d.m7068b(TuplesKt.m57998to("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.savedIds)));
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
        List listSubList = list.subList(iIndexOf, list.size());
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.first(list);
        if (savedState) {
            for (NavBackStackEntry navBackStackEntry2 : CollectionsKt.reversed(listSubList)) {
                if (Intrinsics.areEqual(navBackStackEntry2, navBackStackEntry)) {
                    Objects.toString(navBackStackEntry2);
                } else {
                    this.fragmentManager.m9700D1(navBackStackEntry2.m10546f());
                    this.savedIds.add(navBackStackEntry2.m10546f());
                }
            }
        } else {
            this.fragmentManager.m9776k1(popUpTo.m10546f(), 1);
        }
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(popUpTo);
        }
        NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) CollectionsKt.getOrNull(list, iIndexOf - 1);
        if (navBackStackEntry3 != null) {
            m10767q(this, navBackStackEntry3.m10546f(), false, false, 6, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSubList) {
            NavBackStackEntry navBackStackEntry4 = (NavBackStackEntry) obj;
            if (SequencesKt.contains(SequencesKt.map(CollectionsKt.asSequence(this.pendingOps), new Function1<Pair<? extends String, ? extends Boolean>, String>() { // from class: androidx.navigation.fragment.FragmentNavigator$popBackStack$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(Pair<? extends String, ? extends Boolean> pair) {
                    return invoke2((Pair<String, Boolean>) pair);
                }

                @NotNull
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final String invoke2(@NotNull Pair<String, Boolean> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getFirst();
                }
            }), navBackStackEntry4.m10546f()) || !Intrinsics.areEqual(navBackStackEntry4.m10546f(), navBackStackEntry.m10546f())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m10767q(this, ((NavBackStackEntry) it.next()).m10546f(), true, false, 4, null);
        }
        m10724b().mo10629i(popUpTo, savedState);
    }

    /* renamed from: p */
    public final void m10771p(final String id2, boolean isPop, boolean deduplicate) {
        if (deduplicate) {
            CollectionsKt.removeAll(this.pendingOps, (Function1) new Function1<Pair<? extends String, ? extends Boolean>, Boolean>() { // from class: androidx.navigation.fragment.FragmentNavigator$addPendingOps$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final Boolean invoke2(@NotNull Pair<String, Boolean> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(Intrinsics.areEqual(it.getFirst(), id2));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends Boolean> pair) {
                    return invoke2((Pair<String, Boolean>) pair);
                }
            });
        }
        this.pendingOps.add(TuplesKt.m57998to(id2, Boolean.valueOf(isPop)));
    }

    /* renamed from: r */
    public final void m10772r(final Fragment fragment, final NavBackStackEntry entry, final AbstractC2265t state) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(state, "state");
        C2177u0 c2177u0Mo1134W = fragment.mo1134W();
        Intrinsics.checkNotNullExpressionValue(c2177u0Mo1134W, "fragment.viewModelStore");
        C20044c c20044c = new C20044c();
        c20044c.m64328a(Reflection.getOrCreateKotlinClass(C2237a.class), new Function1<AbstractC20042a, C2237a>() { // from class: androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$viewModel$1$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final FragmentNavigator.C2237a invoke(@NotNull AbstractC20042a initializer) {
                Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
                return new FragmentNavigator.C2237a();
            }
        });
        ((C2237a) new C2169q0(c2177u0Mo1134W, c20044c.m64329b(), AbstractC20042a.a.f58777b).m10405a(C2237a.class)).m10778S(new WeakReference(new Function0<Unit>() { // from class: androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1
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
                AbstractC2265t abstractC2265t = state;
                Fragment fragment2 = fragment;
                for (NavBackStackEntry navBackStackEntry : (Iterable) abstractC2265t.m10917c().getValue()) {
                    if (FragmentManager.m9674T0(2)) {
                        Objects.toString(navBackStackEntry);
                        Objects.toString(fragment2);
                    }
                    abstractC2265t.mo10627e(navBackStackEntry);
                }
            }
        }));
    }

    /* renamed from: s */
    public final void m10773s(final NavBackStackEntry entry, final Fragment fragment) {
        fragment.m9553U2().m10277i(fragment, new C2241e(new Function1<InterfaceC2178v, Unit>() { // from class: androidx.navigation.fragment.FragmentNavigator$attachObservers$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2178v interfaceC2178v) {
                invoke2(interfaceC2178v);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InterfaceC2178v interfaceC2178v) {
                List pendingOps = this.this$0.getPendingOps();
                Fragment fragment2 = fragment;
                boolean z11 = false;
                if (!(pendingOps instanceof Collection) || !pendingOps.isEmpty()) {
                    Iterator it = pendingOps.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (Intrinsics.areEqual(((Pair) it.next()).getFirst(), fragment2.m9543P2())) {
                            z11 = true;
                            break;
                        }
                    }
                }
                if (interfaceC2178v == null || z11) {
                    return;
                }
                Lifecycle lifecycleMo1133U1 = fragment.m9551T2().mo1133U1();
                if (lifecycleMo1133U1.mo10258b().isAtLeast(Lifecycle.State.CREATED)) {
                    lifecycleMo1133U1.mo10257a((InterfaceC2176u) this.this$0.fragmentViewObserver.invoke(entry));
                }
            }
        }));
        fragment.mo1133U1().mo10257a(this.fragmentObserver);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public C2239c mo10524a() {
        return new C2239c(this);
    }

    /* renamed from: u */
    public final AbstractC2075o0 m10775u(NavBackStackEntry entry, C2259n navOptions) {
        NavDestination navDestinationM10545e = entry.m10545e();
        Intrinsics.checkNotNull(navDestinationM10545e, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleM10543c = entry.m10543c();
        String strM10779F = ((C2239c) navDestinationM10545e).m10779F();
        if (strM10779F.charAt(0) == '.') {
            strM10779F = this.context.getPackageName() + strM10779F;
        }
        Fragment fragmentMo9822a = this.fragmentManager.m9699D0().mo9822a(this.context.getClassLoader(), strM10779F);
        Intrinsics.checkNotNullExpressionValue(fragmentMo9822a, "fragmentManager.fragment…t.classLoader, className)");
        fragmentMo9822a.m9642z4(bundleM10543c);
        AbstractC2075o0 abstractC2075o0M9794r = this.fragmentManager.m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "fragmentManager.beginTransaction()");
        int iM10822a = navOptions != null ? navOptions.m10822a() : -1;
        int iM10823b = navOptions != null ? navOptions.m10823b() : -1;
        int iM10824c = navOptions != null ? navOptions.m10824c() : -1;
        int iM10825d = navOptions != null ? navOptions.m10825d() : -1;
        if (iM10822a != -1 || iM10823b != -1 || iM10824c != -1 || iM10825d != -1) {
            if (iM10822a == -1) {
                iM10822a = 0;
            }
            if (iM10823b == -1) {
                iM10823b = 0;
            }
            if (iM10824c == -1) {
                iM10824c = 0;
            }
            abstractC2075o0M9794r.m10027s(iM10822a, iM10823b, iM10824c, iM10825d != -1 ? iM10825d : 0);
        }
        abstractC2075o0M9794r.m10025q(this.containerId, fragmentMo9822a, entry.m10546f());
        abstractC2075o0M9794r.mo9926t(fragmentMo9822a);
        abstractC2075o0M9794r.m10028u(true);
        return abstractC2075o0M9794r;
    }

    /* renamed from: w, reason: from getter */
    public final List getPendingOps() {
        return this.pendingOps;
    }
}
