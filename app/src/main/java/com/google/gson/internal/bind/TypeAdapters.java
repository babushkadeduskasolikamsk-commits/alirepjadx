package com.google.gson.internal.bind;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12366f;
import com.google.gson.C12444j;
import com.google.gson.C12445k;
import com.google.gson.C12446l;
import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes.dex */
public abstract class TypeAdapters {

    /* renamed from: A */
    public static final TypeAdapter f37302A;

    /* renamed from: B */
    public static final TypeAdapter f37303B;

    /* renamed from: C */
    public static final InterfaceC12450p f37304C;

    /* renamed from: D */
    public static final TypeAdapter f37305D;

    /* renamed from: E */
    public static final InterfaceC12450p f37306E;

    /* renamed from: F */
    public static final TypeAdapter f37307F;

    /* renamed from: G */
    public static final InterfaceC12450p f37308G;

    /* renamed from: H */
    public static final TypeAdapter f37309H;

    /* renamed from: I */
    public static final InterfaceC12450p f37310I;

    /* renamed from: J */
    public static final TypeAdapter f37311J;

    /* renamed from: K */
    public static final InterfaceC12450p f37312K;

    /* renamed from: L */
    public static final TypeAdapter f37313L;

    /* renamed from: M */
    public static final InterfaceC12450p f37314M;

    /* renamed from: N */
    public static final TypeAdapter f37315N;

    /* renamed from: O */
    public static final InterfaceC12450p f37316O;

    /* renamed from: P */
    public static final TypeAdapter f37317P;

    /* renamed from: Q */
    public static final InterfaceC12450p f37318Q;

    /* renamed from: R */
    public static final TypeAdapter f37319R;

    /* renamed from: S */
    public static final InterfaceC12450p f37320S;

    /* renamed from: T */
    public static final TypeAdapter f37321T;

    /* renamed from: U */
    public static final InterfaceC12450p f37322U;

    /* renamed from: V */
    public static final TypeAdapter f37323V;

    /* renamed from: W */
    public static final InterfaceC12450p f37324W;

    /* renamed from: X */
    public static final InterfaceC12450p f37325X;

    /* renamed from: a */
    public static final TypeAdapter f37326a;

    /* renamed from: b */
    public static final InterfaceC12450p f37327b;

    /* renamed from: c */
    public static final TypeAdapter f37328c;

    /* renamed from: d */
    public static final InterfaceC12450p f37329d;

    /* renamed from: e */
    public static final TypeAdapter f37330e;

    /* renamed from: f */
    public static final TypeAdapter f37331f;

    /* renamed from: g */
    public static final InterfaceC12450p f37332g;

    /* renamed from: h */
    public static final TypeAdapter f37333h;

    /* renamed from: i */
    public static final InterfaceC12450p f37334i;

    /* renamed from: j */
    public static final TypeAdapter f37335j;

    /* renamed from: k */
    public static final InterfaceC12450p f37336k;

    /* renamed from: l */
    public static final TypeAdapter f37337l;

    /* renamed from: m */
    public static final InterfaceC12450p f37338m;

    /* renamed from: n */
    public static final TypeAdapter f37339n;

    /* renamed from: o */
    public static final InterfaceC12450p f37340o;

    /* renamed from: p */
    public static final TypeAdapter f37341p;

    /* renamed from: q */
    public static final InterfaceC12450p f37342q;

    /* renamed from: r */
    public static final TypeAdapter f37343r;

    /* renamed from: s */
    public static final InterfaceC12450p f37344s;

    /* renamed from: t */
    public static final TypeAdapter f37345t;

    /* renamed from: u */
    public static final TypeAdapter f37346u;

    /* renamed from: v */
    public static final TypeAdapter f37347v;

    /* renamed from: w */
    public static final TypeAdapter f37348w;

    /* renamed from: x */
    public static final InterfaceC12450p f37349x;

