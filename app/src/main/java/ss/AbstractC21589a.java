package ss;

import android.text.TextUtils;

/* renamed from: ss.a */
/* loaded from: classes4.dex */
public abstract class AbstractC21589a {
    /* renamed from: a */
    public static String m69247a(String str, String str2) {
        return (str2 == null || m69249c(str2) < 3) ? TextUtils.isEmpty(str) ? "https://m.aliexpress.com/app/channel_shell.html" : str.contains("LP_Deals2") ? "https://m.aliexpress.com/app/deals_channel.html" : str.contains("timeline") ? "https://m.aliexpress.com/app/time_line.html" : str.contains("AppLP_CoinCenter") ? "https://m.aliexpress.com/app/coin_channel.html" : "https://m.aliexpress.com/app/channel_shell.html" : TextUtils.isEmpty(str) ? "https://m.aliexpress.com/app/bricks.html" : str.contains("LP_Deals2") ? "https://m.aliexpress.com/app/deals_bricks.html" : str.contains("timeline_main") ? "https://m.aliexpress.com/app/time_line_bricks.html" : str.contains("AppLP_CoinCenter") ? "https://m.aliexpress.com/app/coin_bricks.html" : (str.contains("spanish_tmall") || str.contains("tmall_fashion") || str.contains("tmall_electrolics")) ? "https://m.aliexpress.com/app/spanish.html" : str.contains("fanzone_home_new") ? "https://m.aliexpress.com/app/ugc_fan_zone_bricks.html" : (str.contains("UGC_FanZone_Poplar_Collection") || str.contains("ugc_inspiration_usersharing_lp") || str.toUpperCase().contains("UGC_")) ? "https://m.aliexpress.com/app/base_ugc_bricks.html" : "https://m.aliexpress.com/app/bricks.html";
    }

    /* renamed from: b */
    public static double m69248b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0.0d;
            }
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    /* renamed from: c */
    public static int m69249c(String str) {
        return (int) m69248b(str);
    }
}
