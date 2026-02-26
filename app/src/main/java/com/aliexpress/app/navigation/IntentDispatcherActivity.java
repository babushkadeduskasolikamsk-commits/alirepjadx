package com.aliexpress.app.navigation;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.app.main.NewMainActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p364kf.C17759a;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\bJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\bR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/app/navigation/IntentDispatcherActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "q2", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "n2", "sourceIntent", "Ljava/lang/Class;", "Lcom/aliexpress/app/navigation/NavigationLocaleActivity;", "targetActivity", "o2", "(Landroid/content/Intent;Ljava/lang/Class;)V", "", "flagsToRemove", "r2", "(Landroid/content/Intent;I)V", "p2", "Lcom/aliexpress/app/navigation/v;", "F", "Lcom/aliexpress/app/navigation/v;", "topActivityFinder", "IntentDispatcherStartedWhenDeactivatedException", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nIntentDispatcherActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentDispatcherActivity.kt\ncom/aliexpress/app/navigation/IntentDispatcherActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
/* loaded from: classes.dex */
public final class IntentDispatcherActivity extends LocaleActivity {

    /* renamed from: F, reason: from kotlin metadata */
    public final InterfaceC7819v topActivityFinder;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/app/navigation/IntentDispatcherActivity$IntentDispatcherStartedWhenDeactivatedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class IntentDispatcherStartedWhenDeactivatedException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntentDispatcherStartedWhenDeactivatedException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public IntentDispatcherActivity() {
        super(0, 1, null);
        this.topActivityFinder = InterfaceC7819v.f23943a.m29396c();
    }

    /* renamed from: q2 */
    private final void m29353q2(Intent intent) {
        if (C17759a.m57808F0()) {
            m29354n2(intent);
        } else {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new IntentDispatcherStartedWhenDeactivatedException("Started as " + getComponentName().getClassName()), null, 2, null);
            m29356p2(intent);
        }
        finishAndRemoveTask();
    }

    /* renamed from: n2 */
    public final void m29354n2(Intent intent) {
        ComponentName componentNameMo29393a = this.topActivityFinder.mo29393a(this);
        Class cls = NewMainActivity.class;
        boolean zAreEqual = Intrinsics.areEqual(componentNameMo29393a != null ? componentNameMo29393a.getClassName() : null, cls.getName());
        boolean z11 = componentNameMo29393a == null;
        if (!zAreEqual && !z11) {
            cls = NavigationLocaleActivity.class;
        }
        m29355o2(intent, cls);
    }

    /* renamed from: o2 */
    public final void m29355o2(Intent sourceIntent, Class targetActivity) {
        ComponentName componentName = new ComponentName(this, (Class<?>) targetActivity);
        Intent intent = new Intent(sourceIntent);
        intent.setComponent(componentName);
        m29357r2(intent, 49152);
        startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        m29353q2(intent);
    }

    /* renamed from: p2 */
    public final void m29356p2(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        CustomTabsIntent.C0686a c0686a = new CustomTabsIntent.C0686a();
        c0686a.m2515f(true);
        CustomTabsIntent customTabsIntentM2510a = c0686a.m2510a();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentM2510a, "build(...)");
        customTabsIntentM2510a.m2509a(this, data);
    }

    /* renamed from: r2 */
    public final void m29357r2(Intent intent, int i11) {
        intent.setFlags((~i11) & intent.getFlags());
    }
}
