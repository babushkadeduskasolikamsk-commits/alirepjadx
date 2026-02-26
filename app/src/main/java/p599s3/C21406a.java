package p599s3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import p315j$.util.Objects;

/* renamed from: s3.a */
/* loaded from: classes.dex */
public final class C21406a {

    /* renamed from: f */
    public static final Object f63378f = new Object();

    /* renamed from: g */
    public static C21406a f63379g;

    /* renamed from: a */
    public final Context f63380a;

    /* renamed from: b */
    public final HashMap f63381b = new HashMap();

    /* renamed from: c */
    public final HashMap f63382c = new HashMap();

    /* renamed from: d */
    public final ArrayList f63383d = new ArrayList();

    /* renamed from: e */
    public final Handler f63384e;

    /* renamed from: s3.a$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                C21406a.this.m68718a();
            }
        }
    }

    /* renamed from: s3.a$b */
    public static final class b {

        /* renamed from: a */
        public final Intent f63386a;

        /* renamed from: b */
        public final ArrayList f63387b;

        public b(Intent intent, ArrayList arrayList) {
            this.f63386a = intent;
            this.f63387b = arrayList;
        }
    }

    /* renamed from: s3.a$c */
    public static final class c {

        /* renamed from: a */
        public final IntentFilter f63388a;

        /* renamed from: b */
        public final BroadcastReceiver f63389b;

        /* renamed from: c */
        public boolean f63390c;

        /* renamed from: d */
        public boolean f63391d;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f63388a = intentFilter;
            this.f63389b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Receiver{");
            sb2.append(this.f63389b);
            sb2.append(" filter=");
            sb2.append(this.f63388a);
            if (this.f63391d) {
                sb2.append(" DEAD");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    public C21406a(Context context) {
        this.f63380a = context;
        this.f63384e = new a(context.getMainLooper());
    }

    /* renamed from: b */
    public static C21406a m68717b(Context context) {
        C21406a c21406a;
        synchronized (f63378f) {
            try {
                if (f63379g == null) {
                    f63379g = new C21406a(context.getApplicationContext());
                }
                c21406a = f63379g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c21406a;
    }

    /* renamed from: a */
    public void m68718a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f63381b) {
                try {
                    size = this.f63383d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f63383d.toArray(bVarArr);
                    this.f63383d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = bVarArr[i11];
                int size2 = bVar.f63387b.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    c cVar = (c) bVar.f63387b.get(i12);
                    if (!cVar.f63391d) {
                        cVar.f63389b.onReceive(this.f63380a, bVar.f63386a);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public void m68719c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f63381b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) this.f63381b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f63381b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i11 = 0; i11 < intentFilter.countActions(); i11++) {
                    String action = intentFilter.getAction(i11);
                    ArrayList arrayList2 = (ArrayList) this.f63382c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f63382c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public boolean m68720d(Intent intent) {
        int iMatch;
        synchronized (this.f63381b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f63380a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z11 = (intent.getFlags() & 8) != 0;
                if (z11) {
                    intent.toString();
                }
                ArrayList arrayList = (ArrayList) this.f63382c.get(intent.getAction());
                if (arrayList != null) {
                    if (z11) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        c cVar = (c) arrayList.get(i11);
                        if (z11) {
                            Objects.toString(cVar.f63388a);
                        }
                        if (!cVar.f63390c && (iMatch = cVar.f63388a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z11) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cVar);
                            cVar.f63390c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                            ((c) arrayList2.get(i12)).f63390c = false;
                        }
                        this.f63383d.add(new b(intent, arrayList2));
                        if (!this.f63384e.hasMessages(1)) {
                            this.f63384e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m68721e(Intent intent) {
        if (m68720d(intent)) {
            m68718a();
        }
    }

    /* renamed from: f */
    public void m68722f(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f63381b) {
            try {
                ArrayList arrayList = (ArrayList) this.f63381b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) arrayList.get(size);
                    cVar.f63391d = true;
                    for (int i11 = 0; i11 < cVar.f63388a.countActions(); i11++) {
                        String action = cVar.f63388a.getAction(i11);
                        ArrayList arrayList2 = (ArrayList) this.f63382c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = (c) arrayList2.get(size2);
                                if (cVar2.f63389b == broadcastReceiver) {
                                    cVar2.f63391d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f63382c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
