package p608sq;

import com.taobao.orange.OConstant;
import com.taobao.weaver.BuildConfig;
import org.android.agoo.message.MessageService;
import p374ku.C18780e;
import p374ku.InterfaceC18781f;
import p527qp.AbstractC20508a;

/* renamed from: sq.a */
/* loaded from: classes.dex */
public abstract class AbstractC21586a extends AbstractC20508a {

    /* renamed from: a */
    public static final String[] f63939a = {"device_info", "deviceInfo", OConstant.CODE_POINT_EXP_BIND_SERVICE, "POST"};

    /* renamed from: b */
    public static final String[] f63940b = {"location", "statistic.location", MessageService.MSG_DB_COMPLETE, "POST"};

    /* renamed from: c */
    public static final String[] f63941c = {"getAddressInfo", "address.addressinfo", MessageService.MSG_DB_COMPLETE, "POST"};

    /* renamed from: d */
    public static final String[] f63942d = {"address_country", "address.country", MessageService.MSG_DB_COMPLETE, "POST"};

    /* renamed from: e */
    public static final String[] f63943e = {"preload_cookie", "preload.preloadCK", MessageService.MSG_DB_COMPLETE, "POST"};

    /* renamed from: f */
    public static final String[] f63944f = {"getProfile", "mtop.aliexpress.ru.data.member.profile.get", BuildConfig.VERSION_NAME, "POST"};

    /* renamed from: g */
    public static final String[] f63945g = {"convert2shortaddress", "shortaddress.convert2shortaddress", OConstant.CODE_POINT_EXP_BIND_SERVICE, "POST"};

    /* renamed from: h */
    public static final String[] f63946h = {"geoip", "geoipservice.isineu", MessageService.MSG_DB_COMPLETE, "POST"};

    /* renamed from: i */
    public static final String[] f63947i = {"cookieCreate", "mtop.aliexpress.ru.member.ssocookie.create", "1.0", "POST"};

    /* renamed from: a */
    public static String m69246a() {
        InterfaceC18781f interfaceC18781fM60431c = C18780e.m60429b().m60431c();
        return interfaceC18781fM60431c.mo60416c() + "/openapi/param2/2/system.oauth2/icbu.sso/" + interfaceC18781fM60431c.mo60414a();
    }
}
