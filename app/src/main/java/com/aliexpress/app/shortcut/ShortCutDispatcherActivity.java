package com.aliexpress.app.shortcut;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.app.navigation.IntentDispatcherActivity;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p364kf.C17759a;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\f¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/app/shortcut/ShortCutDispatcherActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", Constants.DEEPLINK, "i2", "(Ljava/lang/String;)V", "h2", "D", "ShortCutClickException", "a", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nShortCutDispatcherActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortCutDispatcherActivity.kt\ncom/aliexpress/app/shortcut/ShortCutDispatcherActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,65:1\n29#2:66\n*S KotlinDebug\n*F\n+ 1 ShortCutDispatcherActivity.kt\ncom/aliexpress/app/shortcut/ShortCutDispatcherActivity\n*L\n45#1:66\n*E\n"})
/* loaded from: classes4.dex */
public final class ShortCutDispatcherActivity extends CoreActivity {

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/app/shortcut/ShortCutDispatcherActivity$ShortCutClickException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ShortCutClickException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShortCutClickException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public ShortCutDispatcherActivity() {
        super(0, 1, null);
    }

    /* renamed from: h2 */
    public final void m29402h2(String deeplink) {
        if (!C17759a.m57808F0()) {
            Nav.m30740h(this).m30750D(deeplink);
            return;
        }
        Intent intent = new Intent(getIntent());
        intent.setComponent(new ComponentName(this, (Class<?>) IntentDispatcherActivity.class));
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse(deeplink), getIntent().getType());
        intent.putExtra("fromShortcut", true);
        startActivity(intent);
    }

    /* renamed from: i2 */
    public final void m29403i2(String deeplink) {
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new ShortCutClickException("Clicked shortcut " + getIntent().getAction() + "; deeplink: " + deeplink), null, 2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r2) {
        /*
            r1 = this;
            super.onCreate(r2)
            android.content.Intent r2 = r1.getIntent()
            java.lang.String r2 = r2.getAction()
            if (r2 == 0) goto L45
            int r0 = r2.hashCode()
            switch(r0) {
                case 500496477: goto L39;
                case 783966475: goto L2d;
                case 1184692035: goto L21;
                case 1814720740: goto L15;
                default: goto L14;
            }
        L14:
            goto L45
        L15:
            java.lang.String r0 = "android.intent.shortcut.action.MESSAGE"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L1e
            goto L45
        L1e:
            java.lang.String r2 = "https://aliexpress.ru/chat"
            goto L47
        L21:
            java.lang.String r0 = "android.intent.shortcut.action.CART"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L2a
            goto L45
        L2a:
            java.lang.String r2 = "https://shoppingcart.aliexpress.ru/shopcart/shopcartDetail.htm"
            goto L47
        L2d:
            java.lang.String r0 = "android.intent.shortcut.action.SEARCH"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L36
            goto L45
        L36:
            java.lang.String r2 = "https://m.aliexpress.com/app/search.htm"
            goto L47
        L39:
            java.lang.String r0 = "android.intent.shortcut.action.MY_ACCOUNT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L42
            goto L45
        L42:
            java.lang.String r2 = "https://aliexpress.ru/account"
            goto L47
        L45:
            java.lang.String r2 = "https://aliexpress.ru"
        L47:
            r1.m29403i2(r2)
            r1.m29402h2(r2)
            r1.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.shortcut.ShortCutDispatcherActivity.onCreate(android.os.Bundle):void");
    }
}
