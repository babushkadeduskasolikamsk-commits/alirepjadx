package ru.mail.libverify.p588t;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: ru.mail.libverify.t.p */
/* loaded from: classes6.dex */
final class C21258p extends Lambda implements Function0<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f63083a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21258p(Context context) {
        super(0);
        this.f63083a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() throws JSONException {
        ConnectivityManager connectivityManager;
        String typeName;
        Context context = this.f63083a;
        JSONObject jSONObject = new JSONObject();
        if (AbstractC21229m.m68283m(context, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                String typeName2 = "Not connected";
                for (NetworkInfo networkInfo : connectivityManager.getAllNetworkInfo()) {
                    if (networkInfo.isConnected()) {
                        typeName2 = networkInfo.getTypeName();
                    }
                }
                typeName = typeName2;
            } else {
                typeName = activeNetworkInfo.getTypeName();
            }
            jSONObject.put("type", typeName);
        }
        return jSONObject;
    }
}
