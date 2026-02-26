package ru.mail.libverify.p576k;

import ag0.C0231o;
import ag0.InterfaceC0230n;
import android.text.TextUtils;
import cg0.AbstractC3686a;
import dg0.C14045j;
import eh0.C14256c;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p588t.C21268z;
import ru.mail.libverify.platform.core.ServiceType;
import ru.mail.libverify.storage.InstanceConfig;
import vg0.AbstractC22499a;

/* renamed from: ru.mail.libverify.k.k */
/* loaded from: classes6.dex */
public final class C21148k extends AbstractC21146a {

    /* renamed from: m */
    public final C21147b f62849m;

    /* renamed from: n */
    public final Long f62850n;

    /* renamed from: o */
    public final C21268z f62851o;

    /* renamed from: p */
    public C21145g f62852p;

    /* renamed from: ru.mail.libverify.k.k$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62853a;

        static {
            int[] iArr = new int[ServiceType.values().length];
            f62853a = iArr;
            try {
                iArr[ServiceType.Huawei.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62853a[ServiceType.Firebase.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.k.k$b */
    public enum b {
        SMS_CODE,
        VERIFIED,
        SERVER_INFO,
        ROUTE_INFO,
        MOBILEID,
        DO_ATTEMPT
    }

    /* renamed from: ru.mail.libverify.k.k$c */
    public enum c {
        GCM,
        FETCHER,
        UNKNOWN
    }

    /* renamed from: ru.mail.libverify.k.k$d */
    public enum d {
        DELIVERED,
        SMS_ACCESS_ERROR,
        IMSI_NOT_MATCH,
        IMEI_NOT_MATCH,
        APPLICATION_ID_NOT_MATCH,
        IPC_ACCESS_ERROR,
        UNABLE_TO_SHOW,
        NO_RECEIVER,
        TTL_EXPIRED
    }

    public C21148k(InstanceConfig instanceConfig, C0231o c0231o) {
        super(instanceConfig);
        this.f62852p = null;
        this.f62849m = (C21147b) AbstractC22499a.m71794a(c0231o.f583a, C21147b.class);
        this.f62850n = null;
        this.f62851o = new C21268z(this, instanceConfig);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: A */
    public final InterfaceC0230n mo738A() {
        return this.f62849m;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: C */
    public final C0231o mo740C() {
        return new C0231o(AbstractC22499a.m71810q(this.f62849m));
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a
    /* renamed from: G */
    public final boolean mo15201G() {
        return true;
    }

    /* renamed from: K */
    public final String m67997K() {
        return this.f62849m.pushSessionId;
    }

    /* renamed from: L */
    public final long m67998L() {
        return this.f62849m.statusTimestamp;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final AbstractC3686a mo743b(String str) {
        return (C14045j) AbstractC22499a.m71794a(str, C14045j.class);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: x */
    public final String mo763x() {
        return "pushstatus";
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: y */
    public final C21145g mo764y() {
        String strM68346a = this.f62851o.m68346a();
        C21145g c21145g = this.f62852p;
        if (c21145g != null && !c21145g.isEmpty()) {
            return this.f62852p;
        }
        this.f62852p = super.mo764y();
        if (!TextUtils.isEmpty(strM68346a)) {
            this.f62852p.put(CommonUrlParts.REQUEST_ID, strM68346a);
        }
        String str = "";
        for (d dVar : this.f62849m.statusData) {
            if (!TextUtils.isEmpty(str)) {
                str = str + ",";
            }
            str = str + dVar.toString();
        }
        this.f62852p.put("status", str);
        if (!TextUtils.isEmpty(this.f62849m.pushSessionId)) {
            this.f62852p.put("session_id", this.f62849m.pushSessionId);
        }
        if (!TextUtils.isEmpty(this.f62849m.pushApplicationId)) {
            this.f62852p.put("application_id_old", this.f62849m.pushApplicationId);
        }
        C14256c screenState = this.f62846i.getScreenState();
        if (screenState.m50337c()) {
            this.f62852p.put("device_screen_active", "1");
        } else {
            this.f62852p.put("device_screen_active", "0");
            if (screenState.m50336b()) {
                this.f62852p.put("device_inactive_time", Long.toString(screenState.m50335a() / 1000));
            }
        }
        String str2 = this.f62849m.routeType;
        if (str2 != null) {
            this.f62852p.put("route_type", str2);
        }
        Long l11 = this.f62850n;
        if (l11 != null) {
            this.f62852p.put("push_id", l11.toString());
        }
        c cVar = this.f62849m.deliveryMethod;
        if (cVar != null) {
            if (cVar == c.GCM) {
                this.f62852p.put("delivery_method", a.f62853a[AbstractC21064g.m67481f(this.f62846i.getContext()).getServiceType().ordinal()] != 1 ? "GCM" : "HCM");
            } else {
                this.f62852p.put("delivery_method", cVar.toString());
            }
        }
        b bVar = this.f62849m.confirmAction;
        if (bVar != null) {
            this.f62852p.put("confirm_action", bVar.toString());
        }
        return this.f62852p;
    }

    public C21148k(InstanceConfig instanceConfig, List list, String str, c cVar, b bVar, String str2, Long l11, String str3, long j11) {
        super(instanceConfig);
        this.f62852p = null;
        if (!list.isEmpty()) {
            this.f62850n = l11;
            this.f62849m = new C21147b(list, str, str3, j11, cVar, bVar, str2);
            this.f62851o = new C21268z(this, instanceConfig);
            return;
        }
        throw new IllegalArgumentException("statusData can't be empty");
    }
}
