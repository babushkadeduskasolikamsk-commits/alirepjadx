package cz;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cz.i */
/* loaded from: classes.dex */
public class C13863i implements InterfaceC13858d {

    /* renamed from: a */
    public final a f41207a;

    /* renamed from: b */
    public final C13861g f41208b;

    /* renamed from: c */
    public final Map f41209c;

    /* renamed from: cz.i$a */
    public static class a {

        /* renamed from: a */
        public final Context f41210a;

        /* renamed from: b */
        public Map f41211b = null;

        public a(Context context) {
            this.f41210a = context;
        }

        /* renamed from: d */
        public static Bundle m49165d(Context context) {
            ServiceInfo serviceInfo;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) {
                    return null;
                }
                return serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        /* renamed from: a */
        public final Map m49166a(Context context) {
            Bundle bundleM49165d = m49165d(context);
            if (bundleM49165d == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleM49165d.keySet()) {
                Object obj = bundleM49165d.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        /* renamed from: b */
        public InterfaceC13857c m49167b(String str) {
            String str2 = (String) m49168c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (InterfaceC13857c) Class.forName(str2).asSubclass(InterfaceC13857c.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException unused) {
                String.format("Class %s is not found.", str2);
                return null;
            } catch (IllegalAccessException unused2) {
                String.format("Could not instantiate %s.", str2);
                return null;
            } catch (InstantiationException unused3) {
                String.format("Could not instantiate %s.", str2);
                return null;
            } catch (NoSuchMethodException unused4) {
                String.format("Could not instantiate %s", str2);
                return null;
            } catch (InvocationTargetException unused5) {
                String.format("Could not instantiate %s", str2);
                return null;
            }
        }

        /* renamed from: c */
        public final Map m49168c() {
            if (this.f41211b == null) {
                this.f41211b = m49166a(this.f41210a);
            }
            return this.f41211b;
        }
    }

    public C13863i(Context context, C13861g c13861g) {
        this(new a(context), c13861g);
    }

    @Override // cz.InterfaceC13858d
    public synchronized InterfaceC13865k get(String str) {
        if (this.f41209c.containsKey(str)) {
            return (InterfaceC13865k) this.f41209c.get(str);
        }
        InterfaceC13857c interfaceC13857cM49167b = this.f41207a.m49167b(str);
        if (interfaceC13857cM49167b == null) {
            return null;
        }
        InterfaceC13865k interfaceC13865kCreate = interfaceC13857cM49167b.create(this.f41208b.m49161a(str));
        this.f41209c.put(str, interfaceC13865kCreate);
        return interfaceC13865kCreate;
    }

    public C13863i(a aVar, C13861g c13861g) {
        this.f41209c = new HashMap();
        this.f41207a = aVar;
        this.f41208b = c13861g;
    }
}
