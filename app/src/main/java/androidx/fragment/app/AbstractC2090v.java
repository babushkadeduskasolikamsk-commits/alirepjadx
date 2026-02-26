package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.core.app.AbstractC1528b;
import androidx.core.content.ContextCompat;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.v */
/* loaded from: classes.dex */
public abstract class AbstractC2090v extends AbstractC2080r {

    /* renamed from: a */
    public final Activity f7606a;

    /* renamed from: b */
    public final Context f7607b;

    /* renamed from: c */
    public final Handler f7608c;

    /* renamed from: d */
    public final int f7609d;

    /* renamed from: e */
    public final FragmentManager f7610e;

    public AbstractC2090v(Activity activity, Context context, Handler handler, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f7606a = activity;
        this.f7607b = context;
        this.f7608c = handler;
        this.f7609d = i11;
        this.f7610e = new C2063i0();
    }

    /* renamed from: e */
    public final Activity m10109e() {
        return this.f7606a;
    }

    /* renamed from: f */
    public final Context m10110f() {
        return this.f7607b;
    }

    /* renamed from: g */
    public final FragmentManager m10111g() {
        return this.f7610e;
    }

    /* renamed from: h */
    public final Handler m10112h() {
        return this.f7608c;
    }

    /* renamed from: i */
    public abstract void mo9663i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: j */
    public abstract Object mo9664j();

    /* renamed from: k */
    public abstract LayoutInflater mo9665k();

    /* renamed from: m */
    public void m10113m(Fragment fragment, String[] permissions, int i11) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
    }

    /* renamed from: n */
    public abstract boolean mo9666n(String str);

    /* renamed from: o */
    public void m10114o(Fragment fragment, Intent intent, int i11, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (i11 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        ContextCompat.m6914r(this.f7607b, intent, bundle);
    }

    /* renamed from: p */
    public void m10115p(Fragment fragment, IntentSender intent, int i11, Intent intent2, int i12, int i13, int i14, Bundle bundle) throws IntentSender.SendIntentException {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (i11 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        Activity activity = this.f7606a;
        if (activity == null) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        AbstractC1528b.m6724B(activity, intent, i11, intent2, i12, i13, i14, bundle);
    }

    /* renamed from: q */
    public abstract void mo9667q();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC2090v(FragmentActivity activity) {
        this(activity, activity, new Handler(), 0);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
