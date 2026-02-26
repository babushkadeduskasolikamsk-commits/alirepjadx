package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.utility.SetupTask;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.uc.webview.export.internal.setup.r */
/* loaded from: classes5.dex */
final class C13219r implements ValueCallback<SetupTask> {

    /* renamed from: a */
    LinkedList<Pair<String, HashMap<String, String>>> f39354a = new LinkedList<>();

    /* renamed from: b */
    final /* synthetic */ ValueCallback f39355b;

    /* renamed from: c */
    final /* synthetic */ C13216o f39356c;

    public C13219r(C13216o c13216o, ValueCallback valueCallback) {
        this.f39356c = c13216o;
        this.f39355b = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(SetupTask setupTask) {
        SetupTask setupTask2 = setupTask;
        if (setupTask2.getStat().second == null) {
            IWaStat.WaStat.stat((String) setupTask2.getStat().first);
            return;
        }
        this.f39354a.add(setupTask2.getStat());
        boolean z11 = false;
        boolean z12 = UCSetupTask.getTotalLoadedUCM() != null;
        boolean z13 = z12 && UCSetupTask.getTotalLoadedUCM().coreType == 2;
        if (z12 && UCSetupTask.getTotalLoadedUCM().coreType != 2) {
            z11 = true;
        }
        if (!((String) setupTask2.getStat().first).equals(IWaStat.SETUP_TOTAL_EXCEPTION) && !z13 && !Log.enableUCLogger()) {
            if (z11) {
                this.f39354a.clear();
                return;
            }
            return;
        }
        Iterator<Pair<String, HashMap<String, String>>> it = this.f39354a.iterator();
        while (it.hasNext()) {
            Pair<String, HashMap<String, String>> next = it.next();
            if (!"sdk_7z".equals(next.first) && !IWaStat.SETUP_TASK_VERIFY_DETAIL.equals(next.first)) {
                IWaStat.SETUP_TASK_VERIFY.equals(next.first);
            }
            ValueCallback valueCallback = this.f39355b;
            if (valueCallback == null) {
                IWaStat.WaStat.statAKV(next);
            } else {
                setupTask2.mStat = next;
                valueCallback.onReceiveValue(setupTask2);
            }
        }
        this.f39354a.clear();
    }
}
