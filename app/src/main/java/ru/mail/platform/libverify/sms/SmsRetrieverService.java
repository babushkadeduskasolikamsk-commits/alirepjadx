package ru.mail.platform.libverify.sms;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.JobIntentService;
import androidx.core.app.VerifySafeJobIntentService;
import gf0.AbstractC14831e;
import hh0.AbstractC15131a;
import java.util.concurrent.Executors;
import jg0.C17508g;
import lf0.AbstractC18921a;
import p764y.C23082f;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.p567a.AbstractC21027a;
import ru.mail.libverify.p579m.C21174u;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.libverify.platform.core.PlatformCoreService;

/* loaded from: classes6.dex */
public class SmsRetrieverService extends VerifySafeJobIntentService {

    /* renamed from: a */
    public static C21174u f63122a;

    /* renamed from: ru.mail.platform.libverify.sms.SmsRetrieverService$a */
    public class RunnableC21279a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C21174u f63123a;

        public RunnableC21279a(C21174u c21174u) {
            this.f63123a = c21174u;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC18921a.m60819b(this.f63123a.m68092c(), AbstractC21235e.m68296b(EnumC21234a.SERVICE_SMS_RETRIEVER_SMS_RECEIVED, Integer.valueOf(this.f63123a.m68091b()), this.f63123a.m68090a()));
            SmsRetrieverService.f63122a = null;
        }
    }

    /* renamed from: f */
    public static void m68362f(Context context, Intent intent) {
        try {
            JobIntentService.enqueueWork(context.getApplicationContext(), (Class<?>) SmsRetrieverService.class, context.getResources().getInteger(AbstractC14831e.f43828f), intent);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("SmsRetrieverService", "failed to start a service", th2);
        }
    }

    /* renamed from: g */
    public static void m68363g() {
        C21174u c21174u = f63122a;
        if (c21174u == null) {
            return;
        }
        if (System.currentTimeMillis() - c21174u.m68093d() > C23082f.UPDATE_MAX_AGE) {
            f63122a = null;
        } else {
            Executors.newFixedThreadPool(4).submit(new RunnableC21279a(c21174u));
        }
    }

    @Override // androidx.core.app.JobIntentService
    public final void onHandleWork(Intent intent) {
        PlatformCoreService platformCoreServiceM67481f;
        C17508g c17508gSmsRetrieverService;
        Bundle extras = intent.getExtras();
        if (extras == null || (platformCoreServiceM67481f = AbstractC21064g.m67481f(getApplicationContext())) == null || (c17508gSmsRetrieverService = platformCoreServiceM67481f.smsRetrieverService(extras)) == null) {
            return;
        }
        if (AbstractC21027a.m67379g() != AbstractC21027a.b.INACTIVE) {
            AbstractC18921a.m60819b(this, AbstractC21235e.m68296b(EnumC21234a.SERVICE_SMS_RETRIEVER_SMS_RECEIVED, Integer.valueOf(c17508gSmsRetrieverService.m57214b()), c17508gSmsRetrieverService.m57213a()));
        } else {
            f63122a = new C21174u(this, c17508gSmsRetrieverService.m57214b(), c17508gSmsRetrieverService.m57213a(), System.currentTimeMillis());
        }
    }
}
