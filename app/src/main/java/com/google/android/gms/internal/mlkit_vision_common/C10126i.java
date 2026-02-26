package com.google.android.gms.internal.mlkit_vision_common;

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

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.i */
/* loaded from: classes5.dex */
public final class C10126i implements InterfaceC14148e {

    /* renamed from: f */
    public static final Charset f30643f = Charset.forName(Constants.ENCODING);

    /* renamed from: g */
    public static final C14146c f30644g;

    /* renamed from: h */
    public static final C14146c f30645h;

    /* renamed from: i */
    public static final InterfaceC14147d f30646i;

    /* renamed from: a */
    public OutputStream f30647a;

    /* renamed from: b */
    public final Map f30648b;

    /* renamed from: c */
    public final Map f30649c;

    /* renamed from: d */
    public final InterfaceC14147d f30650d;

    /* renamed from: e */
    public final C10178m f30651e = new C10178m(this);

    static {
        C14146c.b bVarM50072a = C14146c.m50072a(ExperimentGroupDO.COLUMN_KEY);
        C10074e c10074e = new C10074e();
        c10074e.m36525a(1);
        f30644g = bVarM50072a.m50077b(c10074e.m36526b()).m50076a();
        C14146c.b bVarM50072a2 = C14146c.m50072a("value");
        C10074e c10074e2 = new C10074e();
        c10074e2.m36525a(2);
        f30645h = bVarM50072a2.m50077b(c10074e2.m36526b()).m50076a();
        f30646i = new InterfaceC14147d() { // from class: com.google.android.gms.internal.mlkit_vision_common.h
            @Override // e40.InterfaceC14145b
            public final void encode(Object obj, Object obj2) {
                C10126i.m36547l((Map.Entry) obj, (InterfaceC14148e) obj2);
            }
        };
    }

    public C10126i(OutputStream outputStream, Map map, Map map2, InterfaceC14147d interfaceC14147d) {
        this.f30647a = outputStream;
        this.f30648b = map;
        this.f30649c = map2;
        this.f30650d = interfaceC14147d;
    }

    /* renamed from: l */
    public static /* synthetic */ void m36547l(Map.Entry entry, InterfaceC14148e interfaceC14148e) {
        interfaceC14148e.mo36454b(f30644g, entry.getKey());
        interfaceC14148e.mo36454b(f30645h, entry.getValue());
    }

    /* renamed from: m */
    private static int m36548m(C14146c c14146c) {
        zzai zzaiVar = (zzai) c14146c.m50075c(zzai.class);
        if (zzaiVar != null) {
            return zzaiVar.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: n */
    private final long m36549n(InterfaceC14147d interfaceC14147d, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C10087f c10087f = new C10087f();
        try {
            OutputStream outputStream = this.f30647a;
            this.f30647a = c10087f;
            try {
                interfaceC14147d.encode(obj, this);
                this.f30647a = outputStream;
                long jM36532a = c10087f.m36532a();
                c10087f.close();
                return jM36532a;
            } catch (Throwable th2) {
                this.f30647a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c10087f.close();
            } catch (Throwable th4) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                } catch (Exception unused) {
                }
            }
            throw th3;
        }
    }

