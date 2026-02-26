package com.p130vk.api.sdk.utils;

import com.p130vk.api.sdk.utils.InterfaceC13367d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: com.vk.api.sdk.utils.e */
/* loaded from: classes5.dex */
public final class C13368e implements InterfaceC13367d {

    /* renamed from: a */
    public final Function0 f39817a;

    /* renamed from: b */
    public final ThreadLocal f39818b;

    /* renamed from: com.vk.api.sdk.utils.e$a */
    public static final class a extends ThreadLocal {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        public Object initialValue() {
            return C13368e.this.m47790a().invoke();
        }
    }

    public C13368e(Function0 factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.f39817a = factory;
        this.f39818b = new a();
    }

    /* renamed from: a */
    public final Function0 m47790a() {
        return this.f39817a;
    }

    @Override // com.p130vk.api.sdk.utils.InterfaceC13367d
    public Object get() {
        Object obj = this.f39818b.get();
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    @Override // com.p130vk.api.sdk.utils.InterfaceC13367d
    public Object getValue(Object obj, KProperty kProperty) {
        return InterfaceC13367d.a.m47789a(this, obj, kProperty);
    }
}
