package com.alibaba.p065ut.abtest.internal.util.hash;

/* renamed from: com.alibaba.ut.abtest.internal.util.hash.e */
/* loaded from: classes4.dex */
public abstract class AbstractC4526e {

    /* renamed from: a */
    public static final int f16343a = (int) System.currentTimeMillis();

    /* renamed from: b */
    public static final InterfaceC4524c f16344b = new Murmur3_32HashFunction(1526958062);

    /* renamed from: a */
    public static InterfaceC4524c m18948a() {
        return f16344b;
    }
}
