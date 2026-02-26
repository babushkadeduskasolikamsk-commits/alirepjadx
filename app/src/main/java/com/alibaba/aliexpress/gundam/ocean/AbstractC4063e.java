package com.alibaba.aliexpress.gundam.ocean;

import android.content.Context;
import android.content.Intent;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import p599s3.C21406a;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.e */
/* loaded from: classes.dex */
public abstract class AbstractC4063e {

    /* renamed from: a */
    public static String f13852a = "CoinsExchangeEvent";

    /* renamed from: b */
    public static volatile boolean f13853b = false;

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.e$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f13854a;

        public a(Context context) {
            this.f13854a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = new Intent(AbstractC4063e.f13852a);
                Context context = this.f13854a;
                if (context != null) {
                    C21406a.m68717b(context).m68720d(intent);
                }
                AbstractC8190i.m30863a("MainApplication", "send init Event finish", new Object[0]);
                AbstractC4063e.f13853b = true;
            } catch (Exception e11) {
                AbstractC8190i.m30865c("umid set us error", e11.getMessage(), new Object[0]);
            }
        }
    }

    /* renamed from: b */
    public static void m17055b(Context context) {
        new Thread(new a(context)).start();
    }

    /* renamed from: c */
    public static SecurityGuardManager m17056c(Context context) {
        return SecurityGuardManager.getInstance(context.getApplicationContext());
    }

    /* renamed from: d */
    public static boolean m17057d(Context context) {
        if (f13853b) {
            return true;
        }
        m17055b(context);
        return true;
    }
}
