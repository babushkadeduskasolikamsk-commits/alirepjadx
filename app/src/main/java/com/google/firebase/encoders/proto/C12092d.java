package com.google.firebase.encoders.proto;

import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.Protobuf;
import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import e40.InterfaceC14149f;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.firebase.encoders.proto.d */
/* loaded from: classes.dex */
public final class C12092d implements InterfaceC14148e {

    /* renamed from: f */
    public static final Charset f36430f = Charset.forName(Constants.ENCODING);

    /* renamed from: g */
    public static final C14146c f36431g = C14146c.m50072a(ExperimentGroupDO.COLUMN_KEY).m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();

    /* renamed from: h */
    public static final C14146c f36432h = C14146c.m50072a("value").m50077b(AtProtobuf.m43449b().m43451c(2).m43450a()).m50076a();

    /* renamed from: i */
    public static final InterfaceC14147d f36433i = new InterfaceC14147d() { // from class: com.google.firebase.encoders.proto.c
        @Override // e40.InterfaceC14145b
        public final void encode(Object obj, Object obj2) {
            C12092d.m43453a((Map.Entry) obj, (InterfaceC14148e) obj2);
        }
    };

    /* renamed from: a */
    public OutputStream f36434a;

    /* renamed from: b */
    public final Map f36435b;

    /* renamed from: c */
    public final Map f36436c;

    /* renamed from: d */
    public final InterfaceC14147d f36437d;

    /* renamed from: e */
    public final C12095g f36438e = new C12095g(this);

    /* renamed from: com.google.firebase.encoders.proto.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36439a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            f36439a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36439a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36439a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C12092d(OutputStream outputStream, Map map, Map map2, InterfaceC14147d interfaceC14147d) {
        this.f36434a = outputStream;
        this.f36435b = map;
        this.f36436c = map2;
        this.f36437d = interfaceC14147d;
    }

    /* renamed from: a */
    public static /* synthetic */ void m43453a(Map.Entry entry, InterfaceC14148e interfaceC14148e) {
        interfaceC14148e.mo36454b(f36431g, entry.getKey());
        interfaceC14148e.mo36454b(f36432h, entry.getValue());
    }

