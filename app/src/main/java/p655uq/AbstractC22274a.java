package p655uq;

import android.content.Context;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.framework.pojo.Locale;
import com.aliexpress.service.utils.AbstractC8186e;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import p324j7.AbstractC17445b;
import p374ku.C18780e;
import p608sq.AbstractC21586a;
import p682vp.C22568b;

/* renamed from: uq.a */
/* loaded from: classes.dex */
public abstract class AbstractC22274a {
    /* renamed from: a */
    public static String m70956a() {
        String strM20334a = C4886a.m20334a();
        if (!TextUtils.isEmpty(strM20334a) && strM20334a.contains("_")) {
            strM20334a = strM20334a.split("_")[0];
        }
        return Locale.getLocale(strM20334a);
    }

    /* renamed from: b */
    public static String m70957b(Context context, String str, String str2) throws UnsupportedEncodingException {
        String strEncode;
        StringBuffer stringBuffer = new StringBuffer(AbstractC21586a.m69246a());
        String strSubstring = stringBuffer.substring(stringBuffer.indexOf("param2"));
        String string = stringBuffer.toString();
        if (string != null && !string.endsWith(WVUtils.URL_DATA_CHAR) && !string.endsWith("&")) {
            stringBuffer.append(WVUtils.URL_DATA_CHAR);
        }
        ArrayList arrayList = new ArrayList();
        if (!str.startsWith("https://intl.alipay.com/")) {
            arrayList.add(new NameValuePair("fromApp", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
            arrayList.add(new NameValuePair("_currency", C22568b.f67111a.mo71947b()));
            arrayList.add(new NameValuePair("_lang", C4886a.m20334a()));
        }
        arrayList.add(new NameValuePair("url", str));
        arrayList.add(new NameValuePair(InsAccessToken.ACCESS_TOKEN, str2));
        arrayList.add(new NameValuePair("_aop_signature", AbstractC17445b.m56986b(context.getApplicationContext(), C18780e.m60429b().m60431c().mo60414a(), strSubstring, arrayList)));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it.next();
            if (nameValuePair != null) {
                stringBuffer.append(nameValuePair.getName());
                stringBuffer.append("=");
                try {
                    strEncode = URLEncoder.encode(nameValuePair.getValue(), Constants.ENCODING);
                } catch (UnsupportedEncodingException e11) {
                    AbstractC8190i.m30866d("", e11, new Object[0]);
                    strEncode = "";
                }
                stringBuffer.append(strEncode);
                stringBuffer.append("&");
            }
        }
        if (stringBuffer.toString().endsWith("&")) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m70958c(Context context, String str, String str2) {
        return AbstractC8186e.m30856c() ? str : m70957b(context, str, str2);
    }
}
