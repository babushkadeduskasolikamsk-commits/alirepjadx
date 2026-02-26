package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12363c;
import com.google.gson.InterfaceC12450p;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.AbstractC12436g;
import com.google.gson.internal.AbstractC12437h;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C12381b;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.InterfaceC12434e;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n50.AbstractC19390a;

/* loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements InterfaceC12450p {

    /* renamed from: a */
    public final C12381b f37260a;

    /* renamed from: b */
    public final InterfaceC12363c f37261b;

    /* renamed from: c */
    public final Excluder f37262c;

    /* renamed from: d */
    public final JsonAdapterAnnotationTypeAdapterFactory f37263d;

    /* renamed from: e */
    public final List f37264e;

    public static abstract class Adapter<T, A> extends TypeAdapter {

        /* renamed from: a */
        public final Map f37265a;

        public Adapter(Map map) {
            this.f37265a = map;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: c */
        public Object mo21166c(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Object objMo44727f = mo44727f();
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    AbstractC12391b abstractC12391b = (AbstractC12391b) this.f37265a.get(jsonReader.nextName());
                    if (abstractC12391b == null || !abstractC12391b.f37284e) {
                        jsonReader.skipValue();
                    } else {
                        mo44729h(objMo44727f, jsonReader, abstractC12391b);
                    }
                }
                jsonReader.endObject();
                return mo44728g(objMo44727f);
            } catch (IllegalAccessException e11) {
                throw AbstractC19390a.m62133e(e11);
            } catch (IllegalStateException e12) {
                throw new JsonSyntaxException(e12);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: e */
        public void mo21167e(JsonWriter jsonWriter, Object obj) throws IOException {
            if (obj == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                Iterator it = this.f37265a.values().iterator();
                while (it.hasNext()) {
                    ((AbstractC12391b) it.next()).mo44736c(jsonWriter, obj);
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException e11) {
                throw AbstractC19390a.m62133e(e11);
            }
        }

        /* renamed from: f */
        public abstract Object mo44727f();

        /* renamed from: g */
        public abstract Object mo44728g(Object obj);

        /* renamed from: h */
        public abstract void mo44729h(Object obj, JsonReader jsonReader, AbstractC12391b abstractC12391b);
    }

    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {

        /* renamed from: b */
        public final InterfaceC12434e f37266b;

        public FieldReflectionAdapter(InterfaceC12434e interfaceC12434e, Map map) {
            super(map);
            this.f37266b = interfaceC12434e;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: f */
        public Object mo44727f() {
            return this.f37266b.mo44695a();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: g */
        public Object mo44728g(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: h */
        public void mo44729h(Object obj, JsonReader jsonReader, AbstractC12391b abstractC12391b) {
            abstractC12391b.mo44735b(jsonReader, obj);
        }
    }

    /* loaded from: classes5.dex */
    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {

        /* renamed from: e */
        public static final Map f37267e = m44730k();

        /* renamed from: b */
        public final Constructor f37268b;

        /* renamed from: c */
        public final Object[] f37269c;

        /* renamed from: d */
        public final Map f37270d;

        public RecordAdapter(Class cls, Map map, boolean z11) throws SecurityException {
            super(map);
            this.f37270d = new HashMap();
            Constructor constructorM62137i = AbstractC19390a.m62137i(cls);
            this.f37268b = constructorM62137i;
            if (z11) {
                ReflectiveTypeAdapterFactory.m44722b(null, constructorM62137i);
            } else {
                AbstractC19390a.m62140l(constructorM62137i);
            }
            String[] strArrM62138j = AbstractC19390a.m62138j(cls);
            for (int i11 = 0; i11 < strArrM62138j.length; i11++) {
                this.f37270d.put(strArrM62138j[i11], Integer.valueOf(i11));
            }
            Class<?>[] parameterTypes = this.f37268b.getParameterTypes();
            this.f37269c = new Object[parameterTypes.length];
            for (int i12 = 0; i12 < parameterTypes.length; i12++) {
                this.f37269c[i12] = f37267e.get(parameterTypes[i12]);
            }
        }

        /* renamed from: k */
        public static Map m44730k() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object[] mo44727f() {
            return (Object[]) this.f37269c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Object mo44728g(Object[] objArr) {
            try {
                return this.f37268b.newInstance(objArr);
            } catch (IllegalAccessException e11) {
                throw AbstractC19390a.m62133e(e11);
            } catch (IllegalArgumentException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC19390a.m62131c(this.f37268b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e13) {
                e = e13;
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC19390a.m62131c(this.f37268b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e14) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC19390a.m62131c(this.f37268b) + "' with args " + Arrays.toString(objArr), e14.getCause());
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo44729h(Object[] objArr, JsonReader jsonReader, AbstractC12391b abstractC12391b) {
            Integer num = (Integer) this.f37270d.get(abstractC12391b.f37282c);
            if (num != null) {
                abstractC12391b.mo44734a(jsonReader, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + AbstractC19390a.m62131c(this.f37268b) + "' for field with name '" + abstractC12391b.f37282c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$a */
    public class C12390a extends AbstractC12391b {

        /* renamed from: f */
        public final /* synthetic */ boolean f37271f;

        /* renamed from: g */
        public final /* synthetic */ Method f37272g;

        /* renamed from: h */
        public final /* synthetic */ boolean f37273h;

        /* renamed from: i */
        public final /* synthetic */ TypeAdapter f37274i;

        /* renamed from: j */
        public final /* synthetic */ Gson f37275j;

        /* renamed from: k */
        public final /* synthetic */ TypeToken f37276k;

        /* renamed from: l */
        public final /* synthetic */ boolean f37277l;

        /* renamed from: m */
        public final /* synthetic */ boolean f37278m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12390a(String str, Field field, boolean z11, boolean z12, boolean z13, Method method, boolean z14, TypeAdapter typeAdapter, Gson gson, TypeToken typeToken, boolean z15, boolean z16) {
            super(str, field, z11, z12);
            this.f37271f = z13;
            this.f37272g = method;
            this.f37273h = z14;
            this.f37274i = typeAdapter;
            this.f37275j = gson;
            this.f37276k = typeToken;
            this.f37277l = z15;
            this.f37278m = z16;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC12391b
        /* renamed from: a */
        public void mo44734a(JsonReader jsonReader, int i11, Object[] objArr) {
            Object objMo21166c = this.f37274i.mo21166c(jsonReader);
            if (objMo21166c != null || !this.f37277l) {
                objArr[i11] = objMo21166c;
                return;
            }
            throw new JsonParseException("null is not allowed as value for record component '" + this.f37282c + "' of primitive type; at path " + jsonReader.getPath());
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC12391b
        /* renamed from: b */
        public void mo44735b(JsonReader jsonReader, Object obj) throws IllegalAccessException, IllegalArgumentException {
            Object objMo21166c = this.f37274i.mo21166c(jsonReader);
            if (objMo21166c == null && this.f37277l) {
                return;
            }
            if (this.f37271f) {
                ReflectiveTypeAdapterFactory.m44722b(obj, this.f37281b);
            } else if (this.f37278m) {
                throw new JsonIOException("Cannot set value of 'static final' " + AbstractC19390a.m62135g(this.f37281b, false));
            }
            this.f37281b.set(obj, objMo21166c);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC12391b
        /* renamed from: c */
        public void mo44736c(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            Object objInvoke;
            if (this.f37283d) {
                if (this.f37271f) {
                    Method method = this.f37272g;
                    if (method == null) {
                        ReflectiveTypeAdapterFactory.m44722b(obj, this.f37281b);
                    } else {
                        ReflectiveTypeAdapterFactory.m44722b(obj, method);
                    }
                }
                Method method2 = this.f37272g;
                if (method2 != null) {
                    try {
                        objInvoke = method2.invoke(obj, null);
                    } catch (InvocationTargetException e11) {
                        throw new JsonIOException("Accessor " + AbstractC19390a.m62135g(this.f37272g, false) + " threw exception", e11.getCause());
                    }
                } else {
                    objInvoke = this.f37281b.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                jsonWriter.name(this.f37280a);
                (this.f37273h ? this.f37274i : new TypeAdapterRuntimeTypeWrapper(this.f37275j, this.f37274i, this.f37276k.m44864e())).mo21167e(jsonWriter, objInvoke);
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$b */
    public static abstract class AbstractC12391b {

        /* renamed from: a */
        public final String f37280a;

        /* renamed from: b */
        public final Field f37281b;

        /* renamed from: c */
        public final String f37282c;

        /* renamed from: d */
        public final boolean f37283d;

        /* renamed from: e */
        public final boolean f37284e;

        public AbstractC12391b(String str, Field field, boolean z11, boolean z12) {
            this.f37280a = str;
            this.f37281b = field;
            this.f37282c = field.getName();
            this.f37283d = z11;
            this.f37284e = z12;
        }

        /* renamed from: a */
        public abstract void mo44734a(JsonReader jsonReader, int i11, Object[] objArr);

        /* renamed from: b */
        public abstract void mo44735b(JsonReader jsonReader, Object obj);

        /* renamed from: c */
        public abstract void mo44736c(JsonWriter jsonWriter, Object obj);
    }

    public ReflectiveTypeAdapterFactory(C12381b c12381b, InterfaceC12363c interfaceC12363c, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.f37260a = c12381b;
        this.f37261b = interfaceC12363c;
        this.f37262c = excluder;
        this.f37263d = jsonAdapterAnnotationTypeAdapterFactory;
        this.f37264e = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m44722b(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (AbstractC12437h.m44827a(accessibleObject, obj)) {
            return;
        }
        throw new JsonIOException(AbstractC19390a.m62135g(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
        Class clsM44863d = typeToken.m44863d();
        if (!Object.class.isAssignableFrom(clsM44863d)) {
            return null;
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultM44828b = AbstractC12437h.m44828b(this.f37264e, clsM44863d);
        if (reflectionAccessFilter$FilterResultM44828b != ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
            boolean z11 = reflectionAccessFilter$FilterResultM44828b == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE;
            return AbstractC19390a.m62139k(clsM44863d) ? new RecordAdapter(clsM44863d, m44724e(gson, typeToken, clsM44863d, z11, true), z11) : new FieldReflectionAdapter(this.f37260a.m44693b(typeToken), m44724e(gson, typeToken, clsM44863d, z11, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsM44863d + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* renamed from: d */
    public final AbstractC12391b m44723d(Gson gson, Field field, Method method, String str, TypeToken typeToken, boolean z11, boolean z12, boolean z13) {
        boolean zM44825a = AbstractC12436g.m44825a(typeToken.m44863d());
        int modifiers = field.getModifiers();
        boolean z14 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        TypeAdapter typeAdapterM44708a = jsonAdapter != null ? this.f37263d.m44708a(this.f37260a, gson, typeToken, jsonAdapter) : null;
        boolean z15 = typeAdapterM44708a != null;
        if (typeAdapterM44708a == null) {
            typeAdapterM44708a = gson.m44587p(typeToken);
        }
        return new C12390a(str, field, z11, z12, z13, method, z15, typeAdapterM44708a, gson, typeToken, zM44825a, z14);
    }

    /* renamed from: e */
    public final Map m44724e(Gson gson, TypeToken typeToken, Class cls, boolean z11, boolean z12) throws SecurityException {
        boolean z13;
        int i11;
        Method method;
        TypeToken typeToken2;
        int i12;
        int i13;
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        Class cls2 = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls2.isInterface()) {
            TypeToken typeTokenM44861b = typeToken;
            boolean z14 = z11;
            Class clsM44863d = cls2;
            while (clsM44863d != Object.class) {
                Field[] declaredFields = clsM44863d.getDeclaredFields();
                boolean z15 = true;
                boolean z16 = false;
                if (clsM44863d != cls2 && declaredFields.length > 0) {
                    ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultM44828b = AbstractC12437h.m44828b(reflectiveTypeAdapterFactory.f37264e, clsM44863d);
                    if (reflectionAccessFilter$FilterResultM44828b == ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
                        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsM44863d + " (supertype of " + cls2 + "). Register a TypeAdapter for this type or adjust the access filter.");
                    }
                    z14 = reflectionAccessFilter$FilterResultM44828b == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE;
                }
                boolean z17 = z14;
                int length = declaredFields.length;
                int i14 = 0;
                while (i14 < length) {
                    int i15 = i14;
                    Field field = declaredFields[i15];
                    boolean zM44726g = reflectiveTypeAdapterFactory.m44726g(field, z15);
                    boolean zM44726g2 = reflectiveTypeAdapterFactory.m44726g(field, z16);
                    if (zM44726g || zM44726g2) {
                        if (!z12) {
                            z13 = zM44726g2;
                            i11 = i15;
                            method = null;
                        } else if (Modifier.isStatic(field.getModifiers())) {
                            i11 = i15;
                            method = null;
                            z13 = false;
                        } else {
                            Method methodM62136h = AbstractC19390a.m62136h(clsM44863d, field);
                            if (!z17) {
                                AbstractC19390a.m62140l(methodM62136h);
                            }
                            if (methodM62136h.getAnnotation(SerializedName.class) != null && field.getAnnotation(SerializedName.class) == null) {
                                throw new JsonIOException("@SerializedName on " + AbstractC19390a.m62135g(methodM62136h, z16) + " is not supported");
                            }
                            i11 = i15;
                            method = methodM62136h;
                            z13 = zM44726g2;
                        }
                        if (!z17 && method == null) {
                            AbstractC19390a.m62140l(field);
                        }
                        Type typeM44663o = C$Gson$Types.m44663o(typeTokenM44861b.m44864e(), clsM44863d, field.getGenericType());
                        List listM44725f = reflectiveTypeAdapterFactory.m44725f(field);
                        int size = listM44725f.size();
                        typeToken2 = typeTokenM44861b;
                        AbstractC12391b abstractC12391b = null;
                        int i16 = 0;
                        while (i16 < size) {
                            String str = (String) listM44725f.get(i16);
                            if (i16 != 0) {
                                zM44726g = false;
                            }
                            int i17 = i11;
                            List list = listM44725f;
                            boolean z18 = zM44726g;
                            int i18 = length;
                            AbstractC12391b abstractC12391b2 = (AbstractC12391b) linkedHashMap.put(str, reflectiveTypeAdapterFactory.m44723d(gson, field, method, str, TypeToken.m44861b(typeM44663o), z18, z13, z17));
                            if (abstractC12391b == null) {
                                abstractC12391b = abstractC12391b2;
                            }
                            i16++;
                            reflectiveTypeAdapterFactory = this;
                            zM44726g = z18;
                            length = i18;
                            i11 = i17;
                            listM44725f = list;
                        }
                        i12 = length;
                        i13 = i11;
                        if (abstractC12391b != null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + abstractC12391b.f37280a + "'; conflict is caused by fields " + AbstractC19390a.m62134f(abstractC12391b.f37281b) + " and " + AbstractC19390a.m62134f(field));
                        }
                    } else {
                        i12 = length;
                        i13 = i15;
                        typeToken2 = typeTokenM44861b;
                    }
                    i14 = i13 + 1;
                    reflectiveTypeAdapterFactory = this;
                    typeTokenM44861b = typeToken2;
                    length = i12;
                    z15 = true;
                    z16 = false;
                }
                typeTokenM44861b = TypeToken.m44861b(C$Gson$Types.m44663o(typeTokenM44861b.m44864e(), clsM44863d, clsM44863d.getGenericSuperclass()));
                clsM44863d = typeTokenM44861b.m44863d();
                reflectiveTypeAdapterFactory = this;
                cls2 = cls;
                z14 = z17;
            }
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public final List m44725f(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.f37261b.translateName(field));
        }
        String strValue = serializedName.value();
        String[] strArrAlternate = serializedName.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    /* renamed from: g */
    public final boolean m44726g(Field field, boolean z11) {
        return (this.f37262c.m44670d(field.getType(), z11) || this.f37262c.m44673h(field, z11)) ? false : true;
    }
}
