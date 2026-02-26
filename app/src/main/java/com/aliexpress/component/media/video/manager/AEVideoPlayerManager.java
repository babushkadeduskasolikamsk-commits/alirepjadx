package com.aliexpress.component.media.video.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AEVideoPlayerManager {

    /* renamed from: b */
    public static WeakReference f24171b;

    /* renamed from: c */
    public static boolean f24172c;

    /* renamed from: a */
    public static final AEVideoPlayerManager f24170a = new AEVideoPlayerManager();

    /* renamed from: d */
    public static final BroadcastReceiver f24173d = new BroadcastReceiver() { // from class: com.aliexpress.component.media.video.manager.AEVideoPlayerManager$mNetworkChangeMonitor$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AEVideoPlayerView aEVideoPlayerViewM29584a;
            Object systemService = context != null ? context.getSystemService("connectivity") : null;
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null || (aEVideoPlayerViewM29584a = AEVideoPlayerManager.f24170a.m29584a()) == null) {
                return;
            }
            aEVideoPlayerViewM29584a.m29528J(activeNetworkInfo);
        }
    };

    /* renamed from: e */
    public static final BroadcastReceiver f24174e = new BroadcastReceiver() { // from class: com.aliexpress.component.media.video.manager.AEVideoPlayerManager$mBatteryReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("status", 1)) : null;
            int intExtra = intent != null ? intent.getIntExtra("level", 0) : 0;
            int intExtra2 = intent != null ? intent.getIntExtra("scale", 0) : 1;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                AEVideoPlayerView aEVideoPlayerViewM29584a = AEVideoPlayerManager.f24170a.m29584a();
                if (aEVideoPlayerViewM29584a != null) {
                    aEVideoPlayerViewM29584a.m29527I(iIntValue, intExtra, intExtra2);
                }
            }
        }
    };

    /* renamed from: a */
    public final AEVideoPlayerView m29584a() {
        WeakReference weakReference = f24171b;
        if (weakReference != null) {
            return (AEVideoPlayerView) weakReference.get();
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m29585b() {
        AEVideoPlayerView aEVideoPlayerViewM29584a = m29584a();
        if (aEVideoPlayerViewM29584a == null) {
            return false;
        }
        if (aEVideoPlayerViewM29584a.mo29537e()) {
            return aEVideoPlayerViewM29584a.mo29535c();
        }
        if (aEVideoPlayerViewM29584a.mo29543l()) {
            return aEVideoPlayerViewM29584a.mo29539h();
        }
        return false;
    }

    /* renamed from: c */
    public final void m29586c() {
        AEVideoPlayerView aEVideoPlayerViewM29584a = m29584a();
        if (aEVideoPlayerViewM29584a != null) {
            aEVideoPlayerViewM29584a.mo29534a();
        }
    }

    /* renamed from: d */
    public final void m29587d(AEVideoPlayerView videoPlayer) {
        Intrinsics.checkNotNullParameter(videoPlayer, "videoPlayer");
        if (Intrinsics.areEqual(m29584a(), videoPlayer)) {
            return;
        }
        AEVideoPlayerView aEVideoPlayerViewM29584a = m29584a();
        if (aEVideoPlayerViewM29584a != null) {
            aEVideoPlayerViewM29584a.mo29534a();
        }
        f24171b = new WeakReference(videoPlayer);
        if (f24172c) {
            return;
        }
        videoPlayer.getContext().getApplicationContext().registerReceiver(f24174e, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        videoPlayer.getContext().getApplicationContext().registerReceiver(f24173d, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        f24172c = true;
    }
}
