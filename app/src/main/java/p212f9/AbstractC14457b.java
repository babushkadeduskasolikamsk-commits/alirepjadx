package p212f9;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17476z;

/* renamed from: f9.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14457b {

    /* renamed from: a */
    public static String f42789a = "Unknown";

    /* renamed from: b */
    public static SubscriptionManager f42790b;

    /* renamed from: f9.b$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f42791a;

        public a(Context context) {
            this.f42791a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC14457b.m50897d(this.f42791a);
        }
    }

    /* renamed from: f9.b$b */
    public static class b extends SubscriptionManager.OnSubscriptionsChangedListener {

        /* renamed from: a */
        public final /* synthetic */ Context f42792a;

        public b(Context context) {
            this.f42792a = context;
        }

        @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
        public void onSubscriptionsChanged() {
            super.onSubscriptionsChanged();
            AbstractC17461k.m57049f("NetworkOperatorUtil", "onSubscriptionsChanged");
            AbstractC14457b.m50899f(this.f42792a);
            AbstractC17461k.m57049f("NetworkOperatorUtil", "CurrentNetworkOperator", AbstractC14457b.f42789a);
            AbstractC17476z.m57121k(this.f42792a);
        }
    }

    /* renamed from: f9.b$c */
    public static class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public void m50900a(Runnable runnable) {
            AbstractC17461k.m57047d();
            if (runnable == null) {
                return;
            }
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = runnable;
                sendMessage(messageObtain);
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                Object obj = message.obj;
                if (obj != null && (obj instanceof Runnable)) {
                    try {
                        ((Runnable) obj).run();
                    } catch (Throwable th2) {
                        AbstractC17461k.m57051h("NetworkOperatorUtil", th2, new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                AbstractC17461k.m57051h("NetworkOperatorUtil", th3, new Object[0]);
            }
            super.handleMessage(message);
        }
    }

    /* renamed from: c */
    public static synchronized String m50896c() {
        return f42789a;
    }

    /* renamed from: d */
    public static synchronized void m50897d(Context context) {
        if (Build.VERSION.SDK_INT < 22) {
            return;
        }
        if (f42790b == null) {
            try {
                SubscriptionManager subscriptionManagerM50893a = C14456a.m50893a(context.getSystemService("telephony_subscription_service"));
                f42790b = subscriptionManagerM50893a;
                if (subscriptionManagerM50893a == null) {
                    AbstractC17461k.m57049f("NetworkOperatorUtil", "SubscriptionManager is null");
                } else {
                    f42790b.addOnSubscriptionsChangedListener(new b(context));
                    AbstractC17461k.m57049f("NetworkOperatorUtil", "addOnSubscriptionsChangedListener");
                }
            } catch (Throwable th2) {
                AbstractC17461k.m57051h("NetworkOperatorUtil", th2, new Object[0]);
            }
        }
    }

    /* renamed from: e */
    public static synchronized void m50898e(Context context) {
        if (Build.VERSION.SDK_INT < 22) {
            return;
        }
        if (f42790b == null) {
            Looper.prepare();
            new c(Looper.getMainLooper()).m50900a(new a(context));
        }
    }

    /* renamed from: f */
    public static synchronized void m50899f(Context context) {
        TelephonyManager telephonyManager;
        AbstractC17461k.m57049f("NetworkOperatorUtil", "updateNetworkOperatorName");
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Exception e11) {
            AbstractC17461k.m57051h("NetworkOperatorUtil", e11, new Object[0]);
        }
        if (telephonyManager == null) {
            f42789a = "Unknown";
            return;
        }
        if (telephonyManager.getSimState() == 5) {
            String simOperator = telephonyManager.getSimOperator();
            if (TextUtils.isEmpty(simOperator)) {
                String simOperatorName = telephonyManager.getSimOperatorName();
                if (TextUtils.isEmpty(simOperatorName)) {
                    f42789a = "Unknown";
                    return;
                } else {
                    f42789a = simOperatorName;
                    return;
                }
            }
            if (!simOperator.equals("46000") && !simOperator.equals("46002") && !simOperator.equals("46007") && !simOperator.equals("46008")) {
                if (!simOperator.equals("46001") && !simOperator.equals("46006") && !simOperator.equals("46009")) {
                    if (!simOperator.equals("46003") && !simOperator.equals("46005") && !simOperator.equals("46011")) {
                        String simOperatorName2 = telephonyManager.getSimOperatorName();
                        if (TextUtils.isEmpty(simOperatorName2)) {
                            f42789a = "Unknown";
                            return;
                        } else {
                            f42789a = simOperatorName2;
                            return;
                        }
                    }
                    f42789a = "中国电信";
                    return;
                }
                f42789a = "中国联通";
                return;
            }
            f42789a = "中国移动";
            return;
        }
        f42789a = "Unknown";
    }
}
