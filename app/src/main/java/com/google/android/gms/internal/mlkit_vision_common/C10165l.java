package com.google.android.gms.internal.mlkit_vision_common;

import e40.InterfaceC14147d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.l */
/* loaded from: classes5.dex */
public final class C10165l {

    /* renamed from: a */
    public final Map f30733a;

    /* renamed from: b */
    public final Map f30734b;

    /* renamed from: c */
    public final InterfaceC14147d f30735c;

    public C10165l(Map map, Map map2, InterfaceC14147d interfaceC14147d) {
        this.f30733a = map;
        this.f30734b = map2;
        this.f30735c = interfaceC14147d;
    }

    /* renamed from: a */
    public final byte[] m36563a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new C10126i(byteArrayOutputStream, this.f30733a, this.f30734b, this.f30735c).m36559k(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
