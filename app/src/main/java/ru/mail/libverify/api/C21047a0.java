package ru.mail.libverify.api;

import ag0.C0227k;
import bg0.C3389j;
import java.util.concurrent.Future;
import ru.mail.libverify.api.C21050b0;
import ru.mail.libverify.api.VerificationApi;

/* renamed from: ru.mail.libverify.api.a0 */
/* loaded from: classes6.dex */
public final class C21047a0 implements C0227k.c {

    /* renamed from: a */
    public final /* synthetic */ C3389j f62441a;

    /* renamed from: b */
    public final /* synthetic */ C21050b0.b f62442b;

    /* renamed from: c */
    public final /* synthetic */ String f62443c;

    /* renamed from: d */
    public final /* synthetic */ C21050b0 f62444d;

    public C21047a0(C21050b0 c21050b0, C3389j c3389j, C21050b0.b bVar, String str) {
        this.f62444d = c21050b0;
        this.f62441a = c3389j;
        this.f62442b = bVar;
        this.f62443c = str;
    }

    @Override // ag0.C0227k.c
    /* renamed from: a */
    public final void mo716a(Future future) {
        if (future.isCancelled()) {
            return;
        }
        VerificationApi.PhoneCheckResult phoneCheckResultM67449f = this.f62444d.m67449f(this.f62441a, future, this.f62442b);
        this.f62444d.f62447a.remove(this.f62443c);
        C21050b0 c21050b0 = this.f62444d;
        C21050b0.b bVar = this.f62442b;
        c21050b0.getClass();
        C21050b0.m67448h(bVar, phoneCheckResultM67449f);
    }
}
