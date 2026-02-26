package ru.mail.libverify.api;

import java.util.Iterator;
import java.util.List;
import ru.mail.libverify.p579m.InterfaceC21160g;

/* renamed from: ru.mail.libverify.api.r1 */
/* loaded from: classes6.dex */
public final class C21099r1 implements InterfaceC21160g.b {

    /* renamed from: a */
    public final /* synthetic */ C21090o1 f62661a;

    public C21099r1(C21090o1 c21090o1) {
        this.f62661a = c21090o1;
    }

    @Override // ru.mail.libverify.p579m.InterfaceC21160g.b
    /* renamed from: a */
    public final void mo67733a(List list) throws NumberFormatException {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f62661a.m67622o0((String) it.next(), false);
        }
    }

    @Override // ru.mail.libverify.p579m.InterfaceC21160g.b
    /* renamed from: a */
    public final long mo67732a() {
        return this.f62661a.f62553g.startTimeStamp;
    }
}
