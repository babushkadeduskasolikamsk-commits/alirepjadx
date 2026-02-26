package com.google.firebase.sessions;

import com.taobao.accs.common.Constants;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;

/* renamed from: com.google.firebase.sessions.c */
/* loaded from: classes5.dex */
public final class C12292c implements InterfaceC14423a {

    /* renamed from: a */
    public static final InterfaceC14423a f36941a = new C12292c();

    /* renamed from: com.google.firebase.sessions.c$a */
    public static final class a implements InterfaceC14147d {

        /* renamed from: a */
        public static final a f36942a = new a();

        /* renamed from: b */
        public static final C14146c f36943b = C14146c.m50073d(Constants.KEY_PACKAGE_NAME);

        /* renamed from: c */
        public static final C14146c f36944c = C14146c.m50073d("versionName");

        /* renamed from: d */
        public static final C14146c f36945d = C14146c.m50073d("appBuildVersion");

        /* renamed from: e */
        public static final C14146c f36946e = C14146c.m50073d("deviceManufacturer");

        /* renamed from: f */
        public static final C14146c f36947f = C14146c.m50073d("currentProcessDetails");

        /* renamed from: g */
        public static final C14146c f36948g = C14146c.m50073d("appProcessDetails");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C12286a c12286a, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f36943b, c12286a.m44402e());
            interfaceC14148e.mo36454b(f36944c, c12286a.m44403f());
            interfaceC14148e.mo36454b(f36945d, c12286a.m44398a());
            interfaceC14148e.mo36454b(f36946e, c12286a.m44401d());
            interfaceC14148e.mo36454b(f36947f, c12286a.m44400c());
            interfaceC14148e.mo36454b(f36948g, c12286a.m44399b());
        }
    }

    /* renamed from: com.google.firebase.sessions.c$b */
    public static final class b implements InterfaceC14147d {

        /* renamed from: a */
        public static final b f36949a = new b();

        /* renamed from: b */
        public static final C14146c f36950b = C14146c.m50073d("appId");

        /* renamed from: c */
        public static final C14146c f36951c = C14146c.m50073d("deviceModel");

        /* renamed from: d */
        public static final C14146c f36952d = C14146c.m50073d("sessionSdkVersion");

        /* renamed from: e */
        public static final C14146c f36953e = C14146c.m50073d("osVersion");

        /* renamed from: f */
        public static final C14146c f36954f = C14146c.m50073d("logEnvironment");

        /* renamed from: g */
        public static final C14146c f36955g = C14146c.m50073d("androidAppInfo");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C12290b c12290b, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f36950b, c12290b.m44418b());
            interfaceC14148e.mo36454b(f36951c, c12290b.m44419c());
            interfaceC14148e.mo36454b(f36952d, c12290b.m44422f());
            interfaceC14148e.mo36454b(f36953e, c12290b.m44421e());
            interfaceC14148e.mo36454b(f36954f, c12290b.m44420d());
            interfaceC14148e.mo36454b(f36955g, c12290b.m44417a());
        }
    }

    /* renamed from: com.google.firebase.sessions.c$c */
    public static final class c implements InterfaceC14147d {

        /* renamed from: a */
        public static final c f36956a = new c();

        /* renamed from: b */
        public static final C14146c f36957b = C14146c.m50073d("performance");

        /* renamed from: c */
        public static final C14146c f36958c = C14146c.m50073d("crashlytics");

        /* renamed from: d */
        public static final C14146c f36959d = C14146c.m50073d("sessionSamplingRate");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C12296e c12296e, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f36957b, c12296e.m44446b());
            interfaceC14148e.mo36454b(f36958c, c12296e.m44445a());
            interfaceC14148e.mo36458f(f36959d, c12296e.m44447c());
        }
    }

    /* renamed from: com.google.firebase.sessions.c$d */
    public static final class d implements InterfaceC14147d {

        /* renamed from: a */
        public static final d f36960a = new d();

        /* renamed from: b */
        public static final C14146c f36961b = C14146c.m50073d("processName");

        /* renamed from: c */
        public static final C14146c f36962c = C14146c.m50073d(IpcMessageConstants.EXTRA_PID);

        /* renamed from: d */
        public static final C14146c f36963d = C14146c.m50073d("importance");

        /* renamed from: e */
        public static final C14146c f36964e = C14146c.m50073d("defaultProcess");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C12335t c12335t, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f36961b, c12335t.m44547c());
            interfaceC14148e.mo36455c(f36962c, c12335t.m44546b());
            interfaceC14148e.mo36455c(f36963d, c12335t.m44545a());
            interfaceC14148e.mo36457e(f36964e, c12335t.m44548d());
        }
    }

    /* renamed from: com.google.firebase.sessions.c$e */
    public static final class e implements InterfaceC14147d {

        /* renamed from: a */
        public static final e f36965a = new e();

        /* renamed from: b */
        public static final C14146c f36966b = C14146c.m50073d("eventType");

        /* renamed from: c */
        public static final C14146c f36967c = C14146c.m50073d("sessionData");

        /* renamed from: d */
        public static final C14146c f36968d = C14146c.m50073d("applicationInfo");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C12341z c12341z, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f36966b, c12341z.m44565b());
            interfaceC14148e.mo36454b(f36967c, c12341z.m44566c());
            interfaceC14148e.mo36454b(f36968d, c12341z.m44564a());
        }
    }

    /* renamed from: com.google.firebase.sessions.c$f */
    public static final class f implements InterfaceC14147d {

        /* renamed from: a */
        public static final f f36969a = new f();

        /* renamed from: b */
        public static final C14146c f36970b = C14146c.m50073d("sessionId");

        /* renamed from: c */
        public static final C14146c f36971c = C14146c.m50073d("firstSessionId");

        /* renamed from: d */
        public static final C14146c f36972d = C14146c.m50073d("sessionIndex");

        /* renamed from: e */
        public static final C14146c f36973e = C14146c.m50073d("eventTimestampUs");

        /* renamed from: f */
        public static final C14146c f36974f = C14146c.m50073d("dataCollectionStatus");

        /* renamed from: g */
        public static final C14146c f36975g = C14146c.m50073d("firebaseInstallationId");

        /* renamed from: h */
        public static final C14146c f36976h = C14146c.m50073d("firebaseAuthenticationToken");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C12299f0 c12299f0, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f36970b, c12299f0.m44456f());
            interfaceC14148e.mo36454b(f36971c, c12299f0.m44455e());
            interfaceC14148e.mo36455c(f36972d, c12299f0.m44457g());
            interfaceC14148e.mo36456d(f36973e, c12299f0.m44452b());
            interfaceC14148e.mo36454b(f36974f, c12299f0.m44451a());
            interfaceC14148e.mo36454b(f36975g, c12299f0.m44454d());
            interfaceC14148e.mo36454b(f36976h, c12299f0.m44453c());
        }
    }

    @Override // f40.InterfaceC14423a
    public void configure(InterfaceC14424b interfaceC14424b) {
        interfaceC14424b.mo36256a(C12341z.class, e.f36965a);
        interfaceC14424b.mo36256a(C12299f0.class, f.f36969a);
        interfaceC14424b.mo36256a(C12296e.class, c.f36956a);
        interfaceC14424b.mo36256a(C12290b.class, b.f36949a);
        interfaceC14424b.mo36256a(C12286a.class, a.f36942a);
        interfaceC14424b.mo36256a(C12335t.class, d.f36960a);
    }
}
