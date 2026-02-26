package bg0;

import ag0.C0226j;
import ag0.C0231o;
import ag0.InterfaceC0230n;
import android.text.TextUtils;
import cg0.AbstractC3686a;
import dg0.C14036a;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p588t.C21268z;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.libverify.storage.InstanceConfig;
import vg0.AbstractC22499a;

/* renamed from: bg0.a */
/* loaded from: classes6.dex */
public final class C3380a extends AbstractC21146a {

    /* renamed from: m */
    public final C0226j f11919m;

    /* renamed from: n */
    public final C3381b f11920n;

    /* renamed from: o */
    public final C21268z f11921o;

    /* renamed from: p */
    public C21145g f11922p;

    public C3380a(InstanceConfig instanceConfig, String str, String str2, VerificationApi.VerificationSource verificationSource, String str3) {
        super(instanceConfig);
        this.f11922p = null;
        this.f11919m = new C0226j(str);
        this.f11920n = new C3381b(str, str2, verificationSource, str3);
        this.f11921o = new C21268z(this, instanceConfig);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: A */
    public final InterfaceC0230n mo738A() {
        return this.f11920n;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: C */
    public final C0231o mo740C() {
        return new C0231o(AbstractC22499a.m71810q(this.f11920n));
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a
    /* renamed from: G */
    public final boolean mo15201G() {
        return false;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final AbstractC3686a mo743b(String str) {
        C14036a c14036a = (C14036a) AbstractC22499a.m71794a(str, C14036a.class);
        if (c14036a != null && c14036a.m49636l() != null) {
            c14036a.m49636l().m68000b(this.f62846i.getTimeProvider().mo72843b());
        }
        return c14036a;
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: l */
    public final String mo752l() {
        return this.f11919m.m725a();
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: n */
    public final String mo754n() {
        return this.f11919m.m726b();
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: x */
    public final String mo763x() {
        return this.f11919m.m727c();
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: y */
    public final C21145g mo764y() {
        String strM68346a = this.f11921o.m68346a();
        C21145g c21145g = this.f11922p;
        if (c21145g != null && !c21145g.isEmpty()) {
            return this.f11922p;
        }
        this.f11922p = new C21145g(this.f11919m.m728d());
        if (!TextUtils.isEmpty(strM68346a)) {
            this.f11922p.put(CommonUrlParts.REQUEST_ID, strM68346a);
        }
        this.f11922p.put("application", this.f62846i.getApplicationName());
        this.f11922p.put("platform", ConstantDeviceInfo.APP_PLATFORM);
        this.f11922p.put("code", this.f11920n.code);
        this.f11922p.put("application_id", this.f11920n.applicationId);
        VerificationApi.VerificationSource verificationSource = this.f11920n.codeSource;
        if (verificationSource != null) {
            this.f11922p.put("code_source", verificationSource.toString());
        }
        return this.f11922p;
    }

    public C3380a(InterfaceC21267y interfaceC21267y, String str, String str2, VerificationApi.VerificationSource verificationSource) {
        this(interfaceC21267y, str, str2, verificationSource, interfaceC21267y.getId());
    }

    public C3380a(InstanceConfig instanceConfig, String str, String str2, String str3) {
        this(instanceConfig, str, str2, VerificationApi.VerificationSource.APPLICATION_EXTERNAL, str3);
    }

    public C3380a(InstanceConfig instanceConfig, C0231o c0231o) {
        super(instanceConfig);
        this.f11922p = null;
        C3381b c3381b = (C3381b) AbstractC22499a.m71794a(c0231o.f583a, C3381b.class);
        this.f11920n = c3381b;
        this.f11919m = new C0226j(c3381b.verificationUrl);
        this.f11921o = new C21268z(this, instanceConfig);
    }
}
