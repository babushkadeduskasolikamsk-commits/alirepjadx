package p025av;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p027b.C3124a;

/* renamed from: av.a */
/* loaded from: classes4.dex */
public final class C3091a implements InterfaceC3099i, InterfaceC3100j {
    @Override // p025av.InterfaceC3100j
    /* renamed from: a */
    public final Object mo14451a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(AbstractC3096f.m14458b(obj2));
        }
        return arrayList;
    }

    @Override // p025av.InterfaceC3099i
    /* renamed from: b */
    public final Object mo14453b(Object obj, Type type) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (!obj.getClass().equals(C3124a.class)) {
            return null;
        }
        C3124a c3124a = (C3124a) obj;
        if (type instanceof GenericArrayType) {
            throw new IllegalArgumentException("Does not support generic array!");
        }
        Class<?> componentType = ((Class) type).getComponentType();
        int size = c3124a.f11345a.size();
        Object objNewInstance = Array.newInstance(componentType, size);
        for (int i11 = 0; i11 < size; i11++) {
            Array.set(objNewInstance, i11, AbstractC3095e.m14455a(c3124a.m14557a(i11), componentType));
        }
        return objNewInstance;
    }

    @Override // p025av.InterfaceC3099i, p025av.InterfaceC3100j
    /* renamed from: a */
    public final boolean mo14452a(Class cls) {
        return cls.isArray();
    }
}
