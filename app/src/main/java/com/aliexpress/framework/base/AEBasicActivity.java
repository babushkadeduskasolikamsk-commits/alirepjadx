package com.aliexpress.framework.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.masonry.track.AbstractC4082a;
import com.alibaba.aliexpress.masonry.track.AbstractC4084c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.masonry.track.visibility.C4089a;
import com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.aliexpress.aer.core.localization.tools.AndroidResourcesUtils;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.aliexpress.framework.api.pojo.ShopcartCountResult;
import com.aliexpress.framework.inject.gesturetrack.IGestureTrackService;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.statistic.EnumC12977CT;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kr.AbstractC18764d;
import p183ea.AbstractC14199c;
import p183ea.C14197a;
import p183ea.C14198b;
import p473ou.InterfaceC19972b;
import p487p7.InterfaceC20091a;
import p498pu.C20288a;
import p498pu.InterfaceC20289b;
import p529qr.C20511a;
import p546r7.AbstractC20679a;
import p548r9.AbstractC20694c;
import p563rq.AbstractC20858c;
import p563rq.AbstractC20859d;
import p563rq.AbstractC20861f;
import p607sp.AbstractC21585b;
import p646uf.AbstractC22219e;
import p646uf.AbstractC22220f;
import p670v7.C22424e;
import p700w7.InterfaceC22684a;
import p738xa.AbstractC22951b;
import s20.C21385a;
import sr.C21588b;

/* loaded from: classes.dex */
public abstract class AEBasicActivity extends BaseBusinessActivity implements InterfaceC4085d, InterfaceC20289b, InterfaceC22684a, InterfaceC20091a, InterfaceC4090b, InterfaceC8163a {

    /* renamed from: k0 */
    public static HashMap f24419k0 = new HashMap();

    /* renamed from: M */
    public MenuItem f24423M;

    /* renamed from: N */
    public boolean f24424N;

    /* renamed from: O */
    public Toolbar f24425O;

    /* renamed from: P */
    public VisibilityLifecycle f24426P;

    /* renamed from: W */
    public String f24431W;

    /* renamed from: c0 */
    public C21588b f24435c0;

    /* renamed from: J */
    public final String f24420J = getClass().getSimpleName();

    /* renamed from: K */
    public String f24421K = "";

    /* renamed from: L */
    public String f24422L = "Route." + this.f24421K;

    /* renamed from: Q */
    public C4086e f24427Q = new C4086e(this);

    /* renamed from: R */
    public final InterfaceC18512v1 f24428R = AbstractC18450n2.m59143a(null);

    /* renamed from: S */
    public final InterfaceC18448n0 f24429S = new C7923a();

    /* renamed from: V */
    public final Handler f24430V = new HandlerC7924b(this);

    /* renamed from: X */
    public C20288a f24432X = new C20288a();

    /* renamed from: Y */
    public OrientationMode f24433Y = OrientationMode.ScreenType;

    /* renamed from: Z */
    public C20511a f24434Z = new C20511a();

    public enum OrientationMode {
        ScreenType,
        DeviceAuto,
        DeviceAutoOnlyPhone,
        DeviceAutoPhoneAndPadPort,
        DeviceAutoOnlyPad
    }

    /* renamed from: com.aliexpress.framework.base.AEBasicActivity$a */
    public class C7923a implements InterfaceC18448n0 {
        public C7923a() {
        }

        @Override // kotlinx.coroutines.InterfaceC18448n0
        /* renamed from: D0 */
        public CoroutineContext getCoroutineContext() {
            return C18527z0.m59438c().plus(AEBasicActivity.this.f24428R);
        }
    }

    /* renamed from: com.aliexpress.framework.base.AEBasicActivity$b */
    public static class HandlerC7924b extends Handler {

        /* renamed from: a */
        public WeakReference f24437a;

