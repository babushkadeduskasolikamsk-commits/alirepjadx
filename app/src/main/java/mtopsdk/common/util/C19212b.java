package mtopsdk.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import mtopsdk.common.util.TBSdkLog;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.common.util.b */
/* loaded from: classes3.dex */
public class C19212b {

    /* renamed from: a */
    public static volatile C19212b f56049a;

    /* renamed from: b */
    public static C19212b m61565b() {
        if (f56049a == null) {
            synchronized (C19212b.class) {
                try {
                    if (f56049a == null) {
                        f56049a = new C19212b();
                    }
                } finally {
                }
            }
        }
        return f56049a;
    }

    /* renamed from: a */
    public String m61566a(Context context, String str, String str2, String str3) {
        if (context != null && !AbstractC23171c.m73456c(str) && !AbstractC23171c.m73456c(str3)) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
                if (!AbstractC23171c.m73458e(str2)) {
                    return sharedPreferences.getString(str3, null);
                }
                return sharedPreferences.getString(str2 + str3, null);
            } catch (Exception unused) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                    TBSdkLog.m61559q("mtopsdk.ConfigStoreManager", "[getConfigItem] getConfigItem error,store=" + str + ",keyprefix=" + str2 + ",key=" + str3);
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public boolean m61567c(Context context, String str, String str2, String str3, String str4) {
        if (context != null && !AbstractC23171c.m73456c(str) && !AbstractC23171c.m73456c(str3)) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
                if (AbstractC23171c.m73458e(str2)) {
                    editorEdit.putString(str2 + str3, str4);
                } else {
                    editorEdit.putString(str3, str4);
                }
                editorEdit.apply();
                return true;
            } catch (Exception unused) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                    TBSdkLog.m61559q("mtopsdk.ConfigStoreManager", "[saveConfigItem] saveConfigItem error,store=" + str + ",keyprefix=" + str2 + ",key=" + str3);
                }
            }
        }
        return false;
    }
}
