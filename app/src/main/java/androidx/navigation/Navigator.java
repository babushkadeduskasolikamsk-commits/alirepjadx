package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.Navigator;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p252h.AbstractC14982b;

/* loaded from: classes3.dex */
public abstract class Navigator {

    /* renamed from: a */
    public AbstractC2265t f8135a;

    /* renamed from: b */
    public boolean f8136b;

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Landroidx/navigation/Navigator$Name;", "", "value", "", "()Ljava/lang/String;", "navigation-common_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention(AnnotationRetention.RUNTIME)
    public @interface Name {
        String value();
    }

    /* renamed from: androidx.navigation.Navigator$a */
    public interface InterfaceC2227a {
    }

    /* renamed from: a */
    public abstract NavDestination mo10524a();

    /* renamed from: b */
    public final AbstractC2265t m10724b() {
        AbstractC2265t abstractC2265t = this.f8135a;
        if (abstractC2265t != null) {
            return abstractC2265t;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* renamed from: c */
    public final boolean m10725c() {
        return this.f8136b;
    }

    /* renamed from: d */
    public NavDestination mo10525d(NavDestination destination, Bundle bundle, C2259n c2259n, InterfaceC2227a interfaceC2227a) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return destination;
    }

    /* renamed from: e */
    public void mo10726e(List entries, final C2259n c2259n, final InterfaceC2227a interfaceC2227a) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator it = SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(entries), new Function1<NavBackStackEntry, NavBackStackEntry>(c2259n, interfaceC2227a) { // from class: androidx.navigation.Navigator$navigate$1
            final /* synthetic */ C2259n $navOptions;
            final /* synthetic */ Navigator.InterfaceC2227a $navigatorExtras;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final NavBackStackEntry invoke(@NotNull NavBackStackEntry backStackEntry) {
                NavDestination navDestinationMo10525d;
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                NavDestination navDestinationM10545e = backStackEntry.m10545e();
                if (!AbstractC14982b.m52392a(navDestinationM10545e)) {
                    navDestinationM10545e = null;
                }
                if (navDestinationM10545e == null || (navDestinationMo10525d = this.this$0.mo10525d(navDestinationM10545e, backStackEntry.m10543c(), this.$navOptions, null)) == null) {
                    return null;
                }
                return Intrinsics.areEqual(navDestinationMo10525d, navDestinationM10545e) ? backStackEntry : this.this$0.m10724b().mo10626a(navDestinationMo10525d, navDestinationMo10525d.m10686k(backStackEntry.m10543c()));
            }
        })).iterator();
        while (it.hasNext()) {
            m10724b().mo10631k((NavBackStackEntry) it.next());
        }
    }

    /* renamed from: f */
    public void mo10727f(AbstractC2265t state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f8135a = state;
        this.f8136b = true;
    }

    /* renamed from: g */
    public void mo10728g(NavBackStackEntry backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        NavDestination navDestinationM10545e = backStackEntry.m10545e();
        if (!AbstractC14982b.m52392a(navDestinationM10545e)) {
            navDestinationM10545e = null;
        }
        if (navDestinationM10545e == null) {
            return;
        }
        mo10525d(navDestinationM10545e, null, AbstractC2261p.m10849a(new Function1<C2260o, Unit>() { // from class: androidx.navigation.Navigator$onLaunchSingleTop$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2260o c2260o) {
                invoke2(c2260o);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C2260o navOptions) {
                Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
                navOptions.m10845d(true);
            }
        }), null);
        m10724b().m10919f(backStackEntry);
    }

    /* renamed from: h */
    public void mo10729h(Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
    }

    /* renamed from: i */
    public Bundle mo10730i() {
        return null;
    }

    /* renamed from: j */
    public void mo10731j(NavBackStackEntry popUpTo, boolean z11) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        List list = (List) m10724b().m10916b().getValue();
        if (!list.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        NavBackStackEntry navBackStackEntry = null;
        while (mo10526k()) {
            navBackStackEntry = (NavBackStackEntry) listIterator.previous();
            if (Intrinsics.areEqual(navBackStackEntry, popUpTo)) {
                break;
            }
        }
        if (navBackStackEntry != null) {
            m10724b().mo10628h(navBackStackEntry, z11);
        }
    }

    /* renamed from: k */
    public boolean mo10526k() {
        return true;
    }
}
