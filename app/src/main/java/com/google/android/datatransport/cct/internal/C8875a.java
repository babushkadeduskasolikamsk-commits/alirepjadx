package com.google.android.datatransport.cct.internal;

import az.AbstractC3107a;
import az.AbstractC3116j;
import az.AbstractC3117k;
import az.AbstractC3118l;
import az.AbstractC3119m;
import az.AbstractC3120n;
import az.AbstractC3121o;
import az.C3108b;
import az.C3109c;
import az.C3110d;
import az.C3111e;
import az.C3112f;
import az.C3113g;
import az.C3114h;
import com.taobao.accs.common.Constants;
import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* renamed from: com.google.android.datatransport.cct.internal.a */
/* loaded from: classes.dex */
public final class C8875a implements InterfaceC14423a {

    /* renamed from: a */
    public static final InterfaceC14423a f27652a = new C8875a();

    /* renamed from: com.google.android.datatransport.cct.internal.a$a */
    public static final class a implements InterfaceC14147d {

        /* renamed from: a */
        public static final a f27653a = new a();

        /* renamed from: b */
        public static final C14146c f27654b = C14146c.m50073d(Constants.KEY_SDK_VERSION);

        /* renamed from: c */
        public static final C14146c f27655c = C14146c.m50073d("model");

        /* renamed from: d */
        public static final C14146c f27656d = C14146c.m50073d("hardware");

        /* renamed from: e */
        public static final C14146c f27657e = C14146c.m50073d("device");

        /* renamed from: f */
        public static final C14146c f27658f = C14146c.m50073d("product");

        /* renamed from: g */
        public static final C14146c f27659g = C14146c.m50073d("osBuild");

        /* renamed from: h */
        public static final C14146c f27660h = C14146c.m50073d(CommonUrlParts.MANUFACTURER);

        /* renamed from: i */
        public static final C14146c f27661i = C14146c.m50073d("fingerprint");

        /* renamed from: j */
        public static final C14146c f27662j = C14146c.m50073d(CommonUrlParts.LOCALE);

        /* renamed from: k */
        public static final C14146c f27663k = C14146c.m50073d("country");

        /* renamed from: l */
        public static final C14146c f27664l = C14146c.m50073d("mccMnc");

        /* renamed from: m */
        public static final C14146c f27665m = C14146c.m50073d("applicationBuild");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC3107a abstractC3107a, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f27654b, abstractC3107a.mo14482m());
            interfaceC14148e.mo36454b(f27655c, abstractC3107a.mo14479j());
            interfaceC14148e.mo36454b(f27656d, abstractC3107a.mo14475f());
            interfaceC14148e.mo36454b(f27657e, abstractC3107a.mo14473d());
            interfaceC14148e.mo36454b(f27658f, abstractC3107a.mo14481l());
            interfaceC14148e.mo36454b(f27659g, abstractC3107a.mo14480k());
            interfaceC14148e.mo36454b(f27660h, abstractC3107a.mo14477h());
            interfaceC14148e.mo36454b(f27661i, abstractC3107a.mo14474e());
            interfaceC14148e.mo36454b(f27662j, abstractC3107a.mo14476g());
            interfaceC14148e.mo36454b(f27663k, abstractC3107a.mo14472c());
            interfaceC14148e.mo36454b(f27664l, abstractC3107a.mo14478i());
            interfaceC14148e.mo36454b(f27665m, abstractC3107a.mo14471b());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$b */
    public static final class b implements InterfaceC14147d {

        /* renamed from: a */
        public static final b f27666a = new b();

        /* renamed from: b */
        public static final C14146c f27667b = C14146c.m50073d("logRequest");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC3116j abstractC3116j, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f27667b, abstractC3116j.mo14496c());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$c */
    public static final class c implements InterfaceC14147d {

        /* renamed from: a */
        public static final c f27668a = new c();

        /* renamed from: b */
        public static final C14146c f27669b = C14146c.m50073d("clientType");

