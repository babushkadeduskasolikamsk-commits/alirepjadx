package mtopsdk.mtop.util;

import java.util.HashMap;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.mtop.util.a */
/* loaded from: classes3.dex */
public abstract class AbstractC19227a {

    /* renamed from: a */
    public static HashMap f56161a = new HashMap(128);

    /* renamed from: b */
    public static HashMap f56162b = new HashMap(24);

    /* renamed from: c */
    public static HashMap f56163c;

    static {
        HashMap map = new HashMap(64);
        f56163c = map;
        map.put("FAIL_SYS_API_STOP_SERVICE", "ES10000");
        f56163c.put("FAIL_SYS_SM_ODD_REQUEST", "ES10001");
        f56163c.put("FAIL_SYS_API_NOT_FOUNDED", "ES10002");
        f56163c.put("FAIL_SYS_SESSION_EXPIRED", "ES10003");
        f56163c.put("FAIL_SYS_SYSTEM_BUSY_ERROR", "ES10004");
        f56163c.put("FAIL_SYS_SERVLET_ASYNC_START_FAIL", "ES10005");
        f56163c.put("FAIL_SYS_FLOWLIMIT", "ES10006");
        f56163c.put("FAIL_SYS_API_UNAUTHORIZED", "ES10007");
        f56163c.put("FAIL_SYS_PROTOPARAM_MISSED", "ES10008");
        f56163c.put("FAIL_SYS_PROTOVER_MISSED", "ES10009");
        f56163c.put("FAIL_SYS_REQUEST_EXPIRED", "ES10010");
        f56163c.put("FAIL_SYS_ILEGEL_SIGN", "ES10011");
        f56163c.put("FAIL_SYS_INVALID_HTTP_METHOD", "ES10012");
        f56163c.put("FAIL_SYS_BADARGUMENT_T", "ES10013");
        f56163c.put("FAIL_SYS_UNKNOWN_APP", "ES10014");
        f56163c.put("FAIL_SYS_INTERNAL_FAULT", "ES10015");
        f56163c.put("FAIL_SYS_TRAFFIC_LIMIT", "ES10016");
        f56163c.put("FAIL_SYS_BIZPARAM_TYPE_ERROR", "ES10017");
        f56163c.put("FAIL_SYS_BIZPARAM_MISSED", "ES10018");
        f56163c.put("FAIL_SYS_TOPAUTHPARAM_MISSED", "ES10019");
        f56163c.put("FAIL_SYS_TOPAUTH_FAILED", "ES10020");
        f56163c.put("FAIL_SYS_TOPAUTH_ACCESSTOKENEXPIRED_ERROR", "ES10021");
        f56163c.put("FAIL_SYS_TOPAUTH_TRAFFICLIMIT_ERROR", "ES10022");
        f56163c.put("FAIL_SYS_TOPUNAUTHAPI_ERROR", "ES10023");
        f56163c.put("FAIL_SYS_TOPAUTH_FAULT", "ES10024");
        f56163c.put("FAIL_SYS_RETMISSED_ERROR", "ES10025");
        f56163c.put("FAIL_SYS_PARAMINVALID_ERROR", "ES10026");
        f56163c.put("SYSTEM_ERROR", "ES10027");
        f56163c.put("FAIL_SYS_UNAUTHORIZED_ENTRANCE", "ES10028");
        f56163c.put("FAIL_SYS_SESSION_ERROR", "ES10029");
        f56163c.put("FAIL_SYS_MT_ODD_REQUEST", "ES10030");
        f56163c.put("FAIL_SYS_EXPIRED_REQUEST", "ES10031");
        f56163c.put("FAIL_SYS_PORTOCOLPARAM_INVALID", "ES10032");
        f56163c.put("FAIL_SYS_INVALID_PROTOCOLVERSION", "ES10033");
        f56163c.put("FAIL_SYS_PARAM_MISSING", "ES10035");
        f56163c.put("FAIL_SYS_PARAM_FORMAT_ERROR", "ES10036");
        f56163c.put("FAIL_SYS_ILLEGAL_ARGUMENT_TTID", "ES10034");
        f56163c.put("FAIL_SYS_ILLEGAL_ACCESS_TOKEN", "ES10037");
        f56163c.put("FAIL_SYS_ACCESS_TOKEN_STOP_SERVICE", "ES10038");
        f56163c.put("FAIL_SYS_ACCESS_TOKEN_INTERNAL_FAULT", "ES10039");
        f56163c.put("FAIL_SYS_ACCESS_TOKEN_TRAFFIC_LIMIT", "ES10040");
        f56163c.put("FAIL_SYS_ACCESS_TOKEN_EXPIRED", "ES10041");
        f56163c.put("FAIL_SYS_ACCESS_TOKEN_PARAM_INVALID", "ES10042");
        f56163c.put("FAIL_SYS_ACCESS_TOKEN_UNKNOWN_ERROR", "ES10043");
        f56163c.put("FAIL_SYS_REQUEST_QUEUED", "ES10044");
        f56163c.put("FAIL_SYS_SERVICE_NOT_EXIST", "ES20000");
        f56163c.put("FAIL_SYS_SERVICE_TIMEOUT", "ES20001");
        f56163c.put("FAIL_SYS_SERVICE_FAULT", "ES20002");
        f56163c.put("FAIL_SYS_HTTP_QUERYIP_ERROR", "ES30000");
        f56163c.put("FAIL_SYS_HTTP_REQUESTSUBMIT_FAILED", "ES30001");
        f56163c.put("FAIL_SYS_HTTP_INVOKE_ERROR", "ES30002");
        f56163c.put("FAIL_SYS_HTTP_RESPONSE_TIMEOUT", "ES30003");
        f56163c.put("FAIL_SYS_HTTP_CONNECT_TIMEOUT", "ES30004");
        f56163c.put("UNKNOWN_FAIL_CODE", "ES40000");
        f56163c.put("FAIL_SYS_HSF_THROWN_EXCEPTION", "ES40001");
        f56163c.put("FAIL_SYS_HTTP_RESULT_FIELDMISSED", "ES40003");
        f56163c.put("FAIL_SYS_SERVICE_INNER_FAULT", "ES40002");
        f56162b.put("ANDROID_SYS_NO_NETWORK", "EC10000");
        f56162b.put("ANDROID_SYS_NETWORK_ERROR", "EC10001");
        f56162b.put("ANDROID_SYS_JSONDATA_BLANK", "EC30000");
        f56162b.put("ANDROID_SYS_JSONDATA_PARSE_ERROR", "EC30001");
        f56162b.put("ANDROID_SYS_MTOPSDK_INIT_ERROR", "EC40000");
        f56162b.put("ANDROID_SYS_MTOPCONTEXT_INIT_ERROR", "EC40001");
        f56162b.put("ANDROID_SYS_GENERATE_MTOP_SIGN_ERROR", "EC40002");
        f56162b.put("ANDROID_SYS_NETWORK_REQUEST_CONVERT_ERROR", "EC40003");
        f56162b.put("ANDROID_SYS_API_FLOW_LIMIT_LOCKED", "EC20000");
        f56162b.put("ANDROID_SYS_API_41X_ANTI_ATTACK", "EC20001");
        f56162b.put("ANDROID_SYS_MTOP_APICALL_ASYNC_TIMEOUT", "EC40004");
        f56162b.put("ANDROID_SYS_INIT_MTOP_ISIGN_ERROR", "EC40005");
        f56162b.put("ANDROID_SYS_MTOP_MISS_CALL_FACTORY", "EC40006");
        f56162b.put("ANDROID_SYS_LOGIN_FAIL", "EC40007");
        f56162b.put("ANDROID_SYS_LOGIN_CANCEL", "EC40008");
        f56162b.put("ANDROID_SYS_ILLEGAL_JSPARAM_ERROR", "EC40009");
        f56162b.put("ANDROID_SYS_PARSE_JSPARAM_ERROR", "EC40010");
        f56162b.put("ANDROID_SYS_BUILD_PROTOCOL_PARAMS_ERROR", "EC40011");
        f56162b.put("ANDROID_SYS_PARAM_TOO_LONG", "EC40012");
        f56161a.putAll(f56163c);
        f56161a.putAll(f56162b);
        f56161a.put("SUCCESS", "SUCCESS");
    }

