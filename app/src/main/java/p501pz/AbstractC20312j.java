package p501pz;

import a00.AbstractC0019g;
import a00.C0013d;
import a00.ServiceConnectionC0009b;
import android.accounts.Account;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.GooglePlayServicesAvailabilityException;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.internal.auth.AbstractBinderC9011g1;
import com.google.android.gms.internal.auth.AbstractC9019h3;
import com.google.android.gms.internal.auth.AbstractC9060p0;
import com.google.android.gms.internal.auth.C9108y3;
import com.google.android.gms.internal.auth.InterfaceC9082t2;
import com.google.android.gms.internal.auth.zzbw;
import com.google.android.gms.internal.auth.zzby;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13889f;
import d00.AbstractC13910m;
import g00.C14674a;
import i10.AbstractC15274l;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* renamed from: pz.j */
/* loaded from: classes5.dex */
public abstract class AbstractC20312j {

    /* renamed from: a */
    public static final String[] f59776a = {"com.google", "com.google.work", "cn.google"};

    /* renamed from: b */
    public static final String f59777b = "androidPackageName";

    /* renamed from: c */
    public static final ComponentName f59778c = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");

    /* renamed from: d */
    public static final C14674a f59779d = AbstractC20307e.m64994a("GoogleAuthUtil");

    /* renamed from: a */
    public static void m64996a(Context context, String str) throws GoogleAuthException, IOException {
        m65003h(context, str, 0L);
    }

    /* renamed from: b */
    public static String m64997b(Context context, Account account, String str) {
        return m64998c(context, account, str, new Bundle());
    }

    /* renamed from: c */
    public static String m64998c(Context context, Account account, String str, Bundle bundle) {
        m65011p(account);
        return m65000e(context, account, str, bundle).m33837i();
    }

    /* renamed from: d */
    public static String m64999d(Context context, String str, String str2) {
        return m64997b(context, new Account(str, "com.google"), str2);
    }

    /* renamed from: e */
    public static TokenData m65000e(Context context, final Account account, final String str, Bundle bundle) throws GoogleAuthException, IOException {
        AbstractC13910m.m49334k("Calling this from your main thread can lead to deadlock");
        AbstractC13910m.m49330g(str, "Scope cannot be empty or null.");
        m65011p(account);
        m65008m(context, 8400000);
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        m65010o(context, bundle2);
        AbstractC9060p0.m34476e(context);
        if (C9108y3.m34608c() && m65012q(context)) {
            try {
                Bundle bundle3 = (Bundle) m65006k(AbstractC9019h3.m34435a(context).mo34373h(account, str, bundle2), "token retrieval");
                m65007l(bundle3);
                return m65004i(bundle3);
            } catch (ApiException e11) {
                m65009n(e11, "token retrieval");
            }
        }
        return (TokenData) m65005j(context, f59778c, new InterfaceC20311i() { // from class: pz.g
            @Override // p501pz.InterfaceC20311i
            /* renamed from: a */
            public final Object mo64995a(IBinder iBinder) {
                return AbstractC20312j.m65001f(account, str, bundle2, iBinder);
            }
        }, 0L);
    }

    /* renamed from: f */
    public static /* synthetic */ TokenData m65001f(Account account, String str, Bundle bundle, IBinder iBinder) throws IOException {
        Bundle bundleMo34453a1 = AbstractBinderC9011g1.m34423B2(iBinder).mo34453a1(account, str, bundle);
        if (bundleMo34453a1 != null) {
            return m65004i(bundleMo34453a1);
        }
        throw new IOException("Service call returned null");
    }

    /* renamed from: g */
    public static /* bridge */ /* synthetic */ Object m65002g(Object obj) throws IOException {
        m65007l(obj);
        return obj;
    }

    /* renamed from: h */
    public static void m65003h(Context context, String str, long j11) throws GoogleAuthException, IOException {
        AbstractC13910m.m49334k("Calling this from your main thread can lead to deadlock");
        m65008m(context, 8400000);
        Bundle bundle = new Bundle();
        m65010o(context, bundle);
        AbstractC9060p0.m34476e(context);
        if (C9108y3.m34608c() && m65012q(context)) {
            InterfaceC9082t2 interfaceC9082t2M34435a = AbstractC9019h3.m34435a(context);
            zzbw zzbwVar = new zzbw();
            zzbwVar.m34616i(str);
            try {
                m65006k(interfaceC9082t2M34435a.mo34372f(zzbwVar), "clear token");
                return;
            } catch (ApiException e11) {
                m65009n(e11, "clear token");
            }
        }
        m65005j(context, f59778c, new C20310h(str, bundle), 0L);
    }

