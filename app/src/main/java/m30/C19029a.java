package m30;

import android.text.TextUtils;
import com.google.firebase.abt.AbtException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import p30.InterfaceC20048a;

/* renamed from: m30.a */
/* loaded from: classes5.dex */
public class C19029a {

    /* renamed from: g */
    public static final String[] f55464g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* renamed from: h */
    public static final DateFormat f55465h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* renamed from: a */
    public final String f55466a;

    /* renamed from: b */
    public final String f55467b;

    /* renamed from: c */
    public final String f55468c;

    /* renamed from: d */
    public final Date f55469d;

    /* renamed from: e */
    public final long f55470e;

    /* renamed from: f */
    public final long f55471f;

    public C19029a(String str, String str2, String str3, Date date, long j11, long j12) {
        this.f55466a = str;
        this.f55467b = str2;
        this.f55468c = str3;
        this.f55469d = date;
        this.f55470e = j11;
        this.f55471f = j12;
    }

    /* renamed from: a */
    public static C19029a m61021a(InterfaceC20048a.c cVar) {
        String str = cVar.f58786d;
        if (str == null) {
            str = "";
        }
        return new C19029a(cVar.f58784b, String.valueOf(cVar.f58785c), str, new Date(cVar.f58795m), cVar.f58787e, cVar.f58792j);
    }

    /* renamed from: b */
    public static C19029a m61022b(Map map) throws AbtException, NumberFormatException, ParseException {
        m61023g(map);
        try {
            return new C19029a((String) map.get("experimentId"), (String) map.get("variantId"), map.containsKey("triggerEvent") ? (String) map.get("triggerEvent") : "", f55465h.parse((String) map.get("experimentStartTime")), Long.parseLong((String) map.get("triggerTimeoutMillis")), Long.parseLong((String) map.get("timeToLiveMillis")));
        } catch (NumberFormatException e11) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e11);
        } catch (ParseException e12) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e12);
        }
    }

    /* renamed from: g */
    public static void m61023g(Map map) throws AbtException {
        ArrayList arrayList = new ArrayList();
        for (String str : f55464g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    /* renamed from: c */
    public String m61024c() {
        return this.f55466a;
    }

    /* renamed from: d */
    public long m61025d() {
        return this.f55469d.getTime();
    }

    /* renamed from: e */
    public String m61026e() {
        return this.f55467b;
    }

    /* renamed from: f */
    public InterfaceC20048a.c m61027f(String str) {
        InterfaceC20048a.c cVar = new InterfaceC20048a.c();
        cVar.f58783a = str;
        cVar.f58795m = m61025d();
        cVar.f58784b = this.f55466a;
        cVar.f58785c = this.f55467b;
        cVar.f58786d = TextUtils.isEmpty(this.f55468c) ? null : this.f55468c;
        cVar.f58787e = this.f55470e;
        cVar.f58792j = this.f55471f;
        return cVar;
    }
}
