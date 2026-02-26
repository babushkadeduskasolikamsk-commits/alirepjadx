package bg0;

import ag0.C0231o;
import ag0.InterfaceC0230n;
import android.text.TextUtils;
import cg0.AbstractC3686a;
import dg0.C14044i;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p588t.InterfaceC21267y;
import vg0.AbstractC22499a;

/* renamed from: bg0.j */
/* loaded from: classes6.dex */
public final class C3389j extends AbstractC21146a {

    /* renamed from: m */
    public final InterfaceC21267y f11937m;

    /* renamed from: n */
    public final String f11938n;

    /* renamed from: o */
    public final String f11939o;

    /* renamed from: p */
    public final String f11940p;

    /* renamed from: q */
    public final boolean f11941q;

    public C3389j(InterfaceC21267y interfaceC21267y, String str, String str2, String str3, boolean z11) {
        super(interfaceC21267y);
        this.f11937m = interfaceC21267y;
        this.f11938n = str;
        this.f11939o = str2;
        this.f11940p = str3;
        this.f11941q = z11;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: A */
    public final InterfaceC0230n mo738A() {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: C */
    public final C0231o mo740C() {
        throw null;
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: D */
    public final boolean mo741D() {
        return false;
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a
    /* renamed from: G */
    public final boolean mo15201G() {
        return false;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final AbstractC3686a mo743b(String str) {
        return (C14044i) AbstractC22499a.m71794a(str, C14044i.class);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: x */
    public final String mo763x() {
        return "smsphoneinfo";
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: y */
    public final C21145g mo764y() {
        C21145g c21145g = new C21145g();
        if (!TextUtils.isEmpty(this.f11940p)) {
            c21145g.put("id", this.f11940p);
        }
        c21145g.put("lang", AbstractC21229m.m68277g(this.f11937m.getCurrentLocale()));
        c21145g.put("service", this.f11939o);
        c21145g.put("phone", this.f11938n);
        c21145g.put("platform", ConstantDeviceInfo.APP_PLATFORM);
        String strM69089j = this.f11937m.getSimCardData().m69089j();
        if (!TextUtils.isEmpty(strM69089j)) {
            c21145g.put("iso_country_code", strM69089j);
        }
        if (this.f11941q) {
            c21145g.put("info", "typing_check,iso_country_code");
        }
        return c21145g;
    }
}
