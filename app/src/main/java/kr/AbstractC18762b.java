package kr;

import android.app.Activity;
import android.content.Intent;
import android.os.Looper;
import android.view.View;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import java.util.HashMap;
import la.AbstractC18903a;
import p563rq.AbstractC20861f;

/* renamed from: kr.b */
/* loaded from: classes4.dex */
public abstract class AbstractC18762b {

    /* renamed from: a */
    public static String f54334a = "toast";

    /* renamed from: b */
    public static String f54335b = "alert";

    /* renamed from: c */
    public static String f54336c = "alert_cus";

    /* renamed from: d */
    public static HashMap f54337d;

    /* renamed from: kr.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f54338a;

        public a(Activity activity) {
            this.f54338a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f54338a.startActivity(new Intent("android.settings.SETTINGS"));
        }
    }

    static {
        HashMap map = new HashMap();
        f54337d = map;
        map.put("ADD_TO_CART_OVER_LIMIT", f54336c);
        f54337d.put("PROMOTION_PURCHASE_LIMIT", f54334a);
        f54337d.put("PRODUCTCOUNT_ADJUSTED", f54334a);
        f54337d.put("NO_STOCK_ERROR", f54334a);
        f54337d.put("PROMOTION_NO_STOCK_ERROR", f54334a);
        f54337d.put("PROMOTION_STOCK_NOT_ENOUGH", f54334a);
        f54337d.put("PRODUCT_INVENTORY_NOT_ENOUGH", f54334a);
        f54337d.put("STOCK_NOT_ENOUGH", f54334a);
        f54337d.put("PRODUCT_CAN_NOT_BE_SHIPPED_TO_COUNTRY", f54336c);
        f54337d.put("PRODUCT__BUYER_IN_BLACKLIST", f54334a);
        f54337d.put("PRODUCT_OFFSHELF", f54334a);
        f54337d.put("BLACKLIST_BUYER_IN_LIST", f54334a);
        f54337d.put("USER_ACCOUNT_DISABLED", f54334a);
        f54337d.put("USERINFO_SELLER_DISABLED_ERROR", f54334a);
        f54337d.put("ADD_TO_CART_FULL_FAILED", f54334a);
        f54337d.put("ADD_TO_CART_PART_FAILED", f54334a);
        f54337d.put("PRODUCT_NOT_FOUND_IN_SEARCH", f54334a);
        f54337d.put("PRODUCT_INVALID_IN_SEARCH", f54334a);
        f54337d.put("ADD_TO_CART_ERROR_WHEN_BUY_NOW", f54334a);
        f54337d.put("COIN_NOT_ENOUGH", f54334a);
        f54337d.put("error_msg_system_error", f54334a);
        f54337d.put("ORDERS_COST_GREATER_THAN_THRESHOLD", f54335b);
        f54337d.put("ORDERS_COST_GREATER_THAN_THRESHOLD_1W", f54335b);
        f54337d.put("SKU_NOT_FOUND", f54336c);
        f54337d.put("GET_CART_NO_FAILED", f54335b);
        f54337d.put("DELETE_CART_PRODUCT_FAILED", f54335b);
        f54337d.put("UPDATE_CART_PROPERTIES_FAILED", f54335b);
        f54337d.put("UPDATE_CART_COUNTRY_FAILED", f54335b);
        f54337d.put("LIST_CART_PRODUCT_FAILED", f54335b);
        f54337d.put("ERROR_WHEN_UPDATE_SHOPCART", f54335b);
        f54337d.put("PRODUCT_PRICE_CHANGED", f54335b);
        f54337d.put("ADDRESS_INFO_SYS_ERROR", f54335b);
        f54337d.put("WASHINGTON_ADDRESS_NOT_AVAILABLE", f54335b);
        f54337d.put("RUSSION_ADDRESS_CONTACT_NAME_NOT_AVAILABLE", f54335b);
        f54337d.put("NO_ADDRESS_CONSISTENT_WITH_COUNTRY", f54335b);
        f54337d.put("CHANGE_COUNTRY_OF_ADDRESS", f54335b);
        f54337d.put("ACCOUNT_LOCKED", f54335b);
        f54337d.put("USER_ACCOUNT_NOT_BUYER", f54335b);
        f54337d.put("ERROR_WHEN_BUILD_FOR_CONFIRM_ORDER", f54335b);
        f54337d.put("REMOTE_CREATE_ORDER_RESULT_ERROR", f54335b);
        f54337d.put("ERROR_PARAM_FOR_CREATE_ORDER_INTERFACE", f54335b);
        f54337d.put("HAVE_HINT_WHEN_BUILD_ORDER_DETAIL_VIEW", f54335b);
        f54337d.put("PROMOTION_INPUTPARAM_ERROR", f54335b);
        f54337d.put("PRODUCTCOUNT_INPUTPARAM_ERROR", f54335b);
        f54337d.put("USERINFO_INPUTPARAM_ERROR", f54335b);
        f54337d.put("USERINFO_RESULT_ERROR", f54335b);
        f54337d.put("ESCROWFEERATE_RESULT_ERROR", f54335b);
        f54337d.put("COUPON_INVALID", f54335b);
        f54337d.put("NOTHING_TO_PLACE_ORDER", f54335b);
        f54337d.put("ERROR_WHEN_BUILD_FOR_PLACE_ORDER", f54335b);
        f54337d.put("ERROR_WHEN_BUILD_SHOPCARTDO_FOR_BUYNOW", f54335b);
        f54337d.put("ORDERMEMO_INPUTPARAM_ERROR", f54335b);
        f54337d.put("STOCK_UPDATE_STOCK_ERROR", f54335b);
        f54337d.put("PRODUCTPRICE_ERROR", f54335b);
        f54337d.put("PRODUCTPRICE_INPUTPARAM_ERROR", f54335b);
        f54337d.put("REPEATED_ORDER_ERROR", f54334a);
    }

    /* renamed from: a */
    public static boolean m60376a(Exception exc, Activity activity) {
        if (activity == null || !(exc instanceof AkInvokeException) || Looper.myLooper() != Looper.getMainLooper() || ((AkInvokeException) exc).code != 65530) {
            return false;
        }
        AbstractC18903a.m60765b(activity, activity.getString(AbstractC20861f.f61778p), 0, activity.getString(AbstractC20861f.f61777o), new a(activity));
        return true;
    }
}