        public HandlerC7924b(AEBasicActivity aEBasicActivity) {
            this.f24437a = new WeakReference(aEBasicActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AerShopcartService aerShopcartService;
            AEBasicActivity aEBasicActivity = (AEBasicActivity) this.f24437a.get();
            if (aEBasicActivity != null && message.what == 0) {
                int i11 = message.arg1;
                if (!C7039f.f22165a.mo26839a() || i11 < 0 || !aEBasicActivity.m29846m2() || (aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class)) == null) {
                    return;
                }
                aerShopcartService.setLocalShopcartCount(i11);
                aEBasicActivity.m29830I2(i11);
            }
        }
    }

    /* renamed from: A2 */
    public Uri m29822A2() {
        try {
            return getIntent().getData();
        } catch (Exception e11) {
            AbstractC8190i.m30864b(this.f24420J, "getIntentDataString error ", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: B0 */
    public String mo17154B0() {
        return "a2g2l";
    }

    /* renamed from: B2 */
    public final void m29823B2() {
        try {
            AbstractC21585b.c.m69243g(this);
            AbstractC21585b.c.m69245i(getString(AbstractC20861f.f61785w));
            AndroidResourcesUtils.m20331b(getResources());
        } catch (Throwable th2) {
            AbstractC8190i.m30866d(this.f24420J, th2, new Object[0]);
        }
    }

    /* renamed from: C2 */
    public boolean m29824C2() {
        return true;
    }

    /* renamed from: D2 */
    public void m29825D2(Toolbar toolbar, String str) {
        C21588b c21588b = this.f24435c0;
        if (c21588b != null) {
            c21588b.m17335j(str);
            return;
        }
        C21588b c21588b2 = new C21588b(this);
        this.f24435c0 = c21588b2;
        c21588b2.setId(AbstractC20859d.f61754j);
        this.f24435c0.setScaleType(ImageView.ScaleType.FIT_XY);
        if (toolbar != null) {
            this.f24435c0.setFixHeight(AbstractC18764d.m60386c(this, 24.0f));
            Toolbar.C0631g c0631g = new Toolbar.C0631g(-2, -2);
            c0631g.f1260a = 19;
            toolbar.addView(this.f24435c0, c0631g);
            this.f24435c0.m17335j(str);
        }
    }

    /* renamed from: E2 */
    public void m29826E2(String str) {
        m29825D2(this.f24425O, str);
    }

    /* renamed from: F2 */
    public void m29827F2() {
        m29834s2(true);
    }

    /* renamed from: G2 */
    public final void m29828G2(MenuItem menuItem) {
        String str = menuItem.getItemId() == 16908332 ? "HomeOptionsMenu" : "OptionsMenu";
        try {
            HashMap map = new HashMap();
            CharSequence title = menuItem.getTitle();
            if (title != null) {
                map.put("MenuItem", String.valueOf(title.toString()));
            }
            if (menuItem.getItemId() == AbstractC20859d.f61752h) {
                TrackUtil.onUserClick(getPage(), "ShopCartInActionBar", map);
            } else {
                TrackUtil.onUserClick(getPage(), EnumC12977CT.MenuItem, str, map);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f24420J, e11, new Object[0]);
        }
    }

    /* renamed from: H0 */
    public Map mo17146H0() {
        return null;
    }

    /* renamed from: H2 */
    public void m29829H2(int i11) {
        this.f24434Z.m65561a(i11);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: I0 */
    public /* synthetic */ boolean mo17155I0() {
        return AbstractC4084c.m17153c(this);
    }

    /* renamed from: I2 */
    public void m29830I2(int i11) {
        if (i11 >= 0) {
            MenuItem menuItem = this.f24423M;
            if (menuItem != null) {
                if (i11 == 0) {
                    i11 = Integer.MIN_VALUE;
                }
                AbstractC14199c.m50227d(this, menuItem, null, null, i11);
                return;
            }
            TextView textView = (TextView) findViewById(AbstractC22951b.f67965i);
            if (textView != null) {
                if (i11 <= 0) {
                    textView.setVisibility(8);
                    return;
                }
                textView.setVisibility(0);
                textView.setText(i11 > 99 ? "99+" : String.valueOf(i11));
                C14198b c14198bM50225b = AbstractC14199c.m50225b(7);
                AbstractC14199c.m50226c(textView, new C14197a().m50216d(c14198bM50225b.m50220c()).m50214b(c14198bM50225b.m50218a()).m50215c(c14198bM50225b.m50219b()).m50217e(c14198bM50225b.m50223f()).m50213a(this));
                textView.setTextColor(c14198bM50225b.m50222e());
            }
        }
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: L0 */
    public void mo17185L0(InterfaceC20091a interfaceC20091a) {
        if (needTrack()) {
            TrackUtil.updateSpm(this, this);
            TrackUtil.onPageLeave(this, false);
        }
    }

    /* renamed from: N1 */
    public Activity mo17147N1() {
        return this;
    }

    /* renamed from: S0 */
    public String mo17148S0() {
        if (AbstractC8194m.m30883d(this.f24431W)) {
            mo17150w1();
        }
        return TrackUtil.normalizedPageId(getPage(), this.f24431W);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: W0 */
    public void mo17186W0(InterfaceC20091a interfaceC20091a) {
        Map mapMo17146H0;
        if (!needTrack()) {
            TrackUtil.trySkipPage(this);
            return;
        }
        TrackUtil.updateCurPage(this);
        try {
            mapMo17146H0 = mo17146H0();
        } catch (Exception e11) {
            AbstractC8190i.m30865c(this.f24420J, "getKvMap has exception" + e11, new Object[0]);
            mapMo17146H0 = null;
        }
        TrackUtil.onPageEnter(this, false, mapMo17146H0);
    }

    @Override // p487p7.InterfaceC20091a
    /* renamed from: Y0 */
    public VisibilityLifecycle getVisibilityLifecycle() {
        VisibilityLifecycle visibilityLifecycle = this.f24426P;
        if (visibilityLifecycle != null) {
            return visibilityLifecycle;
        }
        C4089a c4089a = new C4089a(this);
        this.f24426P = c4089a;
        return c4089a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.res.Configuration] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0041 -> B:16:0x0048). Please report as a decompilation issue!!! */
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        ?? configuration2 = new Configuration();
        try {
            Locale localeM20336i = C4886a.m20336i(C4886a.m20334a());
            if (Build.VERSION.SDK_INT >= 24) {
                configuration2.setLocale(localeM20336i);
                AbstractC22220f.m70866a();
                LocaleList localeListM70865a = AbstractC22219e.m70865a(new Locale[]{localeM20336i});
                LocaleList.setDefault(localeListM70865a);
                configuration2.setLocales(localeListM70865a);
                applyOverrideConfiguration(configuration2);
                configuration = configuration2;
            } else {
                ((Configuration) configuration2).locale = localeM20336i;
                context.getResources().updateConfiguration(configuration2, context.getResources().getDisplayMetrics());
                configuration = configuration2;
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f24420J, e11, new Object[0]);
            configuration = configuration2;
        }
        try {
            configuration2 = context.createConfigurationContext(configuration);
            super.attachBaseContext(configuration2);
            C21385a.m68667b(this);
        } catch (Throwable th2) {
            AbstractC8190i.m30866d(this.f24420J, th2, new Object[0]);
            super.attachBaseContext(context);
        }
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        IGestureTrackService iGestureTrackService = (IGestureTrackService) AbstractC20694c.getServiceInstance(IGestureTrackService.class);
        if (iGestureTrackService != null && motionEvent != null) {
            iGestureTrackService.trackTouchEvent(motionEvent, this);
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f24420J, e11, new Object[0]);
            return false;
        }
    }

    public String getPage() {
        return null;
    }

    public String getSPM_B() {
        return null;
    }

    @Override // p498pu.InterfaceC20289b
    /* renamed from: j1 */
    public C20288a mo29831j1() {
        return this.f24432X;
    }

    @Override // p700w7.InterfaceC22684a
    /* renamed from: n */
    public boolean mo29832n() {
        return super.isDestroyed();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: n1 */
    public /* synthetic */ Object mo17149n1() {
        return AbstractC4082a.m17145a(this);
    }

    @Override // com.aliexpress.framework.base.BaseBusinessActivity
    /* renamed from: n2 */
    public void mo29833n2(BusinessResult businessResult) {
        super.mo29833n2(businessResult);
        int i11 = businessResult.f25195id;
        if (i11 == 403 || i11 == 405) {
            m29839x2(businessResult);
        }
    }

    public boolean needTrack() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            super.onBackPressed();
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f24420J, e11, new Object[0]);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m29823B2();
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ArrayList arrayList = (ArrayList) f24419k0.get(getClass().getName());
        if (arrayList == null) {
            arrayList = new ArrayList();
            f24419k0.put(getClass().getName(), arrayList);
        }
        arrayList.add(this);
        getVisibilityLifecycle().mo17178b(this);
        TrackUtil.updateCurPage(this);
        TrackUtil.onActivityCreate(this);
        m29829H2(0);
        mo29847o2();
        m29823B2();
        EventCenter.m30729a().m30735g(this, EventType.build("ChangeShoppingCartCount", 100));
    }

    @Override // com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            super.onDestroy();
        } catch (Throwable th2) {
            AbstractC8190i.m30866d(this.f24420J, th2, new Object[0]);
        }
        ArrayList arrayList = (ArrayList) f24419k0.get(getClass().getName());
        if (arrayList != null) {
            arrayList.remove(this);
        }
        this.f24428R.mo58259b(null);
        getVisibilityLifecycle().mo17179c();
        TrackUtil.onPageDestroy(this, false);
        TrackUtil.onActivityDestory();
        this.f24432X.m64948b();
        try {
            C22424e.m71564s().m71577g(this);
        } catch (IllegalArgumentException e11) {
            AbstractC8190i.m30866d(this.f24420J, e11, new Object[0]);
        }
        EventCenter.m30729a().m30737i(this);
        AbstractC8182a.m30823b(this);
    }

