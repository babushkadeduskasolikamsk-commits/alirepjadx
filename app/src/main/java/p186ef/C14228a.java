package p186ef;

import com.aliexpress.module.share.service.systemSharing.SharingChooserAnalytics;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: ef.a */
/* loaded from: classes.dex */
public final class C14228a {

    /* renamed from: a */
    public static final C14228a f42041a = new C14228a();

    /* renamed from: b */
    public static final Set f42042b = SetsKt.setOf((Object[]) new String[]{"accrual_loyalty", "add_new_address", "add_passport", "add_recipient", "added_photo_from_camera", "added_photo_from_gallery", "all", "all_delivery_options", "apply_promo_code", "back_from_modal", "buy_now", "cancel", "change", "change_address", "change_pickup_point", "change_recipient", "change_status", "choose", "close", "close_address", "close_captcha", "close_choice_info", "close_iin", "close_mini_cart", "close_modal", "close_pd", "close_select_sku", "close_similar", "close_threshold", "come_back", "confirm_changeПs", SharingChooserAnalytics.SHARE_VIA_COPY_LINK_WAY, "create_new", "decrement", "delete", "delete_address", "edit_address", "enter_phone_number", "enter_promo_code", "favorite", "get_code", "get_prize", "go_to_cart", "go_to_items", "go_to_saved", "hide", "increment", "input", "make_a_photo", "make_private", "make_public", "more_filters", "more_products", "move_to_cart", "move_to_saved", "msg_to_seller", "msg_to_support", "order_feedback", "orders", "outside_popup", "pay", "pay_now", "photo_from_gallery", "place_order", "popup_remove", "post_to_questions", "product_complain", "promo_code_input", "redirect", "remove", "remove_all_filters", "remove_all_mini_cart", "remove_selected_available", "remove_selected_unavailable", "remove_unavailable", "repeat_order", "save", "save_card", "save_delivery", "save_iin", "save_pd", "save_selected", "select", "select_address", "select_custom_filter", "select_filter", "similar_items", "switch_banner", "switch_payment", "switch_product_image", "to_cart", "to_cart_fail", "unfavorite", "unselect", "unselect_custom_filter", "unselect_filter", "upload_again", "use_loyalty", "withdraw_loyalty", "withhold_loyalty", "apply_filters", "get_auto_location", "save_changes", "get_coupon", "close_description", "confirm_point", "get_stars", "save_and_go_com", "save_address", "clearly", "go_to_app", "edit_international_address", "switch_tab", "reset_filters", "rules_draw", "to_tasks", "watch_draw", "view_on_map", "view_total", "like", "unlike"});

    /* renamed from: a */
    public final boolean m50291a(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return f42042b.contains(action) || StringsKt.contains$default((CharSequence) action, (CharSequence) "click", false, 2, (Object) null);
    }
}
