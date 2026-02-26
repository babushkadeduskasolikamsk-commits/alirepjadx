package p275hp;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.accs.AccsClientConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hp.d */
/* loaded from: classes.dex */
public abstract class AbstractC15190d {
    /* renamed from: a */
    public static final SharedPreferences m52989a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str == null) {
            str = AccsClientConfig.DEFAULT_CONFIGTAG;
        }
        return context.getSharedPreferences(str, 0);
    }
}
