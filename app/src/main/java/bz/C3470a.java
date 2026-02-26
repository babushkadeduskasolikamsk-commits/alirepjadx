package bz;

import android.support.v4.media.AbstractC0272a;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.proto.AtProtobuf;
import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;
import p201ez.C14314a;
import p201ez.C14315b;
import p201ez.C14316c;
import p201ez.C14317d;
import p201ez.C14318e;

/* renamed from: bz.a */
/* loaded from: classes.dex */
public final class C3470a implements InterfaceC14423a {

    /* renamed from: a */
    public static final InterfaceC14423a f12065a = new C3470a();

    /* renamed from: bz.a$a */
    public static final class a implements InterfaceC14147d {

        /* renamed from: a */
        public static final a f12066a = new a();

        /* renamed from: b */
        public static final C14146c f12067b = C14146c.m50072a("window").m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();

        /* renamed from: c */
        public static final C14146c f12068c = C14146c.m50072a("logSourceMetrics").m50077b(AtProtobuf.m43449b().m43451c(2).m43450a()).m50076a();

        /* renamed from: d */
        public static final C14146c f12069d = C14146c.m50072a("globalMetrics").m50077b(AtProtobuf.m43449b().m43451c(3).m43450a()).m50076a();

        /* renamed from: e */
        public static final C14146c f12070e = C14146c.m50072a("appNamespace").m50077b(AtProtobuf.m43449b().m43451c(4).m43450a()).m50076a();

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C14314a c14314a, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f12067b, c14314a.m50476d());
            interfaceC14148e.mo36454b(f12068c, c14314a.m50475c());
            interfaceC14148e.mo36454b(f12069d, c14314a.m50474b());
            interfaceC14148e.mo36454b(f12070e, c14314a.m50473a());
        }
    }

    /* renamed from: bz.a$b */
    public static final class b implements InterfaceC14147d {

        /* renamed from: a */
        public static final b f12071a = new b();

        /* renamed from: b */
        public static final C14146c f12072b = C14146c.m50072a("storageMetrics").m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C14315b c14315b, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f12072b, c14315b.m50484a());
        }
    }

    /* renamed from: bz.a$c */
    public static final class c implements InterfaceC14147d {

        /* renamed from: a */
        public static final c f12073a = new c();

        /* renamed from: b */
        public static final C14146c f12074b = C14146c.m50072a("eventsDroppedCount").m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();

        /* renamed from: c */
        public static final C14146c f12075c = C14146c.m50072a("reason").m50077b(AtProtobuf.m43449b().m43451c(3).m43450a()).m50076a();

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(LogEventDropped logEventDropped, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36456d(f12074b, logEventDropped.m33599a());
            interfaceC14148e.mo36454b(f12075c, logEventDropped.m33600b());
        }
    }

    /* renamed from: bz.a$d */
    public static final class d implements InterfaceC14147d {

        /* renamed from: a */
        public static final d f12076a = new d();

        /* renamed from: b */
        public static final C14146c f12077b = C14146c.m50072a("logSource").m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();

        /* renamed from: c */
        public static final C14146c f12078c = C14146c.m50072a("logEventDropped").m50077b(AtProtobuf.m43449b().m43451c(2).m43450a()).m50076a();

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C14316c c14316c, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f12077b, c14316c.m50489b());
            interfaceC14148e.mo36454b(f12078c, c14316c.m50488a());
        }
    }

    /* renamed from: bz.a$e */
    public static final class e implements InterfaceC14147d {

        /* renamed from: a */
        public static final e f12079a = new e();

        /* renamed from: b */
        public static final C14146c f12080b = C14146c.m50073d("clientMetrics");

        /* renamed from: a */
        public void m15370a(AbstractC3482m abstractC3482m, InterfaceC14148e interfaceC14148e) {
            throw null;
        }

        @Override // e40.InterfaceC14145b
        public /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
            AbstractC0272a.m854a(obj);
            m15370a(null, (InterfaceC14148e) obj2);
        }
    }

    /* renamed from: bz.a$f */
    public static final class f implements InterfaceC14147d {

        /* renamed from: a */
        public static final f f12081a = new f();

        /* renamed from: b */
        public static final C14146c f12082b = C14146c.m50072a("currentCacheSizeBytes").m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();

        /* renamed from: c */
        public static final C14146c f12083c = C14146c.m50072a("maxCacheSizeBytes").m50077b(AtProtobuf.m43449b().m43451c(2).m43450a()).m50076a();

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C14317d c14317d, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36456d(f12082b, c14317d.m50494a());
            interfaceC14148e.mo36456d(f12083c, c14317d.m50495b());
        }
    }

    /* renamed from: bz.a$g */
    public static final class g implements InterfaceC14147d {

        /* renamed from: a */
        public static final g f12084a = new g();

        /* renamed from: b */
        public static final C14146c f12085b = C14146c.m50072a("startMs").m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();

        /* renamed from: c */
        public static final C14146c f12086c = C14146c.m50072a("endMs").m50077b(AtProtobuf.m43449b().m43451c(2).m43450a()).m50076a();

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C14318e c14318e, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36456d(f12085b, c14318e.m50501b());
            interfaceC14148e.mo36456d(f12086c, c14318e.m50500a());
        }
    }

    @Override // f40.InterfaceC14423a
    public void configure(InterfaceC14424b interfaceC14424b) {
        interfaceC14424b.mo36256a(AbstractC3482m.class, e.f12079a);
        interfaceC14424b.mo36256a(C14314a.class, a.f12066a);
        interfaceC14424b.mo36256a(C14318e.class, g.f12084a);
        interfaceC14424b.mo36256a(C14316c.class, d.f12076a);
        interfaceC14424b.mo36256a(LogEventDropped.class, c.f12073a);
        interfaceC14424b.mo36256a(C14315b.class, b.f12071a);
        interfaceC14424b.mo36256a(C14317d.class, f.f12081a);
    }
}
