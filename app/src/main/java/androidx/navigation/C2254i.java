package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.Navigator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Navigator.Name("navigation")
@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0011\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m57991d2 = {"Landroidx/navigation/i;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/s;", "navigatorProvider", "<init>", "(Landroidx/navigation/s;)V", "l", "()Landroidx/navigation/NavGraph;", "", "Landroidx/navigation/NavBackStackEntry;", "entries", "Landroidx/navigation/n;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "", "e", "(Ljava/util/List;Landroidx/navigation/n;Landroidx/navigation/Navigator$a;)V", "entry", "m", "(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/n;Landroidx/navigation/Navigator$a;)V", "c", "Landroidx/navigation/s;", "navigation-common_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* renamed from: androidx.navigation.i */
/* loaded from: classes3.dex */
public class C2254i extends Navigator {

    /* renamed from: c, reason: from kotlin metadata */
    public final C2264s navigatorProvider;

    public C2254i(C2264s navigatorProvider) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        this.navigatorProvider = navigatorProvider;
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: e */
    public void mo10726e(List entries, C2259n navOptions, Navigator.InterfaceC2227a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator it = entries.iterator();
        while (it.hasNext()) {
            m10804m((NavBackStackEntry) it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public NavGraph mo10524a() {
        return new NavGraph(this);
    }

    /* renamed from: m */
    public final void m10804m(NavBackStackEntry entry, C2259n navOptions, Navigator.InterfaceC2227a navigatorExtras) {
        NavDestination navDestinationM10545e = entry.m10545e();
        Intrinsics.checkNotNull(navDestinationM10545e, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        NavGraph navGraph = (NavGraph) navDestinationM10545e;
        Bundle bundleM10543c = entry.m10543c();
        int iM10712N = navGraph.m10712N();
        String strM10713O = navGraph.m10713O();
        if (iM10712N == 0 && strM10713O == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + navGraph.mo10688p()).toString());
        }
        NavDestination navDestinationM10709K = strM10713O != null ? navGraph.m10709K(strM10713O, false) : navGraph.m10707I(iM10712N, false);
        if (navDestinationM10709K != null) {
            this.navigatorProvider.m10912d(navDestinationM10709K.m10690r()).mo10726e(CollectionsKt.listOf(m10724b().mo10626a(navDestinationM10709K, navDestinationM10709K.m10686k(bundleM10543c))), navOptions, navigatorExtras);
            return;
        }
        throw new IllegalArgumentException("navigation destination " + navGraph.m10711M() + " is not a direct child of this NavGraph");
    }
}
