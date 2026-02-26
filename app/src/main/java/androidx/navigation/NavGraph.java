package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.AbstractC1396j0;
import androidx.collection.C1392h0;
import androidx.navigation.NavDestination;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p635u3.AbstractC21987a;

/* loaded from: classes3.dex */
public class NavGraph extends NavDestination implements Iterable, KMappedMarker {

    /* renamed from: p */
    public static final Companion f8126p = new Companion(null);

    /* renamed from: l */
    public final C1392h0 f8127l;

    /* renamed from: m */
    public int f8128m;

    /* renamed from: n */
    public String f8129n;

    /* renamed from: o */
    public String f8130o;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final NavDestination m10717a(NavGraph navGraph) {
            Intrinsics.checkNotNullParameter(navGraph, "<this>");
            return (NavDestination) SequencesKt.last(SequencesKt.generateSequence(navGraph.m10706H(navGraph.m10712N()), new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavGraph$Companion$findStartDestination$1
                @Override // kotlin.jvm.functions.Function1
                @Nullable
                public final NavDestination invoke(@NotNull NavDestination it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!(it instanceof NavGraph)) {
                        return null;
                    }
                    NavGraph navGraph2 = (NavGraph) it;
                    return navGraph2.m10706H(navGraph2.m10712N());
                }
            }));
        }

        public Companion() {
        }
    }

    /* renamed from: androidx.navigation.NavGraph$a */
    public static final class C2226a implements Iterator, KMutableIterator {

        /* renamed from: a */
        public int f8131a = -1;

        /* renamed from: b */
        public boolean f8132b;

        public C2226a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavDestination next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f8132b = true;
            C1392h0 c1392h0M10710L = NavGraph.this.m10710L();
            int i11 = this.f8131a + 1;
            this.f8131a = i11;
            Object objM5539q = c1392h0M10710L.m5539q(i11);
            Intrinsics.checkNotNullExpressionValue(objM5539q, "nodes.valueAt(++index)");
            return (NavDestination) objM5539q;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8131a + 1 < NavGraph.this.m10710L().m5538p();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f8132b) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            C1392h0 c1392h0M10710L = NavGraph.this.m10710L();
            ((NavDestination) c1392h0M10710L.m5539q(this.f8131a)).m10681B(null);
            c1392h0M10710L.m5536n(this.f8131a);
            this.f8131a--;
            this.f8132b = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraph(Navigator navGraphNavigator) {
        super(navGraphNavigator);
        Intrinsics.checkNotNullParameter(navGraphNavigator, "navGraphNavigator");
        this.f8127l = new C1392h0();
    }

    /* renamed from: F */
    public final void m10705F(NavDestination node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int iM10689q = node.m10689q();
        String strM10692t = node.m10692t();
        if (iM10689q == 0 && strM10692t == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (m10692t() != null && Intrinsics.areEqual(strM10692t, m10692t())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this).toString());
        }
        if (iM10689q == m10689q()) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this).toString());
        }
        NavDestination navDestination = (NavDestination) this.f8127l.m5530e(iM10689q);
        if (navDestination == node) {
            return;
        }
        if (node.m10691s() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (navDestination != null) {
            navDestination.m10681B(null);
        }
        node.m10681B(this);
        this.f8127l.m5535m(node.m10689q(), node);
    }

    /* renamed from: H */
    public final NavDestination m10706H(int i11) {
        return m10707I(i11, true);
    }

    /* renamed from: I */
    public final NavDestination m10707I(int i11, boolean z11) {
        NavDestination navDestination = (NavDestination) this.f8127l.m5530e(i11);
        if (navDestination != null) {
            return navDestination;
        }
        if (!z11 || m10691s() == null) {
            return null;
        }
        NavGraph navGraphM10691s = m10691s();
        Intrinsics.checkNotNull(navGraphM10691s);
        return navGraphM10691s.m10706H(i11);
    }

    /* renamed from: J */
    public final NavDestination m10708J(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return m10709K(str, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* renamed from: K */
    public final NavDestination m10709K(String route, boolean z11) {
        NavDestination next;
        Intrinsics.checkNotNullParameter(route, "route");
        NavDestination navDestination = (NavDestination) this.f8127l.m5530e(NavDestination.f8109j.m10698a(route).hashCode());
        if (navDestination == null) {
            Iterator it = SequencesKt.asSequence(AbstractC1396j0.m5552b(this.f8127l)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                }
                next = it.next();
                if (((NavDestination) next).m10696x(route) != null) {
                    break;
                }
            }
            navDestination = next;
        }
        if (navDestination != null) {
            return navDestination;
        }
        if (!z11 || m10691s() == null) {
            return null;
        }
        NavGraph navGraphM10691s = m10691s();
        Intrinsics.checkNotNull(navGraphM10691s);
        return navGraphM10691s.m10708J(route);
    }

    /* renamed from: L */
    public final C1392h0 m10710L() {
        return this.f8127l;
    }

    /* renamed from: M */
    public final String m10711M() {
        if (this.f8129n == null) {
            String strValueOf = this.f8130o;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.f8128m);
            }
            this.f8129n = strValueOf;
        }
        String str = this.f8129n;
        Intrinsics.checkNotNull(str);
        return str;
    }

    /* renamed from: N */
    public final int m10712N() {
        return this.f8128m;
    }

    /* renamed from: O */
    public final String m10713O() {
        return this.f8130o;
    }

    /* renamed from: P */
    public final NavDestination.C2225a m10714P(C2253h request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return super.mo10695w(request);
    }

    /* renamed from: Q */
    public final void m10715Q(int i11) {
        if (i11 != m10689q()) {
            if (this.f8130o != null) {
                m10716R(null);
            }
            this.f8128m = i11;
            this.f8129n = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i11 + " cannot use the same id as the graph " + this).toString());
    }

    /* renamed from: R */
    public final void m10716R(String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else {
            if (Intrinsics.areEqual(str, m10692t())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this).toString());
            }
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            iHashCode = NavDestination.f8109j.m10698a(str).hashCode();
        }
        this.f8128m = iHashCode;
        this.f8130o = str;
    }

    @Override // androidx.navigation.NavDestination
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof NavGraph) && super.equals(obj)) {
            NavGraph navGraph = (NavGraph) obj;
            if (this.f8127l.m5538p() == navGraph.f8127l.m5538p() && m10712N() == navGraph.m10712N()) {
                for (NavDestination navDestination : SequencesKt.asSequence(AbstractC1396j0.m5552b(this.f8127l))) {
                    if (!Intrinsics.areEqual(navDestination, navGraph.f8127l.m5530e(navDestination.m10689q()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.navigation.NavDestination
    public int hashCode() {
        int iM10712N = m10712N();
        C1392h0 c1392h0 = this.f8127l;
        int iM5538p = c1392h0.m5538p();
        for (int i11 = 0; i11 < iM5538p; i11++) {
            iM10712N = (((iM10712N * 31) + c1392h0.m5534l(i11)) * 31) + ((NavDestination) c1392h0.m5539q(i11)).hashCode();
        }
        return iM10712N;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2226a();
    }

    @Override // androidx.navigation.NavDestination
    /* renamed from: p */
    public String mo10688p() {
        return m10689q() != 0 ? super.mo10688p() : "the root navigation";
    }

    @Override // androidx.navigation.NavDestination
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        NavDestination navDestinationM10708J = m10708J(this.f8130o);
        if (navDestinationM10708J == null) {
            navDestinationM10708J = m10706H(m10712N());
        }
        sb2.append(" startDestination=");
        if (navDestinationM10708J == null) {
            String str = this.f8130o;
            if (str != null) {
                sb2.append(str);
            } else {
                String str2 = this.f8129n;
                if (str2 != null) {
                    sb2.append(str2);
                } else {
                    sb2.append("0x" + Integer.toHexString(this.f8128m));
                }
            }
        } else {
            sb2.append("{");
            sb2.append(navDestinationM10708J.toString());
            sb2.append("}");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    @Override // androidx.navigation.NavDestination
    /* renamed from: w */
    public NavDestination.C2225a mo10695w(C2253h navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        NavDestination.C2225a c2225aMo10695w = super.mo10695w(navDeepLinkRequest);
        ArrayList arrayList = new ArrayList();
        Iterator it = iterator();
        while (it.hasNext()) {
            NavDestination.C2225a c2225aMo10695w2 = ((NavDestination) it.next()).mo10695w(navDeepLinkRequest);
            if (c2225aMo10695w2 != null) {
                arrayList.add(c2225aMo10695w2);
            }
        }
        return (NavDestination.C2225a) CollectionsKt.maxOrNull((Iterable) CollectionsKt.listOfNotNull((Object[]) new NavDestination.C2225a[]{c2225aMo10695w, (NavDestination.C2225a) CollectionsKt.maxOrNull((Iterable) arrayList)}));
    }

    @Override // androidx.navigation.NavDestination
    /* renamed from: y */
    public void mo10540y(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.mo10540y(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, AbstractC21987a.f65444v);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…vGraphNavigator\n        )");
        m10715Q(typedArrayObtainAttributes.getResourceId(AbstractC21987a.f65445w, 0));
        this.f8129n = NavDestination.f8109j.m10699b(context, this.f8128m);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }
}