    /* renamed from: y */
    public static final TypeAdapter f37350y;

    /* renamed from: z */
    public static final TypeAdapter f37351z;

    /* loaded from: classes5.dex */
    public static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter {

        /* renamed from: a */
        public final Map f37366a = new HashMap();

        /* renamed from: b */
        public final Map f37367b = new HashMap();

        /* renamed from: c */
        public final Map f37368c = new HashMap();

        /* renamed from: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter$a */
        public class C12428a implements PrivilegedAction {

            /* renamed from: a */
            public final /* synthetic */ Class f37369a;

            public C12428a(Class cls) {
                this.f37369a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() throws SecurityException {
                Field[] declaredFields = this.f37369a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public EnumTypeAdapter(Class cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new C12428a(cls))) {
                    Enum r42 = (Enum) field.get(null);
                    String strName = r42.name();
                    String string = r42.toString();
                    SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        strName = serializedName.value();
                        for (String str : serializedName.alternate()) {
                            this.f37366a.put(str, r42);
                        }
                    }
                    this.f37366a.put(strName, r42);
                    this.f37367b.put(string, r42);
                    this.f37368c.put(r42, strName);
                }
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Enum mo21166c(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            Enum r02 = (Enum) this.f37366a.get(strNextString);
            return r02 == null ? (Enum) this.f37367b.get(strNextString) : r02;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo21167e(JsonWriter jsonWriter, Enum r32) throws IOException {
            jsonWriter.value(r32 == null ? null : (String) this.f37368c.get(r32));
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$a */
    public static /* synthetic */ class C12429a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37371a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f37371a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37371a[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37371a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37371a[JsonToken.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37371a[JsonToken.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37371a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        TypeAdapter typeAdapterM44611b = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Class mo21166c(JsonReader jsonReader) {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Class cls) {
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
            }
        }.m44611b();
        f37326a = typeAdapterM44611b;
        f37327b = m44742b(Class.class, typeAdapterM44611b);
        TypeAdapter typeAdapterM44611b2 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.2
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public BitSet mo21166c(JsonReader jsonReader) throws IOException, NumberFormatException {
                BitSet bitSet = new BitSet();
                jsonReader.beginArray();
                JsonToken jsonTokenPeek = jsonReader.peek();
                int i11 = 0;
                while (jsonTokenPeek != JsonToken.END_ARRAY) {
                    int i12 = C12429a.f37371a[jsonTokenPeek.ordinal()];
                    boolean zNextBoolean = true;
                    if (i12 == 1 || i12 == 2) {
                        int iNextInt = jsonReader.nextInt();
                        if (iNextInt == 0) {
                            zNextBoolean = false;
                        } else if (iNextInt != 1) {
                            throw new JsonSyntaxException("Invalid bitset value " + iNextInt + ", expected 0 or 1; at path " + jsonReader.getPreviousPath());
                        }
                    } else {
                        if (i12 != 3) {
                            throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenPeek + "; at path " + jsonReader.getPath());
                        }
                        zNextBoolean = jsonReader.nextBoolean();
                    }
                    if (zNextBoolean) {
                        bitSet.set(i11);
                    }
                    i11++;
                    jsonTokenPeek = jsonReader.peek();
                }
                jsonReader.endArray();
                return bitSet;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
                jsonWriter.beginArray();
                int length = bitSet.length();
                for (int i11 = 0; i11 < length; i11++) {
                    jsonWriter.value(bitSet.get(i11) ? 1L : 0L);
                }
                jsonWriter.endArray();
            }
        }.m44611b();
        f37328c = typeAdapterM44611b2;
        f37329d = m44742b(BitSet.class, typeAdapterM44611b2);
        TypeAdapter typeAdapter = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.3
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Boolean mo21166c(JsonReader jsonReader) throws IOException {
                JsonToken jsonTokenPeek = jsonReader.peek();
                if (jsonTokenPeek != JsonToken.NULL) {
                    return jsonTokenPeek == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString())) : Boolean.valueOf(jsonReader.nextBoolean());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Boolean bool) throws IOException {
                jsonWriter.value(bool);
            }
        };
        f37330e = typeAdapter;
        f37331f = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.4
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Boolean mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return Boolean.valueOf(jsonReader.nextString());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Boolean bool) throws IOException {
                jsonWriter.value(bool == null ? "null" : bool.toString());
            }
        };
        f37332g = m44743c(Boolean.TYPE, Boolean.class, typeAdapter);
        TypeAdapter typeAdapter2 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.5
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Number mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    int iNextInt = jsonReader.nextInt();
                    if (iNextInt <= 255 && iNextInt >= -128) {
                        return Byte.valueOf((byte) iNextInt);
                    }
                    throw new JsonSyntaxException("Lossy conversion from " + iNextInt + " to byte; at path " + jsonReader.getPreviousPath());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.value(number.byteValue());
                }
            }
        };
        f37333h = typeAdapter2;
        f37334i = m44743c(Byte.TYPE, Byte.class, typeAdapter2);
        TypeAdapter typeAdapter3 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.6
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Number mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    int iNextInt = jsonReader.nextInt();
                    if (iNextInt <= 65535 && iNextInt >= -32768) {
                        return Short.valueOf((short) iNextInt);
                    }
                    throw new JsonSyntaxException("Lossy conversion from " + iNextInt + " to short; at path " + jsonReader.getPreviousPath());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.value(number.shortValue());
                }
            }
        };
        f37335j = typeAdapter3;
        f37336k = m44743c(Short.TYPE, Short.class, typeAdapter3);
        TypeAdapter typeAdapter4 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.7
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Number mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return Integer.valueOf(jsonReader.nextInt());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.value(number.intValue());
                }
            }
        };
        f37337l = typeAdapter4;
        f37338m = m44743c(Integer.TYPE, Integer.class, typeAdapter4);
        TypeAdapter typeAdapterM44611b3 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.8
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public AtomicInteger mo21166c(JsonReader jsonReader) {
                try {
                    return new AtomicInteger(jsonReader.nextInt());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, AtomicInteger atomicInteger) throws IOException {
                jsonWriter.value(atomicInteger.get());
            }
        }.m44611b();
        f37339n = typeAdapterM44611b3;
        f37340o = m44742b(AtomicInteger.class, typeAdapterM44611b3);
        TypeAdapter typeAdapterM44611b4 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.9
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public AtomicBoolean mo21166c(JsonReader jsonReader) {
                return new AtomicBoolean(jsonReader.nextBoolean());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, AtomicBoolean atomicBoolean) throws IOException {
                jsonWriter.value(atomicBoolean.get());
            }
        }.m44611b();
        f37341p = typeAdapterM44611b4;
        f37342q = m44742b(AtomicBoolean.class, typeAdapterM44611b4);
        TypeAdapter typeAdapterM44611b5 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.10
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public AtomicIntegerArray mo21166c(JsonReader jsonReader) throws IOException {
                ArrayList arrayList = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    try {
                        arrayList.add(Integer.valueOf(jsonReader.nextInt()));
                    } catch (NumberFormatException e11) {
                        throw new JsonSyntaxException(e11);
                    }
                }
                jsonReader.endArray();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    atomicIntegerArray.set(i11, ((Integer) arrayList.get(i11)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
                jsonWriter.beginArray();
                int length = atomicIntegerArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    jsonWriter.value(atomicIntegerArray.get(i11));
                }
                jsonWriter.endArray();
            }
        }.m44611b();
        f37343r = typeAdapterM44611b5;
        f37344s = m44742b(AtomicIntegerArray.class, typeAdapterM44611b5);
        f37345t = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.11
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Number mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return Long.valueOf(jsonReader.nextLong());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.value(number.longValue());
                }
            }
        };
        f37346u = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.12
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Number mo21166c(JsonReader jsonReader) throws IOException {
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
                if (!(number instanceof Float)) {
                    number = Float.valueOf(number.floatValue());
                }
                jsonWriter.value(number);
            }
        };
        f37347v = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.13
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Number mo21166c(JsonReader jsonReader) throws IOException {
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
                } else {
                    jsonWriter.value(number.doubleValue());
                }
            }
        };
        TypeAdapter typeAdapter5 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.14
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Character mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String strNextString = jsonReader.nextString();
                if (strNextString.length() == 1) {
                    return Character.valueOf(strNextString.charAt(0));
                }
                throw new JsonSyntaxException("Expecting character, got: " + strNextString + "; at " + jsonReader.getPreviousPath());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Character ch2) throws IOException {
                jsonWriter.value(ch2 == null ? null : String.valueOf(ch2));
            }
        };
        f37348w = typeAdapter5;
        f37349x = m44743c(Character.TYPE, Character.class, typeAdapter5);
        TypeAdapter typeAdapter6 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.15
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public String mo21166c(JsonReader jsonReader) throws IOException {
                JsonToken jsonTokenPeek = jsonReader.peek();
                if (jsonTokenPeek != JsonToken.NULL) {
                    return jsonTokenPeek == JsonToken.BOOLEAN ? Boolean.toString(jsonReader.nextBoolean()) : jsonReader.nextString();
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, String str) throws IOException {
                jsonWriter.value(str);
            }
        };
        f37350y = typeAdapter6;
        f37351z = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.16
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public BigDecimal mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String strNextString = jsonReader.nextString();
                try {
                    return new BigDecimal(strNextString);
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as BigDecimal; at path " + jsonReader.getPreviousPath(), e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, BigDecimal bigDecimal) throws IOException {
                jsonWriter.value(bigDecimal);
            }
        };
        f37302A = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.17
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public BigInteger mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String strNextString = jsonReader.nextString();
                try {
                    return new BigInteger(strNextString);
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as BigInteger; at path " + jsonReader.getPreviousPath(), e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, BigInteger bigInteger) throws IOException {
                jsonWriter.value(bigInteger);
            }
        };
        f37303B = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.18
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public LazilyParsedNumber mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return new LazilyParsedNumber(jsonReader.nextString());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, LazilyParsedNumber lazilyParsedNumber) throws IOException {
                jsonWriter.value(lazilyParsedNumber);
            }
        };
        f37304C = m44742b(String.class, typeAdapter6);
        TypeAdapter typeAdapter7 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.19
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public StringBuilder mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return new StringBuilder(jsonReader.nextString());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, StringBuilder sb2) throws IOException {
                jsonWriter.value(sb2 == null ? null : sb2.toString());
            }
        };
        f37305D = typeAdapter7;
        f37306E = m44742b(StringBuilder.class, typeAdapter7);
        TypeAdapter typeAdapter8 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.20
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public StringBuffer mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return new StringBuffer(jsonReader.nextString());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
                jsonWriter.value(stringBuffer == null ? null : stringBuffer.toString());
            }
        };
        f37307F = typeAdapter8;
        f37308G = m44742b(StringBuffer.class, typeAdapter8);
        TypeAdapter typeAdapter9 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.21
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public URL mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String strNextString = jsonReader.nextString();
                if ("null".equals(strNextString)) {
                    return null;
                }
                return new URL(strNextString);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, URL url) throws IOException {
                jsonWriter.value(url == null ? null : url.toExternalForm());
            }
        };
        f37309H = typeAdapter9;
        f37310I = m44742b(URL.class, typeAdapter9);
        TypeAdapter typeAdapter10 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.22
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public URI mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    String strNextString = jsonReader.nextString();
                    if ("null".equals(strNextString)) {
                        return null;
                    }
                    return new URI(strNextString);
                } catch (URISyntaxException e11) {
                    throw new JsonIOException(e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, URI uri) throws IOException {
                jsonWriter.value(uri == null ? null : uri.toASCIIString());
            }
        };
        f37311J = typeAdapter10;
        f37312K = m44742b(URI.class, typeAdapter10);
        TypeAdapter typeAdapter11 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.23
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public InetAddress mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() != JsonToken.NULL) {
                    return InetAddress.getByName(jsonReader.nextString());
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, InetAddress inetAddress) throws IOException {
                jsonWriter.value(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        f37313L = typeAdapter11;
        f37314M = m44745e(InetAddress.class, typeAdapter11);
        TypeAdapter typeAdapter12 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.24
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public UUID mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String strNextString = jsonReader.nextString();
                try {
                    return UUID.fromString(strNextString);
                } catch (IllegalArgumentException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as UUID; at path " + jsonReader.getPreviousPath(), e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, UUID uuid) throws IOException {
                jsonWriter.value(uuid == null ? null : uuid.toString());
            }
        };
        f37315N = typeAdapter12;
        f37316O = m44742b(UUID.class, typeAdapter12);
        TypeAdapter typeAdapterM44611b6 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.25
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Currency mo21166c(JsonReader jsonReader) throws IOException {
                String strNextString = jsonReader.nextString();
                try {
                    return Currency.getInstance(strNextString);
                } catch (IllegalArgumentException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as Currency; at path " + jsonReader.getPreviousPath(), e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Currency currency) throws IOException {
                jsonWriter.value(currency.getCurrencyCode());
            }
        }.m44611b();
        f37317P = typeAdapterM44611b6;
        f37318Q = m44742b(Currency.class, typeAdapterM44611b6);
        TypeAdapter typeAdapter13 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.26
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Calendar mo21166c(JsonReader jsonReader) throws IOException, NumberFormatException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                jsonReader.beginObject();
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (jsonReader.peek() != JsonToken.END_OBJECT) {
                    String strNextName = jsonReader.nextName();
                    int iNextInt = jsonReader.nextInt();
                    if ("year".equals(strNextName)) {
                        i11 = iNextInt;
                    } else if ("month".equals(strNextName)) {
                        i12 = iNextInt;
                    } else if ("dayOfMonth".equals(strNextName)) {
                        i13 = iNextInt;
                    } else if ("hourOfDay".equals(strNextName)) {
                        i14 = iNextInt;
                    } else if ("minute".equals(strNextName)) {
                        i15 = iNextInt;
                    } else if ("second".equals(strNextName)) {
                        i16 = iNextInt;
                    }
                }
                jsonReader.endObject();
                return new GregorianCalendar(i11, i12, i13, i14, i15, i16);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Calendar calendar) throws IOException {
                if (calendar == null) {
                    jsonWriter.nullValue();
                    return;
                }
                jsonWriter.beginObject();
                jsonWriter.name("year");
                jsonWriter.value(calendar.get(1));
                jsonWriter.name("month");
                jsonWriter.value(calendar.get(2));
                jsonWriter.name("dayOfMonth");
                jsonWriter.value(calendar.get(5));
                jsonWriter.name("hourOfDay");
                jsonWriter.value(calendar.get(11));
                jsonWriter.name("minute");
                jsonWriter.value(calendar.get(12));
                jsonWriter.name("second");
                jsonWriter.value(calendar.get(13));
                jsonWriter.endObject();
            }
        };
        f37319R = typeAdapter13;
        f37320S = m44744d(Calendar.class, GregorianCalendar.class, typeAdapter13);
        TypeAdapter typeAdapter14 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.27
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public Locale mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.nextString(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, Locale locale) throws IOException {
                jsonWriter.value(locale == null ? null : locale.toString());
            }
        };
        f37321T = typeAdapter14;
        f37322U = m44742b(Locale.class, typeAdapter14);
        TypeAdapter typeAdapter15 = new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.28
            @Override // com.google.gson.TypeAdapter
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public AbstractC12373i mo21166c(JsonReader jsonReader) throws IOException {
                if (jsonReader instanceof C12430a) {
                    return ((C12430a) jsonReader).m44808b();
                }
                JsonToken jsonTokenPeek = jsonReader.peek();
                AbstractC12373i abstractC12373iM44788h = m44788h(jsonReader, jsonTokenPeek);
                if (abstractC12373iM44788h == null) {
                    return m44787g(jsonReader, jsonTokenPeek);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (jsonReader.hasNext()) {
                        String strNextName = abstractC12373iM44788h instanceof C12445k ? jsonReader.nextName() : null;
                        JsonToken jsonTokenPeek2 = jsonReader.peek();
                        AbstractC12373i abstractC12373iM44788h2 = m44788h(jsonReader, jsonTokenPeek2);
                        boolean z11 = abstractC12373iM44788h2 != null;
                        if (abstractC12373iM44788h2 == null) {
                            abstractC12373iM44788h2 = m44787g(jsonReader, jsonTokenPeek2);
                        }
                        if (abstractC12373iM44788h instanceof C12366f) {
                            ((C12366f) abstractC12373iM44788h).m44627r(abstractC12373iM44788h2);
                        } else {
                            ((C12445k) abstractC12373iM44788h).m44846r(strNextName, abstractC12373iM44788h2);
                        }
                        if (z11) {
                            arrayDeque.addLast(abstractC12373iM44788h);
                            abstractC12373iM44788h = abstractC12373iM44788h2;
                        }
                    } else {
                        if (abstractC12373iM44788h instanceof C12366f) {
                            jsonReader.endArray();
                        } else {
                            jsonReader.endObject();
                        }
                        if (arrayDeque.isEmpty()) {
                            return abstractC12373iM44788h;
                        }
                        abstractC12373iM44788h = (AbstractC12373i) arrayDeque.removeLast();
                    }
                }
            }

            /* renamed from: g */
            public final AbstractC12373i m44787g(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
                int i11 = C12429a.f37371a[jsonToken.ordinal()];
                if (i11 == 1) {
                    return new C12446l(new LazilyParsedNumber(jsonReader.nextString()));
                }
                if (i11 == 2) {
                    return new C12446l(jsonReader.nextString());
                }
                if (i11 == 3) {
                    return new C12446l(Boolean.valueOf(jsonReader.nextBoolean()));
                }
                if (i11 == 6) {
                    jsonReader.nextNull();
                    return C12444j.f37409a;
                }
                throw new IllegalStateException("Unexpected token: " + jsonToken);
            }

            /* renamed from: h */
            public final AbstractC12373i m44788h(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
                int i11 = C12429a.f37371a[jsonToken.ordinal()];
                if (i11 == 4) {
                    jsonReader.beginArray();
                    return new C12366f();
                }
                if (i11 != 5) {
                    return null;
                }
                jsonReader.beginObject();
                return new C12445k();
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public void mo21167e(JsonWriter jsonWriter, AbstractC12373i abstractC12373i) throws IOException {
                if (abstractC12373i == null || abstractC12373i.m44646o()) {
                    jsonWriter.nullValue();
                    return;
                }
                if (abstractC12373i.m44648q()) {
                    C12446l c12446lM44644f = abstractC12373i.m44644f();
                    if (c12446lM44644f.m44858x()) {
                        jsonWriter.value(c12446lM44644f.m44856u());
                        return;
                    } else if (c12446lM44644f.m44857v()) {
                        jsonWriter.value(c12446lM44644f.m44853r());
                        return;
                    } else {
                        jsonWriter.value(c12446lM44644f.mo44626k());
                        return;
                    }
                }
                if (abstractC12373i.m44645l()) {
                    jsonWriter.beginArray();
                    Iterator it = abstractC12373i.m44642b().iterator();
                    while (it.hasNext()) {
                        mo21167e(jsonWriter, (AbstractC12373i) it.next());
                    }
                    jsonWriter.endArray();
                    return;
                }
                if (!abstractC12373i.m44647p()) {
                    throw new IllegalArgumentException("Couldn't write " + abstractC12373i.getClass());
                }
                jsonWriter.beginObject();
                for (Map.Entry entry : abstractC12373i.m44643d().entrySet()) {
                    jsonWriter.name((String) entry.getKey());
                    mo21167e(jsonWriter, (AbstractC12373i) entry.getValue());
                }
                jsonWriter.endObject();
            }
        };
        f37323V = typeAdapter15;
        f37324W = m44745e(AbstractC12373i.class, typeAdapter15);
        f37325X = new InterfaceC12450p() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // com.google.gson.InterfaceC12450p
            /* renamed from: c */
            public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
                Class clsM44863d = typeToken.m44863d();
                if (!Enum.class.isAssignableFrom(clsM44863d) || clsM44863d == Enum.class) {
                    return null;
                }
                if (!clsM44863d.isEnum()) {
                    clsM44863d = clsM44863d.getSuperclass();
                }
                return new EnumTypeAdapter(clsM44863d);
            }
        };
    }

    /* renamed from: a */
    public static InterfaceC12450p m44741a(final TypeToken typeToken, final TypeAdapter typeAdapter) {
        return new InterfaceC12450p() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // com.google.gson.InterfaceC12450p
            /* renamed from: c */
            public TypeAdapter mo21165c(Gson gson, TypeToken typeToken2) {
                if (typeToken2.equals(typeToken)) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    /* renamed from: b */
    public static InterfaceC12450p m44742b(final Class cls, final TypeAdapter typeAdapter) {
        return new InterfaceC12450p() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // com.google.gson.InterfaceC12450p
            /* renamed from: c */
            public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
                if (typeToken.m44863d() == cls) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    /* renamed from: c */
    public static InterfaceC12450p m44743c(final Class cls, final Class cls2, final TypeAdapter typeAdapter) {
        return new InterfaceC12450p() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // com.google.gson.InterfaceC12450p
            /* renamed from: c */
            public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
                Class clsM44863d = typeToken.m44863d();
                if (clsM44863d == cls || clsM44863d == cls2) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    /* renamed from: d */
    public static InterfaceC12450p m44744d(final Class cls, final Class cls2, final TypeAdapter typeAdapter) {
        return new InterfaceC12450p() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // com.google.gson.InterfaceC12450p
            /* renamed from: c */
            public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
                Class clsM44863d = typeToken.m44863d();
                if (clsM44863d == cls || clsM44863d == cls2) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    /* renamed from: e */
    public static InterfaceC12450p m44745e(final Class cls, final TypeAdapter typeAdapter) {
        return new InterfaceC12450p() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // com.google.gson.InterfaceC12450p
            /* renamed from: c */
            public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
                final Class<?> clsM44863d = typeToken.m44863d();
                if (cls.isAssignableFrom(clsM44863d)) {
                    return new TypeAdapter() { // from class: com.google.gson.internal.bind.TypeAdapters.34.1
                        @Override // com.google.gson.TypeAdapter
                        /* renamed from: c */
                        public Object mo21166c(JsonReader jsonReader) {
                            Object objMo21166c = typeAdapter.mo21166c(jsonReader);
                            if (objMo21166c == null || clsM44863d.isInstance(objMo21166c)) {
                                return objMo21166c;
                            }
                            throw new JsonSyntaxException("Expected a " + clsM44863d.getName() + " but was " + objMo21166c.getClass().getName() + "; at path " + jsonReader.getPreviousPath());
                        }

                        @Override // com.google.gson.TypeAdapter
                        /* renamed from: e */
                        public void mo21167e(JsonWriter jsonWriter, Object obj) {
                            typeAdapter.mo21167e(jsonWriter, obj);
                        }
                    };
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }
}
