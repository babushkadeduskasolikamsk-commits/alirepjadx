package ru.mail.libverify.p579m;

import java.util.regex.Pattern;
import ru.mail.libverify.p579m.InterfaceC21170q;

/* renamed from: ru.mail.libverify.m.n */
/* loaded from: classes6.dex */
public final class C21167n {

    /* renamed from: a */
    public final InterfaceC21168o f62922a;

    /* renamed from: b */
    public InterfaceC21170q.a f62923b;

    /* renamed from: c */
    public Pattern f62924c;

    /* renamed from: d */
    public Pattern f62925d;

    /* renamed from: ru.mail.libverify.m.n$a */
    public class a implements InterfaceC21170q.e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21170q.a f62926a;

        public a(InterfaceC21170q.a aVar) {
            this.f62926a = aVar;
        }

        @Override // ru.mail.libverify.p579m.InterfaceC21170q.d
        /* renamed from: a */
        public final void mo68084a(C21155b c21155b) {
        }

        @Override // ru.mail.libverify.p579m.InterfaceC21170q.b
        /* renamed from: b */
        public final void mo68085b(C21155b c21155b) {
        }

        @Override // ru.mail.libverify.p579m.InterfaceC21170q.a
        /* renamed from: c */
        public final void mo67496c(C21155b c21155b) {
            InterfaceC21170q.a aVar = this.f62926a;
            if (aVar != null) {
                aVar.mo67496c(c21155b);
            }
        }

        @Override // ru.mail.libverify.p579m.InterfaceC21170q.c
        /* renamed from: d */
        public final void mo68086d(C21155b c21155b) {
        }
    }

    public C21167n(InterfaceC21168o interfaceC21168o) {
        Pattern pattern = C21166m.f62904h;
        this.f62924c = pattern;
        this.f62925d = pattern;
        this.f62922a = interfaceC21168o;
    }

    /* renamed from: a */
    public final InterfaceC21158e m68082a() {
        return this.f62922a.mo68087a(this.f62924c, this.f62925d, new a(this.f62923b));
    }

    /* renamed from: b */
    public final C21167n m68083b(InterfaceC21170q.a aVar) {
        this.f62923b = aVar;
        return this;
    }
}
