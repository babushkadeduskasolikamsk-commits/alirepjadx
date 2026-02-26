package tt;

import android.text.TextUtils;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8193l;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import p438nt.InterfaceC19510a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p532qu.InterfaceC20519a;
import p532qu.InterfaceC20520b;
import p670v7.C22424e;

/* renamed from: tt.a */
/* loaded from: classes4.dex */
public class C21926a {

    /* renamed from: a */
    public static final AbstractC8193l f65281a = new a();

    /* renamed from: tt.a$a */
    public class a extends AbstractC8193l {
        @Override // com.aliexpress.service.utils.AbstractC8193l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C21926a mo15328a() {
            return new C21926a();
        }
    }

    /* renamed from: tt.a$b */
    public class b implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ List f65282a;

        public b(List list) {
            this.f65282a = list;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List mo552a(AbstractC20524f.b bVar) {
            String str;
            Random random = new Random(System.currentTimeMillis());
            ArrayList arrayList = new ArrayList();
            for (String str2 : this.f65282a) {
                String strM70012f = C21926a.this.m70012f(str2);
                if (!TextUtils.isEmpty(strM70012f)) {
                    if (new File(strM70012f).exists()) {
                        arrayList.add(strM70012f);
                    } else {
                        C21926a.this.m70013h(str2);
                    }
                }
                String str3 = new SimpleDateFormat("yyyyMMDDhhmmss", Locale.getDefault()).format(Calendar.getInstance().getTime()) + "_" + random.nextInt(1000) + "_" + random.nextInt(1000);
                if (str2 == null) {
                    str = null;
                } else if (str2.endsWith(".mp4")) {
                    str = str3 + ".mp4";
                } else {
                    str = str3 + ".jpg";
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AbstractC8160a.m30717b().getExternalCacheDir());
                String str4 = File.separator;
                sb2.append(str4);
                File file = new File(sb2.toString(), "AliExpress");
                if (!file.exists()) {
                    file.mkdirs();
                }
                if (!TextUtils.isEmpty(str2)) {
                    File file2 = new File(file + str4 + str);
                    try {
                        C22424e.m71564s().m71583m(str2, file2);
                        if (file2.length() > 0) {
                            C21926a.this.m70010d(str2, file2.getAbsolutePath());
                        }
                    } catch (Exception e11) {
                        AbstractC8190i.m30866d("", e11, new Object[0]);
                    }
                    arrayList.add(file2.getAbsolutePath());
                }
            }
            return arrayList;
        }
    }

    /* renamed from: g */
    public static C21926a m70009g() {
        return (C21926a) f65281a.m30879b();
    }

    /* renamed from: d */
    public final void m70010d(String str, String str2) {
        AbstractC8160a.m30717b().getSharedPreferences("ae.share.download", 0).edit().putString(str, str2).apply();
    }

    /* renamed from: e */
    public void m70011e(List list, InterfaceC19510a interfaceC19510a) {
        if (interfaceC19510a == null) {
            return;
        }
        if (list == null || list.isEmpty()) {
            interfaceC19510a.mo49076a(ShareConstants.PARAMS_INVALID, null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            interfaceC19510a.mo49076a(ShareConstants.PARAMS_INVALID, null);
        } else {
            AbstractC20523e.m65574b().mo65567b(new b(arrayList), new c(interfaceC19510a), true);
        }
    }

    /* renamed from: f */
    public final String m70012f(String str) {
        return AbstractC8160a.m30717b().getSharedPreferences("ae.share.download", 0).getString(str, null);
    }

    /* renamed from: h */
    public final void m70013h(String str) {
        AbstractC8160a.m30717b().getSharedPreferences("ae.share.download", 0).edit().remove(str).apply();
    }

    public C21926a() {
    }

    /* renamed from: tt.a$c */
    public class c implements InterfaceC20520b {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19510a f65284a;

        public c(InterfaceC19510a interfaceC19510a) {
            this.f65284a = interfaceC19510a;
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: b */
        public void mo29985b(InterfaceC20519a interfaceC20519a) {
            this.f65284a.mo49077b((List) interfaceC20519a.get());
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: a */
        public void mo29984a(InterfaceC20519a interfaceC20519a) {
        }
    }
}
