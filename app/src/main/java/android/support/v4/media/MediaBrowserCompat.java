package android.support.v4.media;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.InterfaceC0283b;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.util.Log;
import androidx.collection.C1377a;
import androidx.core.app.AbstractC1533g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class MediaBrowserCompat {

    /* renamed from: b */
    public static final boolean f610b = Log.isLoggable("MediaBrowserCompat", 3);

    /* renamed from: a */
    public final InterfaceC0260c f611a;

    public static class CustomActionResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        /* renamed from: a */
        public void mo801a(int i11, Bundle bundle) {
        }
    }

    public static class ItemReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        /* renamed from: a */
        public void mo801a(int i11, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.m873b(bundle);
            }
            if (i11 != 0 || bundle == null || !bundle.containsKey("media_item")) {
                throw null;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable != null && !(parcelable instanceof MediaItem)) {
                throw null;
            }
            throw null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new C0257a();

        /* renamed from: a */
        public final int f612a;

        /* renamed from: b */
        public final MediaDescriptionCompat f613b;

        /* renamed from: android.support.v4.media.MediaBrowserCompat$MediaItem$a */
        public class C0257a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i11) {
                return new MediaItem[i11];
            }
        }

        public MediaItem(Parcel parcel) {
            this.f612a = parcel.readInt();
            this.f613b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.f612a + ", mDescription=" + this.f613b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f612a);
            this.f613b.writeToParcel(parcel, i11);
        }
    }

    public static class SearchResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        /* renamed from: a */
        public void mo801a(int i11, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.m873b(bundle);
            }
            if (i11 != 0 || bundle == null || !bundle.containsKey("search_results")) {
                throw null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
            parcelableArray.getClass();
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            throw null;
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$a */
    public static class HandlerC0258a extends Handler {

        /* renamed from: a */
        public final WeakReference f614a;

        /* renamed from: b */
        public WeakReference f615b;

        public HandlerC0258a(InterfaceC0264g interfaceC0264g) {
            this.f614a = new WeakReference(interfaceC0264g);
        }

        /* renamed from: a */
        public void m804a(Messenger messenger) {
            this.f615b = new WeakReference(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference weakReference = this.f615b;
            if (weakReference == null || weakReference.get() == null || this.f614a.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.m872a(data);
            InterfaceC0264g interfaceC0264g = (InterfaceC0264g) this.f614a.get();
            Messenger messenger = (Messenger) this.f615b.get();
            try {
                int i11 = message.what;
                if (i11 == 1) {
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.m872a(bundle);
                    interfaceC0264g.mo814e(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"), bundle);
                } else {
                    if (i11 == 2) {
                        interfaceC0264g.mo815g(messenger);
                        return;
                    }
                    if (i11 != 3) {
                        message.toString();
                        return;
                    }
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.m872a(bundle2);
                    Bundle bundle3 = data.getBundle("data_notify_children_changed_options");
                    MediaSessionCompat.m872a(bundle3);
                    interfaceC0264g.mo813a(messenger, data.getString("data_media_item_id"), data.getParcelableArrayList("data_media_item_list"), bundle2, bundle3);
                }
            } catch (BadParcelableException unused) {
                Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                if (message.what == 1) {
                    interfaceC0264g.mo815g(messenger);
                }
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$b */
    public static class C0259b {

        /* renamed from: a */
        public final MediaBrowser.ConnectionCallback f616a = new a();

        /* renamed from: b */
        public b f617b;

        /* renamed from: android.support.v4.media.MediaBrowserCompat$b$a */
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                b bVar = C0259b.this.f617b;
                if (bVar != null) {
                    bVar.mo809b();
                }
                C0259b.this.mo805a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                b bVar = C0259b.this.f617b;
                if (bVar != null) {
                    bVar.mo810c();
                }
                C0259b.this.mo806b();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                b bVar = C0259b.this.f617b;
                if (bVar != null) {
                    bVar.mo811f();
                }
                C0259b.this.mo807c();
            }
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$b$b */
        public interface b {
            /* renamed from: b */
            void mo809b();

            /* renamed from: c */
            void mo810c();

            /* renamed from: f */
            void mo811f();
        }

        /* renamed from: a */
        public abstract void mo805a();

        /* renamed from: b */
        public abstract void mo806b();

        /* renamed from: c */
        public abstract void mo807c();

        /* renamed from: d */
        public void m808d(b bVar) {
            this.f617b = bVar;
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$c */
    public interface InterfaceC0260c {
        void connect();

        /* renamed from: d */
        MediaSessionCompat.Token mo812d();

        void disconnect();
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$d */
    public static class C0261d implements InterfaceC0260c, InterfaceC0264g, C0259b.b {

        /* renamed from: a */
        public final Context f619a;

        /* renamed from: b */
        public final MediaBrowser f620b;

        /* renamed from: c */
        public final Bundle f621c;

        /* renamed from: d */
        public final HandlerC0258a f622d = new HandlerC0258a(this);

        /* renamed from: e */
        public final C1377a f623e = new C1377a();

        /* renamed from: f */
        public int f624f;

        /* renamed from: g */
        public C0265h f625g;

        /* renamed from: h */
        public Messenger f626h;

        /* renamed from: i */
        public MediaSessionCompat.Token f627i;

        public C0261d(Context context, ComponentName componentName, C0259b c0259b, Bundle bundle) {
            this.f619a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f621c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            c0259b.m808d(this);
            this.f620b = new MediaBrowser(context, componentName, c0259b.f616a, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC0264g
        /* renamed from: a */
        public void mo813a(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2) {
            if (this.f626h != messenger) {
                return;
            }
            AbstractC0272a.m854a(this.f623e.get(str));
            boolean z11 = MediaBrowserCompat.f610b;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C0259b.b
        /* renamed from: b */
        public void mo809b() {
            try {
                Bundle extras = this.f620b.getExtras();
                if (extras == null) {
                    return;
                }
                this.f624f = extras.getInt("extra_service_version", 0);
                IBinder iBinderM6765a = AbstractC1533g.m6765a(extras, "extra_messenger");
                if (iBinderM6765a != null) {
                    this.f625g = new C0265h(iBinderM6765a, this.f621c);
                    Messenger messenger = new Messenger(this.f622d);
                    this.f626h = messenger;
                    this.f622d.m804a(messenger);
                    try {
                        this.f625g.m816a(this.f619a, this.f626h);
                    } catch (RemoteException unused) {
                    }
                }
                InterfaceC0283b interfaceC0283bM892u = InterfaceC0283b.a.m892u(AbstractC1533g.m6765a(extras, "extra_session_binder"));
                if (interfaceC0283bM892u != null) {
                    this.f627i = MediaSessionCompat.Token.m879b(this.f620b.getSessionToken(), interfaceC0283bM892u);
                }
            } catch (IllegalStateException e11) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e11);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C0259b.b
        /* renamed from: c */
        public void mo810c() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC0260c
        public void connect() {
            this.f620b.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC0260c
        /* renamed from: d */
        public MediaSessionCompat.Token mo812d() {
            if (this.f627i == null) {
                this.f627i = MediaSessionCompat.Token.m878a(this.f620b.getSessionToken());
            }
            return this.f627i;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC0260c
        public void disconnect() {
            Messenger messenger;
            C0265h c0265h = this.f625g;
            if (c0265h != null && (messenger = this.f626h) != null) {
                try {
                    c0265h.m818c(messenger);
                } catch (RemoteException unused) {
                }
            }
            this.f620b.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC0264g
        /* renamed from: e */
        public void mo814e(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C0259b.b
        /* renamed from: f */
        public void mo811f() {
            this.f625g = null;
            this.f626h = null;
            this.f627i = null;
            this.f622d.m804a(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC0264g
        /* renamed from: g */
        public void mo815g(Messenger messenger) {
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$e */
    public static class C0262e extends C0261d {
        public C0262e(Context context, ComponentName componentName, C0259b c0259b, Bundle bundle) {
            super(context, componentName, c0259b, bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$f */
    public static class C0263f extends C0262e {
        public C0263f(Context context, ComponentName componentName, C0259b c0259b, Bundle bundle) {
            super(context, componentName, c0259b, bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$g */
    public interface InterfaceC0264g {
        /* renamed from: a */
        void mo813a(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2);

        /* renamed from: e */
        void mo814e(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        /* renamed from: g */
        void mo815g(Messenger messenger);
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$h */
    public static class C0265h {

        /* renamed from: a */
        public Messenger f628a;

        /* renamed from: b */
        public Bundle f629b;

        public C0265h(IBinder iBinder, Bundle bundle) {
            this.f628a = new Messenger(iBinder);
            this.f629b = bundle;
        }

        /* renamed from: a */
        public void m816a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.f629b);
            m817b(6, bundle, messenger);
        }

        /* renamed from: b */
        public final void m817b(int i11, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i11;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.f628a.send(messageObtain);
        }

        /* renamed from: c */
        public void m818c(Messenger messenger) throws RemoteException {
            m817b(7, null, messenger);
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, C0259b c0259b, Bundle bundle) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            this.f611a = new C0263f(context, componentName, c0259b, bundle);
        } else if (i11 >= 23) {
            this.f611a = new C0262e(context, componentName, c0259b, bundle);
        } else {
            this.f611a = new C0261d(context, componentName, c0259b, bundle);
        }
    }

    /* renamed from: a */
    public void m798a() {
        this.f611a.connect();
    }

    /* renamed from: b */
    public void m799b() {
        this.f611a.disconnect();
    }

    /* renamed from: c */
    public MediaSessionCompat.Token m800c() {
        return this.f611a.mo812d();
    }
}
