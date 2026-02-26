package com.aliexpress.aer.inappupdate;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.inappupdate.dialog.AbstractC5571k;
import com.aliexpress.aer.inappupdate.dialog.InterfaceC5570j;
import com.google.android.play.core.appupdate.InterfaceC11126b;
import kotlin.jvm.internal.Intrinsics;
import o20.InterfaceC19559a;

/* renamed from: com.aliexpress.aer.inappupdate.e */
/* loaded from: classes4.dex */
public abstract class AbstractC5572e {
    /* renamed from: b */
    public static final void m22409b(Fragment fragment, InterfaceC5570j redirect) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(redirect.mo22405b()));
            intent.setPackage(redirect.mo22404a());
            fragment.mo9525H4(intent);
        } catch (ActivityNotFoundException e11) {
            Log.e("Update", "Unable to open Play Store", e11);
        }
    }

    /* renamed from: c */
    public static final void m22410c(final Fragment fragment, AbstractC5571k.c playStoreUpdate, InterfaceC11126b appUpdateManager) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(playStoreUpdate, "playStoreUpdate");
        Intrinsics.checkNotNullParameter(appUpdateManager, "appUpdateManager");
        int iM22406c = playStoreUpdate.m22406c();
        appUpdateManager.mo40391a(playStoreUpdate.m22407d(), iM22406c, new InterfaceC19559a() { // from class: com.aliexpress.aer.inappupdate.d
            @Override // o20.InterfaceC19559a
            /* renamed from: a */
            public final void mo22357a(IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) {
                AbstractC5572e.m22411d(fragment, intentSender, i11, intent, i12, i13, i14, bundle);
            }
        }, iM22406c);
    }

    /* renamed from: d */
    public static final void m22411d(Fragment fragment, IntentSender intent, int i11, Intent intent2, int i12, int i13, int i14, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        fragment.m9533K4(intent, i11, intent2, i12, i13, i14, bundle);
    }
}
