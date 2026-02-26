package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.collection.AbstractC1396j0;
import androidx.collection.C1392h0;
import androidx.navigation.C2253h;
import androidx.navigation.NavDeepLink;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p635u3.AbstractC21987a;

/* loaded from: classes3.dex */
public abstract class NavDestination {

    /* renamed from: j */
    public static final Companion f8109j = new Companion(null);

    /* renamed from: k */
    public static final Map f8110k = new LinkedHashMap();

    /* renamed from: a */
    public final String f8111a;

    /* renamed from: b */
    public NavGraph f8112b;

    /* renamed from: c */
    public String f8113c;

    /* renamed from: d */
    public CharSequence f8114d;

    /* renamed from: e */
    public final List f8115e;

    /* renamed from: f */
    public final C1392h0 f8116f;

    /* renamed from: g */
    public Map f8117g;

    /* renamed from: h */
    public int f8118h;

    /* renamed from: i */
    public String f8119i;

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"Landroidx/navigation/NavDestination$ClassType;", "", "Lkotlin/reflect/KClass;", "value", "<init>", "(Lkotlin/reflect/KClass;)V", "navigation-common_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface ClassType {
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m10698a(String str) {
            if (str == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + str;
        }

        /* renamed from: b */
        public final String m10699b(Context context, int i11) throws Resources.NotFoundException {
            String strValueOf;
            Intrinsics.checkNotNullParameter(context, "context");
            if (i11 <= 16777215) {
                return String.valueOf(i11);
            }
            try {
                strValueOf = context.getResources().getResourceName(i11);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(i11);
            }
            Intrinsics.checkNotNullExpressionValue(strValueOf, "try {\n                co….toString()\n            }");
            return strValueOf;
        }

        /* renamed from: c */
        public final Sequence m10700c(NavDestination navDestination) {
            Intrinsics.checkNotNullParameter(navDestination, "<this>");
            return SequencesKt.generateSequence(navDestination, new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavDestination$Companion$hierarchy$1
                @Override // kotlin.jvm.functions.Function1
                @Nullable
                public final NavDestination invoke(@NotNull NavDestination it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.m10691s();
                }
            });
        }

