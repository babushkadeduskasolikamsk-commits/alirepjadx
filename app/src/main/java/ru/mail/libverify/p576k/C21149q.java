package ru.mail.libverify.p576k;

import ag0.C0231o;
import ag0.InterfaceC0230n;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import cg0.AbstractC3686a;
import com.adjust.sdk.Constants;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.taobao.accs.utl.BaseMonitor;
import gf0.AbstractC14834h;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import pf0.AbstractC20177b;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p577l.C21151o;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p588t.C21268z;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;
import vg0.AbstractC22499a;

/* renamed from: ru.mail.libverify.k.q */
/* loaded from: classes6.dex */
public final class C21149q extends AbstractC21146a {

    /* renamed from: A */
    public static final String[] f62854A = {"sms_retriever"};

    /* renamed from: m */
    public final C21268z f62855m;

    /* renamed from: n */
    public C21145g f62856n;

    /* renamed from: o */
    public final String f62857o;

    /* renamed from: p */
    public final String f62858p;

    /* renamed from: q */
    public final String f62859q;

    /* renamed from: r */
    public final b[] f62860r;

    /* renamed from: s */
    public final String f62861s;

    /* renamed from: t */
    public final boolean f62862t;

    /* renamed from: u */
    public final a f62863u;

    /* renamed from: v */
    public final String f62864v;

    /* renamed from: w */
    public String f62865w;

    /* renamed from: x */
    public String f62866x;

    /* renamed from: y */
    public boolean f62867y;

    /* renamed from: z */
    public String f62868z;

    /* renamed from: ru.mail.libverify.k.q$a */
    public enum a {
        VKCONNECT("VKCONNECT"),
        EMPTY("EMPTY");

        public final String value;

        a(String str) {
            this.value = str;
        }
    }

    /* renamed from: ru.mail.libverify.k.q$b */
    public enum b {
        IVR("ivr"),
        SMS("sms"),
        CALL("call"),
        PUSH(Constants.PUSH),
        CALLUI("callui"),
        VKC("vkc"),
        MOBILEID("mobileid"),
        CALLIN("callin"),
        MESSENGER("messenger");

        public final String value;

        b(String str) {
            this.value = str;
        }
    }

