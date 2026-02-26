package com.google.android.gms.internal.mlkit_common;

import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.google.firebase.encoders.EncodingException;
import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import e40.InterfaceC14149f;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.mlkit_common.z */
/* loaded from: classes5.dex */
public final class C10006z implements InterfaceC14148e {

    /* renamed from: f */
    public static final Charset f30380f = Charset.forName(Constants.ENCODING);

    /* renamed from: g */
    public static final C14146c f30381g;

    /* renamed from: h */
    public static final C14146c f30382h;

    /* renamed from: i */
    public static final InterfaceC14147d f30383i;

    /* renamed from: a */
    public OutputStream f30384a;

    /* renamed from: b */
    public final Map f30385b;

    /* renamed from: c */
    public final Map f30386c;

    /* renamed from: d */
    public final InterfaceC14147d f30387d;

    /* renamed from: e */
    public final C9691d0 f30388e = new C9691d0(this);

    static {
        C14146c.b bVarM50072a = C14146c.m50072a(ExperimentGroupDO.COLUMN_KEY);
        C9950v c9950v = new C9950v();
        c9950v.m36409a(1);
        f30381g = bVarM50072a.m50077b(c9950v.m36410b()).m50076a();
        C14146c.b bVarM50072a2 = C14146c.m50072a("value");
        C9950v c9950v2 = new C9950v();
        c9950v2.m36409a(2);
        f30382h = bVarM50072a2.m50077b(c9950v2.m36410b()).m50076a();
        f30383i = new InterfaceC14147d() { // from class: com.google.android.gms.internal.mlkit_common.y
            @Override // e40.InterfaceC14145b
            public final void encode(Object obj, Object obj2) {
                C10006z.m36449l((Map.Entry) obj, (InterfaceC14148e) obj2);
            }
        };
    }

    public C10006z(OutputStream outputStream, Map map, Map map2, InterfaceC14147d interfaceC14147d) {
        this.f30384a = outputStream;
        this.f30385b = map;
        this.f30386c = map2;
        this.f30387d = interfaceC14147d;
    }

    /* renamed from: l */
    public static /* synthetic */ void m36449l(Map.Entry entry, InterfaceC14148e interfaceC14148e) {
        interfaceC14148e.mo36454b(f30381g, entry.getKey());
        interfaceC14148e.mo36454b(f30382h, entry.getValue());
    }

