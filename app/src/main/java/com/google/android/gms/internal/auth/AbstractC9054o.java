package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.auth.o */
/* loaded from: classes5.dex */
public abstract class AbstractC9054o {

    /* renamed from: f */
    public static HashMap f28679f;

    /* renamed from: k */
    public static Object f28684k;

    /* renamed from: l */
    public static boolean f28685l;

    /* renamed from: a */
    public static final Uri f28674a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: b */
    public static final Uri f28675b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* renamed from: c */
    public static final Pattern f28676c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* renamed from: d */
    public static final Pattern f28677d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* renamed from: e */
    public static final AtomicBoolean f28678e = new AtomicBoolean();

    /* renamed from: g */
    public static final HashMap f28680g = new HashMap();

    /* renamed from: h */
    public static final HashMap f28681h = new HashMap();

    /* renamed from: i */
    public static final HashMap f28682i = new HashMap();

    /* renamed from: j */
    public static final HashMap f28683j = new HashMap();

    /* renamed from: m */
    public static final String[] f28686m = new String[0];

    /* renamed from: a */
    public static String m34466a(ContentResolver contentResolver, String str, String str2) {
        synchronized (AbstractC9054o.class) {
            try {
                if (f28679f == null) {
                    f28678e.set(false);
                    f28679f = new HashMap();
                    f28684k = new Object();
                    f28685l = false;
                    contentResolver.registerContentObserver(f28674a, true, new C9049n(null));
                } else if (f28678e.getAndSet(false)) {
                    f28679f.clear();
                    f28680g.clear();
                    f28681h.clear();
                    f28682i.clear();
                    f28683j.clear();
                    f28684k = new Object();
                    f28685l = false;
                }
                Object obj = f28684k;
                if (f28679f.containsKey(str)) {
                    String str3 = (String) f28679f.get(str);
                    if (str3 != null) {
                        str = str3;
                    }
                    return str;
                }
                int length = f28686m.length;
                Cursor cursorQuery = contentResolver.query(f28674a, null, null, new String[]{str}, null);
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (!cursorQuery.moveToFirst()) {
                        m34468c(obj, str, null);
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(1);
                    if (string != null && string.equals(null)) {
                        string = null;
                    }
                    m34468c(obj, str, string);
                    return string != null ? string : null;
                } finally {
                    cursorQuery.close();
                }
            } finally {
            }
        }
    }

    /* renamed from: c */
    public static void m34468c(Object obj, String str, String str2) {
        synchronized (AbstractC9054o.class) {
            try {
                if (obj == f28684k) {
                    f28679f.put(str, str2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