    public C21149q(InterfaceC21267y interfaceC21267y, String str, String str2, String str3, String str4, b[] bVarArr, a aVar, String str5, boolean z11, String str6, String str7, boolean z12) {
        super(interfaceC21267y);
        this.f62856n = null;
        this.f62868z = null;
        this.f62857o = str;
        this.f62858p = str2;
        this.f62859q = str4;
        this.f62861s = str3;
        this.f62860r = bVarArr;
        this.f62864v = str5;
        this.f62863u = aVar;
        this.f62862t = z11;
        this.f62865w = str6;
        this.f62866x = str7;
        this.f62867y = z12;
        this.f62855m = new C21268z(this, interfaceC21267y);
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

    @Override // ag0.AbstractC0229m
    /* renamed from: E */
    public final boolean mo742E() {
        return !TextUtils.isEmpty(this.f62865w);
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a
    /* renamed from: G */
    public final boolean mo15201G() {
        return true;
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a
    /* renamed from: I */
    public final String[] mo67996I() {
        return f62854A;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final AbstractC3686a mo743b(String str) {
        return (C21151o) AbstractC22499a.m71794a(str, C21151o.class);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: x */
    public final String mo763x() {
        return "verify";
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: y */
    public final C21145g mo764y() throws PackageManager.NameNotFoundException {
        b[] bVarArr = this.f62860r;
        if (!(bVarArr != null && bVarArr.length == 1 && bVarArr[0] == b.VKC) && TextUtils.isEmpty(this.f62861s) && TextUtils.isEmpty(this.f62859q)) {
            throw new IllegalArgumentException("Can't prepare verification request without phone number or user id");
        }
        String strM68346a = this.f62855m.m68346a();
        C21145g c21145g = this.f62856n;
        if (c21145g != null && !c21145g.isEmpty()) {
            return this.f62856n;
        }
        this.f62856n = super.mo764y();
        if (!TextUtils.isEmpty(strM68346a)) {
            this.f62856n.put(CommonUrlParts.REQUEST_ID, strM68346a);
        }
        this.f62856n.put("session_id", this.f62857o);
        this.f62856n.put("service", this.f62858p);
        this.f62856n.put("language", AbstractC21229m.m68277g(this.f62846i.getCurrentLocale()));
        if (!TextUtils.isEmpty(this.f62865w)) {
            this.f62856n.put("jws", this.f62865w);
        }
        if (!TextUtils.isEmpty(this.f62866x)) {
            this.f62856n.put("external_id", this.f62866x);
        }
        String strM68276f = AbstractC21229m.m68276f(this.f62846i.getStringProperty(InstanceConfig$PropertyType.DEVICE_VENDOR), this.f62846i.getStringProperty(InstanceConfig$PropertyType.DEVICE_NAME));
        if (!TextUtils.isEmpty(strM68276f)) {
            this.f62856n.put("device_name", strM68276f);
        }
        if (this.f62867y) {
            this.f62856n.put(BaseMonitor.COUNT_POINT_RESEND, "1");
        }
        if (this.f62860r.length != 0) {
            StringBuilder sb2 = new StringBuilder();
            for (b bVar : this.f62860r) {
                if (bVar == null) {
                    AbstractC21222f.m68250c("VerifyApiRequest", "VerifyChecks can't be null!", new RuntimeException());
                } else {
                    if (sb2.length() != 0) {
                        sb2.append(",");
                    }
                    sb2.append(bVar.value);
                }
            }
            this.f62856n.put("checks", sb2.toString());
            try {
                if (this.f62868z == null) {
                    this.f62868z = this.f577e.getString(AbstractC14834h.f43843d);
                }
                String str = this.f62868z;
                if (!TextUtils.isEmpty(str)) {
                    this.f62856n.put("checks", str);
                }
            } catch (Exception unused) {
            }
            String extendedPhoneInfo = this.f62846i.getExtendedPhoneInfo();
            if (!TextUtils.isEmpty(extendedPhoneInfo)) {
                this.f62856n.put("ext_info", AbstractC21229m.m68286p(extendedPhoneInfo));
            }
        }
        if (this.f62862t) {
            this.f62856n.put("manual_routes", "1");
        }
        if (!TextUtils.isEmpty(this.f62859q)) {
            this.f62856n.put(InsAccessToken.USER_ID, this.f62859q);
            this.f62856n.put("verify_by_user_id", "1");
        }
        if (!TextUtils.isEmpty(this.f62861s)) {
            this.f62856n.put("phone", this.f62861s);
        }
        String strMo62777g = this.f62846i.getRegistrar().mo62777g();
        if (!TextUtils.isEmpty(strMo62777g)) {
            this.f62856n.put("push_token", strMo62777g);
        }
        String serverKey = this.f62846i.getServerKey();
        if (!TextUtils.isEmpty(serverKey)) {
            this.f62856n.put("server_key", serverKey);
        }
        a aVar = this.f62863u;
        if (aVar != null && aVar != a.EMPTY) {
            this.f62856n.put("auth_type", aVar.value);
        }
        if (!TextUtils.isEmpty(this.f62864v)) {
            this.f62856n.put("src_application", this.f62864v);
        }
        Context context = this.f577e;
        List listListOf = CollectionsKt.listOf((Object[]) new AbstractC20177b[]{AbstractC20177b.c.f59140c, AbstractC20177b.a.f59138c, AbstractC20177b.b.f59139c});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            String[] strArrM64622b = ((AbstractC20177b) obj).m64622b();
            int length = strArrM64622b.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    try {
                        context.getPackageManager().getPackageInfo(strArrM64622b[i11], 0);
                        arrayList.add(obj);
                        break;
                    } catch (Exception unused2) {
                        i11++;
                    }
                }
            }
        }
        String strJoinToString = CollectionsKt.joinToString(arrayList, ",", "", "", -1, "", new Function1() { // from class: bg0.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ((AbstractC20177b) obj2).m64621a();
            }
        });
        if (!TextUtils.isEmpty(strJoinToString)) {
            this.f62856n.put("available_messengers", strJoinToString);
        }
        return this.f62856n;
    }
}
