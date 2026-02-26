package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.measurement.x9 */
/* loaded from: classes5.dex */
public abstract class AbstractC9607x9 extends AbstractC9457o9 {

    /* renamed from: b */
    public static final Logger f29379b = Logger.getLogger(AbstractC9607x9.class.getName());

    /* renamed from: c */
    public static final boolean f29380c = AbstractC9443nc.m35242f();

    /* renamed from: a */
    public C9623y9 f29381a;

    public /* synthetic */ AbstractC9607x9(byte[] bArr) {
    }

    /* renamed from: E */
    public static int m36160E(int i11) {
        return (352 - (Integer.numberOfLeadingZeros(i11) * 9)) >>> 6;
    }

    /* renamed from: a */
    public static int m36161a(long j11) {
        return (640 - (Long.numberOfLeadingZeros(j11) * 9)) >>> 6;
    }

    /* renamed from: b */
    public static int m36162b(String str) {
        int length;
        try {
            length = AbstractC9477pc.m35409b(str);
        } catch (zzoq unused) {
            length = str.getBytes(AbstractC9576va.f29355a).length;
        }
        return m36160E(length) + length;
    }

    /* renamed from: c */
    public static int m36163c(InterfaceC9408lb interfaceC9408lb) {
        int iMo35147a = interfaceC9408lb.mo35147a();
        return m36160E(iMo35147a) + iMo35147a;
    }

    /* renamed from: d */
    public static int m36164d(InterfaceC9408lb interfaceC9408lb, InterfaceC9593wb interfaceC9593wb) {
        int iMo35037f = ((AbstractC9356i9) interfaceC9408lb).mo35037f(interfaceC9593wb);
        return m36160E(iMo35037f) + iMo35037f;
    }

    /* renamed from: g */
    public static int m36165g(int i11, InterfaceC9408lb interfaceC9408lb, InterfaceC9593wb interfaceC9593wb) {
        int iM36160E = m36160E(i11 << 3);
        return iM36160E + iM36160E + ((AbstractC9356i9) interfaceC9408lb).mo35037f(interfaceC9593wb);
    }

    /* renamed from: A */
    public abstract void mo36108A(long j11);

    /* renamed from: B */
    public abstract void mo36109B(byte[] bArr, int i11, int i12);

    /* renamed from: C */
    public abstract void mo36110C(String str);

    /* renamed from: D */
    public abstract int mo36111D();

    /* renamed from: e */
    public final void m36167e() {
        if (mo36111D() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: f */
    public final void m36168f(String str, zzoq zzoqVar) throws zzlk {
        f29379b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzoqVar);
        byte[] bytes = str.getBytes(AbstractC9576va.f29355a);
        try {
            int length = bytes.length;
            mo36128x(length);
            mo36109B(bytes, 0, length);
        } catch (IndexOutOfBoundsException e11) {
            throw new zzlk(e11);
        }
    }

    /* renamed from: i */
    public abstract void mo36113i(int i11, int i12);

    /* renamed from: j */
    public abstract void mo36114j(int i11, int i12);

    /* renamed from: k */
    public abstract void mo36115k(int i11, int i12);

    /* renamed from: l */
    public abstract void mo36116l(int i11, int i12);

    /* renamed from: m */
    public abstract void mo36117m(int i11, long j11);

    /* renamed from: n */
    public abstract void mo36118n(int i11, long j11);

    /* renamed from: o */
    public abstract void mo36119o(int i11, boolean z11);

    /* renamed from: p */
    public abstract void mo36120p(int i11, String str);

    /* renamed from: q */
    public abstract void mo36121q(int i11, zzlg zzlgVar);

    /* renamed from: r */
    public abstract void mo36122r(zzlg zzlgVar);

    /* renamed from: s */
    public abstract void mo36123s(byte[] bArr, int i11, int i12);

    /* renamed from: t */
    public abstract void mo36124t(int i11, InterfaceC9408lb interfaceC9408lb, InterfaceC9593wb interfaceC9593wb);

    /* renamed from: u */
    public abstract void mo36125u(InterfaceC9408lb interfaceC9408lb);

    /* renamed from: v */
    public abstract void mo36126v(byte b11);

    /* renamed from: w */
    public abstract void mo36127w(int i11);

    /* renamed from: x */
    public abstract void mo36128x(int i11);

    /* renamed from: y */
    public abstract void mo36129y(int i11);

    /* renamed from: z */
    public abstract void mo36130z(long j11);
}
