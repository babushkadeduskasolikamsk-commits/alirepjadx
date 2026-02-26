package p339jq;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import gq.AbstractC14945d;
import kotlin.jvm.internal.Intrinsics;
import p503q0.C20334d;

/* renamed from: jq.a */
/* loaded from: classes4.dex */
public abstract class AbstractC17532a {
    /* renamed from: a */
    public static final AppCompatActivity m57275a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (!(context instanceof C20334d)) {
            return null;
        }
        Context baseContext = ((C20334d) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return m57275a(baseContext);
    }

    /* renamed from: b */
    public static final void m57276b(Context context) {
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatActivity appCompatActivityM57275a = m57275a(context);
        ActionBar actionBarM1334T1 = appCompatActivityM57275a != null ? appCompatActivityM57275a.m1334T1() : null;
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1285k();
        }
        Activity activityM57277c = m57277c(context);
        if (activityM57277c == null || (window = activityM57277c.getWindow()) == null) {
            return;
        }
        window.setFlags(1024, 1024);
    }

    /* renamed from: c */
    public static final Activity m57277c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return m57277c(baseContext);
    }

    /* renamed from: d */
    public static final void m57278d(Context context) {
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatActivity appCompatActivityM57275a = m57275a(context);
        ActionBar actionBarM1334T1 = appCompatActivityM57275a != null ? appCompatActivityM57275a.m1334T1() : null;
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1278B();
        }
        Activity activityM57277c = m57277c(context);
        if (activityM57277c == null || (window = activityM57277c.getWindow()) == null) {
            return;
        }
        window.clearFlags(1024);
    }

    /* renamed from: e */
    public static final void m57279e(Context context, MaterialDialog.AbstractC4418e callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MaterialDialog materialDialogM18505b = new MaterialDialog.C4417d(context).m18525v(context.getString(AbstractC14945d.f44181c)).m18520q(context.getString(R.string.cancel)).m18522s(context.getString(AbstractC14945d.f44182d)).m18506c(callback).m18505b();
        materialDialogM18505b.setCanceledOnTouchOutside(true);
        materialDialogM18505b.show();
    }
}
