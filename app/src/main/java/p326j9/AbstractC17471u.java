package p326j9;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: j9.u */
/* loaded from: classes.dex */
public abstract class AbstractC17471u {
    /* renamed from: a */
    public static String m57091a(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ut_setting", 4)) == null) {
            return null;
        }
        return sharedPreferences.getString(str, null);
    }

    /* renamed from: b */
    public static void m57092b(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ut_setting", 4)) == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
