package ru.mail.libverify.sms;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.telephony.SmsMessage;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.app.JobIntentService;
import androidx.core.app.VerifySafeJobIntentService;
import gf0.AbstractC14831e;
import hh0.AbstractC15131a;
import lf0.AbstractC18921a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* loaded from: classes6.dex */
public class SmsHandlingService extends VerifySafeJobIntentService {
    /* renamed from: f */
    public static SmsMessage[] m68306f(Intent intent) {
        Object[] objArr = (Object[]) intent.getSerializableExtra("pdus");
        String stringExtra = intent.getStringExtra("format");
        int length = objArr.length;
        SmsMessage[] smsMessageArr = new SmsMessage[length];
        for (int i11 = 0; i11 < length; i11++) {
            byte[] bArr = (byte[]) objArr[i11];
            if (Build.VERSION.SDK_INT < 23 || TextUtils.isEmpty(stringExtra)) {
                smsMessageArr[i11] = SmsMessage.createFromPdu(bArr);
            } else {
                smsMessageArr[i11] = SmsMessage.createFromPdu(bArr, stringExtra);
            }
        }
        return smsMessageArr;
    }

    /* renamed from: h */
    public static void m68307h(Context context, Intent intent) {
        try {
            JobIntentService.enqueueWork(context.getApplicationContext(), (Class<?>) SmsHandlingService.class, context.getResources().getInteger(AbstractC14831e.f43827e), intent);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("SmsHandlingService", "failed to start a service", th2);
        }
    }

    /* renamed from: g */
    public final void m68308g(Intent intent) {
        try {
            SmsMessage[] smsMessageArrM68306f = m68306f(intent);
            if (smsMessageArrM68306f.length <= 0) {
                AbstractC15131a.m52857f("SmsHandlingService", "received message is empty");
                return;
            }
            String displayOriginatingAddress = smsMessageArrM68306f[0].getDisplayOriginatingAddress();
            StringBuilder sb2 = new StringBuilder(160);
            for (SmsMessage smsMessage : smsMessageArrM68306f) {
                sb2.append(smsMessage.getMessageBody());
            }
            String string = sb2.toString();
            if (TextUtils.isEmpty(displayOriginatingAddress) || TextUtils.isEmpty(string)) {
                AbstractC15131a.m52857f("SmsHandlingService", "received ether message or phoneNumber is empty");
            } else {
                AbstractC15131a.m52861j("SmsHandlingService", "received message");
                AbstractC18921a.m60819b(this, AbstractC21235e.m68296b(EnumC21234a.SERVICE_SMS_RECEIVED, displayOriginatingAddress, string));
            }
        } catch (Throwable th2) {
            AbstractC15131a.m52859h("SmsHandlingService", "can't parse sms message %s", th2.getMessage());
            intent.removeExtra("pdus");
            AbstractC21222f.m68250c("SmsHandlingService", "handleSmsMessages", new RuntimeException(new RuntimeException("intent : " + AbstractC21229m.m68273c(intent.getExtras()), th2)));
        }
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        AbstractC15131a.m52861j("SmsHandlingService", "service destroyed");
    }

    @Override // androidx.core.app.JobIntentService
    public final void onHandleWork(Intent intent) {
        if (intent.getExtras() == null) {
            AbstractC15131a.m52857f("SmsHandlingService", "Incoming intent extras is null");
            return;
        }
        try {
            if (intent.hasExtra("pdus")) {
                AbstractC15131a.m52863l("SmsHandlingService", "Incoming sms dump %s", AbstractC21229m.m68273c(intent.getExtras()));
                m68308g(intent);
                return;
            }
            if (!intent.hasExtra("state") || !TextUtils.equals(intent.getStringExtra("state"), TelephonyManager.EXTRA_STATE_RINGING)) {
                AbstractC15131a.m52861j("SmsHandlingService", "empty intent");
                return;
            }
            AbstractC15131a.m52861j("SmsHandlingService", "received call");
            if (intent.getExtras() == null) {
                return;
            }
            String string = intent.getExtras().getString("incoming_number");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            AbstractC18921a.m60819b(this, AbstractC21235e.m68295a(EnumC21234a.SERVICE_CALL_RECEIVED, string));
        } catch (Throwable th2) {
            AbstractC15131a.m52859h("SmsHandlingService", "failed to process incoming sms %s", th2.getMessage());
        }
    }
}
