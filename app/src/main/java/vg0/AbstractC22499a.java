package vg0;

import android.text.TextUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;
import ru.mail.libverify.p586r0.InterfaceC21237b;
import ru.mail.verify.core.utils.Gsonable;
import ru.mail.verify.core.utils.json.JsonParseException;

/* renamed from: vg0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC22499a {

    /* renamed from: a */
    public static final ConcurrentHashMap f66823a = new ConcurrentHashMap();

    /* renamed from: a */
    public static Object m71794a(String str, Class cls) {
        if (TextUtils.isEmpty(str)) {
            throw new JsonParseException("Empty json");
        }
        if (m71800g(cls)) {
            try {
                return m71803j(new JSONObject(str), cls);
            } catch (JSONException e11) {
                throw new JsonParseException(e11);
            }
        }
        if (!cls.isArray() || !m71800g(cls.getComponentType())) {
            throw new IllegalArgumentException("Type deserialization is not supported ".concat(cls.getName()));
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            try {
                return m71795b(jSONArray, cls);
            } catch (Throwable th2) {
                jSONArray.toString();
                throw new JsonParseException(th2);
            }
        } catch (JSONException e12) {
            throw new JsonParseException(e12);
        }
    }

    /* renamed from: b */
    public static Object m71795b(JSONArray jSONArray, Class cls) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Class<?> componentType = cls.getComponentType();
        if (componentType == null) {
            componentType = cls;
        }
        Object objNewInstance = Array.newInstance(componentType, jSONArray.length());
        int i11 = 0;
        if (m71800g(componentType)) {
            while (i11 < jSONArray.length()) {
                Array.set(objNewInstance, i11, m71803j(jSONArray.getJSONObject(i11), componentType));
                i11++;
            }
        } else if (componentType.isEnum()) {
            while (i11 < jSONArray.length()) {
                Array.set(objNewInstance, i11, m71802i(jSONArray.getString(i11), componentType));
                i11++;
            }
        } else if (cls == Integer.TYPE || cls == Integer.class) {
            while (i11 < jSONArray.length()) {
                Array.set(objNewInstance, i11, Integer.valueOf(jSONArray.getInt(i11)));
                i11++;
            }
        } else if (cls == Long.TYPE || cls == Long.class) {
            while (i11 < jSONArray.length()) {
                Array.set(objNewInstance, i11, Long.valueOf(jSONArray.getLong(i11)));
                i11++;
            }
        } else if (cls == Double.TYPE || cls == Double.class) {
            while (i11 < jSONArray.length()) {
                Array.set(objNewInstance, i11, Double.valueOf(jSONArray.getDouble(i11)));
                i11++;
            }
        } else {
            while (i11 < jSONArray.length()) {
                Array.set(objNewInstance, i11, jSONArray.get(i11));
                i11++;
            }
        }
        return objNewInstance;
    }

    /* renamed from: c */
    public static AbstractCollection m71796c(JSONObject jSONObject, Field field, String str, Class cls) throws JSONException {
        Class cls2;
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        AbstractCollection hashSet = cls == Set.class ? new HashSet() : cls == LinkedList.class ? new LinkedList() : cls == LinkedHashSet.class ? new LinkedHashSet() : new ArrayList();
        Type genericType = field.getGenericType();
        if (genericType instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
            if (actualTypeArguments.length != 1) {
                throw new IllegalArgumentException();
            }
            cls2 = (Class) actualTypeArguments[0];
        } else {
            cls2 = null;
        }
        if (cls2 == null) {
            throw new IllegalArgumentException();
        }
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            if (cls2.isEnum()) {
                hashSet.add(m71802i(jSONArray.getString(i11), cls2));
            } else if (m71800g(cls2)) {
                hashSet.add(m71803j(jSONArray.getJSONObject(i11), cls2));
            } else {
                hashSet.add(jSONArray.get(i11));
            }
        }
        return hashSet;
    }

    /* renamed from: d */
    public static HashMap m71797d(JSONObject jSONObject, Class cls) {
        try {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            if (m71800g(cls)) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, m71803j((JSONObject) jSONObject.get(next), cls));
                }
            } else {
                while (itKeys.hasNext()) {
                    String next2 = itKeys.next();
                    map.put(next2, jSONObject.get(next2));
                }
            }
            return map;
        } catch (Throwable th2) {
            jSONObject.toString();
            throw new JsonParseException(th2);
        }
    }

    /* renamed from: e */
    public static HashMap m71798e(JSONObject jSONObject, Field field) throws JSONException {
        Class cls;
        Class cls2;
        InterfaceC21237b interfaceC21237b;
        JSONObject jSONObject2 = jSONObject.getJSONObject((!field.isAnnotationPresent(InterfaceC21237b.class) || (interfaceC21237b = (InterfaceC21237b) field.getAnnotation(InterfaceC21237b.class)) == null || interfaceC21237b.value() == null) ? field.getName() : interfaceC21237b.value());
        HashMap map = new HashMap();
        Type genericType = field.getGenericType();
        if (genericType instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
            if (actualTypeArguments.length != 2) {
                throw new IllegalArgumentException();
            }
            cls = (Class) actualTypeArguments[0];
            cls2 = (Class) actualTypeArguments[1];
        } else {
            cls = null;
            cls2 = null;
        }
        if (cls == null || cls2 == null) {
            throw new IllegalArgumentException();
        }
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (cls2.isEnum()) {
                map.put(next, m71802i(jSONObject2.getString(next), cls2));
            } else if (m71800g(cls2)) {
                map.put(next, m71803j(jSONObject2.getJSONObject(next), cls2));
            } else if (cls2 == Object.class) {
                map.put(next, jSONObject2.get(next));
            } else {
                map.put(next, jSONObject2.getString(next));
            }
        }
        return map;
    }

    /* renamed from: f */
    public static JSONArray m71799f(Object obj) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i11 = 0; i11 < Array.getLength(obj); i11++) {
                Object obj2 = Array.get(obj, i11);
                if (m71809p(obj2)) {
                    jSONArray.put(m71808o(obj2));
                } else {
                    jSONArray.put(obj2);
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            obj.toString();
            throw new JsonParseException(th2);
        }
    }

    /* renamed from: g */
    public static boolean m71800g(Class cls) {
        if (cls != null && !cls.isPrimitive() && !cls.isEnum() && !cls.isArray() && cls != String.class && cls != Map.class && cls != List.class && cls != Set.class) {
            if (f66823a.containsKey(cls)) {
                return true;
            }
            for (Class superclass = cls; superclass.getSuperclass() != null; superclass = superclass.getSuperclass()) {
                for (Class<?> cls2 : superclass.getInterfaces()) {
                    if (cls2 == Gsonable.class) {
                        f66823a.put(cls, Boolean.TRUE);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m71801h(Class cls, Class cls2) {
        if (cls == cls2) {
            return true;
        }
        if (!cls2.isInterface()) {
            return cls.isAssignableFrom(cls2);
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && m71801h(superclass, cls2)) {
            return true;
        }
        for (Class<?> cls3 : cls.getInterfaces()) {
            if (m71801h(cls3, cls2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public static Enum m71802i(String str, Class cls) throws SecurityException {
        if (str != null) {
            Field[] fields = cls.getFields();
            int length = fields.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    Field field = fields[i11];
                    if (field.isAnnotationPresent(InterfaceC21237b.class) && TextUtils.equals(((InterfaceC21237b) field.getAnnotation(InterfaceC21237b.class)).value(), str)) {
                        str = field.getName();
                        break;
                    }
                    i11++;
                }
            }
            try {
                return Enum.valueOf(cls, str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    /* renamed from: j */
    public static Object m71803j(JSONObject jSONObject, Class cls) {
        InterfaceC21237b interfaceC21237b;
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(null);
            LinkedList<Field> linkedList = new LinkedList();
            while (cls.getSuperclass() != null) {
                for (Field field : cls.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers())) {
                        linkedList.add(field);
                    }
                }
                cls = cls.getSuperclass();
            }
            for (Field field2 : linkedList) {
                String name = (!field2.isAnnotationPresent(InterfaceC21237b.class) || (interfaceC21237b = (InterfaceC21237b) field2.getAnnotation(InterfaceC21237b.class)) == null || interfaceC21237b.value() == null) ? field2.getName() : interfaceC21237b.value();
                if (jSONObject.has(name)) {
                    field2.setAccessible(true);
                    Class<?> type = field2.getType();
                    if (type == String.class) {
                        field2.set(objNewInstance, jSONObject.get(name));
                    } else if (type == Integer.TYPE || type == Integer.class) {
                        field2.set(objNewInstance, Integer.valueOf(jSONObject.getInt(name)));
                    } else if (type == Long.TYPE || type == Long.class) {
                        field2.set(objNewInstance, Long.valueOf(jSONObject.getLong(name)));
                    } else if (type == Double.TYPE || type == Double.class) {
                        field2.set(objNewInstance, Long.valueOf(jSONObject.getLong(name)));
                    } else if (type.isArray()) {
                        field2.set(objNewInstance, m71795b(jSONObject.getJSONArray(name), type));
                    } else if (m71801h(type, Map.class)) {
                        field2.set(objNewInstance, m71798e(jSONObject, field2));
                    } else if (m71801h(type, Set.class) || m71801h(type, List.class)) {
                        field2.set(objNewInstance, m71796c(jSONObject, field2, name, type));
                    } else if (m71800g(type)) {
                        field2.set(objNewInstance, m71803j(jSONObject.getJSONObject(name), type));
                    } else if (type.isEnum()) {
                        field2.set(objNewInstance, m71802i(jSONObject.getString(name), type));
                    } else {
                        field2.set(objNewInstance, jSONObject.isNull(name) ? null : jSONObject.get(name));
                    }
                }
            }
            return objNewInstance;
        } catch (Throwable th2) {
            jSONObject.toString();
            throw new JsonParseException(th2);
        }
    }

    /* renamed from: k */
    public static JSONArray m71804k(Object obj) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (Object obj2 : (Collection) obj) {
                if (m71809p(obj2)) {
                    jSONArray.put(m71808o(obj2));
                } else {
                    jSONArray.put(obj2);
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            obj.toString();
            throw new JsonParseException(th2);
        }
    }

    /* renamed from: l */
    public static List m71805l(String str, Class cls) {
        JsonParseException jsonParseException;
        try {
            try {
                return Arrays.asList((Object[]) m71795b(new JSONArray(str), cls));
            } finally {
            }
        } catch (JSONException e11) {
            throw new JsonParseException(e11);
        }
    }

    /* renamed from: m */
    public static JSONObject m71806m(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            Map map = (Map) obj;
            for (Object obj2 : map.keySet()) {
                String str = (String) obj2;
                Object obj3 = map.get(obj2);
                if (m71809p(obj3)) {
                    jSONObject.put(str, m71808o(obj3));
                } else if ((obj3 instanceof List) || (obj3 instanceof Set)) {
                    jSONObject.put(str, m71804k(obj3));
                } else if (obj3 instanceof Map) {
                    jSONObject.put(str, m71806m(obj3));
                } else {
                    jSONObject.put(str, obj3);
                }
            }
            return jSONObject;
        } catch (Throwable th2) {
            obj.toString();
            throw new JsonParseException(th2);
        }
    }

    /* renamed from: n */
    public static HashMap m71807n(String str, Class cls) {
        try {
            return m71797d(new JSONObject(str), cls);
        } catch (JSONException e11) {
            throw new JsonParseException(e11);
        }
    }

    /* renamed from: o */
    public static JSONObject m71808o(Object obj) {
        InterfaceC21237b interfaceC21237b;
        try {
            JSONObject jSONObject = new JSONObject();
            ArrayList arrayList = new ArrayList();
            for (Class<?> superclass = obj.getClass(); superclass.getSuperclass() != null; superclass = superclass.getSuperclass()) {
                arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Field field = (Field) it.next();
                if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers())) {
                    String name = (!field.isAnnotationPresent(InterfaceC21237b.class) || (interfaceC21237b = (InterfaceC21237b) field.getAnnotation(InterfaceC21237b.class)) == null || interfaceC21237b.value() == null) ? field.getName() : interfaceC21237b.value();
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        Class<?> type = field.getType();
                        if (type.isArray()) {
                            jSONObject.put(name, m71799f(obj2));
                        } else if (m71801h(type, Set.class) || m71801h(type, List.class)) {
                            jSONObject.put(name, m71804k(obj2));
                        } else if (m71801h(type, Map.class)) {
                            jSONObject.put(name, m71806m(obj2));
                        } else if (m71800g(type)) {
                            jSONObject.put(name, m71808o(obj2));
                        } else {
                            jSONObject.put(name, obj2);
                        }
                    }
                }
            }
            return jSONObject;
        } catch (Throwable th2) {
            obj.toString();
            throw new JsonParseException(th2);
        }
    }

    /* renamed from: p */
    public static boolean m71809p(Object obj) {
        if (obj == null || (obj instanceof Map) || (obj instanceof List) || (obj instanceof Set) || (obj instanceof String)) {
            return false;
        }
        return m71800g(obj.getClass());
    }

    /* renamed from: q */
    public static String m71810q(Object obj) {
        if (m71809p(obj)) {
            return m71808o(obj).toString();
        }
        if (obj.getClass().isArray()) {
            return m71799f(obj).toString();
        }
        if (obj instanceof Map) {
            return m71806m(obj).toString();
        }
        if ((obj instanceof List) || (obj instanceof Set)) {
            return m71804k(obj).toString();
        }
        throw new IllegalArgumentException("Type serialization is not supported");
    }
}
