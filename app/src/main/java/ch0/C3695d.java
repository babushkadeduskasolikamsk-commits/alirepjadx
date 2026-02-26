package ch0;

import ch0.C3692a;
import ru.mail.libverify.api.VerificationApi;

/* renamed from: ch0.d */
/* loaded from: classes6.dex */
public final class C3695d implements VerificationApi.InterfaceC21042n, C3692a.a {

    /* renamed from: a */
    public final String f12602a;

    /* renamed from: b */
    public final String f12603b;

    /* renamed from: c */
    public final long f12604c;

    /* renamed from: d */
    public final long f12605d;

    /* renamed from: e */
    public final long f12606e;

    /* renamed from: f */
    public boolean f12607f = false;

    public C3695d(String str, String str2, long j11, long j12, long j13) {
        this.f12602a = str;
        this.f12603b = str2;
        this.f12606e = j11;
        this.f12604c = j12;
        this.f12605d = j13;
    }

    @Override // ch0.C3692a.a
    /* renamed from: a */
    public final long mo15965a() {
        return this.f12606e;
    }

    @Override // ch0.C3692a.a
    /* renamed from: b */
    public final long mo15966b() {
        return this.f12605d;
    }

    /* renamed from: c */
    public final boolean m15983c() {
        return this.f12607f;
    }

    /* renamed from: d */
    public final void m15984d() {
        this.f12607f = true;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21042n
    public final String getFrom() {
        return this.f12602a;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21042n
    public final long getId() {
        return this.f12606e;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21042n
    public final String getText() {
        return this.f12603b;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21042n
    public final long getTimestamp() {
        return this.f12604c;
    }

    public final String toString() {
        return "SmsItemImpl{from='" + this.f12602a + "', text='" + this.f12603b + "', timestamp=" + this.f12604c + ", serverTimestamp=" + this.f12605d + ", id=" + this.f12606e + '}';
    }
}
