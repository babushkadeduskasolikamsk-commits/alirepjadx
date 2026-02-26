package d00;

import a00.AbstractC0017f;
import a00.AbstractC0023i;
import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.C1390g0;
import androidx.core.os.AbstractC1588f;
import java.util.Locale;
import n00.AbstractC19276j;
import p00.C20001d;
import p798yz.AbstractC23281c;

/* renamed from: d00.v */
/* loaded from: classes5.dex */
public abstract class AbstractC13933v {

    /* renamed from: a */
    public static final C1390g0 f41356a = new C1390g0();

    /* renamed from: b */
    public static Locale f41357b;

    /* renamed from: a */
    public static String m49368a(Context context, int i11) {
        Resources resources = context.getResources();
        switch (i11) {
            case 1:
                return resources.getString(AbstractC23281c.f69296f);
            case 2:
                return resources.getString(AbstractC23281c.f69302l);
            case 3:
                return resources.getString(AbstractC23281c.f69293c);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m49375h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m49375h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 22);
                sb2.append("Unexpected error code ");
                sb2.append(i11);
                Log.e("GoogleApiAvailability", sb2.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m49375h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m49375h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* renamed from: b */
    public static String m49369b(Context context, int i11) {
        String strM49375h = i11 == 6 ? m49375h(context, "common_google_play_services_resolution_required_title") : m49368a(context, i11);
        return strM49375h == null ? context.getResources().getString(AbstractC23281c.f69298h) : strM49375h;
    }

    /* renamed from: c */
    public static String m49370c(Context context, int i11) {
        Resources resources = context.getResources();
        String strM49373f = m49373f(context);
        if (i11 == 1) {
            return resources.getString(AbstractC23281c.f69295e, strM49373f);
        }
        if (i11 == 2) {
            return AbstractC19276j.m61922d(context) ? resources.getString(AbstractC23281c.f69304n) : resources.getString(AbstractC23281c.f69301k, strM49373f);
        }
        if (i11 == 3) {
            return resources.getString(AbstractC23281c.f69292b, strM49373f);
        }
        if (i11 == 5) {
            return m49374g(context, "common_google_play_services_invalid_account_text", strM49373f);
        }
        if (i11 == 7) {
            return m49374g(context, "common_google_play_services_network_error_text", strM49373f);
        }
        if (i11 == 9) {
            return resources.getString(AbstractC23281c.f69299i, strM49373f);
        }
        if (i11 == 20) {
            return m49374g(context, "common_google_play_services_restricted_profile_text", strM49373f);
        }
        switch (i11) {
            case 16:
                return m49374g(context, "common_google_play_services_api_unavailable_text", strM49373f);
            case 17:
                return m49374g(context, "common_google_play_services_sign_in_failed_text", strM49373f);
            case 18:
                return resources.getString(AbstractC23281c.f69303m, strM49373f);
            default:
                return resources.getString(AbstractC0023i.f40a, strM49373f);
        }
    }

    /* renamed from: d */
    public static String m49371d(Context context, int i11) {
        return (i11 == 6 || i11 == 19) ? m49374g(context, "common_google_play_services_resolution_required_text", m49373f(context)) : m49370c(context, i11);
    }

    /* renamed from: e */
    public static String m49372e(Context context, int i11) {
        Resources resources = context.getResources();
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? resources.getString(R.string.ok) : resources.getString(AbstractC23281c.f69291a) : resources.getString(AbstractC23281c.f69300j) : resources.getString(AbstractC23281c.f69294d);
    }

    /* renamed from: f */
    public static String m49373f(Context context) {
        String packageName = context.getPackageName();
        try {
            return C20001d.m64268a(context).m64264d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* renamed from: g */
    public static String m49374g(Context context, String str, String str2) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        String strM49375h = m49375h(context, str);
        if (strM49375h == null) {
            strM49375h = resources.getString(AbstractC0023i.f40a);
        }
        return String.format(resources.getConfiguration().locale, strM49375h, str2);
    }

    /* renamed from: h */
    public static String m49375h(Context context, String str) {
        C1390g0 c1390g0 = f41356a;
        synchronized (c1390g0) {
            try {
                Locale localeM7087d = AbstractC1588f.m7075a(context.getResources().getConfiguration()).m7087d(0);
                if (!localeM7087d.equals(f41357b)) {
                    c1390g0.clear();
                    f41357b = localeM7087d;
                }
                String str2 = (String) c1390g0.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesM40f = AbstractC0017f.m40f(context);
                if (resourcesM40f == null) {
                    return null;
                }
                int identifier = resourcesM40f.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    new StringBuilder(str.length() + 18);
                    return null;
                }
                String string = resourcesM40f.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    new StringBuilder(str.length() + 20);
                    return null;
                }
                c1390g0.put(str, string);
                return string;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
