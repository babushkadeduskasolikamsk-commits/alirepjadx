package hu;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Properties;
import p042bq.C3443a;
import p180e7.C14178e;
import p473ou.InterfaceC19972b;
import p546r7.AbstractC20679a;

/* renamed from: hu.a */
/* loaded from: classes4.dex */
public abstract class AbstractC15207a {

    /* renamed from: hu.a$a */
    public class a implements InterfaceC19972b {

        /* renamed from: a */
        public final /* synthetic */ Properties f45015a;

        public a(Properties properties) {
            this.f45015a = properties;
        }

        @Override // p473ou.InterfaceC19972b
        /* renamed from: Z */
        public void mo29843Z(BusinessResult businessResult) {
            if (businessResult == null) {
                TrackUtil.commitEvent("p4pClickFail", this.f45015a);
                return;
            }
            if (businessResult.isSuccessful()) {
                TrackUtil.commitEvent("p4pClickSuccess", this.f45015a);
                return;
            }
            if (businessResult.getException() != null && businessResult.getException().getMessage() != null) {
                this.f45015a.put("error", businessResult.getException().getMessage());
            }
            TrackUtil.commitEvent("p4pClickFail", this.f45015a);
        }
    }

    /* renamed from: a */
    public static void m53036a(String str) {
        if (str == null) {
            TrackUtil.commitEvent("SearchP4P_URLEmpty", null);
            return;
        }
        AbstractC8190i.m30867e("P4PHelper", "p4p item click " + str, new Object[0]);
        try {
            Properties properties = new Properties();
            properties.put("url", str);
            properties.put("did", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
            TrackUtil.commitEvent("p4pClick", properties);
            C15208b c15208b = new C15208b("mockTag", "mockApiName", "1.0", "GET");
            c15208b.setCustomUrl(str);
            C3443a.m15325f().m50131d(C14178e.m50146e(1208).m50152k(c15208b).m50148g(new a(properties)).m50153l(null).mo50147f());
        } catch (Exception unused) {
            AbstractC8190i.m30865c("P4PHelper", "p4pError", new Object[0]);
        }
    }
}
