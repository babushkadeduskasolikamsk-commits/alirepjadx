package p025av;

import java.lang.reflect.Type;
import java.util.Date;

/* renamed from: av.c */
/* loaded from: classes4.dex */
public final class C3093c implements InterfaceC3099i, InterfaceC3100j {
    @Override // p025av.InterfaceC3100j
    /* renamed from: a */
    public final Object mo14451a(Object obj) {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // p025av.InterfaceC3099i
    /* renamed from: b */
    public final Object mo14453b(Object obj, Type type) {
        return new Date(((Long) obj).longValue());
    }

    @Override // p025av.InterfaceC3099i, p025av.InterfaceC3100j
    /* renamed from: a */
    public final boolean mo14452a(Class cls) {
        return Date.class.isAssignableFrom(cls);
    }
}
