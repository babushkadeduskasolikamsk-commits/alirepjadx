package nc;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: nc.e */
/* loaded from: classes4.dex */
public class C19426e {

    /* renamed from: a */
    public ConcurrentHashMap f57036a = new ConcurrentHashMap();

    /* renamed from: b */
    public List f57037b = new ArrayList();

    /* renamed from: c */
    public final Object f57038c = new Object();

    /* renamed from: d */
    public final Object f57039d = new Object();

    /* renamed from: e */
    public final String f57040e = "<PATH-EMPTY>";

    /* renamed from: a */
    public final boolean m62309a(String str) {
        return TextUtils.indexOf(str, "UTABTEST-ANY") != -1;
    }

    /* renamed from: b */
    public boolean m62310b(Uri uri, Uri uri2) {
        if (uri == uri2) {
            return true;
        }
        if (uri == null || uri2 == null || !m62311c(uri, uri2)) {
            return false;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null || queryParameterNames.isEmpty()) {
            return true;
        }
        if (!uri2.getQueryParameterNames().containsAll(queryParameterNames)) {
            return false;
        }
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (!TextUtils.isEmpty(queryParameter) && !TextUtils.equals(queryParameter, uri2.getQueryParameter(str))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public boolean m62311c(Uri uri, Uri uri2) {
        String strM62313e = m62313e(uri, "");
        String strM62313e2 = m62313e(uri2, "");
        if (!m62309a(strM62313e)) {
            return TextUtils.equals(strM62313e, strM62313e2);
        }
        String[] strArrSplit = TextUtils.split(strM62313e, "/");
        String[] strArrSplit2 = TextUtils.split(strM62313e2, "/");
        if (strArrSplit == null) {
            return false;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i11 < strArrSplit.length && i13 < 50; i13++) {
            String str = strArrSplit[i11];
            String str2 = (strArrSplit2 == null || i12 >= strArrSplit2.length) ? null : strArrSplit2[i12];
            boolean zEquals = TextUtils.equals(str, "UTABTEST-ANY");
            if (str2 == null) {
                if (!zEquals) {
                    if (TextUtils.isEmpty(str) && i11 == strArrSplit.length - 1) {
                        return true;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        return false;
                    }
                } else if (i11 == strArrSplit.length - 1) {
                    return true;
                }
                i11++;
            } else {
                if (zEquals) {
                    int i14 = i11 + 1;
                    String str3 = i14 < strArrSplit.length ? strArrSplit[i14] : null;
                    if (str3 != null && TextUtils.equals(str3, str2)) {
                        i11 += 2;
                    }
                } else {
                    if (!TextUtils.equals(str, str2)) {
                        return false;
                    }
                    i11++;
                }
                i12++;
            }
        }
        if (i12 >= strArrSplit2.length - 1) {
            return true;
        }
        while (i12 < strArrSplit2.length) {
            if (!TextUtils.isEmpty(strArrSplit2[i12])) {
                return false;
            }
            i12++;
        }
        return true;
    }

    /* renamed from: d */
    public List m62312d(Uri uri) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        synchronized (this.f57038c) {
            try {
                for (ExperimentGroup experimentGroup : this.f57037b) {
                    if (m62310b(experimentGroup.getUri(), uri)) {
                        arrayList2.add(experimentGroup);
                    }
                }
            } finally {
            }
        }
        if (arrayList2.size() > 0) {
            for (ExperimentGroup experimentGroup2 : this.f57037b) {
                if (experimentGroup2.getIgnoreUris() != null && !experimentGroup2.getIgnoreUris().isEmpty()) {
                    Iterator<Uri> it = experimentGroup2.getIgnoreUris().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            arrayList.add(experimentGroup2);
                            break;
                        }
                        if (m62310b(it.next(), uri)) {
                            break;
                        }
                    }
                } else {
                    arrayList.add(experimentGroup2);
                }
            }
        }
        List<ExperimentGroup> list = (List) this.f57036a.get(m62313e(uri, "<PATH-EMPTY>"));
        if (list == null || list.isEmpty()) {
            return arrayList;
        }
        synchronized (list) {
            try {
                for (ExperimentGroup experimentGroup3 : list) {
                    if (experimentGroup3.getIgnoreUris() != null && !experimentGroup3.getIgnoreUris().isEmpty()) {
                        Iterator<Uri> it2 = experimentGroup3.getIgnoreUris().iterator();
                        while (it2.hasNext()) {
                            if (m62310b(it2.next(), uri)) {
                                break;
                            }
                        }
                    }
                    if (m62310b(experimentGroup3.getUri(), uri)) {
                        arrayList.add(experimentGroup3);
                    }
                }
            } finally {
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final String m62313e(Uri uri, String str) {
        String path = uri.getPath();
        return TextUtils.isEmpty(path) ? str : path;
    }

    /* renamed from: f */
    public void m62314f(Uri uri, ExperimentGroup experimentGroup) {
        String strM62313e = m62313e(uri, "<PATH-EMPTY>");
        if (m62309a(strM62313e)) {
            synchronized (this.f57038c) {
                this.f57037b.add(experimentGroup);
            }
            return;
        }
        List arrayList = (List) this.f57036a.get(strM62313e);
        if (arrayList == null) {
            synchronized (this.f57039d) {
                if (arrayList == null) {
                    try {
                        arrayList = new ArrayList();
                        this.f57036a.put(strM62313e, arrayList);
                    } finally {
                    }
                }
            }
        }
        synchronized (arrayList) {
            arrayList.add(experimentGroup);
        }
    }

    /* renamed from: g */
    public ExperimentGroup m62315g(ExperimentGroup experimentGroup) {
        synchronized (this.f57038c) {
            try {
                Iterator it = this.f57037b.iterator();
                while (it.hasNext()) {
                    ExperimentGroup experimentGroup2 = (ExperimentGroup) it.next();
                    if (experimentGroup2.getId() == experimentGroup.getId()) {
                        it.remove();
                        return experimentGroup2;
                    }
                }
                for (List list : this.f57036a.values()) {
                    if (list != null) {
                        synchronized (this.f57039d) {
                            try {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    ExperimentGroup experimentGroup3 = (ExperimentGroup) it2.next();
                                    if (experimentGroup3.getId() == experimentGroup.getId()) {
                                        it2.remove();
                                        return experimentGroup3;
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                }
                return null;
            } finally {
            }
        }
    }
}
