package bt;

import android.content.res.Resources;
import android.text.TextUtils;
import at.AbstractC3088c;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.service.app.AbstractC8160a;
import java.text.MessageFormat;
import mt.C19207a;
import p163dq.C14074a;
import p563rq.AbstractC20861f;

/* renamed from: bt.c */
/* loaded from: classes4.dex */
public abstract class AbstractC3451c {
    /* renamed from: a */
    public static void m15342a(ShareMessage shareMessage, C19207a c19207a, String str, boolean z11) throws Resources.NotFoundException {
        String content;
        String string = AbstractC8160a.m30717b().getResources().getString(AbstractC20861f.f61787y);
        if (!TextUtils.isEmpty(shareMessage.getAeCode())) {
            String title = shareMessage.getTitle();
            if (!TextUtils.isEmpty(title)) {
                title = "【" + title + "】";
            }
            content = MessageFormat.format(AbstractC8160a.m30717b().getString(AbstractC3088c.f11272j), title, "#" + shareMessage.getAeCode() + "#");
            m15343b(content);
            string = "";
        } else if (shareMessage.isUseNewStrategy()) {
            content = shareMessage.getContent();
        } else {
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(c19207a.f56006b)) {
                sb2.append(c19207a.f56006b);
            }
            if (!TextUtils.isEmpty(c19207a.f56008d)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(c19207a.f56008d);
            }
            if (TextUtils.isEmpty(str)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(str);
            }
            content = sb2.toString();
        }
        AbstractC3449a.m15337a(content, string, z11);
    }

    /* renamed from: b */
    public static void m15343b(String str) {
        C14074a.m49734c().put("share", "share_ae_code", str);
        C14074a.m49734c().flush();
    }
}