        public Companion() {
        }
    }

    /* renamed from: androidx.navigation.NavDestination$a */
    public static final class C2225a implements Comparable {

        /* renamed from: a */
        public final NavDestination f8120a;

        /* renamed from: b */
        public final Bundle f8121b;

        /* renamed from: c */
        public final boolean f8122c;

        /* renamed from: d */
        public final int f8123d;

        /* renamed from: e */
        public final boolean f8124e;

        /* renamed from: f */
        public final int f8125f;

        public C2225a(NavDestination destination, Bundle bundle, boolean z11, int i11, boolean z12, int i12) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.f8120a = destination;
            this.f8121b = bundle;
            this.f8122c = z11;
            this.f8123d = i11;
            this.f8124e = z12;
            this.f8125f = i12;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C2225a other) {
            Intrinsics.checkNotNullParameter(other, "other");
            boolean z11 = this.f8122c;
            if (z11 && !other.f8122c) {
                return 1;
            }
            if (!z11 && other.f8122c) {
                return -1;
            }
            int i11 = this.f8123d - other.f8123d;
            if (i11 > 0) {
                return 1;
            }
            if (i11 < 0) {
                return -1;
            }
            Bundle bundle = this.f8121b;
            if (bundle != null && other.f8121b == null) {
                return 1;
            }
            if (bundle == null && other.f8121b != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size();
                Bundle bundle2 = other.f8121b;
                Intrinsics.checkNotNull(bundle2);
                int size2 = size - bundle2.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z12 = this.f8124e;
            if (z12 && !other.f8124e) {
                return 1;
            }
            if (z12 || !other.f8124e) {
                return this.f8125f - other.f8125f;
            }
            return -1;
        }

        /* renamed from: b */
        public final NavDestination m10702b() {
            return this.f8120a;
        }

        /* renamed from: c */
        public final Bundle m10703c() {
            return this.f8121b;
        }

        /* renamed from: e */
        public final boolean m10704e(Bundle bundle) {
            Bundle bundle2;
            Object objMo10850a;
            if (bundle == null || (bundle2 = this.f8121b) == null) {
                return false;
            }
            Set<String> setKeySet = bundle2.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "matchingArgs.keySet()");
            for (String key : setKeySet) {
                if (!bundle.containsKey(key)) {
                    return false;
                }
                C2231d c2231d = (C2231d) this.f8120a.f8117g.get(key);
                Object objMo10850a2 = null;
                AbstractC2262q abstractC2262qM10743a = c2231d != null ? c2231d.m10743a() : null;
                if (abstractC2262qM10743a != null) {
                    Bundle bundle3 = this.f8121b;
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    objMo10850a = abstractC2262qM10743a.mo10850a(bundle3, key);
                } else {
                    objMo10850a = null;
                }
                if (abstractC2262qM10743a != null) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    objMo10850a2 = abstractC2262qM10743a.mo10850a(bundle, key);
                }
                if (!Intrinsics.areEqual(objMo10850a, objMo10850a2)) {
                    return false;
                }
            }
            return true;
        }
    }

    public NavDestination(String navigatorName) {
        Intrinsics.checkNotNullParameter(navigatorName, "navigatorName");
        this.f8111a = navigatorName;
        this.f8115e = new ArrayList();
        this.f8116f = new C1392h0();
        this.f8117g = new LinkedHashMap();
    }

    /* renamed from: o */
    public static /* synthetic */ int[] m10679o(NavDestination navDestination, NavDestination navDestination2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i11 & 1) != 0) {
            navDestination2 = null;
        }
        return navDestination.m10687l(navDestination2);
    }

    /* renamed from: A */
    public final void m10680A(int i11) {
        this.f8118h = i11;
        this.f8113c = null;
    }

    /* renamed from: B */
    public final void m10681B(NavGraph navGraph) {
        this.f8112b = navGraph;
    }

    /* renamed from: C */
    public final void m10682C(String str) {
        Object next;
        if (str == null) {
            m10680A(0);
        } else {
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String strM10698a = f8109j.m10698a(str);
            m10680A(strM10698a.hashCode());
            m10685i(strM10698a);
        }
        List list = this.f8115e;
        List list2 = list;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((NavDeepLink) next).m10665y(), f8109j.m10698a(this.f8119i))) {
                    break;
                }
            }
        }
        TypeIntrinsics.asMutableCollection(list2).remove(next);
        this.f8119i = str;
    }

    /* renamed from: D */
    public boolean mo10529D() {
        return true;
    }

    /* renamed from: d */
    public final void m10683d(String argumentName, C2231d argument) {
        Intrinsics.checkNotNullParameter(argumentName, "argumentName");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.f8117g.put(argumentName, argument);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0 A[EDGE_INSN: B:31:0x00a0->B:32:0x00a1 BREAK  A[LOOP:1: B:23:0x0071->B:47:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            r1 = 0
            if (r9 == 0) goto Lb8
            boolean r2 = r9 instanceof androidx.navigation.NavDestination
            if (r2 != 0) goto Ld
            goto Lb8
        Ld:
            java.util.List r2 = r8.f8115e
            androidx.navigation.NavDestination r9 = (androidx.navigation.NavDestination) r9
            java.util.List r3 = r9.f8115e
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            androidx.collection.h0 r3 = r8.f8116f
            int r3 = r3.m5538p()
            androidx.collection.h0 r4 = r9.f8116f
            int r4 = r4.m5538p()
            if (r3 != r4) goto L58
            androidx.collection.h0 r3 = r8.f8116f
            kotlin.collections.IntIterator r3 = androidx.collection.AbstractC1396j0.m5551a(r3)
            kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt.asSequence(r3)
            java.util.Iterator r3 = r3.iterator()
        L33:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L56
            java.lang.Object r4 = r3.next()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            androidx.collection.h0 r5 = r8.f8116f
            java.lang.Object r5 = r5.m5530e(r4)
            androidx.collection.h0 r6 = r9.f8116f
            java.lang.Object r4 = r6.m5530e(r4)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r4 != 0) goto L33
            goto L58
        L56:
            r3 = 1
            goto L59
        L58:
            r3 = 0
        L59:
            java.util.Map r4 = r8.f8117g
            int r4 = r4.size()
            java.util.Map r5 = r9.f8117g
            int r5 = r5.size()
            if (r4 != r5) goto La0
            java.util.Map r4 = r8.f8117g
            kotlin.sequences.Sequence r4 = kotlin.collections.MapsKt.asSequence(r4)
            java.util.Iterator r4 = r4.iterator()
        L71:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L9e
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.util.Map r6 = r9.f8117g
            java.lang.Object r7 = r5.getKey()
            boolean r6 = r6.containsKey(r7)
            if (r6 == 0) goto La0
            java.util.Map r6 = r9.f8117g
            java.lang.Object r7 = r5.getKey()
            java.lang.Object r6 = r6.get(r7)
            java.lang.Object r5 = r5.getValue()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r5 == 0) goto La0
            goto L71
        L9e:
            r4 = 1
            goto La1
        La0:
            r4 = 0
        La1:
            int r5 = r8.f8118h
            int r6 = r9.f8118h
            if (r5 != r6) goto Lb8
            java.lang.String r5 = r8.f8119i
            java.lang.String r9 = r9.f8119i
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r9)
            if (r9 == 0) goto Lb8
            if (r2 == 0) goto Lb8
            if (r3 == 0) goto Lb8
            if (r4 == 0) goto Lb8
            return r0
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavDestination.equals(java.lang.Object):boolean");
    }

    /* renamed from: f */
    public final void m10684f(final NavDeepLink navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        List listM10752a = AbstractC2232e.m10752a(this.f8117g, new Function1<String, Boolean>() { // from class: androidx.navigation.NavDestination$addDeepLink$missingRequiredArguments$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return Boolean.valueOf(!navDeepLink.m10650j().contains(key));
            }
        });
        if (listM10752a.isEmpty()) {
            this.f8115e.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.m10665y() + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + listM10752a).toString());
    }

    public int hashCode() {
        Set<String> setKeySet;
        int i11 = this.f8118h * 31;
        String str = this.f8119i;
        int iHashCode = i11 + (str != null ? str.hashCode() : 0);
        for (NavDeepLink navDeepLink : this.f8115e) {
            int i12 = iHashCode * 31;
            String strM10665y = navDeepLink.m10665y();
            int iHashCode2 = (i12 + (strM10665y != null ? strM10665y.hashCode() : 0)) * 31;
            String strM10649i = navDeepLink.m10649i();
            int iHashCode3 = (iHashCode2 + (strM10649i != null ? strM10649i.hashCode() : 0)) * 31;
            String strM10660t = navDeepLink.m10660t();
            iHashCode = iHashCode3 + (strM10660t != null ? strM10660t.hashCode() : 0);
        }
        Iterator itM5552b = AbstractC1396j0.m5552b(this.f8116f);
        while (itM5552b.hasNext()) {
            C2230c c2230c = (C2230c) itM5552b.next();
            int iM10739b = ((iHashCode * 31) + c2230c.m10739b()) * 31;
            C2259n c2259nM10740c = c2230c.m10740c();
            iHashCode = iM10739b + (c2259nM10740c != null ? c2259nM10740c.hashCode() : 0);
            Bundle bundleM10738a = c2230c.m10738a();
            if (bundleM10738a != null && (setKeySet = bundleM10738a.keySet()) != null) {
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet()");
                for (String str2 : setKeySet) {
                    int i13 = iHashCode * 31;
                    Bundle bundleM10738a2 = c2230c.m10738a();
                    Intrinsics.checkNotNull(bundleM10738a2);
                    Object obj = bundleM10738a2.get(str2);
                    iHashCode = i13 + (obj != null ? obj.hashCode() : 0);
                }
            }
        }
        for (String str3 : this.f8117g.keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str3.hashCode()) * 31;
            Object obj2 = this.f8117g.get(str3);
            iHashCode = iHashCode4 + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    /* renamed from: i */
    public final void m10685i(String uriPattern) {
        Intrinsics.checkNotNullParameter(uriPattern, "uriPattern");
        m10684f(new NavDeepLink.C2221a().m10670d(uriPattern).m10667a());
    }

    /* renamed from: k */
    public final Bundle m10686k(Bundle bundle) {
        Map map;
        if (bundle == null && ((map = this.f8117g) == null || map.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : this.f8117g.entrySet()) {
            ((C2231d) entry.getValue()).m10746d((String) entry.getKey(), bundle2);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : this.f8117g.entrySet()) {
                String str = (String) entry2.getKey();
                C2231d c2231d = (C2231d) entry2.getValue();
                if (!c2231d.m10747e(str, bundle2)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + str + "' in argument bundle. " + c2231d.m10743a().mo10851b() + " expected.").toString());
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int[] m10687l(androidx.navigation.NavDestination r6) {
        /*
            r5 = this;
            kotlin.collections.ArrayDeque r0 = new kotlin.collections.ArrayDeque
            r0.<init>()
            r1 = r5
        L6:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.navigation.NavGraph r2 = r1.f8112b
            if (r6 == 0) goto L10
            androidx.navigation.NavGraph r3 = r6.f8112b
            goto L11
        L10:
            r3 = 0
        L11:
            if (r3 == 0) goto L24
            androidx.navigation.NavGraph r3 = r6.f8112b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r4 = r1.f8118h
            androidx.navigation.NavDestination r3 = r3.m10706H(r4)
            if (r3 != r1) goto L24
            r0.addFirst(r1)
            goto L3a
        L24:
            if (r2 == 0) goto L2e
            int r3 = r2.m10712N()
            int r4 = r1.f8118h
            if (r3 == r4) goto L31
        L2e:
            r0.addFirst(r1)
        L31:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r1 == 0) goto L38
            goto L3a
        L38:
            if (r2 != 0) goto L6a
        L3a:
            java.util.List r6 = kotlin.collections.CollectionsKt.toList(r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L4f:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L65
            java.lang.Object r1 = r6.next()
            androidx.navigation.NavDestination r1 = (androidx.navigation.NavDestination) r1
            int r1 = r1.f8118h
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L4f
        L65:
            int[] r6 = kotlin.collections.CollectionsKt.toIntArray(r0)
            return r6
        L6a:
            r1 = r2
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavDestination.m10687l(androidx.navigation.NavDestination):int[]");
    }

    /* renamed from: p */
    public String mo10688p() {
        String str = this.f8113c;
        return str == null ? String.valueOf(this.f8118h) : str;
    }

    /* renamed from: q */
    public final int m10689q() {
        return this.f8118h;
    }

    /* renamed from: r */
    public final String m10690r() {
        return this.f8111a;
    }

    /* renamed from: s */
    public final NavGraph m10691s() {
        return this.f8112b;
    }

    /* renamed from: t */
    public final String m10692t() {
        return this.f8119i;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        String str = this.f8113c;
        if (str == null) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(this.f8118h));
        } else {
            sb2.append(str);
        }
        sb2.append(")");
        String str2 = this.f8119i;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            sb2.append(" route=");
            sb2.append(this.f8119i);
        }
        if (this.f8114d != null) {
            sb2.append(" label=");
            sb2.append(this.f8114d);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    /* renamed from: u */
    public final boolean m10693u(NavDeepLink navDeepLink, Uri uri, Map map) {
        final Bundle bundleM10656p = navDeepLink.m10656p(uri, map);
        return AbstractC2232e.m10752a(map, new Function1<String, Boolean>() { // from class: androidx.navigation.NavDestination$hasRequiredArguments$missingRequiredArguments$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return Boolean.valueOf(!bundleM10656p.containsKey(key));
            }
        }).isEmpty();
    }

    /* renamed from: v */
    public final boolean m10694v(String route, Bundle bundle) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (Intrinsics.areEqual(this.f8119i, route)) {
            return true;
        }
        C2225a c2225aM10696x = m10696x(route);
        if (Intrinsics.areEqual(this, c2225aM10696x != null ? c2225aM10696x.m10702b() : null)) {
            return c2225aM10696x.m10704e(bundle);
        }
        return false;
    }

    /* renamed from: w */
    public C2225a mo10695w(C2253h navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.f8115e.isEmpty()) {
            return null;
        }
        C2225a c2225a = null;
        for (NavDeepLink navDeepLink : this.f8115e) {
            Uri uriM10799c = navDeepLinkRequest.m10799c();
            Bundle bundleM10655o = uriM10799c != null ? navDeepLink.m10655o(uriM10799c, this.f8117g) : null;
            int iM10648h = navDeepLink.m10648h(uriM10799c);
            String strM10797a = navDeepLinkRequest.m10797a();
            boolean z11 = strM10797a != null && Intrinsics.areEqual(strM10797a, navDeepLink.m10649i());
            String strM10798b = navDeepLinkRequest.m10798b();
            int iM10661u = strM10798b != null ? navDeepLink.m10661u(strM10798b) : -1;
            if (bundleM10655o == null) {
                if (z11 || iM10661u > -1) {
                    if (m10693u(navDeepLink, uriM10799c, this.f8117g)) {
                    }
                }
            }
            C2225a c2225a2 = new C2225a(this, bundleM10655o, navDeepLink.m10666z(), iM10648h, z11, iM10661u);
            if (c2225a == null || c2225a2.compareTo(c2225a) > 0) {
                c2225a = c2225a2;
            }
        }
        return c2225a;
    }

    /* renamed from: x */
    public final C2225a m10696x(String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        C2253h.a.C23500a c23500a = C2253h.a.f8201d;
        Uri uri = Uri.parse(f8109j.m10698a(route));
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(this)");
        C2253h c2253hM10800a = c23500a.m10802a(uri).m10800a();
        return this instanceof NavGraph ? ((NavGraph) this).m10714P(c2253hM10800a) : mo10695w(c2253hM10800a);
    }

    /* renamed from: y */
    public void mo10540y(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, AbstractC21987a.f65446x);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        m10682C(typedArrayObtainAttributes.getString(AbstractC21987a.f65422A));
        if (typedArrayObtainAttributes.hasValue(AbstractC21987a.f65448z)) {
            m10680A(typedArrayObtainAttributes.getResourceId(AbstractC21987a.f65448z, 0));
            this.f8113c = f8109j.m10699b(context, this.f8118h);
        }
        this.f8114d = typedArrayObtainAttributes.getText(AbstractC21987a.f65447y);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    /* renamed from: z */
    public final void m10697z(int i11, C2230c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (mo10529D()) {
            if (i11 == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.f8116f.m5535m(i11, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + i11 + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavDestination(Navigator navigator) {
        this(C2264s.f8256b.m10914a(navigator.getClass()));
        Intrinsics.checkNotNullParameter(navigator, "navigator");
    }
}
