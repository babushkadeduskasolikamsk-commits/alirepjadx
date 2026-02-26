package p373kt;

import android.text.TextUtils;
import androidx.view.ComponentActivity;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import mt.C19207a;

/* renamed from: kt.b */
/* loaded from: classes4.dex */
public abstract class AbstractC18771b {
    /* renamed from: a */
    public static void m60399a(ComponentActivity componentActivity, C19207a c19207a) {
        if (TextUtils.isEmpty(c19207a.f56005a)) {
            AbstractC18770a.m60397d(componentActivity, c19207a, c19207a.f56009e, c19207a.f56007c, c19207a.f56017m, c19207a.f56012h, c19207a.f56016l);
            return;
        }
        List listAsList = Collections.EMPTY_LIST;
        if (AbstractC8194m.m30886g(c19207a.f56007c)) {
            listAsList = Arrays.asList(c19207a.f56007c.split(","));
        }
        if (AbstractC18770a.m60396c(componentActivity, c19207a, listAsList)) {
            return;
        }
        AbstractC18770a.m60397d(componentActivity, c19207a, c19207a.f56009e, c19207a.f56007c, c19207a.f56017m, c19207a.f56012h, c19207a.f56016l);
    }
}
