package p262h9;

import android.content.Context;
import com.alibaba.analytics.core.model.Log;
import java.util.List;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* renamed from: h9.c */
/* loaded from: classes4.dex */
public class C15068c implements InterfaceC15067b {

    /* renamed from: a */
    public String f44593a = "SELECT * FROM %s ORDER BY %s ASC LIMIT %d";

    /* renamed from: b */
    public String f44594b = "SELECT count(*) FROM %s";

    /* renamed from: c */
    public String f44595c = "DELETE FROM  %s where _id in ( select _id from %s  ORDER BY priority ASC ,  _id ASC LIMIT %d )";

    public C15068c(Context context) {
    }

    @Override // p262h9.InterfaceC15067b
    /* renamed from: a */
    public synchronized int mo52626a(String str, String str2) {
        AbstractC17461k.m57047d();
        return C23156d.m73331o().m73375l().m15068g(Log.class, str + "< ?", new String[]{str2});
    }

    @Override // p262h9.InterfaceC15067b
    /* renamed from: b */
    public synchronized void mo52627b(List list) {
        C23156d.m73331o().m73375l().m15080s(list);
    }

    @Override // p262h9.InterfaceC15067b
    /* renamed from: c */
    public synchronized int mo52628c(List list) {
        return C23156d.m73331o().m73375l().m15069h(list);
    }

    @Override // p262h9.InterfaceC15067b
    public synchronized int count() {
        return C23156d.m73331o().m73375l().m15065d(Log.class);
    }

    @Override // p262h9.InterfaceC15067b
    /* renamed from: d */
    public double mo52629d() {
        return C23156d.m73331o().m73375l().m15073l();
    }

    @Override // p262h9.InterfaceC15067b
    /* renamed from: e */
    public synchronized boolean mo52630e(List list) {
        C23156d.m73331o().m73375l().m15078q(list);
        return true;
    }

    @Override // p262h9.InterfaceC15067b
    /* renamed from: f */
    public int mo52631f(int i11) {
        AbstractC17461k.m57047d();
        String strM15076o = C23156d.m73331o().m73375l().m15076o(Log.class);
        return C23156d.m73331o().m73375l().m15068g(Log.class, " _id in ( select _id from " + strM15076o + "  ORDER BY " + Log.FIELD_NAME_PRIORITY + " ASC , _id ASC LIMIT " + i11 + " )", null);
    }

    @Override // p262h9.InterfaceC15067b
    public synchronized List get(int i11) {
        return C23156d.m73331o().m73375l().m15070i(Log.class, null, "priority DESC , time DESC ", i11);
    }
}
