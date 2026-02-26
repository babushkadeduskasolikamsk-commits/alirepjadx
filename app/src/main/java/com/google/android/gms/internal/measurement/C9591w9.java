package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Locale;

/* renamed from: com.google.android.gms.internal.measurement.w9 */
/* loaded from: classes5.dex */
public final class C9591w9 extends AbstractC9607x9 {

    /* renamed from: d */
    public final byte[] f29369d;

    /* renamed from: e */
    public final int f29370e;

    /* renamed from: f */
    public int f29371f;

    public C9591w9(byte[] bArr, int i11, int i12) {
        super(null);
        int length = bArr.length;
        if (((length - i12) | i12) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i12)));
        }
        this.f29369d = bArr;
        this.f29371f = 0;
        this.f29370e = i12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: A */
    public final void mo36108A(long j11) throws zzlk {
        int i11 = this.f29371f;
        try {
            byte[] bArr = this.f29369d;
            bArr[i11] = (byte) j11;
            bArr[i11 + 1] = (byte) (j11 >> 8);
            bArr[i11 + 2] = (byte) (j11 >> 16);
            bArr[i11 + 3] = (byte) (j11 >> 24);
            bArr[i11 + 4] = (byte) (j11 >> 32);
            bArr[i11 + 5] = (byte) (j11 >> 40);
            bArr[i11 + 6] = (byte) (j11 >> 48);
            bArr[i11 + 7] = (byte) (j11 >> 56);
            this.f29371f = i11 + 8;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzlk(i11, this.f29370e, 8, e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: B */
    public final void mo36109B(byte[] bArr, int i11, int i12) {
        m36112F(bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: C */
    public final void mo36110C(String str) throws zzlk {
        int i11 = this.f29371f;
        try {
            int iM36160E = AbstractC9607x9.m36160E(str.length() * 3);
            int iM36160E2 = AbstractC9607x9.m36160E(str.length());
            if (iM36160E2 != iM36160E) {
                mo36128x(AbstractC9477pc.m35409b(str));
                byte[] bArr = this.f29369d;
                int i12 = this.f29371f;
                this.f29371f = AbstractC9477pc.m35410c(str, bArr, i12, this.f29370e - i12);
                return;
            }
            int i13 = i11 + iM36160E2;
            this.f29371f = i13;
            int iM35410c = AbstractC9477pc.m35410c(str, this.f29369d, i13, this.f29370e - i13);
            this.f29371f = i11;
            mo36128x((iM35410c - i11) - iM36160E2);
            this.f29371f = iM35410c;
        } catch (zzoq e11) {
            this.f29371f = i11;
            m36168f(str, e11);
        } catch (IndexOutOfBoundsException e12) {
            throw new zzlk(e12);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: D */
    public final int mo36111D() {
        return this.f29370e - this.f29371f;
    }

    /* renamed from: F */
    public final void m36112F(byte[] bArr, int i11, int i12) {
        try {
            System.arraycopy(bArr, 0, this.f29369d, this.f29371f, i12);
            this.f29371f += i12;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzlk(this.f29371f, this.f29370e, i12, e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: i */
    public final void mo36113i(int i11, int i12) throws zzlk {
        mo36128x((i11 << 3) | i12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: j */
    public final void mo36114j(int i11, int i12) throws zzlk {
        mo36128x(i11 << 3);
        mo36127w(i12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: k */
    public final void mo36115k(int i11, int i12) throws zzlk {
        mo36128x(i11 << 3);
        mo36128x(i12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: l */
    public final void mo36116l(int i11, int i12) throws zzlk {
        mo36128x((i11 << 3) | 5);
        mo36129y(i12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: m */
    public final void mo36117m(int i11, long j11) throws zzlk {
        mo36128x(i11 << 3);
        mo36130z(j11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: n */
    public final void mo36118n(int i11, long j11) throws zzlk {
        mo36128x((i11 << 3) | 1);
        mo36108A(j11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: o */
    public final void mo36119o(int i11, boolean z11) throws zzlk {
        mo36128x(i11 << 3);
        mo36126v(z11 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: p */
    public final void mo36120p(int i11, String str) throws zzlk {
        mo36128x((i11 << 3) | 2);
        mo36110C(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: q */
    public final void mo36121q(int i11, zzlg zzlgVar) throws IOException {
        mo36128x((i11 << 3) | 2);
        mo36122r(zzlgVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: r */
    public final void mo36122r(zzlg zzlgVar) throws IOException {
        mo36128x(zzlgVar.zzc());
        zzlgVar.zzf(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: s */
    public final void mo36123s(byte[] bArr, int i11, int i12) throws zzlk {
        mo36128x(i12);
        m36112F(bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: t */
    public final void mo36124t(int i11, InterfaceC9408lb interfaceC9408lb, InterfaceC9593wb interfaceC9593wb) throws zzlk {
        mo36128x((i11 << 3) | 2);
        mo36128x(((AbstractC9356i9) interfaceC9408lb).mo35037f(interfaceC9593wb));
        interfaceC9593wb.mo35374f(interfaceC9408lb, this.f29381a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: u */
    public final void mo36125u(InterfaceC9408lb interfaceC9408lb) throws zzlk {
        mo36128x(interfaceC9408lb.mo35147a());
        interfaceC9408lb.mo35149d(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: v */
    public final void mo36126v(byte b11) throws zzlk {
        int i11;
        int i12 = this.f29371f;
        try {
            i11 = i12 + 1;
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
        try {
            this.f29369d[i12] = b11;
            this.f29371f = i11;
        } catch (IndexOutOfBoundsException e12) {
            e = e12;
            i12 = i11;
            throw new zzlk(i12, this.f29370e, 1, e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: w */
    public final void mo36127w(int i11) throws zzlk {
        if (i11 >= 0) {
            mo36128x(i11);
        } else {
            mo36130z(i11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: x */
    public final void mo36128x(int i11) throws zzlk {
        int i12;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i13 = this.f29371f;
        while ((i11 & (-128)) != 0) {
            try {
                i12 = i13 + 1;
            } catch (IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                throw new zzlk(i13, this.f29370e, 1, indexOutOfBoundsException);
            }
            try {
                this.f29369d[i13] = (byte) (i11 | 128);
                i11 >>>= 7;
                i13 = i12;
            } catch (IndexOutOfBoundsException e12) {
                indexOutOfBoundsException = e12;
                i13 = i12;
                throw new zzlk(i13, this.f29370e, 1, indexOutOfBoundsException);
            }
        }
        i12 = i13 + 1;
        this.f29369d[i13] = (byte) i11;
        this.f29371f = i12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: y */
    public final void mo36129y(int i11) throws zzlk {
        int i12 = this.f29371f;
        try {
            byte[] bArr = this.f29369d;
            bArr[i12] = (byte) i11;
            bArr[i12 + 1] = (byte) (i11 >> 8);
            bArr[i12 + 2] = (byte) (i11 >> 16);
            bArr[i12 + 3] = (byte) (i11 >> 24);
            this.f29371f = i12 + 4;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzlk(i12, this.f29370e, 4, e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9607x9
    /* renamed from: z */
    public final void mo36130z(long j11) throws zzlk {
        int i11;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i12;
        boolean z11 = AbstractC9607x9.f29380c;
        int i13 = this.f29371f;
        if (!z11 || this.f29370e - i13 < 10) {
            while ((j11 & (-128)) != 0) {
                try {
                    i12 = i13 + 1;
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                }
                try {
                    this.f29369d[i13] = (byte) (((int) j11) | 128);
                    j11 >>>= 7;
                    i13 = i12;
                } catch (IndexOutOfBoundsException e12) {
                    indexOutOfBoundsException = e12;
                    i13 = i12;
                    throw new zzlk(i13, this.f29370e, 1, indexOutOfBoundsException);
                }
            }
            i11 = i13 + 1;
            try {
                this.f29369d[i13] = (byte) j11;
            } catch (IndexOutOfBoundsException e13) {
                indexOutOfBoundsException = e13;
                i13 = i11;
                throw new zzlk(i13, this.f29370e, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j11 & (-128)) != 0) {
                AbstractC9443nc.m35257u(this.f29369d, i13, (byte) (((int) j11) | 128));
                j11 >>>= 7;
                i13++;
            }
            i11 = i13 + 1;
            AbstractC9443nc.m35257u(this.f29369d, i13, (byte) j11);
        }
        this.f29371f = i11;
    }
}
