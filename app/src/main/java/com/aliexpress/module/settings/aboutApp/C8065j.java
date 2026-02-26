package com.aliexpress.module.settings.aboutApp;

import android.text.TextUtils;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import kotlin.collections.ArraysKt;
import kotlin.text.StringsKt;
import p374ku.C18780e;

/* renamed from: com.aliexpress.module.settings.aboutApp.j */
/* loaded from: classes4.dex */
public final class C8065j {

    /* renamed from: a */
    public static final C8065j f24818a = new C8065j();

    /* renamed from: a */
    public final String m30294a() {
        String str = "";
        try {
            String str2 = (String) ArraysKt.getOrNull((String[]) StringsKt.split$default((CharSequence) C4886a.m20334a(), new String[]{"_"}, false, 0, 6, (Object) null).toArray(new String[0]), 0);
            if (str2 == null) {
                str2 = "en";
            }
            if (StringsKt.equals("fr", str2, true)) {
                str = "https://terms.alicdn.com/legal-agreement/terms/suit_bu1_aliexpress/suit_bu1_aliexpress201911151044_43031.html";
            } else if (StringsKt.equals("de", str2, true)) {
                str = "https://terms.alicdn.com/legal-agreement/terms/suit_bu1_aliexpress/suit_bu1_aliexpress201911151044_61659.html";
            } else if (StringsKt.equals("es", str2, true)) {
                str = "https://terms.alicdn.com/legal-agreement/terms/suit_bu1_aliexpress/suit_bu1_aliexpress201911041031_29376.html";
            } else if (StringsKt.equals("it", str2, true)) {
                str = "https://terms.alicdn.com/legal-agreement/terms/suit_bu1_aliexpress/suit_bu1_aliexpress201911151044_58276.html";
            }
            C18780e.m60429b().m60430a().mo30726d();
            return str;
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC8190i.m30866d("AboutAppFragment", e11, new Object[0]);
            return str;
        }
    }

    /* renamed from: b */
    public final boolean m30295b() {
        try {
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) C4886a.m20334a(), new String[]{"_"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr.length >= 2) {
                if (StringsKt.equals("ru", strArr[1], true)) {
                    return true;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC8190i.m30866d("AboutAppFragment", e11, new Object[0]);
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m30296c() {
        try {
            String config = OrangeConfig.getInstance().getConfig("app_config", "rate_guide_enabled", "false");
            if (!TextUtils.isEmpty(config)) {
                if (StringsKt.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, config, true)) {
                    return true;
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AboutAppFragment", e11, new Object[0]);
        }
        return false;
    }
}
