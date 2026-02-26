package com.alibaba.aliexpresshd;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MenuItem;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.common.util.AbstractC7870l;
import com.aliexpress.framework.api.pojo.PushMessage;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dk.C14059a;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import us.AbstractC22278b;

/* loaded from: classes4.dex */
public class NotificationDispatcherActivity extends AEBasicActivity {

    /* renamed from: p0 */
    public Handler f14118p0 = new Handler();

    /* renamed from: com.alibaba.aliexpresshd.NotificationDispatcherActivity$a */
    public class RunnableC4144a implements Runnable {
        public RunnableC4144a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NotificationDispatcherActivity.this.finish();
            NotificationDispatcherActivity.this.overridePendingTransition(0, 0);
        }
    }

    /* renamed from: J2 */
    public final void m17396J2(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str : extras.keySet()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(" : ");
                sb2.append(extras.get(str) != null ? extras.get(str) : "NULL");
                AbstractC8190i.m30863a("Route.NotificationDispatcherActivity", sb2.toString(), new Object[0]);
            }
        }
    }

    /* renamed from: K2 */
    public final void m17397K2(Intent intent) {
        String stringExtra = intent.getStringExtra(IPushService.INTENT_KEY_DATA_TYPE);
        String stringExtra2 = intent.getStringExtra("seid");
        String stringExtra3 = intent.getStringExtra("task_uuid");
        HashMap map = new HashMap();
        if (stringExtra2 != null) {
            map.put("pushmsgid", stringExtra2);
        }
        if (stringExtra3 != null) {
            map.put("task_uuid", stringExtra3);
        }
        map.put("pushClickSource", "app");
        if (AbstractC8160a.m30717b() instanceof BaseApplication) {
            if (((BaseApplication) AbstractC8160a.m30717b()).m30711y()) {
                map.put("appStatus", "active");
            } else {
                map.put("appStatus", "inactive");
            }
        }
        map.put("is_messagebox", "false");
        TrackUtil.setPushmap(map);
        HashMap map2 = new HashMap(map);
        if (stringExtra == null) {
            stringExtra = "NULL";
        }
        map2.put(MtopJSBridge.MtopJSParam.DATA_TYPE, stringExtra);
        TrackUtil.onCommitEvent("Event_Push_Open", map2);
    }

    @Override // androidx.fragment.app.FragmentActivity
    /* renamed from: Q1 */
    public void mo9660Q1() {
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onResumeFragments start====", new Object[0]);
        super.mo9660Q1();
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onResumeFragments end====", new Object[0]);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onCreate start====", new Object[0]);
        getWindow().setBackgroundDrawable(null);
        super.onCreate(bundle);
        setContentView(AbstractC22278b.f66122a);
        C14059a.m49704b().m49712i("notificationStopped", false);
        Intent intent = getIntent();
        m17396J2(intent);
        if (intent != null) {
            m17397K2(intent);
            boolean booleanExtra = intent.getBooleanExtra("custom", false);
            String stringExtra = intent.getStringExtra("type");
            String stringExtra2 = intent.getStringExtra("from");
            if (PushMessage.MSG_TYPE_WEB.equals(stringExtra) || PushMessage.MSG_TYPE_UGC.equals(stringExtra)) {
                String stringExtra3 = intent.getStringExtra("url");
                if (TextUtils.isEmpty(stringExtra3)) {
                    return;
                }
                if (!stringExtra3.startsWith(OConstant.HTTP) || stringExtra3.contains("gotoNative=true")) {
                    String strTrim = stringExtra3.trim();
                    if (!strTrim.startsWith("aecmd://app/poplayer")) {
                        Nav.m30740h(this).m30750D(strTrim);
                        return;
                    }
                    String strM29456a = "aliexpress://coupon";
                    try {
                        strM29456a = AbstractC7870l.m29456a("aliexpress://coupon", "popCmdUrl", URLEncoder.encode(strTrim, Constants.ENCODING));
                    } catch (UnsupportedEncodingException e11) {
                        AbstractC8190i.m30866d("", e11, new Object[0]);
                    }
                    Nav.m30740h(this).m30750D(strM29456a);
                    return;
                }
                Nav.m30740h(this).m30756J(268435456).m30750D(AbstractC7870l.m29456a(AbstractC7870l.m29456a(stringExtra3, "from", stringExtra2), "type", PushMessage.MSG_TYPE_WEB));
            } else if ("start".equals(stringExtra)) {
                Nav.m30740h(this).m30756J(268435456).m30750D("https://m.aliexpress.com/home.htm");
            } else if (PushMessage.MSG_TYPE_WISH_LIST_MSG.equals(stringExtra)) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("WISHLIST_ID", 2);
                bundle2.putString("from", Constants.PUSH);
                Nav.m30740h(this).m30755I(bundle2).m30756J(268435456).m30750D("https://aliexpress.ru/wishlist/wish_list_product_list.htm");
            } else if (PushMessage.MSG_TYPE_ORDER_STATUS.equals(stringExtra)) {
                Bundle bundle3 = new Bundle();
                bundle3.putString("orderId", intent.getStringExtra("orderId"));
                bundle3.putString("from", Constants.PUSH);
                Nav.m30740h(this).m30755I(bundle3).m30750D("https://trade.aliexpress.com/order_detail.htm");
            } else if ("msg".equals(stringExtra) || PushMessage.MSG_TYPE_ORDER_MSG.equals(stringExtra)) {
                Bundle bundle4 = new Bundle();
                bundle4.putString("MSG_SOURCE", intent.getStringExtra("MSG_SOURCE"));
                bundle4.putLong("RELATION_ID", intent.getLongExtra("RELATION_ID", -1L));
                bundle4.putLong("SELLER_ADMIN_SEQ", intent.getLongExtra("SELLER_ADMIN_SEQ", -1L));
                bundle4.putLong("SELLER_SEQ", intent.getLongExtra("SELLER_SEQ", -1L));
                bundle4.putString("SELLER_NAME", intent.getStringExtra("SELLER_NAME"));
                Nav.m30740h(this).m30756J(268435456).m30755I(bundle4).m30750D("https://msg.aliexpress.com/buyerMsgList.htm");
            } else if (PushMessage.MSG_TYPE_TREND_ALERT.equals(stringExtra)) {
                String stringExtra4 = intent.getStringExtra("url");
                Bundle bundle5 = new Bundle();
                bundle5.putString("url", stringExtra4);
                bundle5.putString("from", stringExtra2);
                bundle5.putString("type", PushMessage.MSG_TYPE_TREND_ALERT);
                Nav.m30740h(this).m30756J(268435456).m30750D(stringExtra4);
            } else if ("icbu_ae_gdpr".equals(stringExtra) || "icbu_ae_gdpr_ge".equals(stringExtra)) {
                Bundle bundle6 = new Bundle();
                bundle6.putString("type", "icbu_ae_gdpr");
                bundle6.putString("isGem", intent.getStringExtra("isGem"));
                Nav.m30740h(this).m30756J(268435456).m30755I(bundle6).m30750D("https://home.aliexpress.com/index.htm");
            } else {
                String stringExtra5 = intent.getStringExtra("url");
                if (!booleanExtra || stringExtra5 == null) {
                    Nav.m30740h(this).m30756J(67108864).m30750D("https://m.aliexpress.com/home.htm");
                } else {
                    String stringExtra6 = intent.getStringExtra("ddlUrl");
                    if (stringExtra6 != null) {
                        HashMap map = new HashMap();
                        map.put("ddlUrl", stringExtra6);
                        TrackUtil.onCommitEvent("AETrafficAccsLocalNotification", map);
                    }
                    Nav.m30740h(this).m30750D(stringExtra5);
                }
            }
        }
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onCreate end====", new Object[0]);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onDestroy start====", new Object[0]);
        C14059a.m49704b().m49712i("notificationStopped", false);
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onDestroy start====", new Object[0]);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onStop start====", new Object[0]);
        C14059a.m49704b().m49712i("notificationStopped", true);
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====oonStop start====", new Object[0]);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onResume start====", new Object[0]);
        super.onResume();
        if (C14059a.m49704b().m49706a("notificationStopped", false)) {
            if (isTaskRoot()) {
                Nav.m30740h(this).m30750D("https://m.aliexpress.com/home.htm");
            }
            this.f14118p0.postDelayed(new RunnableC4144a(), 300L);
        }
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onResume end====", new Object[0]);
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onStart end====", new Object[0]);
        super.onStart();
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onStart end====", new Object[0]);
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====onStop start====", new Object[0]);
        C14059a.m49704b().m49712i("notificationStopped", true);
        AbstractC8190i.m30867e("Route.NotificationDispatcherActivity", "====oonStop start====", new Object[0]);
    }
}