    /* renamed from: a */
    public static String m61653a(int i11, String str) {
        return i11 + "A" + str;
    }

    /* renamed from: b */
    public static String m61654b(String str) {
        return (String) f56161a.get(str);
    }

    /* renamed from: c */
    public static boolean m61655c(String str) {
        return "ANDROID_SYS_API_41X_ANTI_ATTACK".equals(str);
    }

    /* renamed from: d */
    public static boolean m61656d(String str) {
        return "ANDROID_SYS_API_FLOW_LIMIT_LOCKED".equals(str);
    }

    /* renamed from: e */
    public static boolean m61657e(String str) {
        return "FAIL_SYS_EXPIRED_REQUEST".equals(str) || "FAIL_SYS_REQUEST_EXPIRED".equals(str);
    }

    /* renamed from: f */
    public static boolean m61658f(String str) {
        return "FAIL_SYS_ILEGEL_SIGN".equals(str);
    }

    /* renamed from: g */
    public static boolean m61659g(String str) {
        return AbstractC23171c.m73456c(str) || f56162b.containsKey(str);
    }

    /* renamed from: h */
    public static boolean m61660h(String str) {
        if (str != null) {
            return f56163c.containsKey(str) || str.startsWith("FAIL_SYS_");
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m61661i(String str) {
        return "ANDROID_SYS_NETWORK_ERROR".equals(str) || "ANDROID_SYS_NO_NETWORK".equals(str);
    }

    /* renamed from: j */
    public static boolean m61662j(String str) {
        return "ANDROID_SYS_NO_NETWORK".equals(str);
    }

    /* renamed from: k */
    public static boolean m61663k(String str) {
        return "FAIL_SYS_SESSION_EXPIRED".equals(str) || "ANDROID_SYS_LOGIN_FAIL".equals(str);
    }

    /* renamed from: l */
    public static boolean m61664l(String str) {
        return "SUCCESS".equals(str);
    }

    /* renamed from: m */
    public static boolean m61665m(String str) {
        return f56163c.containsKey(str);
    }
}
