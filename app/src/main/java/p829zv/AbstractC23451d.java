package p829zv;

import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

/* renamed from: zv.d */
/* loaded from: classes4.dex */
public abstract class AbstractC23451d {
    /* renamed from: a */
    public static AbstractC23451d m74207a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("_aweme_open_sdk_params_micro_app_info");
        try {
            if (!TextUtils.isEmpty(string)) {
                AbstractC0272a.m854a(new Gson().m44585n(string, AbstractC23451d.class));
                return null;
            }
        } catch (JsonSyntaxException e11) {
            e11.printStackTrace();
        }
        return null;
    }
}
