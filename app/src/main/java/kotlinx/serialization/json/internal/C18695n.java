package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.serialization.json.internal.n */
/* loaded from: classes3.dex */
public class C18695n {

    /* renamed from: a */
    public final InterfaceC18713w f54237a;

    /* renamed from: b */
    public boolean f54238b;

    public C18695n(InterfaceC18713w writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f54237a = writer;
        this.f54238b = true;
    }

    /* renamed from: a */
    public final boolean m60175a() {
        return this.f54238b;
    }

    /* renamed from: b */
    public void mo60176b() {
        this.f54238b = true;
    }

    /* renamed from: c */
    public void mo60177c() {
        this.f54238b = false;
    }

    /* renamed from: d */
    public void mo60178d() {
        this.f54238b = false;
    }

    /* renamed from: e */
    public void mo60179e(byte b11) {
        this.f54237a.writeLong(b11);
    }

    /* renamed from: f */
    public final void m60180f(char c11) {
        this.f54237a.mo60143a(c11);
    }

    /* renamed from: g */
    public void m60181g(double d11) {
        this.f54237a.mo60145c(String.valueOf(d11));
    }

    /* renamed from: h */
    public void m60182h(float f11) {
        this.f54237a.mo60145c(String.valueOf(f11));
    }

    /* renamed from: i */
    public void mo60183i(int i11) {
        this.f54237a.writeLong(i11);
    }

    /* renamed from: j */
    public void mo60184j(long j11) {
        this.f54237a.writeLong(j11);
    }

    /* renamed from: k */
    public final void m60185k(String v11) {
        Intrinsics.checkNotNullParameter(v11, "v");
        this.f54237a.mo60145c(v11);
    }

    /* renamed from: l */
    public void mo60186l(short s11) {
        this.f54237a.writeLong(s11);
    }

    /* renamed from: m */
    public void m60187m(boolean z11) {
        this.f54237a.mo60145c(String.valueOf(z11));
    }

    /* renamed from: n */
    public void mo60188n(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f54237a.mo60144b(value);
    }

    /* renamed from: o */
    public final void m60189o(boolean z11) {
        this.f54238b = z11;
    }

    /* renamed from: p */
    public void mo60190p() {
    }

    /* renamed from: q */
    public void mo60191q() {
    }
}
