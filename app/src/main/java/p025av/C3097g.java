package p025av;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;
import p027b.C3125b;

/* renamed from: av.g */
/* loaded from: classes4.dex */
public final class C3097g implements InterfaceC3099i, InterfaceC3100j {
    @Override // p025av.InterfaceC3100j
    /* renamed from: a */
    public final Object mo14451a(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        TreeMap treeMap = new TreeMap();
        Class<?> superclass = obj.getClass();
        Field[] declaredFields = superclass.getDeclaredFields();
        while (!superclass.equals(Object.class)) {
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    Object objM14458b = null;
                    if (field != null && !"this$0".equals(field.getName())) {
                        boolean zIsAccessible = field.isAccessible();
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            field.setAccessible(zIsAccessible);
                            objM14458b = AbstractC3096f.m14458b(obj2);
                        }
                    }
                    if (objM14458b != null) {
                        treeMap.put(field.getName(), objM14458b);
                    }
                }
            }
            superclass = superclass.getSuperclass();
            declaredFields = superclass.getDeclaredFields();
        }
        return treeMap;
    }

    @Override // p025av.InterfaceC3099i
    /* renamed from: b */
    public final Object mo14453b(Object obj, Type type) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException {
        if (!obj.getClass().equals(C3125b.class)) {
            return null;
        }
        C3125b c3125b = (C3125b) obj;
        Class superclass = (Class) type;
        Object objNewInstance = superclass.newInstance();
        while (!superclass.equals(Object.class)) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (c3125b.f11347a.containsKey(name)) {
                        field.setAccessible(true);
                        field.set(objNewInstance, AbstractC3095e.m14455a(c3125b.m14562a(name), genericType));
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        return objNewInstance;
    }

    @Override // p025av.InterfaceC3099i, p025av.InterfaceC3100j
    /* renamed from: a */
    public final boolean mo14452a(Class cls) {
        return true;
    }
}
