package w30;

import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;

/* renamed from: w30.a */
/* loaded from: classes5.dex */
public final class C22631a implements InterfaceC14423a {

    /* renamed from: a */
    public static final InterfaceC14423a f67267a = new C22631a();

    /* renamed from: w30.a$a */
    public static final class a implements InterfaceC14147d {

        /* renamed from: a */
        public static final a f67268a = new a();

        /* renamed from: b */
        public static final C14146c f67269b = C14146c.m50073d("rolloutId");

        /* renamed from: c */
        public static final C14146c f67270c = C14146c.m50073d("parameterKey");

        /* renamed from: d */
        public static final C14146c f67271d = C14146c.m50073d("parameterValue");

        /* renamed from: e */
        public static final C14146c f67272e = C14146c.m50073d("variantId");

        /* renamed from: f */
        public static final C14146c f67273f = C14146c.m50073d("templateVersion");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC22640j abstractC22640j, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f67269b, abstractC22640j.mo72059e());
            interfaceC14148e.mo36454b(f67270c, abstractC22640j.mo72057c());
            interfaceC14148e.mo36454b(f67271d, abstractC22640j.mo72058d());
            interfaceC14148e.mo36454b(f67272e, abstractC22640j.mo72061g());
            interfaceC14148e.mo36456d(f67273f, abstractC22640j.mo72060f());
        }
    }

    @Override // f40.InterfaceC14423a
    public void configure(InterfaceC14424b interfaceC14424b) {
        a aVar = a.f67268a;
        interfaceC14424b.mo36256a(AbstractC22640j.class, aVar);
        interfaceC14424b.mo36256a(C22632b.class, aVar);
    }
}
