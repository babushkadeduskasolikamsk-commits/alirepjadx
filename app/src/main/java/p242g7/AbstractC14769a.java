package p242g7;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.alibaba.aliexpress.gundam.ocean.GdmNetworkProtocol;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.aliexpress.service.utils.NetWorkUtil;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.List;
import p035b7.C3317h;
import p374ku.C18780e;
import p546r7.AbstractC20679a;

/* renamed from: g7.a */
/* loaded from: classes.dex */
public abstract class AbstractC14769a {

    /* renamed from: a */
    public static String f43668a;

    /* renamed from: b */
    public static String f43669b;

    /* renamed from: a */
    public static void m51923a(Context context, String str, GdmNetworkProtocol gdmNetworkProtocol, C3317h.a aVar) {
        String str2 = f43668a;
        if (str2 == null) {
            int iM30838q = AbstractC8182a.m30838q(context);
            if (iM30838q > 0) {
                f43668a = Build.VERSION.SDK_INT + "|" + iM30838q;
            }
            str2 = Build.VERSION.SDK_INT + "|" + iM30838q;
        }
        aVar.m15034b("vv", m51925c(str, gdmNetworkProtocol, str2));
    }

    /* renamed from: b */
    public static String m51924b(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 31 || cCharAt >= 127) {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m51925c(String str, GdmNetworkProtocol gdmNetworkProtocol, String str2) {
        return AbstractC8194m.m30887h("|", str2, m51927e(), str, AbstractC8182a.m30846y(), gdmNetworkProtocol.getFlag());
    }

    /* renamed from: d */
    public static C3317h.a m51926d(Context context, String str, C3317h.a aVar) {
        String strM66169c;
        try {
            strM66169c = AbstractC20679a.m66169c(context);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("CommonHeader", e11, new Object[0]);
            strM66169c = "";
        }
        if (!TextUtils.isEmpty(strM66169c)) {
            aVar.m15034b("did", strM66169c);
        }
        if (f43669b == null) {
            f43669b = AbstractC8182a.m30828g(context) + "x" + AbstractC8182a.m30826e(context);
        }
        aVar.m15034b("dm", m51924b(AbstractC8182a.m30827f()));
        if (AbstractC14770b.f43670a > 0) {
            aVar.m15034b("f", "1");
        }
        try {
            List listM17041e = GdmDnsDispatcher.m17037d().m17041e();
            if (listM17041e != null && listM17041e.size() > 0) {
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 0; i11 < listM17041e.size(); i11++) {
                    sb2.append((String) listM17041e.get(i11));
                    if (i11 != listM17041e.size() - 1) {
                        sb2.append("|");
                    }
                }
                aVar.m15034b("fip", sb2.toString());
            }
        } catch (Exception e12) {
            AbstractC8190i.m30865c("GdmCommonHeaderUtil", e12.toString(), new Object[0]);
        }
        if (m51929g()) {
            aVar.m15034b("isMock", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        }
        if (m51928f()) {
            aVar.m15034b("lowflow", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        }
        String strM30716a = AbstractC8160a.m30716a();
        if (!AbstractC8194m.m30883d(strM30716a)) {
            aVar.m15034b("dia", strM30716a);
        }
        String strM17066i = AbstractC4064f.m17066i(context);
        if (!AbstractC8194m.m30883d(strM17066i)) {
            aVar.m15034b("mwua", strM17066i);
        }
        AbstractC14771c.m51933c(str, aVar);
        AbstractC14770b.m51930a(aVar);
        AbstractC14772d.m51937a(str, aVar);
        return aVar;
    }

    /* renamed from: e */
    public static String m51927e() {
        try {
            return NetWorkUtil.m30800e();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    /* renamed from: f */
    public static boolean m51928f() {
        return C18780e.m60429b().m60430a().mo30728f();
    }

    /* renamed from: g */
    public static boolean m51929g() {
        return C18780e.m60429b().m60430a().mo30724b();
    }
}
