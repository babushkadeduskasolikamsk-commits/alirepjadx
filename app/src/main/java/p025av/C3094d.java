package p025av;

import java.lang.reflect.Type;

/* renamed from: av.d */
/* loaded from: classes4.dex */
public final class C3094d implements InterfaceC3099i, InterfaceC3100j {
    @Override // p025av.InterfaceC3100j
    /* renamed from: a */
    public final Object mo14451a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // p025av.InterfaceC3099i
    /* renamed from: b */
    public final Object mo14453b(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // p025av.InterfaceC3099i, p025av.InterfaceC3100j
    /* renamed from: a */
    public final boolean mo14452a(Class cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
