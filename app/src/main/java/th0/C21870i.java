package th0;

import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: th0.i */
/* loaded from: classes6.dex */
public final class C21870i implements Closeable {

    /* renamed from: a */
    public final int f64957a;

    /* renamed from: b */
    public final String f64958b;

    /* renamed from: c */
    public final InterfaceC21871j f64959c;

    public C21870i(int i11, String message, InterfaceC21871j interfaceC21871j) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f64957a = i11;
        this.f64958b = message;
        this.f64959c = interfaceC21871j;
    }

    /* renamed from: a */
    public final InterfaceC21871j m69897a() {
        return this.f64959c;
    }

    /* renamed from: b */
    public final String m69898b() {
        return this.f64958b;
    }

    /* renamed from: c */
    public final int m69899c() {
        return this.f64957a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InterfaceC21871j interfaceC21871j = this.f64959c;
        if (interfaceC21871j != null) {
            interfaceC21871j.close();
        }
    }
}
