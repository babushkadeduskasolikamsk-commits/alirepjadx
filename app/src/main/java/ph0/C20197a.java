package ph0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import wh0.InterfaceC22758a;

/* renamed from: ph0.a */
/* loaded from: classes6.dex */
public final class C20197a {

    /* renamed from: a */
    public final String f59160a;

    /* renamed from: b */
    public final String f59161b;

    /* renamed from: c */
    public final InterfaceC22758a f59162c;

    /* renamed from: ph0.a$a */
    public static final class a {

        /* renamed from: a */
        public String f59163a;

        /* renamed from: b */
        public String f59164b;

        /* renamed from: c */
        public InterfaceC22758a f59165c;

        /* renamed from: a */
        public final C20197a m64686a() {
            return new C20197a(this, null);
        }

        /* renamed from: b */
        public final String m64687b() {
            return this.f59163a;
        }

        /* renamed from: c */
        public final InterfaceC22758a m64688c() {
            return this.f59165c;
        }

        /* renamed from: d */
        public final String m64689d() {
            return this.f59164b;
        }

        /* renamed from: e */
        public final a m64690e(String featureName) {
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            this.f59163a = featureName;
            return this;
        }

        /* renamed from: f */
        public final a m64691f(InterfaceC22758a limits) {
            Intrinsics.checkNotNullParameter(limits, "limits");
            this.f59165c = limits;
            return this;
        }
    }

    public /* synthetic */ C20197a(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    /* renamed from: a */
    public final void m64684a(String str, String str2) {
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        try {
            m64685b(new JSONObject(str2));
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public final void m64685b(JSONObject responseObject) {
        Intrinsics.checkNotNullParameter(responseObject, "responseObject");
        JSONObject jSONObjectOptJSONObject = responseObject.optJSONObject("commands");
        if (jSONObjectOptJSONObject == null || this.f59162c == null) {
            return;
        }
        this.f59162c.mo49700a(Long.valueOf(jSONObjectOptJSONObject.optLong("globalShutdownMs")), this.f59160a, this.f59160a != null ? Long.valueOf(jSONObjectOptJSONObject.optLong("featureShutdownMs")) : null, this.f59161b, (this.f59160a == null || this.f59161b == null) ? null : Long.valueOf(jSONObjectOptJSONObject.optLong("tagShutdownMs")));
    }

    public C20197a(a aVar) {
        this.f59160a = aVar.m64687b();
        this.f59161b = aVar.m64689d();
        this.f59162c = aVar.m64688c();
    }
}
