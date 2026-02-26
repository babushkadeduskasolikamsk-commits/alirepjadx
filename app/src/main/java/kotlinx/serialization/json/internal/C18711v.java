package kotlinx.serialization.json.internal;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;

/* renamed from: kotlinx.serialization.json.internal.v */
/* loaded from: classes3.dex */
public final class C18711v {

    /* renamed from: a */
    public final Map f54269a = AbstractC18709u.m60233a(16);

    /* renamed from: kotlinx.serialization.json.internal.v$a */
    public static final class a {
    }

    /* renamed from: a */
    public final Object m60239a(InterfaceC21492f descriptor, a key) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) this.f54269a.get(descriptor);
        Object obj = map != null ? map.get(key) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* renamed from: b */
    public final Object m60240b(InterfaceC21492f descriptor, a key, Function0 defaultValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object objM60239a = m60239a(descriptor, key);
        if (objM60239a != null) {
            return objM60239a;
        }
        Object objInvoke = defaultValue.invoke();
        m60241c(descriptor, key, objInvoke);
        return objInvoke;
    }

    /* renamed from: c */
    public final void m60241c(InterfaceC21492f descriptor, a key, Object value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map map = this.f54269a;
        Object objM60233a = map.get(descriptor);
        if (objM60233a == null) {
            objM60233a = AbstractC18709u.m60233a(2);
            map.put(descriptor, objM60233a);
        }
        ((Map) objM60233a).put(key, value);
    }
}