    /* renamed from: o */
    public static zzai m36550o(C14146c c14146c) {
        zzai zzaiVar = (zzai) c14146c.m50075c(zzai.class);
        if (zzaiVar != null) {
            return zzaiVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: r */
    private static ByteBuffer m36551r(int i11) {
        return ByteBuffer.allocate(i11).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* renamed from: s */
    private final void m36552s(int i11) throws IOException {
        while (true) {
            long j11 = i11 & (-128);
            OutputStream outputStream = this.f30647a;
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
    private final void m36553t(long j11) throws IOException {
        while (true) {
            long j12 = (-128) & j11;
            OutputStream outputStream = this.f30647a;
            if (j12 == 0) {
                outputStream.write(((int) j11) & 127);
                return;
            } else {
                outputStream.write((((int) j11) & 127) | 128);
                j11 >>>= 7;
            }
        }
    }

    /* renamed from: a */
    public final InterfaceC14148e m36554a(C14146c c14146c, double d11, boolean z11) throws IOException {
        if (z11 && d11 == 0.0d) {
            return this;
        }
        m36552s((m36548m(c14146c) << 3) | 1);
        this.f30647a.write(m36551r(8).putDouble(d11).array());
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: b */
    public final InterfaceC14148e mo36454b(C14146c c14146c, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m36556h(c14146c, obj, true);
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: c */
    public final /* synthetic */ InterfaceC14148e mo36455c(C14146c c14146c, int i11) throws IOException {
        m36557i(c14146c, i11, true);
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: d */
    public final /* synthetic */ InterfaceC14148e mo36456d(C14146c c14146c, long j11) throws IOException {
        m36558j(c14146c, j11, true);
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: e */
    public final /* synthetic */ InterfaceC14148e mo36457e(C14146c c14146c, boolean z11) throws IOException {
        m36557i(c14146c, z11 ? 1 : 0, true);
        return this;
    }

    @Override // e40.InterfaceC14148e
    /* renamed from: f */
    public final InterfaceC14148e mo36458f(C14146c c14146c, double d11) throws IOException {
        m36554a(c14146c, d11, true);
        return this;
    }

    /* renamed from: g */
    public final InterfaceC14148e m36555g(C14146c c14146c, float f11, boolean z11) throws IOException {
        if (z11 && f11 == 0.0f) {
            return this;
        }
        m36552s((m36548m(c14146c) << 3) | 5);
        this.f30647a.write(m36551r(4).putFloat(f11).array());
        return this;
    }

    /* renamed from: h */
    public final InterfaceC14148e m36556h(C14146c c14146c, Object obj, boolean z11) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z11 || charSequence.length() != 0) {
                    m36552s((m36548m(c14146c) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f30643f);
                    m36552s(bytes.length);
                    this.f30647a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m36556h(c14146c, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m36560p(f30646i, c14146c, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    m36554a(c14146c, ((Double) obj).doubleValue(), z11);
                    return this;
                }
                if (obj instanceof Float) {
                    m36555g(c14146c, ((Float) obj).floatValue(), z11);
                    return this;
                }
                if (obj instanceof Number) {
                    m36558j(c14146c, ((Number) obj).longValue(), z11);
                    return this;
                }
                if (obj instanceof Boolean) {
                    m36557i(c14146c, ((Boolean) obj).booleanValue() ? 1 : 0, z11);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    InterfaceC14147d interfaceC14147d = (InterfaceC14147d) this.f30648b.get(obj.getClass());
                    if (interfaceC14147d != null) {
                        m36560p(interfaceC14147d, c14146c, obj, z11);
                        return this;
                    }
                    InterfaceC14149f interfaceC14149f = (InterfaceC14149f) this.f30649c.get(obj.getClass());
                    if (interfaceC14149f != null) {
                        m36561q(interfaceC14149f, c14146c, obj, z11);
                        return this;
                    }
                    if (obj instanceof InterfaceC10100g) {
                        m36557i(c14146c, ((InterfaceC10100g) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        m36557i(c14146c, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    m36560p(this.f30650d, c14146c, obj, z11);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z11 || bArr.length != 0) {
                    m36552s((m36548m(c14146c) << 3) | 2);
                    m36552s(bArr.length);
                    this.f30647a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    /* renamed from: i */
    public final C10126i m36557i(C14146c c14146c, int i11, boolean z11) throws IOException {
        if (!z11 || i11 != 0) {
            zzai zzaiVarM36550o = m36550o(c14146c);
            zzah zzahVar = zzah.DEFAULT;
            int iOrdinal = zzaiVarM36550o.zzb().ordinal();
            if (iOrdinal == 0) {
                m36552s(zzaiVarM36550o.zza() << 3);
                m36552s(i11);
                return this;
            }
            if (iOrdinal == 1) {
                m36552s(zzaiVarM36550o.zza() << 3);
                m36552s((i11 + i11) ^ (i11 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                m36552s((zzaiVarM36550o.zza() << 3) | 5);
                this.f30647a.write(m36551r(4).putInt(i11).array());
                return this;
            }
        }
        return this;
    }

    /* renamed from: j */
    public final C10126i m36558j(C14146c c14146c, long j11, boolean z11) throws IOException {
        if (!z11 || j11 != 0) {
            zzai zzaiVarM36550o = m36550o(c14146c);
            zzah zzahVar = zzah.DEFAULT;
            int iOrdinal = zzaiVarM36550o.zzb().ordinal();
            if (iOrdinal == 0) {
                m36552s(zzaiVarM36550o.zza() << 3);
                m36553t(j11);
                return this;
            }
            if (iOrdinal == 1) {
                m36552s(zzaiVarM36550o.zza() << 3);
                m36553t((j11 >> 63) ^ (j11 + j11));
                return this;
            }
            if (iOrdinal == 2) {
                m36552s((zzaiVarM36550o.zza() << 3) | 1);
                this.f30647a.write(m36551r(8).putLong(j11).array());
                return this;
            }
        }
        return this;
    }

    /* renamed from: k */
    public final C10126i m36559k(Object obj) {
        if (obj == null) {
            return this;
        }
        InterfaceC14147d interfaceC14147d = (InterfaceC14147d) this.f30648b.get(obj.getClass());
        if (interfaceC14147d == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        interfaceC14147d.encode(obj, this);
        return this;
    }

    /* renamed from: p */
    public final C10126i m36560p(InterfaceC14147d interfaceC14147d, C14146c c14146c, Object obj, boolean z11) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long jM36549n = m36549n(interfaceC14147d, obj);
        if (z11 && jM36549n == 0) {
            return this;
        }
        m36552s((m36548m(c14146c) << 3) | 2);
        m36553t(jM36549n);
        interfaceC14147d.encode(obj, this);
        return this;
    }

    /* renamed from: q */
    public final C10126i m36561q(InterfaceC14149f interfaceC14149f, C14146c c14146c, Object obj, boolean z11) {
        this.f30651e.m36565b(c14146c, z11);
        interfaceC14149f.encode(obj, this.f30651e);
        return this;
    }
}
