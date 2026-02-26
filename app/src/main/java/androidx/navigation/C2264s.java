package androidx.navigation;

import androidx.navigation.Navigator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.navigation.s */
/* loaded from: classes3.dex */
public class C2264s {

    /* renamed from: b */
    public static final a f8256b = new a(null);

    /* renamed from: c */
    public static final Map f8257c = new LinkedHashMap();

    /* renamed from: a */
    public final Map f8258a = new LinkedHashMap();

    /* renamed from: androidx.navigation.s$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m10914a(Class navigatorClass) {
            Intrinsics.checkNotNullParameter(navigatorClass, "navigatorClass");
            String strValue = (String) C2264s.f8257c.get(navigatorClass);
            if (strValue == null) {
                Navigator.Name name = (Navigator.Name) navigatorClass.getAnnotation(Navigator.Name.class);
                strValue = name != null ? name.value() : null;
                if (!m10915b(strValue)) {
                    throw new IllegalArgumentException(("No @Navigator.Name annotation found for " + navigatorClass.getSimpleName()).toString());
                }
                C2264s.f8257c.put(navigatorClass, strValue);
            }
            Intrinsics.checkNotNull(strValue);
            return strValue;
        }

        /* renamed from: b */
        public final boolean m10915b(String str) {
            return str != null && str.length() > 0;
        }

        public a() {
        }
    }

    /* renamed from: b */
    public final Navigator m10910b(Navigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return m10911c(f8256b.m10914a(navigator.getClass()), navigator);
    }

    /* renamed from: c */
    public Navigator m10911c(String name, Navigator navigator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        if (!f8256b.m10915b(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        Navigator navigator2 = (Navigator) this.f8258a.get(name);
        if (Intrinsics.areEqual(navigator2, navigator)) {
            return navigator;
        }
        boolean z11 = false;
        if (navigator2 != null && navigator2.m10725c()) {
            z11 = true;
        }
        if (z11) {
            throw new IllegalStateException(("Navigator " + navigator + " is replacing an already attached " + navigator2).toString());
        }
        if (!navigator.m10725c()) {
            return (Navigator) this.f8258a.put(name, navigator);
        }
        throw new IllegalStateException(("Navigator " + navigator + " is already attached to another NavController").toString());
    }

    /* renamed from: d */
    public Navigator m10912d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!f8256b.m10915b(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        Navigator navigator = (Navigator) this.f8258a.get(name);
        if (navigator != null) {
            return navigator;
        }
        throw new IllegalStateException("Could not find Navigator with name \"" + name + "\". You must call NavController.addNavigator() for each navigation type.");
    }

    /* renamed from: e */
    public final Map m10913e() {
        return MapsKt.toMap(this.f8258a);
    }
}
