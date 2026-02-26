package com.aliexpress.aer.search.image;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import va0.AbstractC22454i;
import zd0.InterfaceC23395a;

/* renamed from: com.aliexpress.aer.search.image.d */
/* loaded from: classes4.dex */
public final class C7409d implements InterfaceC23395a {

    /* renamed from: a */
    public final InterfaceC7406c f23089a;

    /* renamed from: b */
    public final String f23090b;

    /* renamed from: c */
    public final String f23091c;

    /* renamed from: d */
    public final String f23092d;

    /* renamed from: e */
    public final KClass f23093e;

    public C7409d(InterfaceC7406c handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f23089a = handler;
        this.f23090b = Reflection.getOrCreateKotlinClass(C7409d.class).toString();
        this.f23091c = "confirmAdult";
        this.f23093e = Reflection.getOrCreateKotlinClass(Object.class);
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: a */
    public KClass mo698a() {
        return this.f23093e;
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: b */
    public String mo699b() {
        return this.f23092d;
    }

    @Override // zd0.InterfaceC23395a
    public String getId() {
        return this.f23090b;
    }

    @Override // zd0.InterfaceC23395a
    public String getKey() {
        return this.f23091c;
    }

    @Override // zd0.InterfaceC23395a
    public void onEvent(@NotNull Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(params, AbstractC22454i.m71700c("isAdult"))) {
            this.f23089a.mo28124z1();
        } else if (Intrinsics.areEqual(params, AbstractC22454i.m71700c("isNotAdult"))) {
            this.f23089a.mo28121d1();
        }
    }
}