        /* renamed from: c */
        public static final C14146c f27670c = C14146c.m50073d("androidClientInfo");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ClientInfo clientInfo, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f27669b, clientInfo.mo33566c());
            interfaceC14148e.mo36454b(f27670c, clientInfo.mo33565b());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$d */
    /* loaded from: classes3.dex */
    public static final class d implements InterfaceC14147d {

        /* renamed from: a */
        public static final d f27671a = new d();

        /* renamed from: b */
        public static final C14146c f27672b = C14146c.m50073d("privacyContext");

        /* renamed from: c */
        public static final C14146c f27673c = C14146c.m50073d("productIdOrigin");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ComplianceData complianceData, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f27672b, complianceData.mo33571b());
            interfaceC14148e.mo36454b(f27673c, complianceData.mo33572c());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$e */
    /* loaded from: classes3.dex */
    public static final class e implements InterfaceC14147d {

        /* renamed from: a */
        public static final e f27674a = new e();

        /* renamed from: b */
        public static final C14146c f27675b = C14146c.m50073d("clearBlob");

        /* renamed from: c */
        public static final C14146c f27676c = C14146c.m50073d("encryptedBlob");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC3117k abstractC3117k, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f27675b, abstractC3117k.mo14497b());
            interfaceC14148e.mo36454b(f27676c, abstractC3117k.mo14498c());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$f */
    /* loaded from: classes3.dex */
    public static final class f implements InterfaceC14147d {

        /* renamed from: a */
        public static final f f27677a = new f();

        /* renamed from: b */
        public static final C14146c f27678b = C14146c.m50073d("originAssociatedProductId");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC3118l abstractC3118l, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f27678b, abstractC3118l.mo14502b());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$g */
    /* loaded from: classes3.dex */
    public static final class g implements InterfaceC14147d {

        /* renamed from: a */
        public static final g f27679a = new g();

        /* renamed from: b */
        public static final C14146c f27680b = C14146c.m50073d("prequest");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC3119m abstractC3119m, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f27680b, abstractC3119m.mo14505b());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$h */
    public static final class h implements InterfaceC14147d {

        /* renamed from: a */
        public static final h f27681a = new h();

        /* renamed from: b */
        public static final C14146c f27682b = C14146c.m50073d("eventTimeMs");

        /* renamed from: c */
        public static final C14146c f27683c = C14146c.m50073d("eventCode");

        /* renamed from: d */
        public static final C14146c f27684d = C14146c.m50073d("complianceData");

        /* renamed from: e */
        public static final C14146c f27685e = C14146c.m50073d("eventUptimeMs");

        /* renamed from: f */
        public static final C14146c f27686f = C14146c.m50073d("sourceExtension");

        /* renamed from: g */
        public static final C14146c f27687g = C14146c.m50073d("sourceExtensionJsonProto3");

        /* renamed from: h */
        public static final C14146c f27688h = C14146c.m50073d("timezoneOffsetSeconds");

        /* renamed from: i */
        public static final C14146c f27689i = C14146c.m50073d("networkConnectionInfo");

        /* renamed from: j */
        public static final C14146c f27690j = C14146c.m50073d("experimentIds");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC3120n abstractC3120n, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36456d(f27682b, abstractC3120n.mo14510d());
            interfaceC14148e.mo36454b(f27683c, abstractC3120n.mo14509c());
            interfaceC14148e.mo36454b(f27684d, abstractC3120n.mo14508b());
            interfaceC14148e.mo36456d(f27685e, abstractC3120n.mo14511e());
            interfaceC14148e.mo36454b(f27686f, abstractC3120n.mo14514h());
            interfaceC14148e.mo36454b(f27687g, abstractC3120n.mo14515i());
            interfaceC14148e.mo36456d(f27688h, abstractC3120n.mo14516j());
            interfaceC14148e.mo36454b(f27689i, abstractC3120n.mo14513g());
            interfaceC14148e.mo36454b(f27690j, abstractC3120n.mo14512f());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$i */
    public static final class i implements InterfaceC14147d {

        /* renamed from: a */
        public static final i f27691a = new i();

