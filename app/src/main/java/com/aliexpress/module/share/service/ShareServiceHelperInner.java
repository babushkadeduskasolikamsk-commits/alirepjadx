package com.aliexpress.module.share.service;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.view.ComponentActivity;
import androidx.view.result.ActivityResult;
import androidx.view.result.InterfaceC0464a;
import bt.AbstractC3452d;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.p086ui.AEShareV2Activity;
import com.aliexpress.module.share.service.pojo.AerSystemSharingAnalyticsInfo;
import com.aliexpress.module.share.service.pojo.ShareParamsExternal;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.MediaContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.pojo.message.VideoContent;
import com.aliexpress.module.share.service.systemSharing.SharingTargetBroadcastReceiver;
import com.aliexpress.module.share.service.systemSharing.clipboard.ClipboardChangedListener;
import com.aliexpress.module.share.service.systemSharing.clipboard.ClipboardSharingAnalyticsHelper;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import et.C14293c;
import ht.AbstractC15200a;
import ht.AbstractC15201b;
import ht.AbstractC15203d;
import ht.AbstractC15205f;
import ht.AbstractC15206g;
import io.appmetrica.analytics.impl.C16177c9;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kr.AbstractC18764d;
import mt.C19207a;
import mt.C19208b;
import mt.C19209c;
import p140ct.C13837d;
import p342jt.AbstractC17538b;
import p350k0.C17625h;
import p373kt.AbstractC18774e;
import p373kt.AsyncTaskC18775f;
import pd0.AbstractC20156e;

/* loaded from: classes4.dex */
public class ShareServiceHelperInner {
    private static final String SHARING_ACTIVITY_RESULT_KEY = "sharing_activity_result";

    /* renamed from: b */
    public static /* synthetic */ void m30332b(ComponentActivity componentActivity, ActivityResult activityResult) {
        if (activityResult.m1225b() != -1) {
            ClipboardSharingAnalyticsHelper.removeListener(componentActivity);
        }
    }

    public static void buildIntentAndShare(ComponentActivity componentActivity, ShareMessage shareMessage, MediaContent mediaContent, ShareContext shareContext, IShareCallback iShareCallback) {
        if (AbstractC15203d.m53030b(componentActivity, shareMessage, iShareCallback)) {
            return;
        }
        if (mediaContent == null) {
            AbstractC15205f.m53033a(componentActivity, shareMessage, shareContext, iShareCallback);
            return;
        }
        if (mediaContent instanceof LinkContent) {
            AbstractC15201b.m53027a(componentActivity, shareMessage, shareContext, iShareCallback);
            return;
        }
        if (mediaContent instanceof ImageContent) {
            AbstractC15200a.m53025a(componentActivity, shareMessage, shareContext, iShareCallback);
        } else if (mediaContent instanceof VideoContent) {
            AbstractC15206g.m53034a(componentActivity, shareMessage, shareContext, iShareCallback);
        } else if (iShareCallback != null) {
            iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
        }
    }

    public static void share(ComponentActivity componentActivity, ShareParamsExternal shareParamsExternal, IShareCallback iShareCallback, boolean z11) {
        ComponentActivity componentActivity2;
        IShareCallback iShareCallback2;
        if (AbstractC15203d.m53029a(componentActivity, shareParamsExternal, iShareCallback)) {
            return;
        }
        ShareMessage shareMessageM60410e = AbstractC18774e.m60410e(shareParamsExternal, z11);
        List<IShareUnit> listMo50438b = new C14293c().m50439a(C7940a.f24493a.mo29931b().getCountry().getIsoCode()).mo50438b(componentActivity);
        ShareContext shareContext = new ShareContext();
        if (!TextUtils.isEmpty(shareMessageM60410e.getBizType()) && !TextUtils.isEmpty(shareMessageM60410e.getSpreadType())) {
            shareMessageM60410e.isBizShare = true;
        }
        if (!shareParamsExternal.shouldUseSystemSharing.booleanValue() || Build.VERSION.SDK_INT < 22) {
            startShareIntent(componentActivity, listMo50438b, shareMessageM60410e, shareContext, iShareCallback);
            return;
        }
        shareContext.setShouldUseSystemSharing(true);
        shareContext.setBlockScreenWhileSharing(shareParamsExternal.blockScreenWhileSharing.booleanValue());
        shareContext.setSharingAnalyticsInfo(shareParamsExternal.systemSharingAnalyticsInfo);
        for (IShareUnit iShareUnit : listMo50438b) {
            if (iShareUnit instanceof C13837d) {
                componentActivity2 = componentActivity;
                iShareCallback2 = iShareCallback;
                AbstractC17538b.m57283a(componentActivity2, (C13837d) iShareUnit, iShareUnit.getUnitInfo(), shareContext, iShareCallback2, shareMessageM60410e);
            } else {
                componentActivity2 = componentActivity;
                iShareCallback2 = iShareCallback;
            }
            componentActivity = componentActivity2;
            iShareCallback = iShareCallback2;
        }
    }