    /* renamed from: p */
    public static ByteBuffer m43454p(int i11) {
        return ByteBuffer.allocate(i11).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* renamed from: u */
    public static Protobuf m43455u(C14146c c14146c) {
        Protobuf protobuf = (Protobuf) c14146c.m50075c(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: v */
    public static int m43456v(C14146c c14146c) {
        Protobuf protobuf = (Protobuf) c14146c.m50075c(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: b */
    public InterfaceC14148e mo36454b(C14146c c14146c, Object obj) {
        return m43465o(c14146c, obj, true);
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: f */
    public InterfaceC14148e mo36458f(C14146c c14146c, double d11) {
        return m43463m(c14146c, d11, true);
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C12092d mo36455c(C14146c c14146c, int i11) {
        return m43458h(c14146c, i11, true);
    }

    /* renamed from: h */
    public C12092d m43458h(C14146c c14146c, int i11, boolean z11) throws IOException {
        if (!z11 || i11 != 0) {
            Protobuf protobufM43455u = m43455u(c14146c);
            int i12 = a.f36439a[protobufM43455u.intEncoding().ordinal()];
            if (i12 == 1) {
                m43470w(protobufM43455u.tag() << 3);
                m43470w(i11);
                return this;
            }
            if (i12 == 2) {
                m43470w(protobufM43455u.tag() << 3);
                m43470w((i11 << 1) ^ (i11 >> 31));
                return this;
            }
            if (i12 == 3) {
                m43470w((protobufM43455u.tag() << 3) | 5);
                this.f36434a.write(m43454p(4).putInt(i11).array());
                return this;
            }
        }
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C12092d mo36456d(C14146c c14146c, long j11) {
        return m43460j(c14146c, j11, true);
    }

    /* renamed from: j */
    public C12092d m43460j(C14146c c14146c, long j11, boolean z11) throws IOException {
        if (!z11 || j11 != 0) {
            Protobuf protobufM43455u = m43455u(c14146c);
            int i11 = a.f36439a[protobufM43455u.intEncoding().ordinal()];
            if (i11 == 1) {
                m43470w(protobufM43455u.tag() << 3);
                m43471x(j11);
                return this;
            }
            if (i11 == 2) {
                m43470w(protobufM43455u.tag() << 3);
                m43471x((j11 >> 63) ^ (j11 << 1));
                return this;
            }
            if (i11 == 3) {
                m43470w((protobufM43455u.tag() << 3) | 1);
                this.f36434a.write(m43454p(8).putLong(j11).array());
                return this;
            }
        }
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C12092d mo36457e(C14146c c14146c, boolean z11) {
        return m43462l(c14146c, z11, true);
    }

    /* renamed from: l */
    public C12092d m43462l(C14146c c14146c, boolean z11, boolean z12) {
        return m43458h(c14146c, z11 ? 1 : 0, z12);
    }

    /* renamed from: m */
    public InterfaceC14148e m43463m(C14146c c14146c, double d11, boolean z11) throws IOException {
        if (z11 && d11 == 0.0d) {
            return this;
        }
        m43470w((m43456v(c14146c) << 3) | 1);
        this.f36434a.write(m43454p(8).putDouble(d11).array());
        return this;
    }

    /* renamed from: n */
    public InterfaceC14148e m43464n(C14146c c14146c, float f11, boolean z11) throws IOException {
        if (z11 && f11 == 0.0f) {
            return this;
        }
        m43470w((m43456v(c14146c) << 3) | 5);
        this.f36434a.write(m43454p(4).putFloat(f11).array());
        return this;
    }

    /* renamed from: o */
    public InterfaceC14148e m43465o(C14146c c14146c, Object obj, boolean z11) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z11 || charSequence.length() != 0) {
                    m43470w((m43456v(c14146c) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f36430f);
                    m43470w(bytes.length);
                    this.f36434a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m43465o(c14146c, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m43467r(f36433i, c14146c, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return m43463m(c14146c, ((Double) obj).doubleValue(), z11);
                }
                if (obj instanceof Float) {
                    return m43464n(c14146c, ((Float) obj).floatValue(), z11);
                }
                if (obj instanceof Number) {
                    return m43460j(c14146c, ((Number) obj).longValue(), z11);
                }
                if (obj instanceof Boolean) {
                    return m43462l(c14146c, ((Boolean) obj).booleanValue(), z11);
                }
                if (!(obj instanceof byte[])) {
                    InterfaceC14147d interfaceC14147d = (InterfaceC14147d) this.f36435b.get(obj.getClass());
                    if (interfaceC14147d != null) {
                        return m43467r(interfaceC14147d, c14146c, obj, z11);
                    }
                    InterfaceC14149f interfaceC14149f = (InterfaceC14149f) this.f36436c.get(obj.getClass());
                    return interfaceC14149f != null ? m43468s(interfaceC14149f, c14146c, obj, z11) : obj instanceof InterfaceC12090b ? mo36455c(c14146c, ((InterfaceC12090b) obj).getNumber()) : obj instanceof Enum ? mo36455c(c14146c, ((Enum) obj).ordinal()) : m43467r(this.f36437d, c14146c, obj, z11);
                }
                byte[] bArr = (byte[]) obj;
                if (!z11 || bArr.length != 0) {
                    m43470w((m43456v(c14146c) << 3) | 2);
                    m43470w(bArr.length);
                    this.f36434a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    /* renamed from: q */
    public final long m43466q(InterfaceC14147d interfaceC14147d, Object obj) throws IOException {
        C12089a c12089a = new C12089a();
        try {
            OutputStream outputStream = this.f36434a;
            this.f36434a = c12089a;
            try {
                interfaceC14147d.encode(obj, this);
                this.f36434a = outputStream;
                long jM43452a = c12089a.m43452a();
                c12089a.close();
                return jM43452a;
            } catch (Throwable th2) {
                this.f36434a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c12089a.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* renamed from: r */
    public final C12092d m43467r(InterfaceC14147d interfaceC14147d, C14146c c14146c, Object obj, boolean z11) throws IOException {
        long jM43466q = m43466q(interfaceC14147d, obj);
        if (z11 && jM43466q == 0) {
            return this;
        }
        m43470w((m43456v(c14146c) << 3) | 2);
        m43471x(jM43466q);
        interfaceC14147d.encode(obj, this);
        return this;
    }

    /* renamed from: s */
    public final C12092d m43468s(InterfaceC14149f interfaceC14149f, C14146c c14146c, Object obj, boolean z11) {
        this.f36438e.m43480c(c14146c, z11);
        interfaceC14149f.encode(obj, this.f36438e);
        return this;
    }

    /* renamed from: t */
    public C12092d m43469t(Object obj) {
        if (obj == null) {
            return this;
        }
        InterfaceC14147d interfaceC14147d = (InterfaceC14147d) this.f36435b.get(obj.getClass());
        if (interfaceC14147d != null) {
            interfaceC14147d.encode(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    /* renamed from: w */
    public final void m43470w(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            this.f36434a.write((i11 & 127) | 128);
            i11 >>>= 7;
        }
        this.f36434a.write(i11 & 127);
    }

    /* renamed from: x */
    public final void m43471x(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            this.f36434a.write((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        this.f36434a.write(((int) j11) & 127);
    }
}
