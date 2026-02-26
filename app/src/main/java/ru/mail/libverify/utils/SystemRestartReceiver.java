package ru.mail.libverify.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import hh0.AbstractC15135e;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.api.InterfaceC21073j;
import ru.mail.libverify.p582o0.EnumC21220d;
import ru.mail.libverify.p584q0.EnumC21234a;

/* loaded from: classes6.dex */
public class SystemRestartReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null || intent.getAction() == null || !"android.intent.action.BOOT_COMPLETED".equals(intent.getAction()) || !AbstractC21064g.m67482g(context)) {
            return;
        }
        Intent intent2 = new Intent(EnumC21234a.GCM_REFRESH_TOKEN.name());
        intent2.putExtra("gcm_token_check_type", EnumC21220d.ONCE.name());
        AbstractC15135e.m52864a(context, intent2);
        Intent intent3 = new Intent(EnumC21234a.SERVICE_SETTINGS_CHECK.name());
        intent3.putExtra("settings_action_type", InterfaceC21073j.a.RESTART.name());
        AbstractC15135e.m52864a(context, intent3);
    }
}
