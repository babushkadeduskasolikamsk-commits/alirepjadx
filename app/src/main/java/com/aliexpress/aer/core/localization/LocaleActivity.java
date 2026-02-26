package com.aliexpress.aer.core.localization;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PersistableBundle;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.LayoutInflaterFactory2C0515b;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.media.MessageID;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p268hf.C15113a;
import p268hf.InterfaceC15115c;
import p646uf.AbstractC22219e;
import p646uf.AbstractC22220f;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0012\u0010\rJ#\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001c\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u000fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010*\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\r¨\u0006+"}, m57991d2 = {"Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "", "contentLayoutId", "<init>", "(I)V", "Landroid/content/Context;", "newBase", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroidx/appcompat/app/AppCompatDelegate;", "R1", "()Landroidx/appcompat/app/AppCompatDelegate;", "onUserInteraction", "()V", "onUserLeaveHint", "m2", "l2", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/os/PersistableBundle;", "persistentState", "onCreate", "(Landroid/os/Bundle;Landroid/os/PersistableBundle;)V", "onStart", "onResume", MessageID.onPause, MessageID.onStop, "onDestroy", "Landroid/app/Activity;", "activity", "Landroid/content/res/Configuration;", "j2", "(Landroid/app/Activity;Landroid/content/Context;)Landroid/content/res/Configuration;", "", "D", "Ljava/lang/String;", "tag", "E", "Lkotlin/Lazy;", "k2", "aerActivityDelegate", "localization_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public class LocaleActivity extends CoreActivity {

    /* renamed from: D, reason: from kotlin metadata */
    public final String tag;

    /* renamed from: E, reason: from kotlin metadata */
    public final Lazy aerActivityDelegate;

    public LocaleActivity() {
        this(0, 1, null);
    }

    /* renamed from: i2 */
    public static final AppCompatDelegate m20326i2(LocaleActivity localeActivity) {
        return LayoutInflaterFactory2C0515b.f1495m.m1511a(localeActivity, localeActivity.m20330m2());
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    /* renamed from: R1 */
    public AppCompatDelegate mo1333R1() {
        return m20329l2();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        try {
            super.attachBaseContext(newBase.createConfigurationContext(m20327j2(this, newBase)));
        } catch (Throwable th2) {
            AbstractC8190i.m30866d(this.tag, th2, new Object[0]);
            super.attachBaseContext(newBase);
        }
    }

    /* renamed from: j2 */
    public final Configuration m20327j2(Activity activity, Context newBase) {
        Configuration configuration = new Configuration();
        Locale localeM20336i = C4886a.m20336i(C4886a.m20334a());
        if (Build.VERSION.SDK_INT < 24) {
            configuration.locale = localeM20336i;
            newBase.getResources().updateConfiguration(configuration, newBase.getResources().getDisplayMetrics());
            return configuration;
        }
        AbstractC22220f.m70866a();
        LocaleList localeListM70865a = AbstractC22219e.m70865a(new Locale[]{localeM20336i});
        LocaleList.setDefault(localeListM70865a);
        configuration.setLocales(localeListM70865a);
        activity.applyOverrideConfiguration(configuration);
        return configuration;
    }

    /* renamed from: k2 */
    public final AppCompatDelegate m20328k2() {
        return (AppCompatDelegate) this.aerActivityDelegate.getValue();
    }

    /* renamed from: l2 */
    public final AppCompatDelegate m20329l2() {
        return m20328k2();
    }

    /* renamed from: m2 */
    public final AppCompatDelegate m20330m2() {
        AppCompatDelegate appCompatDelegateMo1333R1 = super.mo1333R1();
        Intrinsics.checkNotNullExpressionValue(appCompatDelegateMo1333R1, "getDelegate(...)");
        return appCompatDelegateMo1333R1;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);
        C15113a.m52822b(this, InterfaceC15115c.c.f44744a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C15113a.m52822b(this, InterfaceC15115c.e.f44748a);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C15113a.m52822b(this, InterfaceC15115c.i.f44756a);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C15113a.m52822b(this, InterfaceC15115c.j.f44758a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        C15113a.m52822b(this, InterfaceC15115c.k.f44760a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        C15113a.m52822b(this, InterfaceC15115c.l.f44762a);
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
        ((BaseApplication) application).m30697k(this);
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
        ((BaseApplication) application).m30698l(this);
    }

    public /* synthetic */ LocaleActivity(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public LocaleActivity(int i11) {
        super(i11);
        this.tag = "LocaleActivity";
        this.aerActivityDelegate = LazyKt.lazy(new Function0() { // from class: uf.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocaleActivity.m20326i2(this.f65919a);
            }
        });
    }
}
