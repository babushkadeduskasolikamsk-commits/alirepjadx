package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.preferences.core.c */
/* loaded from: classes.dex */
public abstract class AbstractC1794c {

    /* renamed from: androidx.datastore.preferences.core.c$a */
    public static final class a {

        /* renamed from: a */
        public final String f6626a;

        public a(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f6626a = name;
        }

        /* renamed from: a */
        public final String m8109a() {
            return this.f6626a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Intrinsics.areEqual(this.f6626a, ((a) obj).f6626a);
            }
            return false;
        }

        public int hashCode() {
            return this.f6626a.hashCode();
        }

        public String toString() {
            return this.f6626a;
        }
    }

    /* renamed from: androidx.datastore.preferences.core.c$b */
    /* loaded from: classes3.dex */
    public static final class b {
    }

    /* renamed from: a */
    public abstract Map mo8090a();

    /* renamed from: b */
    public abstract Object mo8091b(a aVar);

    /* renamed from: c */
    public final MutablePreferences m8107c() {
        return new MutablePreferences(MapsKt.toMutableMap(mo8090a()), false);
    }

    /* renamed from: d */
    public final AbstractC1794c m8108d() {
        return new MutablePreferences(MapsKt.toMutableMap(mo8090a()), true);
    }
}
