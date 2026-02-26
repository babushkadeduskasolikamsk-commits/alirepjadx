package ru.mail.libverify.p576k;

import ag0.AbstractC0229m;
import ag0.C0227k;
import android.text.TextUtils;
import bg0.C3388i;
import com.adjust.sdk.Constants;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import dg0.C14038c;
import gh0.C14855c;
import hh0.AbstractC15131a;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import lf0.AbstractC18921a;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p588t.C21244b0;
import ru.mail.libverify.platform.core.ServiceType;
import ru.mail.libverify.storage.InstanceConfig;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;
import sf0.C21529a;
import ug0.HandlerC22240a;

/* renamed from: ru.mail.libverify.k.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21146a extends AbstractC0229m {

    /* renamed from: k */
    public static final String[] f62844k = "https://clientapi.mail.ru/".split(FixedSizeBlockingDeque.SEPERATOR_1);

    /* renamed from: l */
    public static final C14855c.d f62845l = AbstractC18921a.m60818a().m52114n();

    /* renamed from: i */
    public final InstanceConfig f62846i;

    /* renamed from: j */
    public final C21244b0 f62847j;

    /* renamed from: ru.mail.libverify.k.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62848a;

        static {
            int[] iArr = new int[ServiceType.values().length];
            f62848a = iArr;
            try {
                iArr[ServiceType.Huawei.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62848a[ServiceType.Firebase.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AbstractC21146a(InstanceConfig instanceConfig) {
        super(instanceConfig.getContext(), instanceConfig.getNetwork(), f62845l);
        this.f62846i = instanceConfig;
        this.f62847j = new C21244b0(instanceConfig);
    }

    /* renamed from: F */
    public static boolean m67993F() {
        String[] strArr = f62844k;
        if (strArr.length == 0) {
            throw new IllegalArgumentException("Wrong api host config");
        }
        if (strArr.length == 1) {
            return false;
        }
        synchronized (AbstractC21146a.class) {
            try {
                if (strArr.length - 1 != 0) {
                    String str = strArr[0];
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return false;
    }

    /* renamed from: J */
    public static void m67994J() {
        if (f62844k.length == 1) {
            return;
        }
        synchronized (AbstractC21146a.class) {
            AbstractC15131a.m52855d("ClientApiRequest", "reset api host to %d", 0);
        }
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: D */
    public boolean mo741D() {
        return !(this instanceof C3388i);
    }

    /* renamed from: G */
    public abstract boolean mo15201G();

    @Override // ag0.AbstractC0229m
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public final C14038c mo749i() {
        C14038c c14038c = (C14038c) super.mo749i();
        this.f62846i.getTimeProvider().mo72842a(c14038c.m49642i(), c14038c.m15938f(), c14038c.m15936d());
        return c14038c;
    }

    /* renamed from: I */
    public String[] mo67996I() {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: d */
    public final String mo745d(C21145g c21145g) {
        TreeSet treeSet = new TreeSet();
        StringBuilder sb2 = new StringBuilder(c21145g.m67992a());
        for (Map.Entry<String, String> entry : c21145g.entrySet()) {
            treeSet.add(entry.getKey() + URLEncoder.encode(entry.getValue(), Constants.ENCODING));
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(mo763x());
        sb3.append(sb2.toString());
        String applicationKey = this.f62846i.getApplicationKey();
        StringBuilder sb4 = new StringBuilder();
        for (int i11 = 0; i11 < applicationKey.length(); i11++) {
            sb4.append(Integer.toHexString(applicationKey.charAt(i11)));
        }
        sb3.append(sb4.toString());
        return URLEncoder.encode(AbstractC21229m.m68289s(sb3.toString()), Constants.ENCODING);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: f */
    public final Future mo747f(ExecutorService executorService, HandlerC22240a handlerC22240a, C0227k.c cVar) {
        return new C0227k(executorService, handlerC22240a, new Callable() { // from class: bg0.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f11923a.mo749i();
            }
        }, null, cVar).m734f();
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: l */
    public String mo752l() {
        String str;
        String[] strArr = f62844k;
        if (strArr.length == 0) {
            throw new IllegalArgumentException("Wrong api host config");
        }
        if (strArr.length == 1) {
            return strArr[0];
        }
        synchronized (AbstractC21146a.class) {
            try {
                if (strArr.length <= 0) {
                    throw new IllegalArgumentException("Wrong api host config");
                }
                str = strArr[0];
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: n */
    public String mo754n() {
        Locale locale = Locale.US;
        return "fcgi-bin/" + mo763x();
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: y */
    public C21145g mo764y() {
        C21145g c21145g = new C21145g();
        if (mo15201G() && !this.f62846i.isDisabledSimDataSend().booleanValue()) {
            C21529a simCardData = this.f62846i.getSimCardData();
            String strM69089j = simCardData.m69089j();
            String strM69084e = simCardData.m69084e();
            String strM69083d = simCardData.m69083d();
            Boolean boolM69086g = simCardData.m69086g();
            Boolean boolM69087h = simCardData.m69087h();
            String strM69092m = simCardData.m69092m();
            String strM69091l = simCardData.m69091l();
            String strM69085f = simCardData.m69085f();
            if (!TextUtils.isEmpty(strM69083d)) {
                c21145g.put(com.taobao.accs.common.Constants.KEY_SID, strM69083d);
            }
            if (!TextUtils.isEmpty(strM69084e)) {
                c21145g.put("ssn", strM69084e);
            }
            if (!TextUtils.isEmpty(strM69089j)) {
                c21145g.put("iso_country_code", strM69089j);
            }
            if (!TextUtils.isEmpty(strM69092m)) {
                c21145g.put("sim_state", strM69092m);
            }
            if (!TextUtils.isEmpty(strM69091l)) {
                c21145g.put("sim_operator", strM69091l);
            }
            if (!TextUtils.isEmpty(strM69085f)) {
                c21145g.put("network_operator", strM69085f);
            }
            if (boolM69086g != null && boolM69086g.booleanValue()) {
                c21145g.put("roaming", "1");
            }
            if (boolM69087h != null && boolM69087h.booleanValue()) {
                c21145g.put("roaming_net_allowed", "1");
            }
        }
        c21145g.put("env", a.f62848a[AbstractC21064g.m67481f(this.f62846i.getContext()).getServiceType().ordinal()] != 1 ? "gps" : "hms");
        c21145g.put("version", this.f62846i.getStringProperty(InstanceConfig$PropertyType.APP_VERSION));
        c21145g.put("application", this.f62846i.getApplicationName());
        c21145g.put("platform", ConstantDeviceInfo.APP_PLATFORM);
        c21145g.put("application_id", this.f62846i.getId());
        c21145g.put(CommonUrlParts.OS_VERSION, this.f62846i.getStringProperty(InstanceConfig$PropertyType.OS_VERSION));
        c21145g.put("libverify_version", this.f62846i.getStringProperty(InstanceConfig$PropertyType.LIB_VERSION_NUMBER));
        c21145g.put("libverify_build", this.f62846i.getStringProperty(InstanceConfig$PropertyType.LIB_BUILD_NUMBER));
        String[] strArrMo67996I = mo67996I();
        String string = "call_number_fragment,call_session_hash,background_verify,ping_v2,request_id,safety_net_v3,mow,route_info,mobileid_redirects";
        if (strArrMo67996I != null && strArrMo67996I.length > 0) {
            StringBuilder sb2 = new StringBuilder("call_number_fragment,call_session_hash,background_verify,ping_v2,request_id,safety_net_v3,mow,route_info,mobileid_redirects");
            StringBuilder sb3 = new StringBuilder();
            for (String str : strArrMo67996I) {
                sb3.append(",");
                sb3.append(str);
            }
            sb2.append(sb3.toString());
            string = sb2.toString();
        }
        c21145g.put("capabilities", string);
        String strM68315c = this.f62847j.m68315c();
        if (!TextUtils.isEmpty(strM68315c)) {
            c21145g.put("push_token_id", strM68315c);
        }
        String stringProperty = this.f62846i.getStringProperty(InstanceConfig$PropertyType.ADVERTISING_ID);
        if (!TextUtils.isEmpty(stringProperty)) {
            c21145g.put("device_id", stringProperty);
        }
        String stringProperty2 = this.f62846i.getStringProperty(InstanceConfig$PropertyType.DEVICE_ID_V2);
        if (!TextUtils.isEmpty(stringProperty2)) {
            c21145g.put("device_id2", stringProperty2);
        }
        String stringProperty3 = this.f62846i.getStringProperty(InstanceConfig$PropertyType.SYSTEM_ID);
        if (!TextUtils.isEmpty(stringProperty3)) {
            c21145g.put("system_id", stringProperty3);
        }
        String stringProperty4 = this.f62846i.getStringProperty(InstanceConfig$PropertyType.TIME_ZONE);
        if (!TextUtils.isEmpty(stringProperty4)) {
            c21145g.put("timezone", stringProperty4);
        }
        return c21145g;
    }
}
