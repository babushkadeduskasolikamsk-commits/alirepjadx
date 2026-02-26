package fh0;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import androidx.core.content.PermissionChecker;
import p212f9.C14456a;
import p449o5.C19568a;

/* renamed from: fh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC14498a {

    /* renamed from: a */
    public final int f42857a;

    /* renamed from: b */
    public final int f42858b;

    /* renamed from: c */
    public final String f42859c;

    /* renamed from: d */
    public final int f42860d;

    /* renamed from: e */
    public final TelephonyManager f42861e;

    /* renamed from: f */
    public final Context f42862f;

    /* renamed from: fh0.a$a */
    public static final class a {
        /* renamed from: a */
        public static AbstractC14498a m51035a(Context context, Integer num) throws Exception {
            SubscriptionInfo subscriptionInfoM62596a;
            SubscriptionInfo activeSubscriptionInfoForSimSlotIndex;
            int subscriptionId;
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                throw new Exception("Failed to get TELEPHONY_SERVICE");
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 22) {
                if ((num != null && num.intValue() == 0) || num == null) {
                    String line1Number = telephonyManager.getLine1Number();
                    return new C14499b(1, 1, line1Number == null ? "" : line1Number, 0, telephonyManager, context);
                }
                throw new UnsupportedOperationException("Failed to create " + a.class.getName() + " for slot[" + num + "] on single SIM device.");
            }
            SubscriptionManager subscriptionManagerM50893a = C14456a.m50893a(context.getSystemService("telephony_subscription_service"));
            if (subscriptionManagerM50893a == null) {
                throw new Exception("Failed to get TELEPHONY_SUBSCRIPTION_SERVICE");
            }
            int activeSubscriptionInfoCount = subscriptionManagerM50893a.getActiveSubscriptionInfoCount();
            int activeSubscriptionInfoCountMax = subscriptionManagerM50893a.getActiveSubscriptionInfoCountMax();
            if (i11 < 24) {
                if (num == null) {
                    try {
                        subscriptionInfoM62596a = C19568a.m62596a(subscriptionManagerM50893a.getClass().getMethod("getDefaultDataSubscriptionInfo", null).invoke(subscriptionManagerM50893a, null));
                    } catch (Exception unused) {
                        subscriptionInfoM62596a = null;
                    }
                } else {
                    SubscriptionInfo activeSubscriptionInfoForSimSlotIndex2 = subscriptionManagerM50893a.getActiveSubscriptionInfoForSimSlotIndex(num.intValue());
                    if (activeSubscriptionInfoForSimSlotIndex2 == null) {
                        throw new IllegalArgumentException("Failed to create subscriptionInfo for slot[" + num + ']');
                    }
                    subscriptionInfoM62596a = activeSubscriptionInfoForSimSlotIndex2;
                }
                Integer numValueOf = subscriptionInfoM62596a != null ? Integer.valueOf(subscriptionInfoM62596a.getSimSlotIndex()) : null;
                if (subscriptionInfoM62596a == null || numValueOf == null) {
                    return new C14499b(activeSubscriptionInfoCount, activeSubscriptionInfoCountMax, "", 0, telephonyManager, context);
                }
                String number = subscriptionInfoM62596a.getNumber();
                return new C14500c(context, activeSubscriptionInfoCount, activeSubscriptionInfoCountMax, number == null ? "" : number, numValueOf.intValue(), telephonyManager, subscriptionInfoM62596a);
            }
            if (num == null) {
                subscriptionId = SubscriptionManager.getDefaultSubscriptionId();
                activeSubscriptionInfoForSimSlotIndex = subscriptionManagerM50893a.getActiveSubscriptionInfo(subscriptionId);
            } else {
                activeSubscriptionInfoForSimSlotIndex = subscriptionManagerM50893a.getActiveSubscriptionInfoForSimSlotIndex(num.intValue());
                if (activeSubscriptionInfoForSimSlotIndex == null) {
                    throw new IllegalArgumentException(("Failed to create subscriptionInfo for slot[" + num + ']').toString());
                }
                subscriptionId = activeSubscriptionInfoForSimSlotIndex.getSubscriptionId();
            }
            if (activeSubscriptionInfoForSimSlotIndex == null) {
                return new C14499b(activeSubscriptionInfoCount, activeSubscriptionInfoCountMax, "", -1, telephonyManager, context);
            }
            TelephonyManager telephonyManagerCreateForSubscriptionId = telephonyManager.createForSubscriptionId(subscriptionId);
            if (telephonyManagerCreateForSubscriptionId != null) {
                String number2 = activeSubscriptionInfoForSimSlotIndex.getNumber();
                return new C14499b(activeSubscriptionInfoCount, activeSubscriptionInfoCountMax, number2 == null ? "" : number2, activeSubscriptionInfoForSimSlotIndex.getSimSlotIndex(), telephonyManagerCreateForSubscriptionId, context);
            }
            throw new IllegalArgumentException("Can not create telephonyManager for subId:" + subscriptionId);
        }
    }

    public AbstractC14498a(int i11, int i12, String str, int i13, TelephonyManager telephonyManager, Context context) {
        this.f42857a = i11;
        this.f42858b = i12;
        this.f42859c = str;
        this.f42860d = i13;
        this.f42861e = telephonyManager;
        this.f42862f = context;
    }

    /* renamed from: a */
    public final String m51018a() {
        return this.f42859c;
    }

    /* renamed from: b */
    public abstract String mo51019b(String str);

    /* renamed from: c */
    public final int m51020c() {
        return this.f42860d;
    }

    /* renamed from: d */
    public abstract String mo51021d();

    /* renamed from: e */
    public abstract String mo51022e();

    /* renamed from: f */
    public abstract String mo51023f();

    /* renamed from: g */
    public abstract int mo51024g();

    /* renamed from: h */
    public final int m51025h() {
        return this.f42857a;
    }

    /* renamed from: i */
    public abstract String mo51026i();

    /* renamed from: j */
    public abstract String mo51027j();

    /* renamed from: k */
    public abstract String mo51028k();

    /* renamed from: l */
    public abstract String mo51029l();

    /* renamed from: m */
    public final int m51030m() {
        return this.f42858b;
    }

    /* renamed from: n */
    public abstract String mo51031n();

    /* renamed from: o */
    public final boolean m51032o() {
        return ((Build.VERSION.SDK_INT < 26 || (!(PermissionChecker.m6944b(this.f42862f, "android.permission.READ_PHONE_STATE") == 0) && !(PermissionChecker.m6944b(this.f42862f, "android.permission.ACCESS_NETWORK_STATE") == 0))) ? false : this.f42861e.isDataEnabled()) || (this.f42861e.getDataState() == 2);
    }

    /* renamed from: p */
    public abstract boolean mo51033p();

    /* renamed from: q */
    public abstract boolean mo51034q();
}
