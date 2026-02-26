package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;

/* renamed from: androidx.core.app.x */
/* loaded from: classes3.dex */
public class C1550x {

    /* renamed from: a */
    public final Context f6140a;

    /* renamed from: b */
    public final Intent f6141b;

    /* renamed from: c */
    public CharSequence f6142c;

    /* renamed from: d */
    public ArrayList f6143d;

    /* renamed from: e */
    public ArrayList f6144e;

    /* renamed from: f */
    public ArrayList f6145f;

    /* renamed from: g */
    public ArrayList f6146g;

    public C1550x(Context context) {
        Activity activity;
        this.f6140a = (Context) AbstractC1614i.m7168g(context);
        Intent action = new Intent().setAction("android.intent.action.SEND");
        this.f6141b = action;
        action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
        action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
        action.addFlags(524288);
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity != null) {
            ComponentName componentName = activity.getComponentName();
            this.f6141b.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
            this.f6141b.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
        }
    }

    /* renamed from: a */
    public C1550x m6882a(Uri uri) {
        if (this.f6146g == null) {
            this.f6146g = new ArrayList();
        }
        this.f6146g.add(uri);
        return this;
    }

    /* renamed from: b */
    public final void m6883b(String str, ArrayList arrayList) {
        String[] stringArrayExtra = this.f6141b.getStringArrayExtra(str);
        int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
        String[] strArr = new String[arrayList.size() + length];
        arrayList.toArray(strArr);
        if (stringArrayExtra != null) {
            System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
        }
        this.f6141b.putExtra(str, strArr);
    }

    /* renamed from: c */
    public Intent m6884c() {
        return Intent.createChooser(m6885d(), this.f6142c);
    }

    /* renamed from: d */
    public Intent m6885d() {
        ArrayList arrayList = this.f6143d;
        if (arrayList != null) {
            m6883b("android.intent.extra.EMAIL", arrayList);
            this.f6143d = null;
        }
        ArrayList arrayList2 = this.f6144e;
        if (arrayList2 != null) {
            m6883b("android.intent.extra.CC", arrayList2);
            this.f6144e = null;
        }
        ArrayList arrayList3 = this.f6145f;
        if (arrayList3 != null) {
            m6883b("android.intent.extra.BCC", arrayList3);
            this.f6145f = null;
        }
        ArrayList arrayList4 = this.f6146g;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            this.f6141b.setAction("android.intent.action.SEND");
            ArrayList arrayList5 = this.f6146g;
            if (arrayList5 == null || arrayList5.isEmpty()) {
                this.f6141b.removeExtra("android.intent.extra.STREAM");
                AbstractC1549w.m6881b(this.f6141b);
            } else {
                this.f6141b.putExtra("android.intent.extra.STREAM", (Parcelable) this.f6146g.get(0));
                AbstractC1549w.m6880a(this.f6141b, this.f6146g);
            }
        } else {
            this.f6141b.setAction("android.intent.action.SEND_MULTIPLE");
            this.f6141b.putParcelableArrayListExtra("android.intent.extra.STREAM", this.f6146g);
            AbstractC1549w.m6880a(this.f6141b, this.f6146g);
        }
        return this.f6141b;
    }

    /* renamed from: e */
    public C1550x m6886e(CharSequence charSequence) {
        this.f6142c = charSequence;
        return this;
    }

    /* renamed from: f */
    public C1550x m6887f(CharSequence charSequence) {
        this.f6141b.putExtra("android.intent.extra.TEXT", charSequence);
        return this;
    }

    /* renamed from: g */
    public C1550x m6888g(String str) {
        this.f6141b.setType(str);
        return this;
    }

    /* renamed from: h */
    public void m6889h() {
        this.f6140a.startActivity(m6884c());
    }
}
