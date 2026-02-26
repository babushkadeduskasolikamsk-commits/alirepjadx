package androidx.camera.core.impl;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1022d2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import p632u0.InterfaceC21967a;

/* loaded from: classes3.dex */
public class QuirkSettingsLoader implements InterfaceC21967a {

    public static class MetadataHolderService extends Service {
        private MetadataHolderService() {
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    public static C1022d2 m3956b(Context context, Bundle bundle) {
        boolean z11 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrM3957c = m3957c(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrM3957c2 = m3957c(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        AbstractC0967c1.m3806a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        AbstractC0967c1.m3806a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z11);
        AbstractC0967c1.m3806a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrM3957c));
        AbstractC0967c1.m3806a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrM3957c2));
        return new C1022d2.b().m4069d(z11).m4068c(m3959e(strArrM3957c)).m4067b(m3959e(strArrM3957c2)).m4066a();
    }

    /* renamed from: c */
    public static String[] m3957c(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i11 = bundle.getInt(str, -1);
        if (i11 == -1) {
            AbstractC0967c1.m3817l("QuirkSettingsLoader", "Resource ID not found for key: " + str);
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i11);
        } catch (Resources.NotFoundException e11) {
            AbstractC0967c1.m3818m("QuirkSettingsLoader", "Quirk class names resource not found: " + i11, e11);
            return new String[0];
        }
    }

    /* renamed from: d */
    public static Class m3958d(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(str);
            if (InterfaceC1018c2.class.isAssignableFrom(cls)) {
                return cls;
            }
            AbstractC0967c1.m3817l("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
            return null;
        } catch (ClassNotFoundException e11) {
            AbstractC0967c1.m3818m("QuirkSettingsLoader", "Class not found: " + str, e11);
            return null;
        }
    }

    /* renamed from: e */
    public static Set m3959e(String[] strArr) throws ClassNotFoundException {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            Class clsM3958d = m3958d(str);
            if (clsM3958d != null) {
                hashSet.add(clsM3958d);
            }
        }
        return hashSet;
    }

    @Override // p632u0.InterfaceC21967a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1022d2 apply(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) MetadataHolderService.class), 640).metaData;
            if (bundle != null) {
                return m3956b(context, bundle);
            }
            AbstractC0967c1.m3817l("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            AbstractC0967c1.m3806a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            return null;
        }
    }
}