        /* renamed from: b */
        public static final C14146c f27692b = C14146c.m50073d("requestTimeMs");

        /* renamed from: c */
        public static final C14146c f27693c = C14146c.m50073d("requestUptimeMs");

        /* renamed from: d */
        public static final C14146c f27694d = C14146c.m50073d("clientInfo");

        /* renamed from: e */
        public static final C14146c f27695e = C14146c.m50073d("logSource");

        /* renamed from: f */
        public static final C14146c f27696f = C14146c.m50073d("logSourceName");

        /* renamed from: g */
        public static final C14146c f27697g = C14146c.m50073d("logEvent");

        /* renamed from: h */
        public static final C14146c f27698h = C14146c.m50073d("qosTier");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC3121o abstractC3121o, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36456d(f27692b, abstractC3121o.mo14532g());
            interfaceC14148e.mo36456d(f27693c, abstractC3121o.mo14533h());
            interfaceC14148e.mo36454b(f27694d, abstractC3121o.mo14527b());
            interfaceC14148e.mo36454b(f27695e, abstractC3121o.mo14529d());
            interfaceC14148e.mo36454b(f27696f, abstractC3121o.mo14530e());
            interfaceC14148e.mo36454b(f27697g, abstractC3121o.mo14528c());
            interfaceC14148e.mo36454b(f27698h, abstractC3121o.mo14531f());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.a$j */
    public static final class j implements InterfaceC14147d {

        /* renamed from: a */
        public static final j f27699a = new j();

        /* renamed from: b */
        public static final C14146c f27700b = C14146c.m50073d("networkType");

        /* renamed from: c */
        public static final C14146c f27701c = C14146c.m50073d("mobileSubtype");

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(NetworkConnectionInfo networkConnectionInfo, InterfaceC14148e interfaceC14148e) {
            interfaceC14148e.mo36454b(f27700b, networkConnectionInfo.mo33578c());
            interfaceC14148e.mo36454b(f27701c, networkConnectionInfo.mo33577b());
        }
    }

    @Override // f40.InterfaceC14423a
    public void configure(InterfaceC14424b interfaceC14424b) {
        b bVar = b.f27666a;
        interfaceC14424b.mo36256a(AbstractC3116j.class, bVar);
        interfaceC14424b.mo36256a(C3109c.class, bVar);
        i iVar = i.f27691a;
        interfaceC14424b.mo36256a(AbstractC3121o.class, iVar);
        interfaceC14424b.mo36256a(C3114h.class, iVar);
        c cVar = c.f27668a;
        interfaceC14424b.mo36256a(ClientInfo.class, cVar);
        interfaceC14424b.mo36256a(C8876b.class, cVar);
        a aVar = a.f27653a;
        interfaceC14424b.mo36256a(AbstractC3107a.class, aVar);
        interfaceC14424b.mo36256a(C3108b.class, aVar);
        h hVar = h.f27681a;
        interfaceC14424b.mo36256a(AbstractC3120n.class, hVar);
        interfaceC14424b.mo36256a(C3113g.class, hVar);
        d dVar = d.f27671a;
        interfaceC14424b.mo36256a(ComplianceData.class, dVar);
        interfaceC14424b.mo36256a(C8877c.class, dVar);
        g gVar = g.f27679a;
        interfaceC14424b.mo36256a(AbstractC3119m.class, gVar);
        interfaceC14424b.mo36256a(C3112f.class, gVar);
        f fVar = f.f27677a;
        interfaceC14424b.mo36256a(AbstractC3118l.class, fVar);
        interfaceC14424b.mo36256a(C3111e.class, fVar);
        j jVar = j.f27699a;
        interfaceC14424b.mo36256a(NetworkConnectionInfo.class, jVar);
        interfaceC14424b.mo36256a(C8878d.class, jVar);
        e eVar = e.f27674a;
        interfaceC14424b.mo36256a(AbstractC3117k.class, eVar);
        interfaceC14424b.mo36256a(C3110d.class, eVar);
    }
}
