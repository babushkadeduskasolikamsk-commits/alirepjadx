package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.p3 */
/* loaded from: classes5.dex */
public final class C9468p3 {

    /* renamed from: a */
    public final C9629z f29239a;

    /* renamed from: b */
    public final C9486q4 f29240b;

    /* renamed from: c */
    public final C9486q4 f29241c;

    /* renamed from: d */
    public final C9523s7 f29242d;

    public C9468p3() {
        C9629z c9629z = new C9629z();
        this.f29239a = c9629z;
        C9486q4 c9486q4 = new C9486q4(null, c9629z);
        this.f29241c = c9486q4;
        this.f29240b = c9486q4.m35422c();
        C9523s7 c9523s7 = new C9523s7();
        this.f29242d = c9523s7;
        c9486q4.m35424e("require", new C9497qf(c9523s7));
        c9523s7.m35583a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.w2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new C9531sf();
            }
        });
        c9486q4.m35424e("runtime.counter", new C9362j(Double.valueOf(0.0d)));
    }

    /* renamed from: a */
    public final InterfaceC9498r m35393a(C9486q4 c9486q4, C9605x7... c9605x7Arr) {
        InterfaceC9498r interfaceC9498rM35582b = InterfaceC9498r.f29284U;
        for (C9605x7 c9605x7 : c9605x7Arr) {
            interfaceC9498rM35582b = AbstractC9522s6.m35582b(c9605x7);
            AbstractC9504r5.m35522l(this.f29241c);
            if ((interfaceC9498rM35582b instanceof C9515s) || (interfaceC9498rM35582b instanceof C9481q)) {
                interfaceC9498rM35582b = this.f29239a.m36230b(c9486q4, interfaceC9498rM35582b);
            }
        }
        return interfaceC9498rM35582b;
    }
}
