package ru.mail.libverify.notifications;

import android.R;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.util.Linkify;
import android.view.Menu;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.content.res.AbstractC1576a;
import gf0.AbstractC14828b;
import gf0.AbstractC14829c;
import gf0.AbstractC14832f;
import gf0.AbstractC14834h;
import hh0.AbstractC15131a;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import lf0.AbstractC18921a;
import org.android.agoo.common.AgooConstants;
import p613t2.AbstractC21672a;
import ru.mail.libverify.api.InterfaceC21073j;
import ru.mail.libverify.notifications.AbstractC21207h;
import ru.mail.libverify.p574i.AbstractActivityC21143a;
import ru.mail.libverify.p581n0.C21187b;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lru/mail/libverify/notifications/SmsCodeNotificationActivity;", "Lru/mail/libverify/i/a;", "Lru/mail/libverify/notifications/g;", "<init>", "()V", "libverify_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class SmsCodeNotificationActivity extends AbstractActivityC21143a implements InterfaceC21206g {

    /* renamed from: C */
    public String f62977C;

    /* renamed from: D */
    public String f62978D;

    /* renamed from: E */
    public AlertDialog f62979E;

    /* renamed from: F */
    public boolean f62980F;

    /* renamed from: G */
    public final Lazy f62981G = LazyKt.lazy(new C21196a());

    /* renamed from: ru.mail.libverify.notifications.SmsCodeNotificationActivity$a */
    public static final class C21196a extends Lambda implements Function0<Drawable> {
        public C21196a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Drawable drawableM69447r = AbstractC21672a.m69447r(AbstractC1576a.m7004f(SmsCodeNotificationActivity.this.getResources(), AbstractC14829c.f43811a, SmsCodeNotificationActivity.this.getTheme()));
            AbstractC21672a.m69443n(drawableM69447r, AbstractC1576a.m7002d(SmsCodeNotificationActivity.this.getResources(), AbstractC14828b.f43809a, SmsCodeNotificationActivity.this.getTheme()));
            return drawableM69447r;
        }
    }

    /* renamed from: m2 */
    public static final void m68201m2(SmsCodeNotificationActivity smsCodeNotificationActivity, DialogInterface dialogInterface) {
        smsCodeNotificationActivity.finish();
    }

    /* renamed from: n2 */
    public static final void m68202n2(SmsCodeNotificationActivity smsCodeNotificationActivity, DialogInterface dialogInterface, int i11) throws PendingIntent.CanceledException {
        try {
            String str = smsCodeNotificationActivity.f62977C;
            if (str == null) {
                str = null;
            }
            new AbstractC21207h.a(smsCodeNotificationActivity, "action_confirm").m68184b(str).mo68183a().send();
        } catch (PendingIntent.CanceledException e11) {
            AbstractC15131a.m52858g("SmsCodeActivity", "failed to confirm notification", e11);
        }
        smsCodeNotificationActivity.finish();
    }

    /* renamed from: o2 */
    public static final void m68203o2(SmsCodeNotificationActivity smsCodeNotificationActivity, DialogInterface dialogInterface, int i11) throws PendingIntent.CanceledException {
        try {
            String str = smsCodeNotificationActivity.f62977C;
            if (str == null) {
                str = null;
            }
            new AbstractC21207h.a(smsCodeNotificationActivity, "action_cancel").m68184b(str).mo68183a().send();
        } catch (PendingIntent.CanceledException e11) {
            AbstractC15131a.m52858g("SmsCodeActivity", "failed to confirm notification", e11);
        }
        smsCodeNotificationActivity.finish();
    }

    /* renamed from: p2 */
    public static final void m68204p2(SmsCodeNotificationActivity smsCodeNotificationActivity, DialogInterface dialogInterface, int i11) throws PendingIntent.CanceledException {
        try {
            String str = smsCodeNotificationActivity.f62977C;
            if (str == null) {
                str = null;
            }
            new AbstractC21207h.b(smsCodeNotificationActivity).m68184b(str).mo68183a().send();
        } catch (PendingIntent.CanceledException e11) {
            AbstractC15131a.m52858g("SmsCodeActivity", "failed to open settings", e11);
        }
        smsCodeNotificationActivity.finish();
    }

    @Override // ru.mail.libverify.notifications.InterfaceC21206g
    /* renamed from: b */
    public final void mo68195b(InterfaceC21073j.b bVar) {
        AlertDialog alertDialog;
        if (bVar == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                String str = this.f62977C;
                Notification notificationM68171a = C21187b.a.m68171a(this, str != null ? str : null);
                if (notificationM68171a == null) {
                    finish();
                    return;
                }
                AlertDialog alertDialogM68205l2 = m68205l2(notificationM68171a.extras.getString("android.title"), notificationM68171a.tickerText.toString(), "", "", false);
                this.f62979E = alertDialogM68205l2;
                alertDialogM68205l2.show();
                Linkify.addLinks((TextView) this.f62979E.findViewById(R.id.message), 3);
                return;
            }
            return;
        }
        String str2 = bVar.f62499f;
        String str3 = this.f62977C;
        if (str3 == null) {
            str3 = null;
        }
        boolean z11 = true;
        if (!TextUtils.equals(str2, str3)) {
            String str4 = this.f62977C;
            AbstractC15131a.m52859h("SmsCodeActivity", "no such notification with id %s", str4 != null ? str4 : null);
            finish();
            return;
        }
        if (this.f62980F) {
            String str5 = this.f62977C;
            AbstractC15131a.m52855d("SmsCodeActivity", "activity with id %s has been already deactivated", str5 != null ? str5 : null);
            return;
        }
        String str6 = bVar.f62495b;
        this.f62978D = str6;
        this.f62979E = m68205l2(str6, bVar.f62494a, bVar.f62496c, bVar.f62500g, bVar.f62497d.booleanValue());
        try {
            if (!isFinishing() && (alertDialog = this.f62979E) != null) {
                alertDialog.show();
            }
        } catch (WindowManager.BadTokenException e11) {
            e11.printStackTrace();
        }
        if (bVar.f62503j) {
            String string = TextUtils.isEmpty(bVar.f62501h) ? getResources().getString(AbstractC14834h.f43863x) : bVar.f62501h;
            int[] iArr = AbstractC21214o.f63010a;
            if (AbstractC21229m.m68283m(this, "com.android.launcher.permission.INSTALL_SHORTCUT") && AbstractC21229m.m68283m(this, "com.android.launcher.permission.UNINSTALL_SHORTCUT")) {
                Intent intent = new Intent(getApplicationContext(), (Class<?>) SmsDialogsActivity.class);
                intent.addFlags(268435456);
                intent.addFlags(67108864);
                Intent intent2 = new Intent();
                intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
                intent2.putExtra("android.intent.extra.shortcut.NAME", string);
                intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(getApplicationContext(), AbstractC14829c.f43811a));
                intent2.putExtra(AgooConstants.MESSAGE_DUPLICATE, false);
                intent2.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
                getApplicationContext().sendBroadcast(intent2);
                intent2.setAction("com.android.launcher.action.INSTALL_SHORTCUT");
                getApplicationContext().sendBroadcast(intent2);
            } else {
                z11 = false;
            }
            AbstractC18921a.m60820c(this, AbstractC21235e.m68295a(EnumC21234a.UI_NOTIFICATION_HISTORY_SHORTCUT_CREATED, Boolean.valueOf(z11)));
        }
        Linkify.addLinks((TextView) this.f62979E.findViewById(R.id.message), 3);
    }

    /* renamed from: l2 */
    public final AlertDialog m68205l2(String str, String str2, String str3, String str4, boolean z11) {
        AbstractC15131a.m52863l("SmsCodeActivity", "build dialog for notification %s", str);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(str);
        builder.setIcon((Drawable) this.f62981G.getValue());
        if (!TextUtils.isEmpty(str4)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str2 = String.format("%s\n%s", Arrays.copyOf(new Object[]{str2, str4}, 2));
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = getString(AbstractC14834h.f43858s);
        }
        builder.setMessage(str2);
        if (z11) {
            builder.setPositiveButton(str3, new DialogInterface.OnClickListener() { // from class: ru.mail.libverify.notifications.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) throws PendingIntent.CanceledException {
                    SmsCodeNotificationActivity.m68202n2(this.f62988a, dialogInterface, i11);
                }
            });
        }
        builder.setNegativeButton(getString(AbstractC14834h.f43857r), new DialogInterface.OnClickListener() { // from class: ru.mail.libverify.notifications.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) throws PendingIntent.CanceledException {
                SmsCodeNotificationActivity.m68203o2(this.f62989a, dialogInterface, i11);
            }
        });
        builder.setNeutralButton(getString(AbstractC14834h.f43865z), new DialogInterface.OnClickListener() { // from class: ru.mail.libverify.notifications.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) throws PendingIntent.CanceledException {
                SmsCodeNotificationActivity.m68204p2(this.f62990a, dialogInterface, i11);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ru.mail.libverify.notifications.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SmsCodeNotificationActivity.m68201m2(this.f62991a, dialogInterface);
            }
        });
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC14832f.f43830a);
        if (getIntent() == null) {
            finish();
            return;
        }
        AbstractC15131a.m52863l("SmsCodeActivity", "create with %s", AbstractC21229m.m68273c(getIntent().getExtras()));
        String stringExtra = getIntent().getStringExtra("notification_id");
        if (stringExtra == null) {
            finish();
            return;
        }
        this.f62977C = stringExtra;
        AbstractC18921a.m60820c(this, AbstractC21235e.m68295a(EnumC21234a.UI_NOTIFICATION_OPENED, stringExtra));
        EnumC21234a enumC21234a = EnumC21234a.UI_NOTIFICATION_GET_INFO;
        String str = this.f62977C;
        if (str == null) {
            str = null;
        }
        AbstractC18921a.m60820c(this, AbstractC21235e.m68296b(enumC21234a, str, new C21205f(this)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        AbstractC21214o.m68227f(this, AbstractC14829c.f43811a, this.f62978D, false, false);
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f62980F = true;
        AlertDialog alertDialog = this.f62979E;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }
}