    /* renamed from: m */
    public static int m36450m(C14146c c14146c) {
        zzbl zzblVar = (zzbl) c14146c.m50075c(zzbl.class);
        if (zzblVar != null) {
            return zzblVar.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: o */
    public static zzbl m36451o(C14146c c14146c) {
        zzbl zzblVar = (zzbl) c14146c.m50075c(zzbl.class);
        if (zzblVar != null) {
            return zzblVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: r */
    public static ByteBuffer m36452r(int i11) {
        return ByteBuffer.allocate(i11).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* renamed from: a */
    public final InterfaceC14148e m36453a(C14146c c14146c, double d11, boolean z11) throws IOException {
        if (z11 && d11 == 0.0d) {
            return this;
        }
        m36467s((m36450m(c14146c) << 3) | 1);
        this.f30384a.write(m36452r(8).putDouble(d11).array());
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: b */
    public final InterfaceC14148e mo36454b(C14146c c14146c, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m36460h(c14146c, obj, true);
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: c */
    public final /* synthetic */ InterfaceC14148e mo36455c(C14146c c14146c, int i11) throws IOException {
        m36461i(c14146c, i11, true);
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: d */
    public final /* synthetic */ InterfaceC14148e mo36456d(C14146c c14146c, long j11) throws IOException {
        m36462j(c14146c, j11, true);
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: e */
    public final /* synthetic */ InterfaceC14148e mo36457e(C14146c c14146c, boolean z11) throws IOException {
        m36461i(c14146c, z11 ? 1 : 0, true);
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: f */
    public final InterfaceC14148e mo36458f(C14146c c14146c, double d11) throws IOException {
        m36453a(c14146c, d11, true);
        return this;
    }

    /* renamed from: g */
    public final InterfaceC14148e m36459g(C14146c c14146c, float f11, boolean z11) throws IOException {
        if (z11 && f11 == 0.0f) {
            return this;
        }
        m36467s((m36450m(c14146c) << 3) | 5);
        this.f30384a.write(m36452r(4).putFloat(f11).array());
        return this;
    }

    /* renamed from: h */
    public final InterfaceC14148e m36460h(C14146c c14146c, Object obj, boolean z11) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z11 || charSequence.length() != 0) {
                    m36467s((m36450m(c14146c) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f30380f);
                    m36467s(bytes.length);
                    this.f30384a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m36460h(c14146c, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m36465p(f30383i, c14146c, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    m36453a(c14146c, ((Double) obj).doubleValue(), z11);
                    return this;
                }
                if (obj instanceof Float) {
                    m36459g(c14146c, ((Float) obj).floatValue(), z11);
                    return this;
                }
                if (obj instanceof Number) {
                    m36462j(c14146c, ((Number) obj).longValue(), z11);
                    return this;
                }
                if (obj instanceof Boolean) {
                    m36461i(c14146c, ((Boolean) obj).booleanValue() ? 1 : 0, z11);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    InterfaceC14147d interfaceC14147d = (InterfaceC14147d) this.f30385b.get(obj.getClass());
                    if (interfaceC14147d != null) {
                        m36465p(interfaceC14147d, c14146c, obj, z11);
                        return this;
                    }
                    InterfaceC14149f interfaceC14149f = (InterfaceC14149f) this.f30386c.get(obj.getClass());
                    if (interfaceC14149f != null) {
                        m36466q(interfaceC14149f, c14146c, obj, z11);
                        return this;
                    }
                    if (obj instanceof InterfaceC9978x) {
                        m36461i(c14146c, ((InterfaceC9978x) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        m36461i(c14146c, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    m36465p(this.f30387d, c14146c, obj, z11);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z11 || bArr.length != 0) {
                    m36467s((m36450m(c14146c) << 3) | 2);
                    m36467s(bArr.length);
                    this.f30384a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    /* renamed from: i */
    public final C10006z m36461i(C14146c c14146c, int i11, boolean z11) throws IOException {
        if (!z11 || i11 != 0) {
            zzbl zzblVarM36451o = m36451o(c14146c);
            zzbk zzbkVar = zzbk.DEFAULT;
            int iOrdinal = zzblVarM36451o.zzb().ordinal();
            if (iOrdinal == 0) {
                m36467s(zzblVarM36451o.zza() << 3);
                m36467s(i11);
                return this;
            }
            if (iOrdinal == 1) {
                m36467s(zzblVarM36451o.zza() << 3);
                m36467s((i11 + i11) ^ (i11 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                m36467s((zzblVarM36451o.zza() << 3) | 5);
                this.f30384a.write(m36452r(4).putInt(i11).array());
                return this;
            }
        }
        return this;
    }

    /* renamed from: j */
    public final C10006z m36462j(C14146c c14146c, long j11, boolean z11) throws IOException {
        if (!z11 || j11 != 0) {
            zzbl zzblVarM36451o = m36451o(c14146c);
            zzbk zzbkVar = zzbk.DEFAULT;
            int iOrdinal = zzblVarM36451o.zzb().ordinal();
            if (iOrdinal == 0) {
                m36467s(zzblVarM36451o.zza() << 3);
                m36468t(j11);
                return this;
            }
            if (iOrdinal == 1) {
                m36467s(zzblVarM36451o.zza() << 3);
                m36468t((j11 >> 63) ^ (j11 + j11));
                return this;
            }
            if (iOrdinal == 2) {
                m36467s((zzblVarM36451o.zza() << 3) | 1);
                this.f30384a.write(m36452r(8).putLong(j11).array());
                return this;
            }
        }
        return this;
    }

    /* renamed from: k */
    public final C10006z m36463k(Object obj) {
        if (obj == null) {
            return this;
        }
        InterfaceC14147d interfaceC14147d = (InterfaceC14147d) this.f30385b.get(obj.getClass());
        if (interfaceC14147d == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        interfaceC14147d.encode(obj, this);
        return this;
    }

    /* renamed from: n */
    public final long m36464n(InterfaceC14147d interfaceC14147d, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C9964w c9964w = new C9964w();
        try {
            OutputStream outputStream = this.f30384a;
            this.f30384a = c9964w;
            try {
                interfaceC14147d.encode(obj, this);
                this.f30384a = outputStream;
                long jM36418a = c9964w.m36418a();
                c9964w.close();
                return jM36418a;
            } catch (Throwable th2) {
                this.f30384a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c9964w.close();
            } catch (Throwable th4) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                } catch (Exception unused) {
                }
            }
            throw th3;
        }
    }

    /* renamed from: p */
    public final C10006z m36465p(InterfaceC14147d interfaceC14147d, C14146c c14146c, Object obj, boolean z11) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long jM36464n = m36464n(interfaceC14147d, obj);
        if (z11 && jM36464n == 0) {
            return this;
        }
        m36467s((m36450m(c14146c) << 3) | 2);
        m36468t(jM36464n);
        interfaceC14147d.encode(obj, this);
        return this;
    }

    /* renamed from: q */
    public final C10006z m36466q(InterfaceC14149f interfaceC14149f, C14146c c14146c, Object obj, boolean z11) {
        this.f30388e.m36308b(c14146c, z11);
        interfaceC14149f.encode(obj, this.f30388e);
        return this;
    }

    /* renamed from: s */
    public final void m36467s(int i11) throws IOException {
        while (true) {
            long j11 = i11 & (-128);
            OutputStream outputStream = this.f30384a;
            if (j11 == 0) {
                outputStream.write(i11 & 127);
                return;
            } else {
                outputStream.write((i11 & 127) | 128);
                i11 >>>= 7;
            }
        }
    }

    /* renamed from: t */
    public final void m36468t(long j11) throws IOException {
        while (true) {
            long j12 = (-128) & j11;
            OutputStream outputStream = this.f30384a;
            if (j12 == 0) {
                outputStream.write(((int) j11) & 127);
                return;
            } else {
                outputStream.write((((int) j11) & 127) | 128);
                j11 >>>= 7;
            }
        }
    }
}
