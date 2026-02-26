package jh0;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: jh0.i */
/* loaded from: classes6.dex */
public abstract class AbstractC17520i {
    /* renamed from: a */
    public static SharedPreferences m57240a(Context context) {
        return context.getSharedPreferences("oksdkprefs", 0);
    }

    /* renamed from: b */
    public static String m57241b(Context context) {
        return m57240a(context).getString("ok_sdk_tkn", null);
    }

    /* renamed from: c */
    public static String m57242c(Context context) {
        return m57240a(context).getString("acctkn", null);
    }

    /* renamed from: d */
    public static String m57243d(Context context) {
        return m57240a(context).getString("ssk", null);
    }

    /* renamed from: e */
    public static void m57244e(Context context) {
        SharedPreferences.Editor editorEdit = m57240a(context).edit();
        editorEdit.remove("acctkn");
        editorEdit.remove("ssk");
        editorEdit.remove("ok_sdk_tkn");
        editorEdit.apply();
    }

    /* renamed from: f */
    public static void m57245f(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = m57240a(context).edit();
        editorEdit.putString("acctkn", str);
        editorEdit.putString("ssk", str2);
        editorEdit.apply();
    }
}
