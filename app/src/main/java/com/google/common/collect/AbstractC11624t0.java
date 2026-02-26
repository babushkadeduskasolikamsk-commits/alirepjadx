package com.google.common.collect;

import com.google.common.collect.InterfaceC11604j0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.common.collect.t0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11624t0 {

    /* renamed from: com.google.common.collect.t0$b */
    public static final class b {

        /* renamed from: a */
        public final Field f35578a;

        /* renamed from: a */
        public void m41550a(Object obj, int i11) throws IllegalAccessException, IllegalArgumentException {
            try {
                this.f35578a.set(obj, Integer.valueOf(i11));
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }

        /* renamed from: b */
        public void m41551b(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
            try {
                this.f35578a.set(obj, obj2);
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }

        public b(Field field) throws SecurityException {
            this.f35578a = field;
            field.setAccessible(true);
        }
    }

    /* renamed from: a */
    public static b m41539a(Class cls, String str) {
        try {
            return new b(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: b */
    public static void m41540b(Map map, ObjectInputStream objectInputStream) {
        m41541c(map, objectInputStream, objectInputStream.readInt());
    }

    /* renamed from: c */
    public static void m41541c(Map map, ObjectInputStream objectInputStream, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            map.put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* renamed from: d */
    public static void m41542d(InterfaceC11602i0 interfaceC11602i0, ObjectInputStream objectInputStream) throws IOException {
        m41543e(interfaceC11602i0, objectInputStream, objectInputStream.readInt());
    }

    /* renamed from: e */
    public static void m41543e(InterfaceC11602i0 interfaceC11602i0, ObjectInputStream objectInputStream, int i11) throws IOException {
        for (int i12 = 0; i12 < i11; i12++) {
            Collection collection = interfaceC11602i0.get(objectInputStream.readObject());
            int i13 = objectInputStream.readInt();
            for (int i14 = 0; i14 < i13; i14++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    /* renamed from: f */
    public static void m41544f(InterfaceC11604j0 interfaceC11604j0, ObjectInputStream objectInputStream) {
        m41545g(interfaceC11604j0, objectInputStream, objectInputStream.readInt());
    }

    /* renamed from: g */
    public static void m41545g(InterfaceC11604j0 interfaceC11604j0, ObjectInputStream objectInputStream, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            interfaceC11604j0.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    /* renamed from: h */
    public static int m41546h(ObjectInputStream objectInputStream) {
        return objectInputStream.readInt();
    }

    /* renamed from: i */
    public static void m41547i(Map map, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    /* renamed from: j */
    public static void m41548j(InterfaceC11602i0 interfaceC11602i0, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(interfaceC11602i0.asMap().size());
        for (Map.Entry entry : interfaceC11602i0.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    /* renamed from: k */
    public static void m41549k(InterfaceC11604j0 interfaceC11604j0, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(interfaceC11604j0.entrySet().size());
        for (InterfaceC11604j0.a aVar : interfaceC11604j0.entrySet()) {
            objectOutputStream.writeObject(aVar.getElement());
            objectOutputStream.writeInt(aVar.getCount());
        }
    }
}
