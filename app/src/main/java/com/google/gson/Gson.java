package com.google.gson;

import com.google.gson.internal.AbstractC12436g;
import com.google.gson.internal.AbstractC12438i;
import com.google.gson.internal.C12381b;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.C12430a;
import com.google.gson.internal.bind.C12431b;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SerializationDelegatingTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.AbstractC12443a;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Gson {

    /* renamed from: A */
    public static final InterfaceC12363c f37109A = FieldNamingPolicy.IDENTITY;

    /* renamed from: B */
    public static final InterfaceC12449o f37110B = ToNumberPolicy.DOUBLE;

    /* renamed from: C */
    public static final InterfaceC12449o f37111C = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    /* renamed from: z */
    public static final String f37112z = null;

    /* renamed from: a */
    public final ThreadLocal f37113a;

    /* renamed from: b */
    public final ConcurrentMap f37114b;

    /* renamed from: c */
    public final C12381b f37115c;

    /* renamed from: d */
    public final JsonAdapterAnnotationTypeAdapterFactory f37116d;

    /* renamed from: e */
    public final List f37117e;

    /* renamed from: f */
    public final Excluder f37118f;

    /* renamed from: g */
    public final InterfaceC12363c f37119g;

    /* renamed from: h */
    public final Map f37120h;

    /* renamed from: i */
    public final boolean f37121i;

    /* renamed from: j */
    public final boolean f37122j;

    /* renamed from: k */
    public final boolean f37123k;

    /* renamed from: l */
    public final boolean f37124l;

    /* renamed from: m */
    public final boolean f37125m;

    /* renamed from: n */
    public final boolean f37126n;

    /* renamed from: o */
    public final boolean f37127o;

    /* renamed from: p */
    public final boolean f37128p;

    /* renamed from: q */
    public final String f37129q;

    /* renamed from: r */
    public final int f37130r;

    /* renamed from: s */
    public final int f37131s;

    /* renamed from: t */
    public final LongSerializationPolicy f37132t;

    /* renamed from: u */
    public final List f37133u;

    /* renamed from: v */
    public final List f37134v;

    /* renamed from: w */
    public final InterfaceC12449o f37135w;

    /* renamed from: x */
    public final InterfaceC12449o f37136x;

    /* renamed from: y */
    public final List f37137y;

    public static class FutureTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

        /* renamed from: a */
        public TypeAdapter f37142a = null;

        /* renamed from: g */
        private TypeAdapter m44607g() {
            TypeAdapter typeAdapter = this.f37142a;
            if (typeAdapter != null) {
                return typeAdapter;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: c */
        public Object mo21166c(JsonReader jsonReader) {
            return m44607g().mo21166c(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: e */
        public void mo21167e(JsonWriter jsonWriter, Object obj) {
            m44607g().mo21167e(jsonWriter, obj);
        }

        @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
        /* renamed from: f */
        public TypeAdapter mo44608f() {
            return m44607g();
        }

        /* renamed from: h */
        public void m44609h(TypeAdapter typeAdapter) {
            if (this.f37142a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f37142a = typeAdapter;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Gson() {
        Excluder excluder = Excluder.f37180g;
        InterfaceC12363c interfaceC12363c = f37109A;
        Map map = Collections.EMPTY_MAP;
        LongSerializationPolicy longSerializationPolicy = LongSerializationPolicy.DEFAULT;
        String str = f37112z;
        List list = Collections.EMPTY_LIST;
        this(excluder, interfaceC12363c, map, false, false, false, true, false, false, false, true, longSerializationPolicy, str, 2, 2, list, list, list, f37110B, f37111C, list);
    }

    /* renamed from: a */
    public static void m44567a(Object obj, JsonReader jsonReader) {
        if (obj != null) {
            try {
                if (jsonReader.peek() == JsonToken.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e11) {
                throw new JsonSyntaxException(e11);
            } catch (IOException e12) {
                throw new JsonIOException(e12);
            }
        }
    }

    /* renamed from: b */
    public static TypeAdapter m44568b(final TypeAdapter typeAdapter) {
        return new TypeAdapter() { // from class: com.google.gson.Gson.4
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public AtomicLong mo21166c(JsonReader jsonReader) {
                return new AtomicLong(((Number) typeAdapter.mo21166c(jsonReader)).longValue());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, AtomicLong atomicLong) {
                typeAdapter.mo21167e(jsonWriter, Long.valueOf(atomicLong.get()));
            }
        }.m44611b();
    }

    /* renamed from: c */
    public static TypeAdapter m44569c(final TypeAdapter typeAdapter) {
        return new TypeAdapter() { // from class: com.google.gson.Gson.5
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public AtomicLongArray mo21166c(JsonReader jsonReader) throws IOException {
                ArrayList arrayList = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) typeAdapter.mo21166c(jsonReader)).longValue()));
                }
                jsonReader.endArray();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    atomicLongArray.set(i11, ((Long) arrayList.get(i11)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, AtomicLongArray atomicLongArray) throws IOException {
                jsonWriter.beginArray();
                int length = atomicLongArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    typeAdapter.mo21167e(jsonWriter, Long.valueOf(atomicLongArray.get(i11)));
                }
                jsonWriter.endArray();
            }
        }.m44611b();
    }

    /* renamed from: d */
    public static void m44570d(double d11) {
        if (Double.isNaN(d11) || Double.isInfinite(d11)) {
            throw new IllegalArgumentException(d11 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: s */
    public static TypeAdapter m44571s(LongSerializationPolicy longSerializationPolicy) {
        return longSerializationPolicy == LongSerializationPolicy.DEFAULT ? TypeAdapters.f37345t : new TypeAdapter() { // from class: com.google.gson.Gson.3
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Number mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return Long.valueOf(jsonReader.nextLong());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.value(number.toString());
                }
            }
        };
    }

    /* renamed from: A */
    public void m44572A(Object obj, Type type, JsonWriter jsonWriter) {
        TypeAdapter typeAdapterM44587p = m44587p(TypeToken.m44861b(type));
        boolean zIsLenient = jsonWriter.isLenient();
        jsonWriter.setLenient(true);
        boolean zIsHtmlSafe = jsonWriter.isHtmlSafe();
        jsonWriter.setHtmlSafe(this.f37124l);
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(this.f37121i);
        try {
            try {
                typeAdapterM44587p.mo21167e(jsonWriter, obj);
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            } catch (AssertionError e12) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e12.getMessage(), e12);
            }
        } finally {
            jsonWriter.setLenient(zIsLenient);
            jsonWriter.setHtmlSafe(zIsHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    /* renamed from: B */
    public void m44573B(Object obj, Type type, Appendable appendable) {
        try {
            m44572A(obj, type, m44591u(AbstractC12438i.m44832c(appendable)));
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    /* renamed from: C */
    public AbstractC12373i m44574C(Object obj) {
        return obj == null ? C12444j.f37409a : m44575D(obj, obj.getClass());
    }

    /* renamed from: D */
    public AbstractC12373i m44575D(Object obj, Type type) {
        C12431b c12431b = new C12431b();
        m44572A(obj, type, c12431b);
        return c12431b.m44814a();
    }

    /* renamed from: e */
    public final TypeAdapter m44576e(boolean z11) {
        return z11 ? TypeAdapters.f37347v : new TypeAdapter() { // from class: com.google.gson.Gson.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Double mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return Double.valueOf(jsonReader.nextDouble());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.nullValue();
                    return;
                }
                double dDoubleValue = number.doubleValue();
                Gson.m44570d(dDoubleValue);
                jsonWriter.value(dDoubleValue);
            }
        };
    }

    /* renamed from: f */
    public final TypeAdapter m44577f(boolean z11) {
        return z11 ? TypeAdapters.f37346u : new TypeAdapter() { // from class: com.google.gson.Gson.2
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Float mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return Float.valueOf((float) jsonReader.nextDouble());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.nullValue();
                    return;
                }
                float fFloatValue = number.floatValue();
                Gson.m44570d(fFloatValue);
                if (!(number instanceof Float)) {
                    number = Float.valueOf(fFloatValue);
                }
                jsonWriter.value(number);
            }
        };
    }

    /* renamed from: g */
    public Object m44578g(AbstractC12373i abstractC12373i, TypeToken typeToken) {
        if (abstractC12373i == null) {
            return null;
        }
        return m44581j(new C12430a(abstractC12373i), typeToken);
    }

    /* renamed from: h */
    public Object m44579h(AbstractC12373i abstractC12373i, Class cls) {
        return AbstractC12436g.m44826b(cls).cast(m44578g(abstractC12373i, TypeToken.m44860a(cls)));
    }

    /* renamed from: i */
    public Object m44580i(AbstractC12373i abstractC12373i, Type type) {
        return m44578g(abstractC12373i, TypeToken.m44861b(type));
    }

    /* renamed from: j */
    public Object m44581j(JsonReader jsonReader, TypeToken typeToken) {
        boolean zIsLenient = jsonReader.isLenient();
        boolean z11 = true;
        jsonReader.setLenient(true);
        try {
            try {
                try {
                    jsonReader.peek();
                    z11 = false;
                    return m44587p(typeToken).mo21166c(jsonReader);
                } catch (EOFException e11) {
                    if (!z11) {
                        throw new JsonSyntaxException(e11);
                    }
                    jsonReader.setLenient(zIsLenient);
                    return null;
                } catch (IOException e12) {
                    throw new JsonSyntaxException(e12);
                }
            } catch (AssertionError e13) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e13.getMessage(), e13);
            } catch (IllegalStateException e14) {
                throw new JsonSyntaxException(e14);
            }
        } finally {
            jsonReader.setLenient(zIsLenient);
        }
    }

    /* renamed from: k */
    public Object m44582k(Reader reader, TypeToken typeToken) {
        JsonReader jsonReaderM44590t = m44590t(reader);
        Object objM44581j = m44581j(jsonReaderM44590t, typeToken);
        m44567a(objM44581j, jsonReaderM44590t);
        return objM44581j;
    }

    /* renamed from: l */
    public Object m44583l(Reader reader, Type type) {
        return m44582k(reader, TypeToken.m44861b(type));
    }

    /* renamed from: m */
    public Object m44584m(String str, TypeToken typeToken) {
        if (str == null) {
            return null;
        }
        return m44582k(new StringReader(str), typeToken);
    }

    /* renamed from: n */
    public Object m44585n(String str, Class cls) {
        return AbstractC12436g.m44826b(cls).cast(m44584m(str, TypeToken.m44860a(cls)));
    }

    /* renamed from: o */
    public Object m44586o(String str, Type type) {
        return m44584m(str, TypeToken.m44861b(type));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2.m44609h(r4);
        r0.put(r7, r4);
     */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.gson.TypeAdapter m44587p(com.google.gson.reflect.TypeToken r7) {
        /*
            r6 = this;
            java.lang.String r0 = "type must not be null"
            p315j$.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap r0 = r6.f37114b
            java.lang.Object r0 = r0.get(r7)
            com.google.gson.TypeAdapter r0 = (com.google.gson.TypeAdapter) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.ThreadLocal r0 = r6.f37113a
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ThreadLocal r1 = r6.f37113a
            r1.set(r0)
            r1 = 1
            goto L30
        L26:
            java.lang.Object r1 = r0.get(r7)
            com.google.gson.TypeAdapter r1 = (com.google.gson.TypeAdapter) r1
            if (r1 == 0) goto L2f
            return r1
        L2f:
            r1 = 0
        L30:
            com.google.gson.Gson$FutureTypeAdapter r2 = new com.google.gson.Gson$FutureTypeAdapter     // Catch: java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L58
            java.util.List r3 = r6.f37117e     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L58
            r4 = 0
        L3f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L58
            com.google.gson.p r4 = (com.google.gson.InterfaceC12450p) r4     // Catch: java.lang.Throwable -> L58
            com.google.gson.TypeAdapter r4 = r4.mo21165c(r6, r7)     // Catch: java.lang.Throwable -> L58
            if (r4 == 0) goto L3f
            r2.m44609h(r4)     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r7 = move-exception
            goto L82
        L5a:
            if (r1 == 0) goto L61
            java.lang.ThreadLocal r2 = r6.f37113a
            r2.remove()
        L61:
            if (r4 == 0) goto L6b
            if (r1 == 0) goto L6a
            java.util.concurrent.ConcurrentMap r7 = r6.f37114b
            r7.putAll(r0)
        L6a:
            return r4
        L6b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "GSON (2.10.1) cannot handle "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        L82:
            if (r1 == 0) goto L89
            java.lang.ThreadLocal r0 = r6.f37113a
            r0.remove()
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.Gson.m44587p(com.google.gson.reflect.TypeToken):com.google.gson.TypeAdapter");
    }

    /* renamed from: q */
    public TypeAdapter m44588q(Class cls) {
        return m44587p(TypeToken.m44860a(cls));
    }

    /* renamed from: r */
    public TypeAdapter m44589r(InterfaceC12450p interfaceC12450p, TypeToken typeToken) {
        if (!this.f37117e.contains(interfaceC12450p)) {
            interfaceC12450p = this.f37116d;
        }
        boolean z11 = false;
        for (InterfaceC12450p interfaceC12450p2 : this.f37117e) {
            if (z11) {
                TypeAdapter typeAdapterMo21165c = interfaceC12450p2.mo21165c(this, typeToken);
                if (typeAdapterMo21165c != null) {
                    return typeAdapterMo21165c;
                }
            } else if (interfaceC12450p2 == interfaceC12450p) {
                z11 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
    }

    /* renamed from: t */
    public JsonReader m44590t(Reader reader) {
        JsonReader jsonReader = new JsonReader(reader);
        jsonReader.setLenient(this.f37126n);
        return jsonReader;
    }

    public String toString() {
        return "{serializeNulls:" + this.f37121i + ",factories:" + this.f37117e + ",instanceCreators:" + this.f37115c + "}";
    }

    /* renamed from: u */
    public JsonWriter m44591u(Writer writer) throws IOException {
        if (this.f37123k) {
            writer.write(")]}'\n");
        }
        JsonWriter jsonWriter = new JsonWriter(writer);
        if (this.f37125m) {
            jsonWriter.setIndent("  ");
        }
        jsonWriter.setHtmlSafe(this.f37124l);
        jsonWriter.setLenient(this.f37126n);
        jsonWriter.setSerializeNulls(this.f37121i);
        return jsonWriter;
    }

    /* renamed from: v */
    public String m44592v(AbstractC12373i abstractC12373i) {
        StringWriter stringWriter = new StringWriter();
        m44596z(abstractC12373i, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: w */
    public String m44593w(Object obj) {
        return obj == null ? m44592v(C12444j.f37409a) : m44594x(obj, obj.getClass());
    }

    /* renamed from: x */
    public String m44594x(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m44573B(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: y */
    public void m44595y(AbstractC12373i abstractC12373i, JsonWriter jsonWriter) {
        boolean zIsLenient = jsonWriter.isLenient();
        jsonWriter.setLenient(true);
        boolean zIsHtmlSafe = jsonWriter.isHtmlSafe();
        jsonWriter.setHtmlSafe(this.f37124l);
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(this.f37121i);
        try {
            try {
                AbstractC12438i.m44831b(abstractC12373i, jsonWriter);
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            } catch (AssertionError e12) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e12.getMessage(), e12);
            }
        } finally {
            jsonWriter.setLenient(zIsLenient);
            jsonWriter.setHtmlSafe(zIsHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    /* renamed from: z */
    public void m44596z(AbstractC12373i abstractC12373i, Appendable appendable) {
        try {
            m44595y(abstractC12373i, m44591u(AbstractC12438i.m44832c(appendable)));
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    public Gson(Excluder excluder, InterfaceC12363c interfaceC12363c, Map map, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, LongSerializationPolicy longSerializationPolicy, String str, int i11, int i12, List list, List list2, List list3, InterfaceC12449o interfaceC12449o, InterfaceC12449o interfaceC12449o2, List list4) {
        this.f37113a = new ThreadLocal();
        this.f37114b = new ConcurrentHashMap();
        this.f37118f = excluder;
        this.f37119g = interfaceC12363c;
        this.f37120h = map;
        C12381b c12381b = new C12381b(map, z18, list4);
        this.f37115c = c12381b;
        this.f37121i = z11;
        this.f37122j = z12;
        this.f37123k = z13;
        this.f37124l = z14;
        this.f37125m = z15;
        this.f37126n = z16;
        this.f37127o = z17;
        this.f37128p = z18;
        this.f37132t = longSerializationPolicy;
        this.f37129q = str;
        this.f37130r = i11;
        this.f37131s = i12;
        this.f37133u = list;
        this.f37134v = list2;
        this.f37135w = interfaceC12449o;
        this.f37136x = interfaceC12449o2;
        this.f37137y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f37324W);
        arrayList.add(ObjectTypeAdapter.m44717f(interfaceC12449o));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f37304C);
        arrayList.add(TypeAdapters.f37338m);
        arrayList.add(TypeAdapters.f37332g);
        arrayList.add(TypeAdapters.f37334i);
        arrayList.add(TypeAdapters.f37336k);
        TypeAdapter typeAdapterM44571s = m44571s(longSerializationPolicy);
        arrayList.add(TypeAdapters.m44743c(Long.TYPE, Long.class, typeAdapterM44571s));
        arrayList.add(TypeAdapters.m44743c(Double.TYPE, Double.class, m44576e(z17)));
        arrayList.add(TypeAdapters.m44743c(Float.TYPE, Float.class, m44577f(z17)));
        arrayList.add(NumberTypeAdapter.m44713f(interfaceC12449o2));
        arrayList.add(TypeAdapters.f37340o);
        arrayList.add(TypeAdapters.f37342q);
        arrayList.add(TypeAdapters.m44742b(AtomicLong.class, m44568b(typeAdapterM44571s)));
        arrayList.add(TypeAdapters.m44742b(AtomicLongArray.class, m44569c(typeAdapterM44571s)));
        arrayList.add(TypeAdapters.f37344s);
        arrayList.add(TypeAdapters.f37349x);
        arrayList.add(TypeAdapters.f37306E);
        arrayList.add(TypeAdapters.f37308G);
        arrayList.add(TypeAdapters.m44742b(BigDecimal.class, TypeAdapters.f37351z));
        arrayList.add(TypeAdapters.m44742b(BigInteger.class, TypeAdapters.f37302A));
        arrayList.add(TypeAdapters.m44742b(LazilyParsedNumber.class, TypeAdapters.f37303B));
        arrayList.add(TypeAdapters.f37310I);
        arrayList.add(TypeAdapters.f37312K);
        arrayList.add(TypeAdapters.f37316O);
        arrayList.add(TypeAdapters.f37318Q);
        arrayList.add(TypeAdapters.f37322U);
        arrayList.add(TypeAdapters.f37314M);
        arrayList.add(TypeAdapters.f37329d);
        arrayList.add(DateTypeAdapter.f37238b);
        arrayList.add(TypeAdapters.f37320S);
        if (AbstractC12443a.f37403a) {
            arrayList.add(AbstractC12443a.f37407e);
            arrayList.add(AbstractC12443a.f37406d);
            arrayList.add(AbstractC12443a.f37408f);
        }
        arrayList.add(ArrayTypeAdapter.f37232c);
        arrayList.add(TypeAdapters.f37327b);
        arrayList.add(new CollectionTypeAdapterFactory(c12381b));
        arrayList.add(new MapTypeAdapterFactory(c12381b, z12));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(c12381b);
        this.f37116d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.f37325X);
        arrayList.add(new ReflectiveTypeAdapterFactory(c12381b, interfaceC12363c, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.f37117e = Collections.unmodifiableList(arrayList);
    }
}
