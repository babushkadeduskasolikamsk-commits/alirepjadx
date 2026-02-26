package st;

import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;

/* renamed from: st.f */
/* loaded from: classes4.dex */
public abstract class AbstractC21598f {
    /* renamed from: a */
    public static boolean m69276a() {
        return Boolean.parseBoolean(OrangeConfig.getInstance().getConfig("share_module", "encode_qr_url", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    /* renamed from: b */
    public static boolean m69277b() {
        return Boolean.parseBoolean(OrangeConfig.getInstance().getConfig("share_module", "enable_local_qr_code_generate", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }
}
