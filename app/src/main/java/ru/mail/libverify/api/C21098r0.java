package ru.mail.libverify.api;

import ru.mail.libverify.p571g.C21128b;
import ru.mail.libverify.p573h.C21136f;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* renamed from: ru.mail.libverify.api.r0 */
/* loaded from: classes6.dex */
public final class C21098r0 implements C21136f.b {

    /* renamed from: a */
    public final /* synthetic */ C21128b f62657a;

    /* renamed from: b */
    public final /* synthetic */ boolean f62658b;

    /* renamed from: c */
    public final /* synthetic */ boolean f62659c;

    /* renamed from: d */
    public final /* synthetic */ C21094q f62660d;

    public C21098r0(C21094q c21094q, C21128b c21128b, boolean z11, boolean z12) {
        this.f62660d = c21094q;
        this.f62657a = c21128b;
        this.f62658b = z11;
        this.f62659c = z12;
    }

    @Override // ru.mail.libverify.p573h.C21136f.b
    /* renamed from: a */
    public final void mo67722a(C21136f.c cVar) {
        this.f62660d.f62616p.mo52131a(AbstractC21235e.m68296b(EnumC21234a.VERIFY_API_IPC_CONNECT_RESULT_RECEIVED, this.f62657a, Boolean.valueOf(this.f62658b), Boolean.valueOf(this.f62659c), cVar));
    }
}
