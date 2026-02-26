package y40;

import android.content.Context;
import com.google.firebase.perf.p116v1.C12234g;
import com.google.firebase.perf.util.Constants$CounterNames;
import com.google.firebase.perf.util.Constants$TraceNames;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import w40.C22673a;

/* renamed from: y40.e */
/* loaded from: classes.dex */
public abstract class AbstractC23141e {
    /* renamed from: a */
    public static List m73290a(C12234g c12234g, Context context) {
        ArrayList arrayList = new ArrayList();
        if (c12234g.mo44068h()) {
            arrayList.add(new C23140d(c12234g.mo44069j()));
        }
        if (c12234g.mo44066d()) {
            arrayList.add(new C23139c(c12234g.mo44067e(), context));
        }
        if (c12234g.m44060X()) {
            arrayList.add(new C23137a(c12234g.m44059W()));
        }
        if (c12234g.mo44064c()) {
            arrayList.add(new C23138b(c12234g.mo44070l()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static boolean m73291b(C12234g c12234g, Context context) {
        List listM73290a = m73290a(c12234g, context);
        if (listM73290a.isEmpty()) {
            C22673a.m72213e().m72214a("No validators found for PerfMetric.");
            return false;
        }
        Iterator it = listM73290a.iterator();
        while (it.hasNext()) {
            if (!((AbstractC23141e) it.next()).mo73265c()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static void m73292d(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Attribute key must not be null or empty");
        }
        if (str2 == null || str2.length() == 0) {
            throw new IllegalArgumentException("Attribute value must not be null or empty");
        }
        if (str.length() > 40) {
            throw new IllegalArgumentException(String.format(Locale.US, "Attribute key length must not exceed %d characters", 40));
        }
        if (str2.length() > 100) {
            throw new IllegalArgumentException(String.format(Locale.US, "Attribute value length must not exceed %d characters", 100));
        }
        if (!str.matches("^(?!(firebase_|google_|ga_))[A-Za-z][A-Za-z_0-9]*")) {
            throw new IllegalArgumentException("Attribute key must start with letter, must only contain alphanumeric characters and underscore and must not start with \"firebase_\", \"google_\" and \"ga_");
        }
    }

    /* renamed from: e */
    public static String m73293e(String str) {
        if (str == null) {
            return "Metric name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Metric name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (Constants$CounterNames constants$CounterNames : Constants$CounterNames.values()) {
            if (constants$CounterNames.toString().equals(str)) {
                return null;
            }
        }
        return "Metric name must not start with '_'";
    }

    /* renamed from: f */
    public static String m73294f(String str) {
        if (str == null) {
            return "Trace name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Trace name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (Constants$TraceNames constants$TraceNames : Constants$TraceNames.values()) {
            if (constants$TraceNames.toString().equals(str)) {
                return null;
            }
        }
        if (str.startsWith("_st_")) {
            return null;
        }
        return "Trace name must not start with '_'";
    }

    /* renamed from: c */
    public abstract boolean mo73265c();
}
