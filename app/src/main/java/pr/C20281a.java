package pr;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: pr.a */
/* loaded from: classes4.dex */
public final class C20281a {

    /* renamed from: a */
    public static final C20281a f59651a = new C20281a();

    /* renamed from: b */
    public static final Regex f59652b = new Regex("((http[s]?|ftp)://)?");

    /* renamed from: c */
    public static final List f59653c = CollectionsKt.listOf((Object[]) new String[]{"moscow.shop.megafon.ru", "lk.platformaofd.ru"});

    /* renamed from: a */
    public static final boolean m64891a(String url) {
        String host;
        List list;
        Intrinsics.checkNotNullParameter(url, "url");
        MatchResult matchResultFind$default = Regex.find$default(f59652b, url, 0, 2, null);
        String value = matchResultFind$default != null ? matchResultFind$default.getValue() : null;
        if (value == null || value.length() == 0) {
            url = "http://" + url;
        }
        try {
            host = new URL(url).getHost();
            list = f59653c;
        } catch (MalformedURLException unused) {
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(host, (String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
