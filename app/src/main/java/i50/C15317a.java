package i50;

import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;

/* renamed from: i50.a */
/* loaded from: classes5.dex */
public final class C15317a implements InterfaceC14423a {

    /* renamed from: a */
    public static final InterfaceC14423a f45309a = new C15317a();

    /* renamed from: i50.a$a */
    public static final class a implements InterfaceC14147d {

        /* renamed from: a */
        public static final a f45310a = new a();

        /* renamed from: b */
        public static final C14146c f45311b = C14146c.m50073d("rolloutId");

        /* renamed from: c */
        public static final C14146c f45312c = C14146c.m50073d("variantId");

        /* renamed from: d */
        public static final C14146c f45313d = C14146c.m50073d("parameterKey");

        /* renamed from: e */
        public static final C14146c f45314e = C14146c.m50073d("parameterValue");

        /* renamed from: f */
        public static final C14146c f45315f = C14146c.m50073d("templateVersion");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC15320d abstractC15320d, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f45311b, abstractC15320d.mo53295d());
            interfaceC14148e.mo36454b(f45312c, abstractC15320d.mo53297f());
            interfaceC14148e.mo36454b(f45313d, abstractC15320d.mo53293b());
            interfaceC14148e.mo36454b(f45314e, abstractC15320d.mo53294c());
            interfaceC14148e.mo36456d(f45315f, abstractC15320d.mo53296e());
        }
    }

    @Override // f40.InterfaceC14423a
    public void configure(InterfaceC14424b interfaceC14424b) {
        a aVar = a.f45310a;
        interfaceC14424b.mo36256a(AbstractC15320d.class, aVar);
        interfaceC14424b.mo36256a(C15318b.class, aVar);
    }
}
