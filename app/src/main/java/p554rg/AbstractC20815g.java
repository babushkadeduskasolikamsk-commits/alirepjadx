package p554rg;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* renamed from: rg.g */
/* loaded from: classes4.dex */
public abstract class AbstractC20815g {
    /* renamed from: a */
    public static final boolean m66662a(C20809a c20809a, Uri uri) {
        Intrinsics.checkNotNullParameter(c20809a, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String host = uri.getHost();
        String str = host != null ? host : "";
        String strRemovePrefix = StringsKt.removePrefix(path, (CharSequence) "/");
        List listM66655c = c20809a.m66655c();
        if ((listM66655c instanceof Collection) && listM66655c.isEmpty()) {
            return false;
        }
        Iterator it = listM66655c.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((String) it.next(), scheme)) {
                List listM66653a = c20809a.m66653a();
                if ((listM66653a instanceof Collection) && listM66653a.isEmpty()) {
                    return false;
                }
                Iterator it2 = listM66653a.iterator();
                while (it2.hasNext()) {
                    if (((Regex) it2.next()).matches(str)) {
                        List listM66654b = c20809a.m66654b();
                        if (listM66654b.isEmpty()) {
                            return true;
                        }
                        List<Regex> list = listM66654b;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            return false;
                        }
                        for (Regex regex : list) {
                            if (regex.matches(path) || regex.matches(strRemovePrefix)) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
                return false;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final boolean m66663b(C20809a c20809a, Uri uri) {
        Intrinsics.checkNotNullParameter(c20809a, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (host == null) {
            host = "";
        }
        String path = uri.getPath();
        String str = path != null ? path : "";
        String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "/");
        List listM66655c = c20809a.m66655c();
        if (!listM66655c.isEmpty()) {
            List list = listM66655c;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual((String) it.next(), scheme)) {
                }
            }
            return false;
        }
        List listM66653a = c20809a.m66653a();
        if (!listM66653a.isEmpty()) {
            List list2 = listM66653a;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((Regex) it2.next()).matches(host)) {
                }
            }
            return false;
        }
        List listM66654b = c20809a.m66654b();
        if (listM66654b.isEmpty()) {
            return true;
        }
        List<Regex> list3 = listM66654b;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return false;
        }
        for (Regex regex : list3) {
            if (regex.matches(str) || regex.matches(strRemovePrefix)) {
                return true;
            }
        }
        return false;
    }
}
