package com.fusion.parser.binary;

import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.HexExtensionsKt;
import kotlin.text.StringsKt;

/* renamed from: com.fusion.parser.binary.g */
/* loaded from: classes.dex */
public final class C8870g {

    /* renamed from: a */
    public final byte[] f27649a;

    /* renamed from: b */
    public int f27650b;

    /* renamed from: c */
    public int f27651c;

    public C8870g(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f27649a = bytes;
        this.f27651c = bytes.length;
    }

    /* renamed from: a */
    public final byte[] m33549a(int i11) {
        byte[] bArr = this.f27649a;
        int i12 = this.f27650b;
        return ArraysKt.copyOfRange(bArr, i12, RangesKt.coerceAtMost(i11, bArr.length) + i12);
    }

    /* renamed from: b */
    public final boolean m33550b(byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        int i11 = this.f27650b;
        int i12 = 0;
        while (this.f27650b < this.f27651c && i12 < byteArray.length) {
            int i13 = i12 + 1;
            int i14 = i11 + 1;
            if (byteArray[i12] != this.f27649a[i11]) {
                return false;
            }
            i12 = i13;
            i11 = i14;
        }
        if (i12 != byteArray.length) {
            return false;
        }
        this.f27650b = i11;
        return true;
    }

    /* renamed from: c */
    public final byte m33551c() {
        byte[] bArr = this.f27649a;
        int i11 = this.f27650b;
        byte b11 = bArr[i11];
        this.f27650b = i11 + 1;
        return b11;
    }

    /* renamed from: d */
    public final int m33552d() {
        return this.f27650b;
    }

    /* renamed from: e */
    public final int m33553e() {
        return this.f27651c;
    }

    /* renamed from: f */
    public final String m33554f(int i11, int i12) {
        return HexExtensionsKt.toHexString$default(this.f27649a, i11, RangesKt.coerceAtMost(i12 + i11, this.f27649a.length), null, 4, null);
    }

    /* renamed from: g */
    public final byte m33555g() {
        if (this.f27650b >= this.f27651c) {
            return (byte) -1;
        }
        return m33551c();
    }

    /* renamed from: h */
    public final byte[] m33556h(int i11) {
        byte[] bArr = this.f27649a;
        int i12 = this.f27650b;
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr, i12, i12 + i11);
        this.f27650b += i11;
        return bArrCopyOfRange;
    }

    /* renamed from: i */
    public final double m33557i() {
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
        return Double.longBitsToDouble(m33559k());
    }

    /* renamed from: j */
    public final int m33558j() {
        if (this.f27650b >= this.f27651c - 3) {
            return -1;
        }
        return ((m33551c() & UByte.MAX_VALUE) << 24) | ((m33551c() & UByte.MAX_VALUE) << 16) | ((m33551c() & UByte.MAX_VALUE) << 8) | (m33551c() & UByte.MAX_VALUE);
    }

    /* renamed from: k */
    public final long m33559k() {
        if (this.f27650b >= this.f27651c - 7) {
            return -1L;
        }
        return ((m33551c() & 255) << 56) | ((m33551c() & 255) << 48) | ((m33551c() & 255) << 40) | ((m33551c() & 255) << 32) | ((m33551c() & 255) << 24) | ((m33551c() & 255) << 16) | ((m33551c() & 255) << 8) | (255 & m33551c());
    }

    /* renamed from: l */
    public final short m33560l() {
        if (this.f27650b >= this.f27651c - 1) {
            return (short) -1;
        }
        return (short) (((m33551c() & UByte.MAX_VALUE) << 8) | (m33551c() & UByte.MAX_VALUE));
    }

    /* renamed from: m */
    public final String m33561m(int i11) {
        byte[] bArr = this.f27649a;
        int i12 = this.f27650b;
        String strDecodeToString$default = StringsKt.decodeToString$default(bArr, i12, i12 + i11, false, 4, null);
        this.f27650b += i11;
        return strDecodeToString$default;
    }

    /* renamed from: n */
    public final void m33562n(int i11) {
        this.f27650b = i11;
    }
}
