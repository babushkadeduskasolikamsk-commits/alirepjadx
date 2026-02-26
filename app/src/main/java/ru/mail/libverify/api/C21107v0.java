package ru.mail.libverify.api;

import java.util.concurrent.Future;
import ru.mail.libverify.api.C21090o1;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p577l.C21151o;
import ru.mail.libverify.p588t.C21242a0;

/* renamed from: ru.mail.libverify.api.v0 */
/* loaded from: classes6.dex */
public final class C21107v0 implements C21090o1.e {

    /* renamed from: a */
    public final /* synthetic */ Future f62713a;

    /* renamed from: b */
    public final /* synthetic */ C21242a0 f62714b;

    /* renamed from: c */
    public final /* synthetic */ C21090o1 f62715c;

    public C21107v0(C21090o1 c21090o1, Future future, C21242a0 c21242a0) {
        this.f62715c = c21090o1;
        this.f62713a = future;
        this.f62714b = c21242a0;
    }

    @Override // ru.mail.libverify.api.C21090o1.e
    /* renamed from: a */
    public final VerificationApi.C21045q mo67499a() {
        C21151o c21151o = (C21151o) this.f62713a.get();
        this.f62714b.m68311a();
        return this.f62715c.m67624q0(c21151o);
    }
}