    public void onEventHandler(EventBean eventBean) {
        AerShopcartService aerShopcartService;
        if (eventBean != null && "ChangeShoppingCartCount".equals(eventBean.getEventName()) && eventBean.getEventId() == 100 && (aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class)) != null) {
            m29830I2(aerShopcartService.getShopCartCache());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        IGestureTrackService iGestureTrackService = (IGestureTrackService) AbstractC20694c.getServiceInstance(IGestureTrackService.class);
        if (iGestureTrackService != null) {
            iGestureTrackService.trackKeyEvent(i11, keyEvent, this);
        }
        if (i11 == 4) {
            TrackUtil.onUserClick(getPage(), "SystemBackPressed");
        }
        if (m29824C2() && ((i11 == 25 || i11 == 24) && AbstractC8182a.m30820C())) {
            return true;
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (m29824C2() && ((i11 == 25 || i11 == 24) && AbstractC8182a.m30820C())) {
            return true;
        }
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        C22424e.m71564s().m71568D();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f24424N = false;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        m29828G2(menuItem);
        if (menuItem.getItemId() == AbstractC20859d.f61752h) {
            Nav.m30740h(this).m30750D("https://m.aliexpress.com/shopcart/detail.htm");
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        try {
            this.f24426P.mo17180d();
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f24420J, e11, new Object[0]);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.f24424N = false;
    }

    @Override // com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.f24424N = false;
        super.onResume();
        try {
            this.f24426P.mo17177a();
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f24420J, e11, new Object[0]);
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
            this.f24424N = true;
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f24420J, e11, new Object[0]);
        }
    }

    /* renamed from: r1 */
    public C4086e mo17156r1() {
        return this.f24427Q;
    }

    /* renamed from: s2 */
    public final void m29834s2(boolean z11) {
        AerShopcartService aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
        if (aerShopcartService != null) {
            int shopCartCache = aerShopcartService.getShopCartCache();
            Message messageObtainMessage = this.f24430V.obtainMessage();
            messageObtainMessage.arg1 = shopCartCache;
            messageObtainMessage.what = 0;
            this.f24430V.sendMessage(messageObtainMessage);
            if (z11) {
                aerShopcartService.updateShopcartCount(this.f24429S, new InterfaceC19972b() { // from class: xq.a
                    @Override // p473ou.InterfaceC19972b
                    /* renamed from: Z */
                    public final void mo29843Z(BusinessResult businessResult) {
                        this.f68345a.m29839x2(businessResult);
                    }
                });
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(int i11) {
        super.setContentView(i11);
        m29840y2();
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, androidx.view.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i11) {
        if (intent == null) {
            return;
        }
        if (!intent.getBooleanExtra("ignoreSpm", false)) {
            TrackUtil.injectSpmUrl2Intent(intent, this);
        }
        super.startActivityForResult(intent, i11);
    }

    /* renamed from: t2 */
    public Toolbar m29835t2() {
        if (this.f24425O == null) {
            Toolbar toolbar = (Toolbar) findViewById(AbstractC20859d.f61753i);
            this.f24425O = toolbar;
            if (toolbar != null) {
                mo1344e2(toolbar);
            }
        }
        return this.f24425O;
    }

    /* renamed from: u2 */
    public boolean mo29836u2() {
        return true;
    }

    /* renamed from: v2 */
    public Drawable mo29837v2() {
        return null;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: w1 */
    public void mo17150w1() {
        this.f24431W = AbstractC20679a.m66168b(AbstractC8160a.m30717b());
    }

    /* renamed from: w2 */
    public String mo29838w2() {
        return "";
    }

    /* renamed from: x2 */
    public final void m29839x2(BusinessResult businessResult) {
        if (businessResult.mResultCode == 0) {
            Object data = businessResult.getData();
            if (data instanceof ShopcartCountResult) {
                ShopcartCountResult shopcartCountResult = (ShopcartCountResult) data;
                int i11 = shopcartCountResult.isSuccess ? shopcartCountResult.count : 0;
                if (i11 >= 0) {
                    AerShopcartService aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
                    if (aerShopcartService != null) {
                        aerShopcartService.setLocalShopcartCount(i11);
                    }
                    if (m29846m2()) {
                        m29830I2(i11);
                    }
                }
            }
        }
    }

    /* renamed from: y2 */
    public void m29840y2() {
        Toolbar toolbarM29835t2 = m29835t2();
        ActionBar actionBarM1334T1 = m1334T1();
        if (toolbarM29835t2 == null || actionBarM1334T1 == null) {
            return;
        }
        String strMo29838w2 = mo29838w2();
        if (!TextUtils.isEmpty(strMo29838w2)) {
            actionBarM1334T1.mo1300z(strMo29838w2);
        }
        if (mo29836u2()) {
            actionBarM1334T1.mo1294t(true);
            Drawable drawableMo29837v2 = mo29837v2();
            if (drawableMo29837v2 != null) {
                actionBarM1334T1.mo1296v(drawableMo29837v2);
            }
        }
    }

    /* renamed from: z2 */
    public void m29841z2(Menu menu) {
        AerShopcartService aerShopcartService;
        int shopCartCache;
        MenuItem menuItemFindItem = menu.findItem(AbstractC20859d.f61752h);
        this.f24423M = menuItemFindItem;
        if (menuItemFindItem == null || (aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class)) == null || (shopCartCache = aerShopcartService.getShopCartCache()) < 0) {
            return;
        }
        Drawable drawableM6903g = ContextCompat.m6903g(this, AbstractC20858c.f61742j);
        C14198b c14198bM50225b = AbstractC14199c.m50225b(7);
        if (shopCartCache == 0) {
            shopCartCache = Integer.MIN_VALUE;
        }
        AbstractC14199c.m50227d(this, menuItemFindItem, drawableM6903g, c14198bM50225b, shopCartCache);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: G0 */
    public void mo17184G0(InterfaceC20091a interfaceC20091a, VisibilityLifecycle.VisibleState visibleState) {
    }
}
