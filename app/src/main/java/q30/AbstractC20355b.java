package q30;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.AbstractC10594o8;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.messaging.Constants;

/* renamed from: q30.b */
/* loaded from: classes.dex */
public abstract class AbstractC20355b {

    /* renamed from: a */
    public static final ImmutableSet f59943a = ImmutableSet.m40971of("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* renamed from: b */
    public static final ImmutableList f59944b = ImmutableList.m40893of("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* renamed from: c */
    public static final ImmutableList f59945c = ImmutableList.m40889of("auto", "app", "am");

    /* renamed from: d */
    public static final ImmutableList f59946d = ImmutableList.m40888of("_r", "_dbg");

    /* renamed from: e */
    public static final ImmutableList f59947e = new ImmutableList.C11408a().m40900j(AbstractC10594o8.f32014a).m40900j(AbstractC10594o8.f32015b).m40902l();

    /* renamed from: f */
    public static final ImmutableList f59948f = ImmutableList.m40888of("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* renamed from: a */
    public static boolean m65168a(String str) {
        return !f59945c.contains(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static boolean m65169b(String str, Bundle bundle) {
        if (f59944b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        ImmutableList immutableList = f59946d;
        int size = immutableList.size();
        int i11 = 0;
        while (i11 < size) {
            boolean zContainsKey = bundle.containsKey((String) immutableList.get(i11));
            i11++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m65170c(String str) {
        return !f59943a.contains(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static boolean m65171d(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals(Constants.ScionAnalytics.ORIGIN_FCM) || str.equals("frc");
        }
        if (Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION.equals(str2)) {
            return str.equals(Constants.ScionAnalytics.ORIGIN_FCM) || str.equals("fiam");
        }
        if (f59947e.contains(str2)) {
            return false;
        }
        ImmutableList immutableList = f59948f;
        int size = immutableList.size();
        int i11 = 0;
        while (i11 < size) {
            boolean zMatches = str2.matches((String) immutableList.get(i11));
            i11++;
            if (zMatches) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static boolean m65172e(String str, String str2, Bundle bundle) {
        if (!Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2)) {
            return true;
        }
        if (!m65168a(str) || bundle == null) {
            return false;
        }
        ImmutableList immutableList = f59946d;
        int size = immutableList.size();
        int i11 = 0;
        while (i11 < size) {
            boolean zContainsKey = bundle.containsKey((String) immutableList.get(i11));
            i11++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    bundle.putString("_cis", "fiam_integration");
                    return true;
                }
            } else if (str.equals("fdl")) {
                bundle.putString("_cis", "fdl_integration");
                return true;
            }
        } else if (str.equals(Constants.ScionAnalytics.ORIGIN_FCM)) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        return false;
    }
}
