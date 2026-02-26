package g40;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import e40.InterfaceC14149f;
import e40.InterfaceC14150g;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* renamed from: g40.e */
/* loaded from: classes.dex */
public final class C14747e implements InterfaceC14148e, InterfaceC14150g {

    /* renamed from: a */
    public C14747e f43625a = null;

    /* renamed from: b */
    public boolean f43626b = true;

    /* renamed from: c */
    public final JsonWriter f43627c;

    /* renamed from: d */
    public final Map f43628d;

    /* renamed from: e */
    public final Map f43629e;

    /* renamed from: f */
    public final InterfaceC14147d f43630f;

    /* renamed from: g */
    public final boolean f43631g;

    public C14747e(Writer writer, Map map, Map map2, InterfaceC14147d interfaceC14147d, boolean z11) {
        this.f43627c = new JsonWriter(writer);
        this.f43628d = map;
        this.f43629e = map2;
        this.f43630f = interfaceC14147d;
        this.f43631g = z11;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: b */
    public InterfaceC14148e mo36454b(C14146c c14146c, Object obj) {
        return m51894o(c14146c.m50074b(), obj);
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: c */
    public InterfaceC14148e mo36455c(C14146c c14146c, int i11) {
        return m51892m(c14146c.m50074b(), i11);
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: d */
    public InterfaceC14148e mo36456d(C14146c c14146c, long j11) {
        return m51893n(c14146c.m50074b(), j11);
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: e */
    public InterfaceC14148e mo36457e(C14146c c14146c, boolean z11) {
        return m51895p(c14146c.m50074b(), z11);
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: f */
    public InterfaceC14148e mo36458f(C14146c c14146c, double d11) {
        return m51891l(c14146c.m50074b(), d11);
    }

    /* renamed from: g */
    public C14747e m51886g(double d11) throws IOException {
        m51903x();
        this.f43627c.value(d11);
        return this;
    }

    /* renamed from: h */
    public C14747e m51887h(int i11) throws IOException {
        m51903x();
        this.f43627c.value(i11);
        return this;
    }

    /* renamed from: i */
    public C14747e m51888i(long j11) throws IOException {
        m51903x();
        this.f43627c.value(j11);
        return this;
    }

    /* renamed from: j */
    public C14747e m51889j(Object obj, boolean z11) {
        int i11 = 0;
        if (z11 && m51898s(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f43627c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f43627c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f43627c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m51889j(it.next(), false);
                }
                this.f43627c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f43627c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m51894o((String) key, entry.getValue());
                    } catch (ClassCastException e11) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e11);
                    }
                }
                this.f43627c.endObject();
                return this;
            }
            InterfaceC14147d interfaceC14147d = (InterfaceC14147d) this.f43628d.get(obj.getClass());
            if (interfaceC14147d != null) {
                return m51900u(interfaceC14147d, obj, z11);
            }
            InterfaceC14149f interfaceC14149f = (InterfaceC14149f) this.f43629e.get(obj.getClass());
            if (interfaceC14149f != null) {
                interfaceC14149f.encode(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m51900u(this.f43630f, obj, z11);
            }
            if (obj instanceof InterfaceC14748f) {
                m51887h(((InterfaceC14748f) obj).getNumber());
                return this;
            }
            mo36307a(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return m51897r((byte[]) obj);
        }
        this.f43627c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i11 < length) {
                this.f43627c.value(r6[i11]);
                i11++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i11 < length2) {
                m51888i(jArr[i11]);
                i11++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i11 < length3) {
                this.f43627c.value(dArr[i11]);
                i11++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i11 < length4) {
                this.f43627c.value(zArr[i11]);
                i11++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                m51889j(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                m51889j(obj2, false);
            }
        }
        this.f43627c.endArray();
        return this;
    }

    @Override // e40.InterfaceC14150g
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C14747e mo36307a(String str) throws IOException {
        m51903x();
        this.f43627c.value(str);
        return this;
    }

    /* renamed from: l */
    public C14747e m51891l(String str, double d11) throws IOException {
        m51903x();
        this.f43627c.name(str);
        return m51886g(d11);
    }

    /* renamed from: m */
    public C14747e m51892m(String str, int i11) throws IOException {
        m51903x();
        this.f43627c.name(str);
        return m51887h(i11);
    }

    /* renamed from: n */
    public C14747e m51893n(String str, long j11) throws IOException {
        m51903x();
        this.f43627c.name(str);
        return m51888i(j11);
    }

    /* renamed from: o */
    public C14747e m51894o(String str, Object obj) {
        return this.f43631g ? m51902w(str, obj) : m51901v(str, obj);
    }

    /* renamed from: p */
    public C14747e m51895p(String str, boolean z11) throws IOException {
        m51903x();
        this.f43627c.name(str);
        return add(z11);
    }

    @Override // e40.InterfaceC14150g
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C14747e add(boolean z11) throws IOException {
        m51903x();
        this.f43627c.value(z11);
        return this;
    }

    /* renamed from: r */
    public C14747e m51897r(byte[] bArr) throws IOException {
        m51903x();
        if (bArr == null) {
            this.f43627c.nullValue();
            return this;
        }
        this.f43627c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    /* renamed from: s */
    public final boolean m51898s(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    /* renamed from: t */
    public void m51899t() {
        m51903x();
        this.f43627c.flush();
    }

    /* renamed from: u */
    public C14747e m51900u(InterfaceC14147d interfaceC14147d, Object obj, boolean z11) throws IOException {
        if (!z11) {
            this.f43627c.beginObject();
        }
        interfaceC14147d.encode(obj, this);
        if (!z11) {
            this.f43627c.endObject();
        }
        return this;
    }

    /* renamed from: v */
    public final C14747e m51901v(String str, Object obj) throws IOException {
        m51903x();
        this.f43627c.name(str);
        if (obj != null) {
            return m51889j(obj, false);
        }
        this.f43627c.nullValue();
        return this;
    }

    /* renamed from: w */
    public final C14747e m51902w(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        m51903x();
        this.f43627c.name(str);
        return m51889j(obj, false);
    }

    /* renamed from: x */
    public final void m51903x() throws IOException {
        if (!this.f43626b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        C14747e c14747e = this.f43625a;
        if (c14747e != null) {
            c14747e.m51903x();
            this.f43625a.f43626b = false;
            this.f43625a = null;
            this.f43627c.endObject();
        }
    }
}
