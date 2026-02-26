package ru.mail.verify.core.gcm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.JobIntentService;
import androidx.core.app.VerifySafeJobIntentService;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import gf0.AbstractC14831e;
import hh0.AbstractC15131a;
import java.util.Map;
import lf0.AbstractC18921a;
import ru.mail.libverify.p582o0.EnumC21220d;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* loaded from: classes6.dex */
public class GcmProcessService extends VerifySafeJobIntentService {
    /* renamed from: f */
    public static void m68364f(Context context) {
        Intent intent = new Intent(context, (Class<?>) GcmProcessService.class);
        intent.setAction("refresh_token");
        m68366h(context, intent);
    }

    /* renamed from: g */
    public static void m68365g(Context context, String str, Map map) {
        Intent intent = new Intent(context, (Class<?>) GcmProcessService.class);
        intent.setAction("process_message");
        intent.putExtra("from", str);
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtra("data", bundle);
        m68366h(context, intent);
    }

    /* renamed from: h */
    public static void m68366h(Context context, Intent intent) {
        try {
            JobIntentService.enqueueWork(context.getApplicationContext(), (Class<?>) GcmProcessService.class, context.getResources().getInteger(AbstractC14831e.f43824b), intent);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("GcmProcessService", "failed to start a service", th2);
        }
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final void onDestroy() {
        AbstractC15131a.m52861j("GcmProcessService", "service destroyed");
        super.onDestroy();
    }

    @Override // androidx.core.app.JobIntentService
    public final void onHandleWork(Intent intent) {
        if ("refresh_token".equals(intent.getAction())) {
            Bundle bundle = new Bundle();
            bundle.putString("gcm_token_check_type", EnumC21220d.ONCE.name());
            AbstractC18921a.m60819b(this, AbstractC21235e.m68295a(EnumC21234a.GCM_REFRESH_TOKEN, bundle));
            return;
        }
        String stringExtra = intent.getStringExtra("from");
        Bundle bundleExtra = intent.getBundleExtra("data");
        if (TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
            AbstractC15131a.m52857f("GcmMessageProcessor", "wrong message received (either 'from' or 'data' is empty)");
            return;
        }
        if (!TextUtils.equals(stringExtra, AbstractC18921a.m60824g(this))) {
            AbstractC15131a.m52855d("GcmMessageProcessor", "skip message from unknown server", stringExtra);
            return;
        }
        String string = bundleExtra.getString("server_info");
        if (!TextUtils.isEmpty(string)) {
            AbstractC18921a.m60819b(this, AbstractC21235e.m68296b(EnumC21234a.GCM_SERVER_INFO_RECEIVED, stringExtra, string));
        }
        String string2 = bundleExtra.getString("fetcher_info");
        if (!TextUtils.isEmpty(string2)) {
            AbstractC18921a.m60819b(this, AbstractC21235e.m68296b(EnumC21234a.GCM_FETCHER_INFO_RECEIVED, stringExtra, string2));
        }
        String string3 = bundleExtra.getString("data");
        if (TextUtils.isEmpty(string3)) {
            string3 = bundleExtra.getString("libverify_data");
        }
        if (TextUtils.isEmpty(string3)) {
            AbstractC15131a.m52857f("GcmMessageProcessor", "wrong message received (message data is empty)");
            return;
        }
        AbstractC15131a.m52863l("GcmMessageProcessor", "message received from %s with text %s", stringExtra, string3);
        AbstractC18921a.m60819b(this, AbstractC21235e.m68296b(EnumC21234a.GCM_MESSAGE_RECEIVED, stringExtra, string3, bundleExtra.getString(ExperimentGroupDO.COLUMN_KEY)));
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        AbstractC15131a.m52861j("GcmProcessService", "onStartCommand");
        return super.onStartCommand(intent, i11, i12);
    }
}
