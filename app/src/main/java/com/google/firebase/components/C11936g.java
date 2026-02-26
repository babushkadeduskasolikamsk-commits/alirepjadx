package com.google.firebase.components;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k40.InterfaceC17676b;
import p315j$.util.Objects;

/* renamed from: com.google.firebase.components.g */
/* loaded from: classes.dex */
public final class C11936g {

    /* renamed from: a */
    public final Object f36081a;

    /* renamed from: b */
    public final c f36082b;

    /* renamed from: com.google.firebase.components.g$b */
    public static class b implements c {

        /* renamed from: a */
        public final Class f36083a;

        /* renamed from: b */
        public final Bundle m43007b(Context context) throws PackageManager.NameNotFoundException {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) this.f36083a), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Objects.toString(this.f36083a);
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        @Override // com.google.firebase.components.C11936g.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List mo43006a(Context context) throws PackageManager.NameNotFoundException {
            Bundle bundleM43007b = m43007b(context);
            if (bundleM43007b == null) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleM43007b.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleM43007b.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        public b(Class cls) {
            this.f36083a = cls;
        }
    }

    /* renamed from: com.google.firebase.components.g$c */
    public interface c {
        /* renamed from: a */
        List mo43006a(Object obj);
    }

    public C11936g(Object obj, c cVar) {
        this.f36081a = obj;
        this.f36082b = cVar;
    }

    /* renamed from: c */
    public static C11936g m43003c(Context context, Class cls) {
        return new C11936g(context, new b(cls));
    }

    /* renamed from: d */
    public static ComponentRegistrar m43004d(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            String.format("Class %s is not an found.", str);
            return null;
        } catch (IllegalAccessException e11) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e11);
        } catch (InstantiationException e12) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e12);
        } catch (NoSuchMethodException e13) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e13);
        } catch (InvocationTargetException e14) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e14);
        }
    }

    /* renamed from: b */
    public List m43005b() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f36082b.mo43006a(this.f36081a)) {
            arrayList.add(new InterfaceC17676b() { // from class: com.google.firebase.components.f
                @Override // k40.InterfaceC17676b
                public final Object get() {
                    return C11936g.m43004d(str);
                }
            });
        }
        return arrayList;
    }
}
