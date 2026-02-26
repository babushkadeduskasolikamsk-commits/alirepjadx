package androidx.media.session;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.view.KeyEvent;
import androidx.core.content.ContextCompat;
import java.util.List;
import p315j$.util.Objects;

/* loaded from: classes3.dex */
public class MediaButtonReceiver extends BroadcastReceiver {

    /* renamed from: androidx.media.session.MediaButtonReceiver$a */
    public static class C2209a extends MediaBrowserCompat.C0259b {

        /* renamed from: c */
        public final Context f8014c;

        /* renamed from: d */
        public final Intent f8015d;

        /* renamed from: e */
        public final BroadcastReceiver.PendingResult f8016e;

        /* renamed from: f */
        public MediaBrowserCompat f8017f;

        public C2209a(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f8014c = context;
            this.f8015d = intent;
            this.f8016e = pendingResult;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C0259b
        /* renamed from: a */
        public void mo805a() {
            new MediaControllerCompat(this.f8014c, this.f8017f.m800c()).m855a((KeyEvent) this.f8015d.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            m10522e();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C0259b
        /* renamed from: b */
        public void mo806b() {
            m10522e();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C0259b
        /* renamed from: c */
        public void mo807c() {
            m10522e();
        }

        /* renamed from: e */
        public final void m10522e() {
            this.f8017f.m799b();
            this.f8016e.finish();
        }

        /* renamed from: f */
        public void m10523f(MediaBrowserCompat mediaBrowserCompat) {
            this.f8017f = mediaBrowserCompat;
        }
    }

    /* renamed from: a */
    public static ComponentName m10521a(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices.size() == 1) {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        if (listQueryIntentServices.isEmpty()) {
            return null;
        }
        throw new IllegalStateException("Expected 1 service that handles " + str + ", found " + listQueryIntentServices.size());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Objects.toString(intent);
            return;
        }
        ComponentName componentNameM10521a = m10521a(context, "android.intent.action.MEDIA_BUTTON");
        if (componentNameM10521a != null) {
            intent.setComponent(componentNameM10521a);
            ContextCompat.m6915s(context, intent);
            return;
        }
        ComponentName componentNameM10521a2 = m10521a(context, "android.media.browse.MediaBrowserService");
        if (componentNameM10521a2 == null) {
            throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        Context applicationContext = context.getApplicationContext();
        C2209a c2209a = new C2209a(applicationContext, intent, pendingResultGoAsync);
        MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, componentNameM10521a2, c2209a, null);
        c2209a.m10523f(mediaBrowserCompat);
        mediaBrowserCompat.m798a();
    }
}
