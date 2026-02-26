package p167du;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.util.Log;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.module.windvane.plugin.aernetwork.C8154f;
import com.aliexpress.module.windvane.plugin.aernetwork.pojo.AerRequestDTO;
import com.aliexpress.module.windvane.plugin.aernetwork.pojo.AerResponseDTO;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;
import s30.C21415i;

/* renamed from: du.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14084b {
    /* renamed from: b */
    public static final String m49766b(String str, Map map) {
        if (map == null || !(!map.isEmpty())) {
            return str;
        }
        return str + WVUtils.URL_DATA_CHAR + CollectionsKt.joinToString$default(map.entrySet(), "&", null, null, 0, null, new Function1() { // from class: du.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC14084b.m49767c((Map.Entry) obj);
            }
        }, 30, null);
    }

    /* renamed from: c */
    public static final CharSequence m49767c(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + it.getValue();
    }

    /* renamed from: d */
    public static final String m49768d(Throwable th2) {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        th2.getStackTrace();
        try {
            String strM44593w = new Gson().m44593w(new AerResponseDTO(new AerResponseDTO.Data(null, null, null, null, MapsKt.mutableMapOf(TuplesKt.m57998to(UCCore.EVENT_EXCEPTION, th2)), 15, null)));
            Intrinsics.checkNotNull(strM44593w);
            return strM44593w;
        } catch (JsonIOException e11) {
            return String.valueOf(e11);
        }
    }

    /* renamed from: e */
    public static final void m49769e(Throwable th2, String tag) {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C21415i.m68740b().m68743e(th2);
        Log.e(tag, m49768d(th2));
    }

    /* renamed from: f */
    public static final C8154f m49770f(AerRequestDTO aerRequestDTO, String requestKey, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(aerRequestDTO, "<this>");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        String strM49766b = m49766b(aerRequestDTO.getPath(), aerRequestDTO.getQueryParams());
        return new C8154f(interfaceC14221a, aerRequestDTO.getBody(), aerRequestDTO.getHeaders(), Method.valueOf(aerRequestDTO.getMethod()), strM49766b, requestKey);
    }
}
