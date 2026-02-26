package bg0;

import ag0.C0231o;
import ag0.InterfaceC0230n;
import android.net.Network;
import android.text.TextUtils;
import cg0.AbstractC3686a;
import dg0.C14048m;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import nf0.C19458a;
import nf0.C19459b;
import p315j$.util.Objects;
import ru.mail.libverify.p567a.AbstractC21027a;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p581n0.C21194i;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p588t.C21268z;
import ru.mail.libverify.storage.InstanceConfig;
import vg0.AbstractC22499a;

/* renamed from: bg0.k */
/* loaded from: classes6.dex */
public final class C3390k extends AbstractC21146a {

    /* renamed from: m */
    public final C3391l f11942m;

    /* renamed from: n */
    public final C21268z f11943n;

    /* renamed from: o */
    public C21145g f11944o;

    public C3390k(InstanceConfig instanceConfig, C3391l c3391l) {
        super(instanceConfig);
        this.f11944o = null;
        this.f11942m = c3391l;
        this.f11943n = new C21268z(this, this.f62846i);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: A */
    public final InterfaceC0230n mo738A() {
        return this.f11942m;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: C */
    public final C0231o mo740C() {
        return new C0231o(AbstractC22499a.m71810q(this.f11942m));
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: E */
    public final boolean mo742E() {
        if (!TextUtils.isEmpty(this.f11942m.appCheckParams)) {
            return true;
        }
        ArrayList<C19459b> arrayList = this.f11942m.mobileIdRoutes;
        return arrayList != null && arrayList.size() > 0;
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a
    /* renamed from: G */
    public final boolean mo15201G() {
        return true;
    }

    /* renamed from: K */
    public final String m15204K() {
        return this.f11942m.action;
    }

    /* renamed from: L */
    public final C21194i m15205L() {
        return this.f11942m.pushPermissions;
    }

    /* renamed from: M */
    public final String m15206M() {
        return this.f11942m.pushToken;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final AbstractC3686a mo743b(String str) {
        C14048m c14048m = (C14048m) AbstractC22499a.m71794a(str, C14048m.class);
        if (c14048m != null) {
            if (TextUtils.equals(this.f11942m.action, "request_sms_info")) {
                c14048m.m49689v();
            }
            if (c14048m.m49684q() != null) {
                c14048m.m49684q().m49672b(this.f62846i.getTimeProvider().mo72843b());
            }
            if (c14048m.m49683p() != null) {
                c14048m.m49683p().m68000b(this.f62846i.getTimeProvider().mo72843b());
            }
        }
        return c14048m;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: x */
    public final String mo763x() {
        return "libverifysettings";
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: y */
    public final C21145g mo764y() {
        String str;
        String strM68346a = this.f11943n.m68346a();
        C21145g c21145g = this.f11944o;
        if (c21145g != null && !c21145g.isEmpty()) {
            return this.f11944o;
        }
        this.f11944o = super.mo764y();
        if (!TextUtils.isEmpty(strM68346a)) {
            this.f11944o.put(CommonUrlParts.REQUEST_ID, strM68346a);
        }
        if (!TextUtils.isEmpty(this.f11942m.pushToken)) {
            this.f11944o.put("push_token", this.f11942m.pushToken);
        }
        int i11 = this.f11942m.blockTimeoutSec;
        if (i11 > 0) {
            this.f11944o.put("block_timeout", Integer.toString(i11));
        }
        if (!TextUtils.isEmpty(this.f11942m.from)) {
            this.f11944o.put("from", this.f11942m.from);
        }
        String str2 = this.f11942m.action;
        if (str2 != null && !TextUtils.equals(str2, null)) {
            this.f11944o.put("action_type", this.f11942m.action);
        }
        if (!TextUtils.isEmpty(this.f11942m.checkParams)) {
            this.f11944o.put("checkparams", AbstractC21229m.m68286p(this.f11942m.checkParams));
        }
        if (!TextUtils.isEmpty(this.f11942m.smsParams)) {
            this.f11944o.put("smsparams", AbstractC21229m.m68286p(this.f11942m.smsParams));
        }
        this.f11944o.put("language", AbstractC21229m.m68277g(this.f62846i.getCurrentLocale()));
        String str3 = this.f11942m.policy;
        if (str3 != null && !TextUtils.equals(str3, null)) {
            this.f11944o.put("drop", this.f11942m.policy);
        }
        if (!TextUtils.isEmpty(this.f11942m.appCheckParams)) {
            this.f11944o.put("jws", this.f11942m.appCheckParams);
        }
        String serverKey = this.f62846i.getServerKey();
        if (!TextUtils.isEmpty(serverKey)) {
            this.f11944o.put("server_key", serverKey);
        }
        if (!TextUtils.isEmpty(this.f11942m.sessionId)) {
            this.f11944o.put("session_id", this.f11942m.sessionId);
        }
        ArrayList<C19459b> arrayList = this.f11942m.mobileIdRoutes;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f11944o.put("mobileid_info", AbstractC22499a.m71810q(new C19458a(this.f11942m.mobileIdRoutes)));
        }
        if (Objects.equals(this.f11942m.action, "callin_call") && (str = this.f11942m.phone) != null) {
            this.f11944o.put("phone", str);
        }
        C21145g c21145g2 = this.f11944o;
        boolean zM67377e = AbstractC21027a.m67377e();
        c21145g2.getClass();
        c21145g2.put("use_lifecycle", zM67377e ? "1" : "0");
        C21194i c21194i = this.f11942m.pushPermissions;
        if (c21194i != null) {
            C21145g c21145g3 = this.f11944o;
            boolean zM68192a = c21194i.m68192a();
            c21145g3.getClass();
            c21145g3.put("view_push", zM68192a ? "1" : "0");
        }
        return this.f11944o;
    }

    public C3390k(InstanceConfig instanceConfig, C3391l c3391l, Network network) {
        super(instanceConfig);
        this.f11944o = null;
        this.f11942m = c3391l;
        this.f573a = network;
        this.f11943n = new C21268z(this, this.f62846i);
    }

    public C3390k(InstanceConfig instanceConfig, C0231o c0231o) {
        super(instanceConfig);
        this.f11944o = null;
        this.f11942m = (C3391l) AbstractC22499a.m71794a(c0231o.f583a, C3391l.class);
        this.f11943n = new C21268z(this, instanceConfig);
    }
}
