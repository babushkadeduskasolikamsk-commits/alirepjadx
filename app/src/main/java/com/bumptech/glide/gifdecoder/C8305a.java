package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.KotlinVersion;
import kotlin.UByte;
import p168dv.C14085a;
import p168dv.C14086b;

/* renamed from: com.bumptech.glide.gifdecoder.a */
/* loaded from: classes4.dex */
public class C8305a implements GifDecoder {

    /* renamed from: u */
    public static final String f25537u = "a";

    /* renamed from: a */
    public int[] f25538a;

    /* renamed from: b */
    public final int[] f25539b;

    /* renamed from: c */
    public final GifDecoder.InterfaceC8304a f25540c;

    /* renamed from: d */
    public ByteBuffer f25541d;

    /* renamed from: e */
    public byte[] f25542e;

    /* renamed from: f */
    public short[] f25543f;

    /* renamed from: g */
    public byte[] f25544g;

    /* renamed from: h */
    public byte[] f25545h;

    /* renamed from: i */
    public byte[] f25546i;

    /* renamed from: j */
    public int[] f25547j;

    /* renamed from: k */
    public int f25548k;

    /* renamed from: l */
    public C14086b f25549l;

    /* renamed from: m */
    public Bitmap f25550m;

    /* renamed from: n */
    public boolean f25551n;

    /* renamed from: o */
    public int f25552o;

    /* renamed from: p */
    public int f25553p;

    /* renamed from: q */
    public int f25554q;

    /* renamed from: r */
    public int f25555r;

    /* renamed from: s */
    public Boolean f25556s;

    /* renamed from: t */
    public Bitmap.Config f25557t;

