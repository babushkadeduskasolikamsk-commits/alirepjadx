package p163dq;

import android.content.Context;
import com.aliexpress.module.cointask.service.pojo.CoinTaskBean;
import com.aliexpress.service.app.AbstractC8160a;
import p343ju.AbstractC17547c;

/* renamed from: dq.a */
/* loaded from: classes.dex */
public class C14074a extends AbstractC17547c {

    /* renamed from: a */
    public static C14074a f41603a;

    public C14074a(Context context) {
        super(context, null, 5, 0L, 0L);
    }

    /* renamed from: c */
    public static C14074a m49734c() {
        if (f41603a == null) {
            synchronized (C14074a.class) {
                try {
                    if (f41603a == null) {
                        C14074a c14074a = new C14074a(AbstractC8160a.m30717b());
                        f41603a = c14074a;
                        c14074a.getConfiguration().m57317a("HOMEPAGE", 604800L);
                        f41603a.getConfiguration().m57317a("SUBVENUE", 604800L);
                        f41603a.getConfiguration().m57317a("CATEGORY", 604800L);
                        f41603a.getConfiguration().m57317a("SELLERSTOREPAGE", 259200L);
                        f41603a.getConfiguration().m57317a("SUPERDEAL", 86400L);
                        f41603a.getConfiguration().m57318b("ADDRESS", 60L, true);
                        f41603a.getConfiguration().m57317a("SHOPCART", 604800L);
                        f41603a.getConfiguration().m57317a("WISHLIST", 604800L);
                        f41603a.getConfiguration().m57317a("RECHARGE", 0L);
                        f41603a.getConfiguration().m57317a("CURRENCY", 86400L);
                        f41603a.getConfiguration().m57317a(CoinTaskBean.CouponInfo.SELLER_COUPON, 432000L);
                        f41603a.getConfiguration().m57317a("ADDRESS", 604800L);
                        f41603a.getConfiguration().m57317a("DEALS", 2592000L);
                        f41603a.getConfiguration().m57317a("H5UTPARAMS", 1800L);
                        f41603a.getConfiguration().m57317a("ORDER_LIST", 2592000L);
                    }
                } finally {
                }
            }
        }
        return f41603a;
    }
}
