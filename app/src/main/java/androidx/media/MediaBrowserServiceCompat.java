package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.InterfaceC0283b;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.C1377a;
import androidx.core.app.AbstractC1533g;
import androidx.core.util.C1610e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p315j$.util.Objects;
import p614t3.AbstractC21722a;
import p614t3.C21723b;

/* loaded from: classes3.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: h */
    public static final boolean f7917h = Log.isLoggable("MBServiceCompat", 3);

    /* renamed from: a */
    public InterfaceC2198g f7918a;

    /* renamed from: e */
    public C2197f f7922e;

    /* renamed from: g */
    public MediaSessionCompat.Token f7924g;

    /* renamed from: b */
    public final C2197f f7919b = new C2197f("android.media.session.MediaController", -1, -1, null, null);

    /* renamed from: c */
    public final ArrayList f7920c = new ArrayList();

    /* renamed from: d */
    public final C1377a f7921d = new C1377a();

    /* renamed from: f */
    public final HandlerC2208q f7923f = new HandlerC2208q();

    /* renamed from: androidx.media.MediaBrowserServiceCompat$a */
    public class C2192a extends C2203l {

        /* renamed from: f */
        public final /* synthetic */ C2197f f7925f;

        /* renamed from: g */
        public final /* synthetic */ String f7926g;

        /* renamed from: h */
        public final /* synthetic */ Bundle f7927h;

        /* renamed from: i */
        public final /* synthetic */ Bundle f7928i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2192a(Object obj, C2197f c2197f, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f7925f = c2197f;
            this.f7926g = str;
            this.f7927h = bundle;
            this.f7928i = bundle2;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C2203l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo10483d(List list) {
            if (MediaBrowserServiceCompat.this.f7921d.get(this.f7925f.f7943f.asBinder()) != this.f7925f) {
                if (MediaBrowserServiceCompat.f7917h) {
                    String str = this.f7925f.f7938a;
                }
            } else {
                if ((m10500a() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.m10468b(list, this.f7927h);
                }
                try {
                    this.f7925f.f7943f.mo10516a(this.f7926g, list, this.f7927h, this.f7928i);
                } catch (RemoteException unused) {
                    String str2 = this.f7925f.f7938a;
                }
            }
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$b */
    public class C2193b extends C2203l {

        /* renamed from: f */
        public final /* synthetic */ ResultReceiver f7930f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2193b(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f7930f = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C2203l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo10483d(MediaBrowserCompat.MediaItem mediaItem) {
            if ((m10500a() & 2) != 0) {
                this.f7930f.m893b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", mediaItem);
            this.f7930f.m893b(0, bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$c */
    public class C2194c extends C2203l {

        /* renamed from: f */
        public final /* synthetic */ ResultReceiver f7932f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2194c(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f7932f = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C2203l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo10483d(List list) {
            if ((m10500a() & 4) != 0 || list == null) {
                this.f7932f.m893b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.f7932f.m893b(0, bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$d */
    public class C2195d extends C2203l {

        /* renamed from: f */
        public final /* synthetic */ ResultReceiver f7934f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2195d(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f7934f = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C2203l
        /* renamed from: c */
        public void mo10487c(Bundle bundle) {
            this.f7934f.m893b(-1, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C2203l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo10483d(Bundle bundle) {
            this.f7934f.m893b(0, bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$e */
    public static final class C2196e {

        /* renamed from: a */
        public final String f7936a;

        /* renamed from: b */
        public final Bundle f7937b;

        public C2196e(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.f7936a = str;
            this.f7937b = bundle;
        }

        /* renamed from: c */
        public Bundle m10491c() {
            return this.f7937b;
        }

        /* renamed from: d */
        public String m10492d() {
            return this.f7936a;
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$f */
    public class C2197f implements IBinder.DeathRecipient {

        /* renamed from: a */
        public final String f7938a;

        /* renamed from: b */
        public final int f7939b;

        /* renamed from: c */
        public final int f7940c;

        /* renamed from: d */
        public final C21723b f7941d;

        /* renamed from: e */
        public final Bundle f7942e;

        /* renamed from: f */
        public final InterfaceC2206o f7943f;

        /* renamed from: g */
        public final HashMap f7944g = new HashMap();

        /* renamed from: h */
        public C2196e f7945h;

        /* renamed from: androidx.media.MediaBrowserServiceCompat$f$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2197f c2197f = C2197f.this;
                MediaBrowserServiceCompat.this.f7921d.remove(c2197f.f7943f.asBinder());
            }
        }

        public C2197f(String str, int i11, int i12, Bundle bundle, InterfaceC2206o interfaceC2206o) {
            this.f7938a = str;
            this.f7939b = i11;
            this.f7940c = i12;
            this.f7941d = new C21723b(str, i11, i12);
            this.f7942e = bundle;
            this.f7943f = interfaceC2206o;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f7923f.post(new a());
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$g */
    public interface InterfaceC2198g {
        IBinder onBind(Intent intent);

        void onCreate();
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$h */
    public class C2199h implements InterfaceC2198g {

        /* renamed from: a */
        public final List f7948a = new ArrayList();

        /* renamed from: b */
        public MediaBrowserService f7949b;

        /* renamed from: c */
        public Messenger f7950c;

        /* renamed from: androidx.media.MediaBrowserServiceCompat$h$a */
        public class a extends C2203l {

            /* renamed from: f */
            public final /* synthetic */ C2204m f7952f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, C2204m c2204m) {
                super(obj);
                this.f7952f = c2204m;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.C2203l
            /* renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo10483d(List list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        MediaBrowserCompat.MediaItem mediaItem = (MediaBrowserCompat.MediaItem) it.next();
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f7952f.m10506b(arrayList);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$h$b */
        public class b extends MediaBrowserService {
            public b(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i11, Bundle bundle) {
                MediaSessionCompat.m872a(bundle);
                C2196e c2196eM10493a = C2199h.this.m10493a(str, i11, bundle == null ? null : new Bundle(bundle));
                if (c2196eM10493a == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(c2196eM10493a.f7936a, c2196eM10493a.f7937b);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result result) {
                C2199h.this.m10494b(str, new C2204m(result));
            }
        }

        public C2199h() {
        }

        /* renamed from: a */
        public C2196e m10493a(String str, int i11, Bundle bundle) {
            Bundle bundleM10491c;
            int i12;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundleM10491c = null;
                i12 = -1;
            } else {
                bundle.remove("extra_client_version");
                this.f7950c = new Messenger(MediaBrowserServiceCompat.this.f7923f);
                bundleM10491c = new Bundle();
                bundleM10491c.putInt("extra_service_version", 2);
                AbstractC1533g.m6766b(bundleM10491c, "extra_messenger", this.f7950c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.f7924g;
                if (token != null) {
                    InterfaceC0283b interfaceC0283bM880c = token.m880c();
                    AbstractC1533g.m6766b(bundleM10491c, "extra_session_binder", interfaceC0283bM880c == null ? null : interfaceC0283bM880c.asBinder());
                } else {
                    this.f7948a.add(bundleM10491c);
                }
                int i13 = bundle.getInt("extra_calling_pid", -1);
                bundle.remove("extra_calling_pid");
                i12 = i13;
            }
            C2197f c2197f = MediaBrowserServiceCompat.this.new C2197f(str, i12, i11, bundle, null);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f7922e = c2197f;
            C2196e c2196eM10471e = mediaBrowserServiceCompat.m10471e(str, i11, bundle);
            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat2.f7922e = null;
            if (c2196eM10471e == null) {
                return null;
            }
            if (this.f7950c != null) {
                mediaBrowserServiceCompat2.f7920c.add(c2197f);
            }
            if (bundleM10491c == null) {
                bundleM10491c = c2196eM10471e.m10491c();
            } else if (c2196eM10471e.m10491c() != null) {
                bundleM10491c.putAll(c2196eM10471e.m10491c());
            }
            return new C2196e(c2196eM10471e.m10492d(), bundleM10491c);
        }

        /* renamed from: b */
        public void m10494b(String str, C2204m c2204m) {
            a aVar = new a(str, c2204m);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f7922e = mediaBrowserServiceCompat.f7919b;
            mediaBrowserServiceCompat.m10472f(str, aVar);
            MediaBrowserServiceCompat.this.f7922e = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC2198g
        public IBinder onBind(Intent intent) {
            return this.f7949b.onBind(intent);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC2198g
        public void onCreate() {
            b bVar = new b(MediaBrowserServiceCompat.this);
            this.f7949b = bVar;
            bVar.onCreate();
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$i */
    public class C2200i extends C2199h {

        /* renamed from: androidx.media.MediaBrowserServiceCompat$i$a */
        public class a extends C2203l {

            /* renamed from: f */
            public final /* synthetic */ C2204m f7956f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, C2204m c2204m) {
                super(obj);
                this.f7956f = c2204m;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.C2203l
            /* renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo10483d(MediaBrowserCompat.MediaItem mediaItem) {
                if (mediaItem == null) {
                    this.f7956f.m10506b(null);
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                mediaItem.writeToParcel(parcelObtain, 0);
                this.f7956f.m10506b(parcelObtain);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$i$b */
        public class b extends C2199h.b {
            public b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result result) {
                C2200i.this.m10496c(str, new C2204m(result));
            }
        }

        public C2200i() {
            super();
        }

        /* renamed from: c */
        public void m10496c(String str, C2204m c2204m) {
            a aVar = new a(str, c2204m);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f7922e = mediaBrowserServiceCompat.f7919b;
            mediaBrowserServiceCompat.m10474h(str, aVar);
            MediaBrowserServiceCompat.this.f7922e = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C2199h, androidx.media.MediaBrowserServiceCompat.InterfaceC2198g
        public void onCreate() {
            b bVar = new b(MediaBrowserServiceCompat.this);
            this.f7949b = bVar;
            bVar.onCreate();
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$j */
    public class C2201j extends C2200i {

        /* renamed from: androidx.media.MediaBrowserServiceCompat$j$a */
        public class a extends C2203l {

            /* renamed from: f */
            public final /* synthetic */ C2204m f7960f;

            /* renamed from: g */
            public final /* synthetic */ Bundle f7961g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, C2204m c2204m, Bundle bundle) {
                super(obj);
                this.f7960f = c2204m;
                this.f7961g = bundle;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.C2203l
            /* renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo10483d(List list) {
                if (list == null) {
                    this.f7960f.m10506b(null);
                    return;
                }
                if ((m10500a() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.m10468b(list, this.f7961g);
                }
                ArrayList arrayList = new ArrayList();
                for (MediaBrowserCompat.MediaItem mediaItem : list) {
                    Parcel parcelObtain = Parcel.obtain();
                    mediaItem.writeToParcel(parcelObtain, 0);
                    arrayList.add(parcelObtain);
                }
                this.f7960f.m10506b(arrayList);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$j$b */
        public class b extends C2200i.b {
            public b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
                MediaSessionCompat.m872a(bundle);
                C2201j c2201j = C2201j.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.f7922e = mediaBrowserServiceCompat.f7919b;
                c2201j.m10498d(str, new C2204m(result), bundle);
                MediaBrowserServiceCompat.this.f7922e = null;
            }
        }

        public C2201j() {
            super();
        }

        /* renamed from: d */
        public void m10498d(String str, C2204m c2204m, Bundle bundle) {
            a aVar = new a(str, c2204m, bundle);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f7922e = mediaBrowserServiceCompat.f7919b;
            mediaBrowserServiceCompat.m10473g(str, aVar, bundle);
            MediaBrowserServiceCompat.this.f7922e = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C2200i, androidx.media.MediaBrowserServiceCompat.C2199h, androidx.media.MediaBrowserServiceCompat.InterfaceC2198g
        public void onCreate() {
            b bVar = new b(MediaBrowserServiceCompat.this);
            this.f7949b = bVar;
            bVar.onCreate();
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$k */
    public class C2202k extends C2201j {
        public C2202k() {
            super();
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$l */
    public static class C2203l {

        /* renamed from: a */
        public final Object f7965a;

        /* renamed from: b */
        public boolean f7966b;

        /* renamed from: c */
        public boolean f7967c;

        /* renamed from: d */
        public boolean f7968d;

        /* renamed from: e */
        public int f7969e;

        public C2203l(Object obj) {
            this.f7965a = obj;
        }

        /* renamed from: a */
        public int m10500a() {
            return this.f7969e;
        }

        /* renamed from: b */
        public boolean m10501b() {
            return this.f7966b || this.f7967c || this.f7968d;
        }

        /* renamed from: c */
        public void mo10487c(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f7965a);
        }

        /* renamed from: d */
        public abstract void mo10483d(Object obj);

        /* renamed from: e */
        public void m10502e(Bundle bundle) {
            if (!this.f7967c && !this.f7968d) {
                this.f7968d = true;
                mo10487c(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f7965a);
            }
        }

        /* renamed from: f */
        public void m10503f(Object obj) {
            if (!this.f7967c && !this.f7968d) {
                this.f7967c = true;
                mo10483d(obj);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f7965a);
            }
        }

        /* renamed from: g */
        public void m10504g(int i11) {
            this.f7969e = i11;
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$m */
    public static class C2204m {

        /* renamed from: a */
        public MediaBrowserService.Result f7970a;

        public C2204m(MediaBrowserService.Result result) {
            this.f7970a = result;
        }

        /* renamed from: a */
        public List m10505a(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Parcel parcel = (Parcel) it.next();
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        /* renamed from: b */
        public void m10506b(Object obj) {
            if (obj instanceof List) {
                this.f7970a.sendResult(m10505a((List) obj));
                return;
            }
            if (!(obj instanceof Parcel)) {
                this.f7970a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            this.f7970a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$n */
    public class C2205n {

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f7972a;

            /* renamed from: b */
            public final /* synthetic */ String f7973b;

            /* renamed from: c */
            public final /* synthetic */ int f7974c;

            /* renamed from: d */
            public final /* synthetic */ int f7975d;

            /* renamed from: e */
            public final /* synthetic */ Bundle f7976e;

            public a(InterfaceC2206o interfaceC2206o, String str, int i11, int i12, Bundle bundle) {
                this.f7972a = interfaceC2206o;
                this.f7973b = str;
                this.f7974c = i11;
                this.f7975d = i12;
                this.f7976e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() throws RemoteException {
                IBinder iBinderAsBinder = this.f7972a.asBinder();
                MediaBrowserServiceCompat.this.f7921d.remove(iBinderAsBinder);
                C2197f c2197f = MediaBrowserServiceCompat.this.new C2197f(this.f7973b, this.f7974c, this.f7975d, this.f7976e, this.f7972a);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.f7922e = c2197f;
                C2196e c2196eM10471e = mediaBrowserServiceCompat.m10471e(this.f7973b, this.f7975d, this.f7976e);
                c2197f.f7945h = c2196eM10471e;
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat2.f7922e = null;
                if (c2196eM10471e == null) {
                    try {
                        this.f7972a.mo10517b();
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                try {
                    mediaBrowserServiceCompat2.f7921d.put(iBinderAsBinder, c2197f);
                    iBinderAsBinder.linkToDeath(c2197f, 0);
                    if (MediaBrowserServiceCompat.this.f7924g != null) {
                        this.f7972a.mo10518c(c2197f.f7945h.m10492d(), MediaBrowserServiceCompat.this.f7924g, c2197f.f7945h.m10491c());
                    }
                } catch (RemoteException unused2) {
                    MediaBrowserServiceCompat.this.f7921d.remove(iBinderAsBinder);
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$b */
        public class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f7978a;

            public b(InterfaceC2206o interfaceC2206o) {
                this.f7978a = interfaceC2206o;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2197f c2197f = (C2197f) MediaBrowserServiceCompat.this.f7921d.remove(this.f7978a.asBinder());
                if (c2197f != null) {
                    c2197f.f7943f.asBinder().unlinkToDeath(c2197f, 0);
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$c */
        public class c implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f7980a;

            /* renamed from: b */
            public final /* synthetic */ String f7981b;

            /* renamed from: c */
            public final /* synthetic */ IBinder f7982c;

            /* renamed from: d */
            public final /* synthetic */ Bundle f7983d;

            public c(InterfaceC2206o interfaceC2206o, String str, IBinder iBinder, Bundle bundle) {
                this.f7980a = interfaceC2206o;
                this.f7981b = str;
                this.f7982c = iBinder;
                this.f7983d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2197f c2197f = (C2197f) MediaBrowserServiceCompat.this.f7921d.get(this.f7980a.asBinder());
                if (c2197f == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.m10467a(this.f7981b, c2197f, this.f7982c, this.f7983d);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$d */
        public class d implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f7985a;

            /* renamed from: b */
            public final /* synthetic */ String f7986b;

            /* renamed from: c */
            public final /* synthetic */ IBinder f7987c;

            public d(InterfaceC2206o interfaceC2206o, String str, IBinder iBinder) {
                this.f7985a = interfaceC2206o;
                this.f7986b = str;
                this.f7987c = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2197f c2197f = (C2197f) MediaBrowserServiceCompat.this.f7921d.get(this.f7985a.asBinder());
                if (c2197f == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.m10482p(this.f7986b, c2197f, this.f7987c);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$e */
        public class e implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f7989a;

            /* renamed from: b */
            public final /* synthetic */ String f7990b;

            /* renamed from: c */
            public final /* synthetic */ ResultReceiver f7991c;

            public e(InterfaceC2206o interfaceC2206o, String str, ResultReceiver resultReceiver) {
                this.f7989a = interfaceC2206o;
                this.f7990b = str;
                this.f7991c = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2197f c2197f = (C2197f) MediaBrowserServiceCompat.this.f7921d.get(this.f7989a.asBinder());
                if (c2197f == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.m10480n(this.f7990b, c2197f, this.f7991c);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$f */
        public class f implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f7993a;

            /* renamed from: b */
            public final /* synthetic */ int f7994b;

            /* renamed from: c */
            public final /* synthetic */ String f7995c;

            /* renamed from: d */
            public final /* synthetic */ int f7996d;

            /* renamed from: e */
            public final /* synthetic */ Bundle f7997e;

            public f(InterfaceC2206o interfaceC2206o, int i11, String str, int i12, Bundle bundle) {
                this.f7993a = interfaceC2206o;
                this.f7994b = i11;
                this.f7995c = str;
                this.f7996d = i12;
                this.f7997e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() throws RemoteException {
                C2197f c2197f;
                IBinder iBinderAsBinder = this.f7993a.asBinder();
                MediaBrowserServiceCompat.this.f7921d.remove(iBinderAsBinder);
                Iterator it = MediaBrowserServiceCompat.this.f7920c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C2197f c2197f2 = (C2197f) it.next();
                    if (c2197f2.f7940c == this.f7994b) {
                        c2197f = (TextUtils.isEmpty(this.f7995c) || this.f7996d <= 0) ? MediaBrowserServiceCompat.this.new C2197f(c2197f2.f7938a, c2197f2.f7939b, c2197f2.f7940c, this.f7997e, this.f7993a) : null;
                        it.remove();
                    }
                }
                if (c2197f == null) {
                    c2197f = MediaBrowserServiceCompat.this.new C2197f(this.f7995c, this.f7996d, this.f7994b, this.f7997e, this.f7993a);
                }
                MediaBrowserServiceCompat.this.f7921d.put(iBinderAsBinder, c2197f);
                try {
                    iBinderAsBinder.linkToDeath(c2197f, 0);
                } catch (RemoteException unused) {
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$g */
        public class g implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f7999a;

            public g(InterfaceC2206o interfaceC2206o) {
                this.f7999a = interfaceC2206o;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f7999a.asBinder();
                C2197f c2197f = (C2197f) MediaBrowserServiceCompat.this.f7921d.remove(iBinderAsBinder);
                if (c2197f != null) {
                    iBinderAsBinder.unlinkToDeath(c2197f, 0);
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$h */
        public class h implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f8001a;

            /* renamed from: b */
            public final /* synthetic */ String f8002b;

            /* renamed from: c */
            public final /* synthetic */ Bundle f8003c;

            /* renamed from: d */
            public final /* synthetic */ ResultReceiver f8004d;

            public h(InterfaceC2206o interfaceC2206o, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f8001a = interfaceC2206o;
                this.f8002b = str;
                this.f8003c = bundle;
                this.f8004d = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2197f c2197f = (C2197f) MediaBrowserServiceCompat.this.f7921d.get(this.f8001a.asBinder());
                if (c2197f == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.m10481o(this.f8002b, this.f8003c, c2197f, this.f8004d);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$n$i */
        public class i implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC2206o f8006a;

            /* renamed from: b */
            public final /* synthetic */ String f8007b;

            /* renamed from: c */
            public final /* synthetic */ Bundle f8008c;

            /* renamed from: d */
            public final /* synthetic */ ResultReceiver f8009d;

            public i(InterfaceC2206o interfaceC2206o, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f8006a = interfaceC2206o;
                this.f8007b = str;
                this.f8008c = bundle;
                this.f8009d = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2197f c2197f = (C2197f) MediaBrowserServiceCompat.this.f7921d.get(this.f8006a.asBinder());
                if (c2197f == null) {
                    Objects.toString(this.f8008c);
                } else {
                    MediaBrowserServiceCompat.this.m10478l(this.f8007b, this.f8008c, c2197f, this.f8009d);
                }
            }
        }

        public C2205n() {
        }

        /* renamed from: a */
        public void m10507a(String str, IBinder iBinder, Bundle bundle, InterfaceC2206o interfaceC2206o) {
            MediaBrowserServiceCompat.this.f7923f.m10520a(new c(interfaceC2206o, str, iBinder, bundle));
        }

        /* renamed from: b */
        public void m10508b(String str, int i11, int i12, Bundle bundle, InterfaceC2206o interfaceC2206o) {
            if (MediaBrowserServiceCompat.this.m10469c(str, i12)) {
                MediaBrowserServiceCompat.this.f7923f.m10520a(new a(interfaceC2206o, str, i11, i12, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i12 + " package=" + str);
        }

        /* renamed from: c */
        public void m10509c(InterfaceC2206o interfaceC2206o) {
            MediaBrowserServiceCompat.this.f7923f.m10520a(new b(interfaceC2206o));
        }

        /* renamed from: d */
        public void m10510d(String str, ResultReceiver resultReceiver, InterfaceC2206o interfaceC2206o) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f7923f.m10520a(new e(interfaceC2206o, str, resultReceiver));
        }

        /* renamed from: e */
        public void m10511e(InterfaceC2206o interfaceC2206o, String str, int i11, int i12, Bundle bundle) {
            MediaBrowserServiceCompat.this.f7923f.m10520a(new f(interfaceC2206o, i12, str, i11, bundle));
        }

        /* renamed from: f */
        public void m10512f(String str, IBinder iBinder, InterfaceC2206o interfaceC2206o) {
            MediaBrowserServiceCompat.this.f7923f.m10520a(new d(interfaceC2206o, str, iBinder));
        }

        /* renamed from: g */
        public void m10513g(String str, Bundle bundle, ResultReceiver resultReceiver, InterfaceC2206o interfaceC2206o) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f7923f.m10520a(new h(interfaceC2206o, str, bundle, resultReceiver));
        }

        /* renamed from: h */
        public void m10514h(String str, Bundle bundle, ResultReceiver resultReceiver, InterfaceC2206o interfaceC2206o) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f7923f.m10520a(new i(interfaceC2206o, str, bundle, resultReceiver));
        }

        /* renamed from: i */
        public void m10515i(InterfaceC2206o interfaceC2206o) {
            MediaBrowserServiceCompat.this.f7923f.m10520a(new g(interfaceC2206o));
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$o */
    public interface InterfaceC2206o {
        /* renamed from: a */
        void mo10516a(String str, List list, Bundle bundle, Bundle bundle2);

        IBinder asBinder();

        /* renamed from: b */
        void mo10517b();

        /* renamed from: c */
        void mo10518c(String str, MediaSessionCompat.Token token, Bundle bundle);
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$p */
    public static class C2207p implements InterfaceC2206o {

        /* renamed from: a */
        public final Messenger f8011a;

        public C2207p(Messenger messenger) {
            this.f8011a = messenger;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC2206o
        /* renamed from: a */
        public void mo10516a(String str, List list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            m10519d(3, bundle3);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC2206o
        public IBinder asBinder() {
            return this.f8011a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC2206o
        /* renamed from: b */
        public void mo10517b() throws RemoteException {
            m10519d(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC2206o
        /* renamed from: c */
        public void mo10518c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            m10519d(1, bundle2);
        }

        /* renamed from: d */
        public final void m10519d(int i11, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i11;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.f8011a.send(messageObtain);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$q */
    public final class HandlerC2208q extends Handler {

        /* renamed from: a */
        public final C2205n f8012a;

        public HandlerC2208q() {
            this.f8012a = MediaBrowserServiceCompat.this.new C2205n();
        }

        /* renamed from: a */
        public void m10520a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.m872a(bundle);
                    this.f8012a.m10508b(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new C2207p(message.replyTo));
                    break;
                case 2:
                    this.f8012a.m10509c(new C2207p(message.replyTo));
                    break;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.m872a(bundle2);
                    this.f8012a.m10507a(data.getString("data_media_item_id"), AbstractC1533g.m6765a(data, "data_callback_token"), bundle2, new C2207p(message.replyTo));
                    break;
                case 4:
                    this.f8012a.m10512f(data.getString("data_media_item_id"), AbstractC1533g.m6765a(data, "data_callback_token"), new C2207p(message.replyTo));
                    break;
                case 5:
                    this.f8012a.m10510d(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new C2207p(message.replyTo));
                    break;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.m872a(bundle3);
                    this.f8012a.m10511e(new C2207p(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                    break;
                case 7:
                    this.f8012a.m10515i(new C2207p(message.replyTo));
                    break;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.m872a(bundle4);
                    this.f8012a.m10513g(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new C2207p(message.replyTo));
                    break;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.m872a(bundle5);
                    this.f8012a.m10514h(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new C2207p(message.replyTo));
                    break;
                default:
                    message.toString();
                    break;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j11) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j11);
        }
    }

    /* renamed from: a */
    public void m10467a(String str, C2197f c2197f, IBinder iBinder, Bundle bundle) {
        List<C1610e> arrayList = (List) c2197f.f7944g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (C1610e c1610e : arrayList) {
            if (iBinder == c1610e.f6275a && AbstractC21722a.m69522a(bundle, (Bundle) c1610e.f6276b)) {
                return;
            }
        }
        arrayList.add(new C1610e(iBinder, bundle));
        c2197f.f7944g.put(str, arrayList);
        m10479m(str, c2197f, bundle, null);
        this.f7922e = c2197f;
        m10476j(str, bundle);
        this.f7922e = null;
    }

    /* renamed from: b */
    public List m10468b(List list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i11 = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i12 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i11 == -1 && i12 == -1) {
            return list;
        }
        int i13 = i12 * i11;
        int size = i13 + i12;
        if (i11 < 0 || i12 < 1 || i13 >= list.size()) {
            return Collections.EMPTY_LIST;
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i13, size);
    }

    /* renamed from: c */
    public boolean m10469c(String str, int i11) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i11)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public void m10470d(String str, Bundle bundle, C2203l c2203l) {
        c2203l.m10502e(null);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* renamed from: e */
    public abstract C2196e m10471e(String str, int i11, Bundle bundle);

    /* renamed from: f */
    public abstract void m10472f(String str, C2203l c2203l);

    /* renamed from: g */
    public void m10473g(String str, C2203l c2203l, Bundle bundle) {
        c2203l.m10504g(1);
        m10472f(str, c2203l);
    }

    /* renamed from: h */
    public void m10474h(String str, C2203l c2203l) {
        c2203l.m10504g(2);
        c2203l.m10503f(null);
    }

    /* renamed from: i */
    public void m10475i(String str, Bundle bundle, C2203l c2203l) {
        c2203l.m10504g(4);
        c2203l.m10503f(null);
    }

    /* renamed from: j */
    public void m10476j(String str, Bundle bundle) {
    }

    /* renamed from: k */
    public void m10477k(String str) {
    }

    /* renamed from: l */
    public void m10478l(String str, Bundle bundle, C2197f c2197f, ResultReceiver resultReceiver) {
        C2195d c2195d = new C2195d(str, resultReceiver);
        this.f7922e = c2197f;
        m10470d(str, bundle, c2195d);
        this.f7922e = null;
        if (c2195d.m10501b()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    /* renamed from: m */
    public void m10479m(String str, C2197f c2197f, Bundle bundle, Bundle bundle2) {
        C2192a c2192a = new C2192a(str, c2197f, str, bundle, bundle2);
        this.f7922e = c2197f;
        if (bundle == null) {
            m10472f(str, c2192a);
        } else {
            m10473g(str, c2192a, bundle);
        }
        this.f7922e = null;
        if (c2192a.m10501b()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + c2197f.f7938a + " id=" + str);
    }

    /* renamed from: n */
    public void m10480n(String str, C2197f c2197f, ResultReceiver resultReceiver) {
        C2193b c2193b = new C2193b(str, resultReceiver);
        this.f7922e = c2197f;
        m10474h(str, c2193b);
        this.f7922e = null;
        if (c2193b.m10501b()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    /* renamed from: o */
    public void m10481o(String str, Bundle bundle, C2197f c2197f, ResultReceiver resultReceiver) {
        C2194c c2194c = new C2194c(str, resultReceiver);
        this.f7922e = c2197f;
        m10475i(str, bundle, c2194c);
        this.f7922e = null;
        if (c2194c.m10501b()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f7918a.onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            this.f7918a = new C2202k();
        } else if (i11 >= 26) {
            this.f7918a = new C2201j();
        } else if (i11 >= 23) {
            this.f7918a = new C2200i();
        } else {
            this.f7918a = new C2199h();
        }
        this.f7918a.onCreate();
    }

    /* renamed from: p */
    public boolean m10482p(String str, C2197f c2197f, IBinder iBinder) {
        boolean z11 = false;
        try {
            if (iBinder != null) {
                List list = (List) c2197f.f7944g.get(str);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (iBinder == ((C1610e) it.next()).f6275a) {
                            it.remove();
                            z11 = true;
                        }
                    }
                    if (list.size() == 0) {
                        c2197f.f7944g.remove(str);
                    }
                }
            } else if (c2197f.f7944g.remove(str) != null) {
                z11 = true;
            }
            return z11;
        } finally {
            this.f7922e = c2197f;
            m10477k(str);
            this.f7922e = null;
        }
    }
}