    public C8305a(GifDecoder.InterfaceC8304a interfaceC8304a, C14086b c14086b, ByteBuffer byteBuffer, int i11) {
        this(interfaceC8304a);
        m31270r(c14086b, byteBuffer, i11);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized Bitmap mo31247a() {
        try {
            if (this.f25549l.f41635c <= 0 || this.f25548k < 0) {
                if (Log.isLoggable(f25537u, 3)) {
                    int i11 = this.f25549l.f41635c;
                }
                this.f25552o = 1;
            }
            int i12 = this.f25552o;
            if (i12 != 1 && i12 != 2) {
                this.f25552o = 0;
                if (this.f25542e == null) {
                    this.f25542e = this.f25540c.mo31257b(KotlinVersion.MAX_COMPONENT_VALUE);
                }
                C14085a c14085a = (C14085a) this.f25549l.f41637e.get(this.f25548k);
                int i13 = this.f25548k - 1;
                C14085a c14085a2 = i13 >= 0 ? (C14085a) this.f25549l.f41637e.get(i13) : null;
                int[] iArr = c14085a.f41632k;
                if (iArr == null) {
                    iArr = this.f25549l.f41633a;
                }
                this.f25538a = iArr;
                if (iArr == null) {
                    Log.isLoggable(f25537u, 3);
                    this.f25552o = 1;
                    return null;
                }
                if (c14085a.f41627f) {
                    System.arraycopy(iArr, 0, this.f25539b, 0, iArr.length);
                    int[] iArr2 = this.f25539b;
                    this.f25538a = iArr2;
                    iArr2[c14085a.f41629h] = 0;
                    if (c14085a.f41628g == 2 && this.f25548k == 0) {
                        this.f25556s = Boolean.TRUE;
                    }
                }
                return m31271s(c14085a, c14085a2);
            }
            Log.isLoggable(f25537u, 3);
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: b */
    public void mo31248b() {
        this.f25548k = (this.f25548k + 1) % this.f25549l.f41635c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: c */
    public int mo31249c() {
        return this.f25549l.f41635c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void clear() {
        this.f25549l = null;
        byte[] bArr = this.f25546i;
        if (bArr != null) {
            this.f25540c.mo31260e(bArr);
        }
        int[] iArr = this.f25547j;
        if (iArr != null) {
            this.f25540c.mo31261f(iArr);
        }
        Bitmap bitmap = this.f25550m;
        if (bitmap != null) {
            this.f25540c.mo31256a(bitmap);
        }
        this.f25550m = null;
        this.f25541d = null;
        this.f25556s = null;
        byte[] bArr2 = this.f25542e;
        if (bArr2 != null) {
            this.f25540c.mo31260e(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: d */
    public void mo31250d(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f25557t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: e */
    public int mo31251e() {
        int i11 = this.f25549l.f41645m;
        if (i11 == -1) {
            return 1;
        }
        if (i11 == 0) {
            return 0;
        }
        return i11 + 1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: f */
    public int mo31252f() {
        int i11;
        if (this.f25549l.f41635c <= 0 || (i11 = this.f25548k) < 0) {
            return 0;
        }
        return m31266n(i11);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: g */
    public void mo31253g() {
        this.f25548k = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public ByteBuffer getData() {
        return this.f25541d;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: h */
    public int mo31254h() {
        return this.f25548k;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: i */
    public int mo31255i() {
        return this.f25541d.limit() + this.f25546i.length + (this.f25547j.length * 4);
    }

    /* renamed from: j */
    public final int m31262j(int i11, int i12, int i13) {
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = i11; i19 < this.f25553p + i11; i19++) {
            byte[] bArr = this.f25546i;
            if (i19 >= bArr.length || i19 >= i12) {
                break;
            }
            int i21 = this.f25538a[bArr[i19] & UByte.MAX_VALUE];
            if (i21 != 0) {
                i14 += (i21 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE;
                i15 += (i21 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE;
                i16 += (i21 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE;
                i17 += i21 & KotlinVersion.MAX_COMPONENT_VALUE;
                i18++;
            }
        }
        int i22 = i11 + i13;
        for (int i23 = i22; i23 < this.f25553p + i22; i23++) {
            byte[] bArr2 = this.f25546i;
            if (i23 >= bArr2.length || i23 >= i12) {
                break;
            }
            int i24 = this.f25538a[bArr2[i23] & UByte.MAX_VALUE];
            if (i24 != 0) {
                i14 += (i24 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE;
                i15 += (i24 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE;
                i16 += (i24 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE;
                i17 += i24 & KotlinVersion.MAX_COMPONENT_VALUE;
                i18++;
            }
        }
        if (i18 == 0) {
            return 0;
        }
        return ((i14 / i18) << 24) | ((i15 / i18) << 16) | ((i16 / i18) << 8) | (i17 / i18);
    }

    /* renamed from: k */
    public final void m31263k(C14085a c14085a) {
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr = this.f25547j;
        int i15 = c14085a.f41625d;
        int i16 = this.f25553p;
        int i17 = i15 / i16;
        int i18 = c14085a.f41623b / i16;
        int i19 = c14085a.f41624c / i16;
        int i21 = c14085a.f41622a / i16;
        boolean z11 = this.f25548k == 0;
        int i22 = this.f25555r;
        int i23 = this.f25554q;
        byte[] bArr = this.f25546i;
        int[] iArr2 = this.f25538a;
        Boolean bool = this.f25556s;
        int i24 = 8;
        int i25 = 0;
        int i26 = 0;
        int i27 = 1;
        while (i26 < i17) {
            int[] iArr3 = iArr;
            if (c14085a.f41626e) {
                if (i25 >= i17) {
                    int i28 = i27 + 1;
                    i11 = i17;
                    if (i28 == 2) {
                        i27 = i28;
                        i25 = 4;
                    } else if (i28 == 3) {
                        i27 = i28;
                        i25 = 2;
                        i24 = 4;
                    } else if (i28 != 4) {
                        i27 = i28;
                    } else {
                        i27 = i28;
                        i25 = 1;
                        i24 = 2;
                    }
                } else {
                    i11 = i17;
                }
                i12 = i25 + i24;
            } else {
                i11 = i17;
                i12 = i25;
                i25 = i26;
            }
            int i29 = i25 + i18;
            boolean z12 = i16 == 1;
            if (i29 < i23) {
                int i31 = i29 * i22;
                int i32 = i31 + i21;
                int i33 = i32 + i19;
                int i34 = i31 + i22;
                if (i34 < i33) {
                    i33 = i34;
                }
                i13 = i12;
                int i35 = i26 * i16 * c14085a.f41624c;
                if (z12) {
                    int i36 = i32;
                    while (i36 < i33) {
                        int i37 = i36;
                        int i38 = iArr2[bArr[i35] & UByte.MAX_VALUE];
                        if (i38 != 0) {
                            iArr3[i37] = i38;
                        } else if (z11 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i35 += i16;
                        i36 = i37 + 1;
                    }
                } else {
                    int i39 = ((i33 - i32) * i16) + i35;
                    i14 = i16;
                    int i41 = i32;
                    while (i41 < i33) {
                        int i42 = i33;
                        int iM31262j = m31262j(i35, i39, c14085a.f41624c);
                        if (iM31262j != 0) {
                            iArr3[i41] = iM31262j;
                        } else if (z11 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i35 += i14;
                        i41++;
                        i33 = i42;
                    }
                    i26++;
                    i16 = i14;
                    iArr = iArr3;
                    i17 = i11;
                    i25 = i13;
                }
            } else {
                i13 = i12;
            }
            i14 = i16;
            i26++;
            i16 = i14;
            iArr = iArr3;
            i17 = i11;
            i25 = i13;
        }
        if (this.f25556s == null) {
            this.f25556s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: l */
    public final void m31264l(C14085a c14085a) {
        C14085a c14085a2 = c14085a;
        int[] iArr = this.f25547j;
        int i11 = c14085a2.f41625d;
        int i12 = c14085a2.f41623b;
        int i13 = c14085a2.f41624c;
        int i14 = c14085a2.f41622a;
        boolean z11 = this.f25548k == 0;
        int i15 = this.f25555r;
        byte[] bArr = this.f25546i;
        int[] iArr2 = this.f25538a;
        int i16 = 0;
        byte b11 = -1;
        while (i16 < i11) {
            int i17 = (i16 + i12) * i15;
            int i18 = i17 + i14;
            int i19 = i18 + i13;
            int i21 = i17 + i15;
            if (i21 < i19) {
                i19 = i21;
            }
            int i22 = c14085a2.f41624c * i16;
            int i23 = i18;
            while (i23 < i19) {
                byte b12 = bArr[i22];
                int[] iArr3 = iArr;
                int i24 = b12 & UByte.MAX_VALUE;
                if (i24 != b11) {
                    int i25 = iArr2[i24];
                    if (i25 != 0) {
                        iArr3[i23] = i25;
                    } else {
                        b11 = b12;
                    }
                }
                i22++;
                i23++;
                iArr = iArr3;
            }
            i16++;
            c14085a2 = c14085a;
        }
        Boolean bool = this.f25556s;
        this.f25556s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f25556s == null && z11 && b11 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: m */
    public final void m31265m(C14085a c14085a) {
        int i11;
        int i12;
        byte[] bArr;
        short s11;
        C8305a c8305a = this;
        if (c14085a != null) {
            c8305a.f25541d.position(c14085a.f41631j);
        }
        if (c14085a == null) {
            C14086b c14086b = c8305a.f25549l;
            i11 = c14086b.f41638f;
            i12 = c14086b.f41639g;
        } else {
            i11 = c14085a.f41624c;
            i12 = c14085a.f41625d;
        }
        int i13 = i11 * i12;
        byte[] bArr2 = c8305a.f25546i;
        if (bArr2 == null || bArr2.length < i13) {
            c8305a.f25546i = c8305a.f25540c.mo31257b(i13);
        }
        byte[] bArr3 = c8305a.f25546i;
        if (c8305a.f25543f == null) {
            c8305a.f25543f = new short[4096];
        }
        short[] sArr = c8305a.f25543f;
        if (c8305a.f25544g == null) {
            c8305a.f25544g = new byte[4096];
        }
        byte[] bArr4 = c8305a.f25544g;
        if (c8305a.f25545h == null) {
            c8305a.f25545h = new byte[4097];
        }
        byte[] bArr5 = c8305a.f25545h;
        int iM31269q = c8305a.m31269q();
        int i14 = 1 << iM31269q;
        int i15 = i14 + 1;
        int i16 = i14 + 2;
        int i17 = iM31269q + 1;
        int i18 = (1 << i17) - 1;
        for (int i19 = 0; i19 < i14; i19++) {
            sArr[i19] = 0;
            bArr4[i19] = (byte) i19;
        }
        byte[] bArr6 = c8305a.f25542e;
        int i21 = i17;
        int i22 = i16;
        int i23 = i18;
        int i24 = 0;
        int iM31268p = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        int i31 = 0;
        int i32 = 0;
        while (true) {
            if (i24 >= i13) {
                break;
            }
            if (iM31268p == 0) {
                iM31268p = c8305a.m31268p();
                if (iM31268p <= 0) {
                    c8305a.f25552o = 3;
                    break;
                }
                i25 = 0;
            }
            i27 += (bArr6[i25] & UByte.MAX_VALUE) << i26;
            i25++;
            iM31268p--;
            int i33 = i26 + 8;
            int i34 = i22;
            int i35 = i29;
            int i36 = i21;
            short[] sArr2 = sArr;
            int i37 = i32;
            while (true) {
                bArr = bArr4;
                if (i33 < i36) {
                    i22 = i34;
                    i32 = i37;
                    break;
                }
                int i38 = i27 & i23;
                i27 >>= i36;
                i33 -= i36;
                if (i38 == i14) {
                    i36 = i17;
                    i34 = i16;
                    i23 = i18;
                    bArr4 = bArr;
                    i35 = -1;
                } else {
                    if (i38 == i15) {
                        i32 = i37;
                        i22 = i34;
                        break;
                    }
                    byte[] bArr7 = bArr5;
                    if (i35 == -1) {
                        bArr3[i28] = bArr[i38];
                        i28++;
                        i24++;
                        i35 = i38;
                        i37 = i35;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                    } else {
                        if (i38 >= i34) {
                            bArr7[i31] = (byte) i37;
                            i31++;
                            s11 = i35;
                        } else {
                            s11 = i38;
                        }
                        while (s11 >= i14) {
                            bArr7[i31] = bArr[s11];
                            i31++;
                            s11 = sArr2[s11];
                        }
                        int i39 = bArr[s11] & UByte.MAX_VALUE;
                        byte b11 = (byte) i39;
                        bArr3[i28] = b11;
                        while (true) {
                            i28++;
                            i24++;
                            if (i31 <= 0) {
                                break;
                            }
                            i31--;
                            bArr3[i28] = bArr7[i31];
                        }
                        if (i34 < 4096) {
                            sArr2[i34] = (short) i35;
                            bArr[i34] = b11;
                            i34++;
                            if ((i34 & i23) == 0 && i34 < 4096) {
                                i36++;
                                i23 += i34;
                            }
                        }
                        i35 = i38;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                        i37 = i39;
                    }
                }
            }
            i26 = i33;
            sArr = sArr2;
            bArr4 = bArr;
            i29 = i35;
            i21 = i36;
            c8305a = this;
        }
        Arrays.fill(bArr3, i28, i13, (byte) 0);
    }

    /* renamed from: n */
    public int m31266n(int i11) {
        if (i11 < 0) {
            return -1;
        }
        C14086b c14086b = this.f25549l;
        if (i11 < c14086b.f41635c) {
            return ((C14085a) c14086b.f41637e.get(i11)).f41630i;
        }
        return -1;
    }

    /* renamed from: o */
    public final Bitmap m31267o() {
        Boolean bool = this.f25556s;
        Bitmap bitmapMo31258c = this.f25540c.mo31258c(this.f25555r, this.f25554q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f25557t);
        bitmapMo31258c.setHasAlpha(true);
        return bitmapMo31258c;
    }

    /* renamed from: p */
    public final int m31268p() {
        int iM31269q = m31269q();
        if (iM31269q <= 0) {
            return iM31269q;
        }
        ByteBuffer byteBuffer = this.f25541d;
        byteBuffer.get(this.f25542e, 0, Math.min(iM31269q, byteBuffer.remaining()));
        return iM31269q;
    }

    /* renamed from: q */
    public final int m31269q() {
        return this.f25541d.get() & UByte.MAX_VALUE;
    }

    /* renamed from: r */
    public synchronized void m31270r(C14086b c14086b, ByteBuffer byteBuffer, int i11) {
        try {
            if (i11 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i11);
            }
            int iHighestOneBit = Integer.highestOneBit(i11);
            this.f25552o = 0;
            this.f25549l = c14086b;
            this.f25548k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f25541d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f25541d.order(ByteOrder.LITTLE_ENDIAN);
            this.f25551n = false;
            Iterator it = c14086b.f41637e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C14085a) it.next()).f41628g == 3) {
                    this.f25551n = true;
                    break;
                }
            }
            this.f25553p = iHighestOneBit;
            int i12 = c14086b.f41638f;
            this.f25555r = i12 / iHighestOneBit;
            int i13 = c14086b.f41639g;
            this.f25554q = i13 / iHighestOneBit;
            this.f25546i = this.f25540c.mo31257b(i12 * i13);
            this.f25547j = this.f25540c.mo31259d(this.f25555r * this.f25554q);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: s */
    public final Bitmap m31271s(C14085a c14085a, C14085a c14085a2) {
        int i11;
        int i12;
        Bitmap bitmap;
        int[] iArr = this.f25547j;
        int i13 = 0;
        if (c14085a2 == null) {
            Bitmap bitmap2 = this.f25550m;
            if (bitmap2 != null) {
                this.f25540c.mo31256a(bitmap2);
            }
            this.f25550m = null;
            Arrays.fill(iArr, 0);
        }
        if (c14085a2 != null && c14085a2.f41628g == 3 && this.f25550m == null) {
            Arrays.fill(iArr, 0);
        }
        if (c14085a2 != null && (i12 = c14085a2.f41628g) > 0) {
            if (i12 == 2) {
                if (!c14085a.f41627f) {
                    C14086b c14086b = this.f25549l;
                    int i14 = c14086b.f41644l;
                    if (c14085a.f41632k == null || c14086b.f41642j != c14085a.f41629h) {
                        i13 = i14;
                    }
                }
                int i15 = c14085a2.f41625d;
                int i16 = this.f25553p;
                int i17 = i15 / i16;
                int i18 = c14085a2.f41623b / i16;
                int i19 = c14085a2.f41624c / i16;
                int i21 = c14085a2.f41622a / i16;
                int i22 = this.f25555r;
                int i23 = (i18 * i22) + i21;
                int i24 = (i17 * i22) + i23;
                while (i23 < i24) {
                    int i25 = i23 + i19;
                    for (int i26 = i23; i26 < i25; i26++) {
                        iArr[i26] = i13;
                    }
                    i23 += this.f25555r;
                }
            } else if (i12 == 3 && (bitmap = this.f25550m) != null) {
                int i27 = this.f25555r;
                bitmap.getPixels(iArr, 0, i27, 0, 0, i27, this.f25554q);
            }
        }
        m31265m(c14085a);
        if (c14085a.f41626e || this.f25553p != 1) {
            m31263k(c14085a);
        } else {
            m31264l(c14085a);
        }
        if (this.f25551n && ((i11 = c14085a.f41628g) == 0 || i11 == 1)) {
            if (this.f25550m == null) {
                this.f25550m = m31267o();
            }
            Bitmap bitmap3 = this.f25550m;
            int i28 = this.f25555r;
            bitmap3.setPixels(iArr, 0, i28, 0, 0, i28, this.f25554q);
        }
        Bitmap bitmapM31267o = m31267o();
        int i29 = this.f25555r;
        bitmapM31267o.setPixels(iArr, 0, i29, 0, 0, i29, this.f25554q);
        return bitmapM31267o;
    }

    public C8305a(GifDecoder.InterfaceC8304a interfaceC8304a) {
        this.f25539b = new int[256];
        this.f25557t = Bitmap.Config.ARGB_8888;
        this.f25540c = interfaceC8304a;
        this.f25549l = new C14086b();
    }
}
