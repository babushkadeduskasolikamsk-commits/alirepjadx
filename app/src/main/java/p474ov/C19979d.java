package p474ov;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: ov.d */
/* loaded from: classes.dex */
public final class C19979d {

    /* renamed from: a */
    public final Context f58687a;

    public C19979d(Context context) {
        this.f58687a = context;
    }

    /* renamed from: c */
    public static InterfaceC19977b m64240c(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e11) {
                m64241d(cls, e11);
            } catch (InstantiationException e12) {
                m64241d(cls, e12);
            } catch (NoSuchMethodException e13) {
                m64241d(cls, e13);
            } catch (InvocationTargetException e14) {
                m64241d(cls, e14);
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e15) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e15);
        }
    }

    /* renamed from: d */
    public static void m64241d(Class cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    /* renamed from: a */
    public final ApplicationInfo m64242a() {
        return this.f58687a.getPackageManager().getApplicationInfo(this.f58687a.getPackageName(), 128);
    }

    /* renamed from: b */
    public List m64243b() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Log.isLoggable("ManifestParser", 3);
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfoM64242a = m64242a();
            if (applicationInfoM64242a != null && applicationInfoM64242a.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Objects.toString(applicationInfoM64242a.metaData);
                }
                for (String str : applicationInfoM64242a.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfoM64242a.metaData.get(str))) {
                        m64240c(str);
                        arrayList.add(null);
                        Log.isLoggable("ManifestParser", 3);
                    }
                }
                Log.isLoggable("ManifestParser", 3);
                return arrayList;
            }
            Log.isLoggable("ManifestParser", 3);
            return arrayList;
        } catch (PackageManager.NameNotFoundException e11) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e11);
            }
            return arrayList;
        }
    }
}