    /* renamed from: i */
    public static TokenData m65004i(Bundle bundle) throws GoogleAuthException, IOException {
        TokenData tokenData;
        Parcelable.Creator<TokenData> creator = TokenData.CREATOR;
        ClassLoader classLoader = TokenData.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        }
        Bundle bundle2 = bundle.getBundle("tokenDetails");
        if (bundle2 == null) {
            tokenData = null;
        } else {
            if (classLoader != null) {
                bundle2.setClassLoader(classLoader);
            }
            tokenData = (TokenData) bundle2.getParcelable("TokenData");
        }
        if (tokenData != null) {
            return tokenData;
        }
        String string = bundle.getString("Error");
        AbstractC13910m.m49335l(string);
        Intent intent = (Intent) bundle.getParcelable("userRecoveryIntent");
        zzby zzbyVarZza = zzby.zza(string);
        if (zzby.zzb(zzbyVarZza)) {
            f59779d.m51760e("isUserRecoverableError status: ".concat(String.valueOf(zzbyVarZza)), new Object[0]);
            throw new UserRecoverableAuthException(string, intent);
        }
        if (zzby.NETWORK_ERROR.equals(zzbyVarZza) || zzby.SERVICE_UNAVAILABLE.equals(zzbyVarZza) || zzby.INTNERNAL_ERROR.equals(zzbyVarZza) || zzby.AUTH_SECURITY_ERROR.equals(zzbyVarZza) || zzby.ACCOUNT_NOT_PRESENT.equals(zzbyVarZza)) {
            throw new IOException(string);
        }
        throw new GoogleAuthException(string);
    }

    /* renamed from: j */
    public static Object m65005j(Context context, ComponentName componentName, InterfaceC20311i interfaceC20311i, long j11) throws IOException {
        ServiceConnectionC0009b serviceConnectionC0009b = new ServiceConnectionC0009b();
        AbstractC13889f abstractC13889fM49275b = AbstractC13889f.m49275b(context);
        try {
            try {
                if (!abstractC13889fM49275b.m49277a(componentName, serviceConnectionC0009b, "GoogleAuthUtil")) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    return interfaceC20311i.mo64995a(serviceConnectionC0009b.m5a());
                } catch (RemoteException | InterruptedException | TimeoutException e11) {
                    throw new IOException("Error on service connection.", e11);
                }
            } finally {
                abstractC13889fM49275b.m49278d(componentName, serviceConnectionC0009b, "GoogleAuthUtil");
            }
        } catch (SecurityException e12) {
            String.format("SecurityException while bind to auth service: %s", e12.getMessage());
            throw new IOException("SecurityException while binding to Auth service.", e12);
        }
    }

    /* renamed from: k */
    public static Object m65006k(Task task, String str) throws IOException, ApiException {
        try {
            return AbstractC15274l.m53182a(task);
        } catch (InterruptedException e11) {
            String str2 = String.format("Interrupted while waiting for the task of %s to finish.", str);
            f59779d.m51760e(str2, new Object[0]);
            throw new IOException(str2, e11);
        } catch (CancellationException e12) {
            String str3 = String.format("Canceled while waiting for the task of %s to finish.", str);
            f59779d.m51760e(str3, new Object[0]);
            throw new IOException(str3, e12);
        } catch (ExecutionException e13) {
            Throwable cause = e13.getCause();
            if (cause instanceof ApiException) {
                throw ((ApiException) cause);
            }
            String str4 = String.format("Unable to get a result for %s due to ExecutionException.", str);
            f59779d.m51760e(str4, new Object[0]);
            throw new IOException(str4, e13);
        }
    }

    /* renamed from: l */
    public static Object m65007l(Object obj) throws IOException {
        if (obj != null) {
            return obj;
        }
        f59779d.m51760e("Service call returned null.", new Object[0]);
        throw new IOException("Service unavailable.");
    }

    /* renamed from: m */
    public static void m65008m(Context context, int i11) throws GoogleAuthException {
        try {
            AbstractC0019g.m47b(context.getApplicationContext(), i11);
        } catch (GooglePlayServicesIncorrectManifestValueException | GooglePlayServicesNotAvailableException e11) {
            throw new GoogleAuthException(e11.getMessage(), e11);
        } catch (GooglePlayServicesRepairableException e12) {
            throw new GooglePlayServicesAvailabilityException(e12.getConnectionStatusCode(), e12.getMessage(), e12.getIntent());
        }
    }

    /* renamed from: n */
    public static void m65009n(ApiException apiException, String str) {
        f59779d.m51760e("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", str, Log.getStackTraceString(apiException));
    }

    /* renamed from: o */
    public static void m65010o(Context context, Bundle bundle) {
        String str = context.getApplicationInfo().packageName;
        bundle.putString("clientPackageName", str);
        String str2 = f59777b;
        if (TextUtils.isEmpty(bundle.getString(str2))) {
            bundle.putString(str2, str);
        }
        bundle.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
    }

    /* renamed from: p */
    public static void m65011p(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        if (TextUtils.isEmpty(account.name)) {
            throw new IllegalArgumentException("Account name cannot be empty!");
        }
        String[] strArr = f59776a;
        for (int i11 = 0; i11 < 3; i11++) {
            if (strArr[i11].equals(account.type)) {
                return;
            }
        }
        throw new IllegalArgumentException("Account type not supported");
    }

    /* renamed from: q */
    public static boolean m65012q(Context context) {
        if (C0013d.m8p().mo13j(context, 17895000) != 0) {
            return false;
        }
        List listM34603n = C9108y3.m34607a().m34603n();
        String str = context.getApplicationInfo().packageName;
        Iterator it = listM34603n.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return false;
            }
        }
        return true;
    }
}
