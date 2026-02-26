package i40;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p315j$.time.ZoneOffset;
import p315j$.time.format.DateTimeFormatter;
import p315j$.util.DateRetargetClass;

/* renamed from: i40.i */
/* loaded from: classes.dex */
public class C15314i {

    /* renamed from: a */
    public final SharedPreferences f45308a;

    public C15314i(Context context, String str) {
        this.f45308a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    /* renamed from: a */
    public final synchronized void m53277a() {
        try {
            long j11 = this.f45308a.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f45308a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f45308a.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f45308a.edit().putStringSet(key, hashSet).putLong("fire-count", j11 - 1).commit();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public synchronized void m53278b() {
        try {
            SharedPreferences.Editor editorEdit = this.f45308a.edit();
            int i11 = 0;
            for (Map.Entry<String, ?> entry : this.f45308a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strM53280d = m53280d(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strM53280d)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strM53280d);
                        i11++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i11 == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i11);
            }
            editorEdit.commit();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public synchronized List m53279c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f45308a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(m53280d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(AbstractC15315j.m53290a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            m53288l(System.currentTimeMillis());
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* renamed from: d */
    public final synchronized String m53280d(long j11) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j11)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j11));
    }

    /* renamed from: e */
    public final synchronized String m53281e(String str) {
        for (Map.Entry<String, ?> entry : this.f45308a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public synchronized boolean m53282f(long j11, long j12) {
        return m53280d(j11).equals(m53280d(j12));
    }

    /* renamed from: g */
    public synchronized void m53283g() {
        String strM53280d = m53280d(System.currentTimeMillis());
        this.f45308a.edit().putString("last-used-date", strM53280d).commit();
        m53284h(strM53280d);
    }

    /* renamed from: h */
    public final synchronized void m53284h(String str) {
        try {
            String strM53281e = m53281e(str);
            if (strM53281e == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f45308a.getStringSet(strM53281e, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f45308a.edit().remove(strM53281e).commit();
            } else {
                this.f45308a.edit().putStringSet(strM53281e, hashSet).commit();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: i */
    public synchronized boolean m53285i(long j11) {
        return m53286j("fire-global", j11);
    }

    /* renamed from: j */
    public synchronized boolean m53286j(String str, long j11) {
        if (!this.f45308a.contains(str)) {
            this.f45308a.edit().putLong(str, j11).commit();
            return true;
        }
        if (m53282f(this.f45308a.getLong(str, -1L), j11)) {
            return false;
        }
        this.f45308a.edit().putLong(str, j11).commit();
        return true;
    }

    /* renamed from: k */
    public synchronized void m53287k(long j11, String str) {
        String strM53280d = m53280d(j11);
        if (this.f45308a.getString("last-used-date", "").equals(strM53280d)) {
            String strM53281e = m53281e(strM53280d);
            if (strM53281e == null) {
                return;
            }
            if (strM53281e.equals(str)) {
                return;
            }
            m53289m(str, strM53280d);
            return;
        }
        long j12 = this.f45308a.getLong("fire-count", 0L);
        if (j12 + 1 == 30) {
            m53277a();
            j12 = this.f45308a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f45308a.getStringSet(str, new HashSet()));
        hashSet.add(strM53280d);
        this.f45308a.edit().putStringSet(str, hashSet).putLong("fire-count", j12 + 1).putString("last-used-date", strM53280d).commit();
    }

    /* renamed from: l */
    public synchronized void m53288l(long j11) {
        this.f45308a.edit().putLong("fire-global", j11).commit();
    }

    /* renamed from: m */
    public final synchronized void m53289m(String str, String str2) {
        m53284h(str2);
        HashSet hashSet = new HashSet(this.f45308a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f45308a.edit().putStringSet(str, hashSet).commit();
    }
}
