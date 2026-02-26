package com.google.android.gms.internal.mlkit_common;

import e40.InterfaceC14147d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.mlkit_common.c0 */
/* loaded from: classes5.dex */
public final class C9676c0 {

    /* renamed from: a */
    public final Map f29595a;

    /* renamed from: b */
    public final Map f29596b;

    /* renamed from: c */
    public final InterfaceC14147d f29597c;

    public C9676c0(Map map, Map map2, InterfaceC14147d interfaceC14147d) {
        this.f29595a = map;
        this.f29596b = map2;
        this.f29597c = interfaceC14147d;
    }

    /* renamed from: a */
    public final byte[] m36298a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new C10006z(byteArrayOutputStream, this.f29595a, this.f29596b, this.f29597c).m36463k(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
