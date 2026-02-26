package com.google.android.gms.internal.mlkit_vision_common;

import com.google.firebase.encoders.EncodingException;
import e40.InterfaceC14147d;
import f40.InterfaceC14424b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.k */
/* loaded from: classes5.dex */
public final class C10152k implements InterfaceC14424b {

    /* renamed from: d */
    public static final InterfaceC14147d f30706d = new InterfaceC14147d() { // from class: com.google.android.gms.internal.mlkit_vision_common.j
        @Override // e40.InterfaceC14145b
        public final void encode(Object obj, Object obj2) {
            InterfaceC14147d interfaceC14147d = C10152k.f30706d;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* renamed from: a */
    public final Map f30707a = new HashMap();

    /* renamed from: b */
    public final Map f30708b = new HashMap();

    /* renamed from: c */
    public final InterfaceC14147d f30709c = f30706d;

    @Override // f40.InterfaceC14424b
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC14424b mo36256a(Class cls, InterfaceC14147d interfaceC14147d) {
        this.f30707a.put(cls, interfaceC14147d);
        this.f30708b.remove(cls);
        return this;
    }

    /* renamed from: b */
    public final C10165l m36562b() {
        return new C10165l(new HashMap(this.f30707a), new HashMap(this.f30708b), this.f30709c);
    }
}
