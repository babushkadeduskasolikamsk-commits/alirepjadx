package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.core.util.AbstractC1614i;
import androidx.emoji2.text.EmojiCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p767y2.C23109c;

/* renamed from: androidx.emoji2.text.c */
/* loaded from: classes.dex */
public abstract class AbstractC1966c {

    /* renamed from: androidx.emoji2.text.c$a */
    public static class a {

        /* renamed from: a */
        public final b f7014a;

        public a(b bVar) {
            this.f7014a = bVar == null ? m9229e() : bVar;
        }

        /* renamed from: e */
        public static b m9229e() {
            return Build.VERSION.SDK_INT >= 28 ? new d() : new c();
        }

        /* renamed from: a */
        public final EmojiCompat.AbstractC1952c m9230a(Context context, C23109c c23109c) {
            if (c23109c == null) {
                return null;
            }
            return new C1975i(context, c23109c);
        }

        /* renamed from: b */
        public final List m9231b(Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        /* renamed from: c */
        public EmojiCompat.AbstractC1952c m9232c(Context context) {
            return m9230a(context, m9236h(context));
        }

        /* renamed from: d */
        public final C23109c m9233d(ProviderInfo providerInfo, PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new C23109c(str, str2, "emojicompat-emoji-font", m9231b(this.f7014a.mo9238b(packageManager, str2)));
        }

        /* renamed from: f */
        public final boolean m9234f(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        /* renamed from: g */
        public final ProviderInfo m9235g(PackageManager packageManager) {
            Iterator it = this.f7014a.mo9239c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfoMo9237a = this.f7014a.mo9237a((ResolveInfo) it.next());
                if (m9234f(providerInfoMo9237a)) {
                    return providerInfoMo9237a;
                }
            }
            return null;
        }

        /* renamed from: h */
        public C23109c m9236h(Context context) {
            PackageManager packageManager = context.getPackageManager();
            AbstractC1614i.m7169h(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoM9235g = m9235g(packageManager);
            if (providerInfoM9235g == null) {
                return null;
            }
            try {
                return m9233d(providerInfoM9235g, packageManager);
            } catch (PackageManager.NameNotFoundException e11) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e11);
                return null;
            }
        }
    }

    /* renamed from: androidx.emoji2.text.c$b */
    public static class b {
        /* renamed from: a */
        public abstract ProviderInfo mo9237a(ResolveInfo resolveInfo);

        /* renamed from: b */
        public Signature[] mo9238b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        /* renamed from: c */
        public abstract List mo9239c(PackageManager packageManager, Intent intent, int i11);
    }

    /* renamed from: androidx.emoji2.text.c$c */
    public static class c extends b {
        @Override // androidx.emoji2.text.AbstractC1966c.b
        /* renamed from: a */
        public ProviderInfo mo9237a(ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.AbstractC1966c.b
        /* renamed from: c */
        public List mo9239c(PackageManager packageManager, Intent intent, int i11) {
            return packageManager.queryIntentContentProviders(intent, i11);
        }
    }

    /* renamed from: androidx.emoji2.text.c$d */
    public static class d extends c {
        @Override // androidx.emoji2.text.AbstractC1966c.b
        /* renamed from: b */
        public Signature[] mo9238b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* renamed from: a */
    public static C1975i m9228a(Context context) {
        return (C1975i) new a(null).m9232c(context);
    }
}
