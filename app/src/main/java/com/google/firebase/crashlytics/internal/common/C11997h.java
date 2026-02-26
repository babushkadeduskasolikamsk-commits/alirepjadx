package com.google.firebase.crashlytics.internal.common;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.firebase.crashlytics.internal.common.h */
/* loaded from: classes.dex */
public class C11997h {

    /* renamed from: b */
    public static final String f36250b = CommonUtils.m43114A(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* renamed from: c */
    public static final AtomicLong f36251c = new AtomicLong(0);

    /* renamed from: a */
    public final String f36252a;

    public C11997h() {
        byte[] bArr = new byte[10];
        m43218f(bArr);
        m43217e(bArr);
        m43216d(bArr);
        String strM43136u = CommonUtils.m43136u(bArr);
        Locale locale = Locale.US;
        this.f36252a = String.format(locale, "%s%s%s%s", strM43136u.substring(0, 12), strM43136u.substring(12, 16), strM43136u.subSequence(16, 20), f36250b.substring(0, 12)).toUpperCase(locale);
    }

    /* renamed from: a */
    public static byte[] m43213a(long j11) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) j11);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* renamed from: b */
    public static byte[] m43214b(long j11) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j11);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* renamed from: c */
    public String m43215c() {
        return this.f36252a;
    }

    /* renamed from: d */
    public final void m43216d(byte[] bArr) {
        byte[] bArrM43214b = m43214b(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = bArrM43214b[0];
        bArr[9] = bArrM43214b[1];
    }

    /* renamed from: e */
    public final void m43217e(byte[] bArr) {
        byte[] bArrM43214b = m43214b(f36251c.incrementAndGet());
        bArr[6] = bArrM43214b[0];
        bArr[7] = bArrM43214b[1];
    }

    /* renamed from: f */
    public final void m43218f(byte[] bArr) {
        long time = new Date().getTime();
        byte[] bArrM43213a = m43213a(time / 1000);
        bArr[0] = bArrM43213a[0];
        bArr[1] = bArrM43213a[1];
        bArr[2] = bArrM43213a[2];
        bArr[3] = bArrM43213a[3];
        byte[] bArrM43214b = m43214b(time % 1000);
        bArr[4] = bArrM43214b[0];
        bArr[5] = bArrM43214b[1];
    }

    public String toString() {
        return this.f36252a;
    }
}
