package p055c9;

import android.content.Context;
import android.content.SharedPreferences;
import p326j9.AbstractC17470t;
import p326j9.AbstractC17472v;

/* renamed from: c9.e */
/* loaded from: classes4.dex */
public class C3634e {

    /* renamed from: a */
    public String f12482a;

    /* renamed from: b */
    public SharedPreferences f12483b;

    /* renamed from: c */
    public SharedPreferences.Editor f12484c = null;

    /* renamed from: d */
    public Context f12485d;

    public C3634e(Context context, String str, String str2, boolean z11, boolean z12) {
        this.f12483b = null;
        this.f12482a = str2;
        this.f12485d = context;
        if (context != null) {
            this.f12483b = context.getSharedPreferences(str2, 0);
        }
    }

    /* renamed from: a */
    public boolean m15810a() {
        Context context;
        SharedPreferences.Editor editor = this.f12484c;
        if (editor != null) {
            AbstractC17470t.m57090a(editor);
        }
        if (this.f12483b != null && (context = this.f12485d) != null) {
            this.f12483b = context.getSharedPreferences(this.f12482a, 0);
        }
        return true;
    }

    /* renamed from: b */
    public String m15811b(String str) {
        SharedPreferences sharedPreferences = this.f12483b;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!AbstractC17472v.m57098f(string)) {
                return string;
            }
        }
        return "";
    }

    /* renamed from: c */
    public final void m15812c() {
        SharedPreferences sharedPreferences;
        if (this.f12484c != null || (sharedPreferences = this.f12483b) == null) {
            return;
        }
        this.f12484c = sharedPreferences.edit();
    }

    /* renamed from: d */
    public void m15813d(String str, String str2) {
        m15812c();
        SharedPreferences.Editor editor = this.f12484c;
        if (editor != null) {
            editor.putString(str, str2);
        }
    }
}
