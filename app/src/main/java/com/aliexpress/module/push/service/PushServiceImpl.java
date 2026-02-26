package com.aliexpress.module.push.service;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.core.app.NotificationCompat;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpresshd.NotificationDispatcherActivity;
import com.aliexpress.module.push.service.PushServiceImpl;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import p671v8.AbstractC22435a;
import p728x0.AbstractC22856b;
import us.AbstractC22277a;
import us.AbstractC22279c;

/* loaded from: classes.dex */
public class PushServiceImpl extends IPushService {

    /* renamed from: id */
    private static int f24796id = 1;
    private Random random = new Random(System.currentTimeMillis());

    /* renamed from: a */
    public static /* synthetic */ void m30259a(DialogInterface dialogInterface, int i11) {
    }

    private void jumpToSettingPage(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            toPermissionSetting(context);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPushPermissionRequestDialog$1(Context context, DialogInterface dialogInterface, int i11) {
        try {
            jumpToSettingPage(context);
        } catch (Exception unused) {
            TrackUtil.onCommitEvent("ToSettingPage", new HashMap());
        }
    }

    private boolean needCompatOreoNotification(Context context) {
        try {
            if (context.getApplicationInfo().targetSdkVersion >= 26) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return true;
                }
            }
            return false;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("DDLAccsService", e11, new Object[0]);
            return false;
        }
    }

    public static void toApplicationInfo(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    public static void toPermissionSetting(Context context) {
        if (Build.VERSION.SDK_INT <= 22) {
            toSystemConfig(context);
            return;
        }
        try {
            toApplicationInfo(context);
        } catch (Exception e11) {
            e11.printStackTrace();
            toSystemConfig(context);
        }
    }

    public static void toSystemConfig(Context context) {
        try {
            context.startActivity(new Intent("android.settings.SETTINGS"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // p548r9.AbstractC20694c
    public void init(Application application) {
    }

    @Override // com.aliexpress.module.push.service.IPushService
    public void showPushPermissionRequestDialog(final Context context) {
        new DialogInterfaceC0516c.a(context).m1523i(AbstractC22279c.f66125c).m1520f(AbstractC22277a.f66121c).m1530p(AbstractC22279c.f66127e, new DialogInterface.OnClickListener() { // from class: vs.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                PushServiceImpl.m30259a(dialogInterface, i11);
            }
        }).m1525k(AbstractC22279c.f66126d, new DialogInterface.OnClickListener() { // from class: vs.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f67120a.lambda$showPushPermissionRequestDialog$1(context, dialogInterface, i11);
            }
        }).m1518d(false).m1536v();
    }

    @Override // com.aliexpress.module.push.service.IPushService
    public void simpleCallNotification(@NonNull Context context, String str, String str2, String str3, Map<String, String> map) {
        if (context == null) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (needCompatOreoNotification(context) && Build.VERSION.SDK_INT >= 26) {
            String string = context.getString(AbstractC22279c.f66124b);
            String string2 = context.getString(AbstractC22279c.f66123a);
            NotificationChannel notificationChannelM72496a = AbstractC22856b.m72496a("ae.channel.id", string, 3);
            notificationChannelM72496a.setDescription(string2);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelM72496a);
            }
        }
        Intent intent = new Intent(context, (Class<?>) NotificationDispatcherActivity.class);
        intent.putExtra(IPushService.INTENT_KEY_DATA_TYPE, "simpleCallNotification");
        intent.setFlags(335544320);
        if (str != null) {
            intent.putExtra("url", str);
        }
        if (str2 != null) {
            intent.putExtra(ShareConstants.SHARE_TITLE, str2);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
        intent.putExtra("custom", true);
        intent.putExtra("source", "notification");
        NotificationCompat.C1519d c1519dM6647i = new NotificationCompat.C1519d(context, "ae.channel.id").m6664z(AbstractC22277a.f66119a).m6655q(BitmapFactory.decodeResource(context.getResources(), AbstractC22277a.f66120b)).m6652n(-1).m6635B(new NotificationCompat.C1517b()).m6651m(str2).m6650l(str3).m6649k(PendingIntent.getActivity(context, this.random.nextInt(1000), intent, PendingIntentFlagsKt.withImmutability(134217728))).m6645g(true).m6647i("ae.channel.id");
        if (notificationManager != null) {
            int i11 = f24796id;
            f24796id = i11 + 1;
            notificationManager.notify(i11, c1519dM6647i.m6642c());
        }
    }

    @Override // com.aliexpress.module.push.service.IPushService
    @Deprecated
    public void trackNotificationStatus() {
        AbstractC22435a.m71615a();
    }
}
