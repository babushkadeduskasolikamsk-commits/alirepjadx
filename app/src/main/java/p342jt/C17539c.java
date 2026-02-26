package p342jt;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.aliexpress.module.share.service.pojo.GetShareTemplatePojo;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.HashMap;
import java.util.List;

/* renamed from: jt.c */
/* loaded from: classes4.dex */
public class C17539c {

    /* renamed from: b */
    public static final String f50668b = "c";

    /* renamed from: c */
    public static C17539c f50669c = new C17539c();

    /* renamed from: a */
    public HashMap f50670a = new HashMap();

    /* renamed from: b */
    public static C17539c m57284b() {
        return f50669c;
    }

    /* renamed from: a */
    public void m57285a(String str) {
        this.f50670a.clear();
        if (AbstractC8194m.m30886g(str)) {
            try {
                List<GetShareTemplatePojo> array = JSON.parseArray(str, GetShareTemplatePojo.class);
                if (array != null) {
                    for (GetShareTemplatePojo getShareTemplatePojo : array) {
                        this.f50670a.put(getShareTemplatePojo.getScene() + "," + getShareTemplatePojo.getStyle(), getShareTemplatePojo.getTemplateKey());
                    }
                }
            } catch (Exception e11) {
                Log.e(f50668b, "convertToTemplateList: failed", e11);
            }
        }
    }
}
