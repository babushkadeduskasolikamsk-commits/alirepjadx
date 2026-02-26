package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.EncodingException;
import e40.InterfaceC14147d;
import f40.InterfaceC14424b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.mlkit_common.b0 */
/* loaded from: classes5.dex */
public final class C9661b0 implements InterfaceC14424b {

    /* renamed from: d */
    public static final InterfaceC14147d f29536d = new InterfaceC14147d() { // from class: com.google.android.gms.internal.mlkit_common.a0
        @Override // e40.InterfaceC14145b
        public final void encode(Object obj, Object obj2) {
            InterfaceC14147d interfaceC14147d = C9661b0.f29536d;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* renamed from: a */
    public final Map f29537a = new HashMap();

    /* renamed from: b */
    public final Map f29538b = new HashMap();

    /* renamed from: c */
    public final InterfaceC14147d f29539c = f29536d;

    @Override // f40.InterfaceC14424b
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC14424b mo36256a(Class cls, InterfaceC14147d interfaceC14147d) {
        this.f29537a.put(cls, interfaceC14147d);
        this.f29538b.remove(cls);
        return this;
    }

    /* renamed from: b */
    public final C9676c0 m36257b() {
        return new C9676c0(new HashMap(this.f29537a), new HashMap(this.f29538b), this.f29539c);
    }
}
