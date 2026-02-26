package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.support.v4.media.AbstractC0272a;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.InterfaceC0282a;
import android.support.v4.media.session.InterfaceC0283b;
import android.support.v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import androidx.core.app.AbstractC1533g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p288i4.AbstractC15303a;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class MediaControllerCompat {

    /* renamed from: a */
    public final InterfaceC0275b f654a;

    /* renamed from: b */
    public final MediaSessionCompat.Token f655b;

    /* renamed from: c */
    public final ConcurrentHashMap f656c = new ConcurrentHashMap();

    public static class MediaControllerImplApi21 implements InterfaceC0275b {

        /* renamed from: a */
        public final MediaController f657a;

        /* renamed from: b */
        public final Object f658b = new Object();

        /* renamed from: c */
        public final List f659c = new ArrayList();

        /* renamed from: d */
        public HashMap f660d = new HashMap();

        /* renamed from: e */
        public final MediaSessionCompat.Token f661e;

        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* renamed from: a */
            public WeakReference f662a;

            public ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.f662a = new WeakReference(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i11, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = (MediaControllerImplApi21) this.f662a.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f658b) {
                    mediaControllerImplApi21.f661e.m882e(InterfaceC0283b.a.m892u(AbstractC1533g.m6765a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.f661e.m883f(AbstractC15303a.m53273b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    mediaControllerImplApi21.m857b();
                }
            }
        }

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
        public static class BinderC0273a extends AbstractC0274a.a {
            public BinderC0273a(AbstractC0274a abstractC0274a) {
                super(abstractC0274a);
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: K */
            public void mo860K(List list) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: K1 */
            public void mo861K1(CharSequence charSequence) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: S0 */
            public void mo862S0(ParcelableVolumeInfo parcelableVolumeInfo) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: g1 */
            public void mo863g1(Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: k0 */
            public void mo864k0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: l0 */
            public void mo865l0(MediaMetadataCompat mediaMetadataCompat) {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.f661e = token;
            this.f657a = new MediaController(context, (MediaSession.Token) token.m881d());
            if (token.m880c() == null) {
                m858c();
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.InterfaceC0275b
        /* renamed from: a */
        public boolean mo856a(KeyEvent keyEvent) {
            return this.f657a.dispatchMediaButtonEvent(keyEvent);
        }

        /* renamed from: b */
        public void m857b() {
            if (this.f661e.m880c() == null) {
                return;
            }
            Iterator it = this.f659c.iterator();
            if (!it.hasNext()) {
                this.f659c.clear();
                return;
            }
            AbstractC0272a.m854a(it.next());
            this.f660d.put(null, new BinderC0273a(null));
            throw null;
        }

        /* renamed from: c */
        public final void m858c() {
            m859d("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        /* renamed from: d */
        public void m859d(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.f657a.sendCommand(str, bundle, resultReceiver);
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$a */
    public static abstract class AbstractC0274a implements IBinder.DeathRecipient {

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$a$a */
        public static class a extends InterfaceC0282a.a {

            /* renamed from: a */
            public final WeakReference f663a;

            public a(AbstractC0274a abstractC0274a) {
                this.f663a = new WeakReference(abstractC0274a);
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: H */
            public void mo866H() {
                AbstractC0272a.m854a(this.f663a.get());
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: H1 */
            public void mo867H1(boolean z11) {
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: Z1 */
            public void mo868Z1(int i11) {
                AbstractC0272a.m854a(this.f663a.get());
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            public void onEvent(String str, Bundle bundle) {
                AbstractC0272a.m854a(this.f663a.get());
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: s0 */
            public void mo869s0(int i11) {
                AbstractC0272a.m854a(this.f663a.get());
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: x1 */
            public void mo870x1(boolean z11) {
                AbstractC0272a.m854a(this.f663a.get());
            }

            @Override // android.support.v4.media.session.InterfaceC0282a
            /* renamed from: y2 */
            public void mo871y2(PlaybackStateCompat playbackStateCompat) {
                AbstractC0272a.m854a(this.f663a.get());
            }
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$b */
    public interface InterfaceC0275b {
        /* renamed from: a */
        boolean mo856a(KeyEvent keyEvent);
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.f655b = token;
        this.f654a = new MediaControllerImplApi21(context, token);
    }

    /* renamed from: a */
    public boolean m855a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f654a.mo856a(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }
}