    public static void shareScreenShot(ComponentActivity componentActivity, C19207a c19207a) throws IOException {
        try {
            View decorView = componentActivity.getWindow().getDecorView();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.ARGB_8888);
            decorView.draw(new Canvas(bitmapCreateBitmap));
            if (bitmapCreateBitmap == null || !AbstractC8182a.m30847z()) {
                return;
            }
            String str = new SimpleDateFormat("yyyyMMDDhhmmss").format(Calendar.getInstance().getTime()) + ".jpg";
            File externalCacheDir = AbstractC8160a.m30717b().getExternalCacheDir();
            if (!externalCacheDir.exists()) {
                externalCacheDir.mkdirs();
            }
            File file = new File(externalCacheDir + File.separator + str);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 88, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            bitmapCreateBitmap.recycle();
            HashMap map = new HashMap();
            map.put(AbstractC18764d.m60387d(componentActivity), file);
            new AsyncTaskC18775f(componentActivity, map, c19207a).fireOnParallel();
        } catch (Exception e11) {
            AbstractC8190i.m30865c(ShareLog.TAG, "shareScreenShot exception: " + e11.getMessage(), new Object[0]);
        }
    }

    private static void shareScreenWithAnalytics(final ComponentActivity componentActivity, Intent intent, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback, Boolean bool) {
        if (Build.VERSION.SDK_INT < 22) {
            startShareIntent(componentActivity, AbstractC3452d.m15345b(componentActivity, intent, bool.booleanValue()), shareMessage, shareContext, iShareCallback);
            return;
        }
        AerSystemSharingAnalyticsInfo sharingAnalyticsInfo = shareContext.getSharingAnalyticsInfo();
        Intent intent2 = new Intent(componentActivity, (Class<?>) SharingTargetBroadcastReceiver.class);
        intent2.putExtra(AerSystemSharingAnalyticsInfo.LOCAL_TRACK_PARAMS_KEY, (Serializable) sharingAnalyticsInfo.getLTParameters());
        intent2.putExtra(AerSystemSharingAnalyticsInfo.USER_TRACK_PARAMS_KEY, (Serializable) sharingAnalyticsInfo.getUTParameters());
        PendingIntent broadcast = PendingIntent.getBroadcast(componentActivity, shareContext.requestCode, intent2, 167772160);
        ClipboardSharingAnalyticsHelper.addClipboardChangesListener(componentActivity, new ClipboardChangedListener(sharingAnalyticsInfo, new Runnable() { // from class: com.aliexpress.module.share.service.a
            @Override // java.lang.Runnable
            public final void run() {
                ClipboardSharingAnalyticsHelper.removeListener(componentActivity);
            }
        }));
        AbstractC20156e.m64602d(componentActivity, SHARING_ACTIVITY_RESULT_KEY, new C17625h(), new InterfaceC0464a() { // from class: com.aliexpress.module.share.service.b
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                ShareServiceHelperInner.m30332b(componentActivity, (ActivityResult) obj);
            }
        }).m1256a(Intent.createChooser(intent, null, broadcast.getIntentSender()));
    }

    public static void startShareIntent(ComponentActivity componentActivity, Intent intent, boolean z11, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        if (shareContext.shouldUseSystemSharing() && shareContext.getSharingAnalyticsInfo() != null) {
            shareScreenWithAnalytics(componentActivity, intent, shareMessage, shareContext, iShareCallback, Boolean.valueOf(z11));
        } else if (Build.VERSION.SDK_INT >= 29) {
            startSystemShare(componentActivity, intent, shareMessage, shareContext, iShareCallback);
        } else {
            startShareIntent(componentActivity, AbstractC3452d.m15345b(componentActivity, intent, z11), shareMessage, shareContext, iShareCallback);
        }
    }

    @TargetApi(C16177c9.f47434K)
    public static void startSystemShare(Activity activity, Intent intent, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        if (AbstractC15203d.m53030b(activity, shareMessage, iShareCallback)) {
            return;
        }
        activity.startActivity(Intent.createChooser(intent, null));
    }

    public static void startShareIntent(Activity activity, List<IShareUnit> list, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        int i11;
        if (AbstractC15203d.m53031c(activity, shareMessage, list, iShareCallback)) {
            return;
        }
        List listM15346c = AbstractC3452d.m15346c(activity, list);
        if (listM15346c.isEmpty()) {
            AbstractC8190i.m30863a(ShareLog.TAG, "share channel is empty, fail", new Object[0]);
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
                return;
            }
            return;
        }
        C19208b c19208b = new C19208b();
        c19208b.f56029a = listM15346c;
        c19208b.f56030b = shareMessage;
        c19208b.f56031c = shareContext;
        c19208b.f56032d = iShareCallback;
        String string = UUID.randomUUID().toString();
        C19209c.m61537b().m61539c(string, c19208b);
        Intent intent = new Intent(activity, (Class<?>) AEShareV2Activity.class);
        intent.putExtra("ae.share.params", string);
        if (shareContext != null && (i11 = shareContext.requestCode) > 0) {
            activity.startActivityForResult(intent, i11);
        } else {
            activity.startActivity(intent);
        }
    }
}
