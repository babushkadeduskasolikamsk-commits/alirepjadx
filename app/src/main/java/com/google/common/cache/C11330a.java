package com.google.common.cache;

import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: com.google.common.cache.a */
/* loaded from: classes5.dex */
public final class C11330a implements InterfaceC11331b {

    /* renamed from: a */
    public final InterfaceC11336g f35091a = LongAddables.m40752a();

    /* renamed from: b */
    public final InterfaceC11336g f35092b = LongAddables.m40752a();

    /* renamed from: c */
    public final InterfaceC11336g f35093c = LongAddables.m40752a();

    /* renamed from: d */
    public final InterfaceC11336g f35094d = LongAddables.m40752a();

    /* renamed from: e */
    public final InterfaceC11336g f35095e = LongAddables.m40752a();

    /* renamed from: f */
    public final InterfaceC11336g f35096f = LongAddables.m40752a();

    /* renamed from: h */
    public static long m40758h(long j11) {
        return j11 >= 0 ? j11 : LongCompanionObject.MAX_VALUE;
    }

    @Override // com.google.common.cache.InterfaceC11331b
    /* renamed from: a */
    public void mo40675a(int i11) {
        this.f35091a.add(i11);
    }

    @Override // com.google.common.cache.InterfaceC11331b
    /* renamed from: b */
    public void mo40676b(int i11) {
        this.f35092b.add(i11);
    }

    @Override // com.google.common.cache.InterfaceC11331b
    /* renamed from: c */
    public void mo40677c() {
        this.f35096f.increment();
    }

    @Override // com.google.common.cache.InterfaceC11331b
    /* renamed from: d */
    public void mo40678d(long j11) {
        this.f35094d.increment();
        this.f35095e.add(j11);
    }

    @Override // com.google.common.cache.InterfaceC11331b
    /* renamed from: e */
    public void mo40679e(long j11) {
        this.f35093c.increment();
        this.f35095e.add(j11);
    }

    @Override // com.google.common.cache.InterfaceC11331b
    /* renamed from: f */
    public C11333d mo40680f() {
        return new C11333d(m40758h(this.f35091a.sum()), m40758h(this.f35092b.sum()), m40758h(this.f35093c.sum()), m40758h(this.f35094d.sum()), m40758h(this.f35095e.sum()), m40758h(this.f35096f.sum()));
    }

    /* renamed from: g */
    public void m40759g(InterfaceC11331b interfaceC11331b) {
        C11333d c11333dMo40680f = interfaceC11331b.mo40680f();
        this.f35091a.add(c11333dMo40680f.m40761b());
        this.f35092b.add(c11333dMo40680f.m40764e());
        this.f35093c.add(c11333dMo40680f.m40763d());
        this.f35094d.add(c11333dMo40680f.m40762c());
        this.f35095e.add(c11333dMo40680f.m40765f());
        this.f35096f.add(c11333dMo40680f.m40760a());
    }
}
