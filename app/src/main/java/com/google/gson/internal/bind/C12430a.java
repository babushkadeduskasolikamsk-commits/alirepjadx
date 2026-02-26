package com.google.gson.internal.bind;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12366f;
import com.google.gson.C12444j;
import com.google.gson.C12445k;
import com.google.gson.C12446l;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.Typography;

/* renamed from: com.google.gson.internal.bind.a */
/* loaded from: classes.dex */
public final class C12430a extends JsonReader {

    /* renamed from: e */
    public static final Reader f37372e = new a();

    /* renamed from: f */
    public static final Object f37373f = new Object();

    /* renamed from: a */
    public Object[] f37374a;

    /* renamed from: b */
    public int f37375b;

    /* renamed from: c */
    public String[] f37376c;

    /* renamed from: d */
    public int[] f37377d;

    /* renamed from: com.google.gson.internal.bind.a$a */
    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i11, int i12) {
            throw new AssertionError();
        }
    }

    /* renamed from: com.google.gson.internal.bind.a$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37378a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f37378a = iArr;
            try {
                iArr[JsonToken.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37378a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37378a[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37378a[JsonToken.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C12430a(AbstractC12373i abstractC12373i) {
        super(f37372e);
        this.f37374a = new Object[32];
        this.f37375b = 0;
        this.f37376c = new String[32];
        this.f37377d = new int[32];
        m44813i(abstractC12373i);
    }

    private String locationString() {
        return " at path " + getPath();
    }

    /* renamed from: a */
    public final void m44807a(JsonToken jsonToken) {
        if (peek() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + peek() + locationString());
    }

    /* renamed from: b */
    public AbstractC12373i m44808b() throws MalformedJsonException {
        JsonToken jsonTokenPeek = peek();
        if (jsonTokenPeek != JsonToken.NAME && jsonTokenPeek != JsonToken.END_ARRAY && jsonTokenPeek != JsonToken.END_OBJECT && jsonTokenPeek != JsonToken.END_DOCUMENT) {
            AbstractC12373i abstractC12373i = (AbstractC12373i) m44810e();
            skipValue();
            return abstractC12373i;
        }
        throw new IllegalStateException("Unexpected " + jsonTokenPeek + " when reading a JsonElement.");
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginArray() {
        m44807a(JsonToken.BEGIN_ARRAY);
        m44813i(((C12366f) m44810e()).iterator());
        this.f37377d[this.f37375b - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginObject() {
        m44807a(JsonToken.BEGIN_OBJECT);
        m44813i(((C12445k) m44810e()).entrySet().iterator());
    }

    /* renamed from: c */
    public final String m44809c(boolean z11) {
        m44807a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m44810e()).next();
        String str = (String) entry.getKey();
        this.f37376c[this.f37375b - 1] = z11 ? "<skipped>" : str;
        m44813i(entry.getValue());
        return str;
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f37374a = new Object[]{f37373f};
        this.f37375b = 1;
    }

    /* renamed from: e */
    public final Object m44810e() {
        return this.f37374a[this.f37375b - 1];
    }

    @Override // com.google.gson.stream.JsonReader
    public void endArray() {
        m44807a(JsonToken.END_ARRAY);
        m44811g();
        m44811g();
        int i11 = this.f37375b;
        if (i11 > 0) {
            int[] iArr = this.f37377d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public void endObject() {
        m44807a(JsonToken.END_OBJECT);
        this.f37376c[this.f37375b - 1] = null;
        m44811g();
        m44811g();
        int i11 = this.f37375b;
        if (i11 > 0) {
            int[] iArr = this.f37377d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    /* renamed from: g */
    public final Object m44811g() {
        Object[] objArr = this.f37374a;
        int i11 = this.f37375b - 1;
        this.f37375b = i11;
        Object obj = objArr[i11];
        objArr[i11] = null;
        return obj;
    }

    public final String getPath(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Typography.dollar);
        int i11 = 0;
        while (true) {
            int i12 = this.f37375b;
            if (i11 >= i12) {
                return sb2.toString();
            }
            Object[] objArr = this.f37374a;
            Object obj = objArr[i11];
            if (obj instanceof C12366f) {
                i11++;
                if (i11 < i12 && (objArr[i11] instanceof Iterator)) {
                    int i13 = this.f37377d[i11];
                    if (z11 && i13 > 0 && (i11 == i12 - 1 || i11 == i12 - 2)) {
                        i13--;
                    }
                    sb2.append('[');
                    sb2.append(i13);
                    sb2.append(']');
                }
            } else if ((obj instanceof C12445k) && (i11 = i11 + 1) < i12 && (objArr[i11] instanceof Iterator)) {
                sb2.append('.');
                String str = this.f37376c[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i11++;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String getPreviousPath() {
        return getPath(true);
    }

    /* renamed from: h */
    public void m44812h() {
        m44807a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m44810e()).next();
        m44813i(entry.getValue());
        m44813i(new C12446l((String) entry.getKey()));
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean hasNext() throws MalformedJsonException {
        JsonToken jsonTokenPeek = peek();
        return (jsonTokenPeek == JsonToken.END_OBJECT || jsonTokenPeek == JsonToken.END_ARRAY || jsonTokenPeek == JsonToken.END_DOCUMENT) ? false : true;
    }

    /* renamed from: i */
    public final void m44813i(Object obj) {
        int i11 = this.f37375b;
        Object[] objArr = this.f37374a;
        if (i11 == objArr.length) {
            int i12 = i11 * 2;
            this.f37374a = Arrays.copyOf(objArr, i12);
            this.f37377d = Arrays.copyOf(this.f37377d, i12);
            this.f37376c = (String[]) Arrays.copyOf(this.f37376c, i12);
        }
        Object[] objArr2 = this.f37374a;
        int i13 = this.f37375b;
        this.f37375b = i13 + 1;
        objArr2[i13] = obj;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean nextBoolean() {
        m44807a(JsonToken.BOOLEAN);
        boolean zM44853r = ((C12446l) m44811g()).m44853r();
        int i11 = this.f37375b;
        if (i11 > 0) {
            int[] iArr = this.f37377d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return zM44853r;
    }

    @Override // com.google.gson.stream.JsonReader
    public double nextDouble() throws MalformedJsonException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        double dM44854s = ((C12446l) m44810e()).m44854s();
        if (!isLenient() && (Double.isNaN(dM44854s) || Double.isInfinite(dM44854s))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dM44854s);
        }
        m44811g();
        int i11 = this.f37375b;
        if (i11 > 0) {
            int[] iArr = this.f37377d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return dM44854s;
    }

    @Override // com.google.gson.stream.JsonReader
    public int nextInt() throws MalformedJsonException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        int iM44855t = ((C12446l) m44810e()).m44855t();
        m44811g();
        int i11 = this.f37375b;
        if (i11 > 0) {
            int[] iArr = this.f37377d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return iM44855t;
    }

    @Override // com.google.gson.stream.JsonReader
    public long nextLong() throws MalformedJsonException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        long jMo44625i = ((C12446l) m44810e()).mo44625i();
        m44811g();
        int i11 = this.f37375b;
        if (i11 > 0) {
            int[] iArr = this.f37377d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return jMo44625i;
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextName() {
        return m44809c(false);
    }

    @Override // com.google.gson.stream.JsonReader
    public void nextNull() {
        m44807a(JsonToken.NULL);
        m44811g();
        int i11 = this.f37375b;
        if (i11 > 0) {
            int[] iArr = this.f37377d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextString() throws MalformedJsonException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenPeek == jsonToken || jsonTokenPeek == JsonToken.NUMBER) {
            String strMo44626k = ((C12446l) m44811g()).mo44626k();
            int i11 = this.f37375b;
            if (i11 > 0) {
                int[] iArr = this.f37377d;
                int i12 = i11 - 1;
                iArr[i12] = iArr[i12] + 1;
            }
            return strMo44626k;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
    }

    @Override // com.google.gson.stream.JsonReader
    public JsonToken peek() throws MalformedJsonException {
        if (this.f37375b == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objM44810e = m44810e();
        if (objM44810e instanceof Iterator) {
            boolean z11 = this.f37374a[this.f37375b - 2] instanceof C12445k;
            Iterator it = (Iterator) objM44810e;
            if (!it.hasNext()) {
                return z11 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z11) {
                return JsonToken.NAME;
            }
            m44813i(it.next());
            return peek();
        }
        if (objM44810e instanceof C12445k) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objM44810e instanceof C12366f) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (objM44810e instanceof C12446l) {
            C12446l c12446l = (C12446l) objM44810e;
            if (c12446l.m44859y()) {
                return JsonToken.STRING;
            }
            if (c12446l.m44857v()) {
                return JsonToken.BOOLEAN;
            }
            if (c12446l.m44858x()) {
                return JsonToken.NUMBER;
            }
            throw new AssertionError();
        }
        if (objM44810e instanceof C12444j) {
            return JsonToken.NULL;
        }
        if (objM44810e == f37373f) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objM44810e.getClass().getName() + " is not supported");
    }

    @Override // com.google.gson.stream.JsonReader
    public void skipValue() throws MalformedJsonException {
        int i11 = b.f37378a[peek().ordinal()];
        if (i11 == 1) {
            m44809c(true);
            return;
        }
        if (i11 == 2) {
            endArray();
            return;
        }
        if (i11 == 3) {
            endObject();
            return;
        }
        if (i11 != 4) {
            m44811g();
            int i12 = this.f37375b;
            if (i12 > 0) {
                int[] iArr = this.f37377d;
                int i13 = i12 - 1;
                iArr[i13] = iArr[i13] + 1;
            }
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return C12430a.class.getSimpleName() + locationString();
    }

    @Override // com.google.gson.stream.JsonReader
    public String getPath() {
        return getPath(false);
    }
}
