package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.RestrictTo;
import androidx.collection.C1379b;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class EmojiCompat {

    /* renamed from: o */
    public static final Object f6969o = new Object();

    /* renamed from: p */
    public static final Object f6970p = new Object();

    /* renamed from: q */
    public static volatile EmojiCompat f6971q;

    /* renamed from: b */
    public final Set f6973b;

    /* renamed from: e */
    public final C1951b f6976e;

    /* renamed from: f */
    public final InterfaceC1957h f6977f;

    /* renamed from: g */
    public final InterfaceC1959j f6978g;

    /* renamed from: h */
    public final boolean f6979h;

    /* renamed from: i */
    public final boolean f6980i;

    /* renamed from: j */
    public final int[] f6981j;

    /* renamed from: k */
    public final boolean f6982k;

    /* renamed from: l */
    public final int f6983l;

    /* renamed from: m */
    public final int f6984m;

    /* renamed from: n */
    public final InterfaceC1954e f6985n;

    /* renamed from: a */
    public final ReadWriteLock f6972a = new ReentrantReadWriteLock();

    /* renamed from: c */
    public volatile int f6974c = 3;

    /* renamed from: d */
    public final Handler f6975d = new Handler(Looper.getMainLooper());

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface CodepointSequenceMatchResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface LoadStrategy {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ReplaceStrategy {
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$a */
    public static final class C1950a extends C1951b {

        /* renamed from: b */
        public volatile C1973g f6986b;

        /* renamed from: c */
        public volatile C1978l f6987c;

        /* renamed from: androidx.emoji2.text.EmojiCompat$a$a */
        public class a extends AbstractC1958i {
            public a() {
            }

            @Override // androidx.emoji2.text.EmojiCompat.AbstractC1958i
            /* renamed from: a */
            public void mo9196a(Throwable th2) {
                C1950a.this.f6989a.m9183n(th2);
            }

            @Override // androidx.emoji2.text.EmojiCompat.AbstractC1958i
            /* renamed from: b */
            public void mo9197b(C1978l c1978l) {
                C1950a.this.m9195d(c1978l);
            }
        }

        public C1950a(EmojiCompat emojiCompat) {
            super(emojiCompat);
        }

        @Override // androidx.emoji2.text.EmojiCompat.C1951b
        /* renamed from: a */
        public void mo9192a() {
            try {
                this.f6989a.f6977f.mo9202a(new a());
            } catch (Throwable th2) {
                this.f6989a.m9183n(th2);
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.C1951b
        /* renamed from: b */
        public CharSequence mo9193b(CharSequence charSequence, int i11, int i12, int i13, boolean z11) {
            return this.f6986b.m9273h(charSequence, i11, i12, i13, z11);
        }

        @Override // androidx.emoji2.text.EmojiCompat.C1951b
        /* renamed from: c */
        public void mo9194c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f6987c.m9311e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f6989a.f6979h);
        }

        /* renamed from: d */
        public void m9195d(C1978l c1978l) {
            if (c1978l == null) {
                this.f6989a.m9183n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f6987c = c1978l;
            C1978l c1978l2 = this.f6987c;
            InterfaceC1959j interfaceC1959j = this.f6989a.f6978g;
            InterfaceC1954e interfaceC1954e = this.f6989a.f6985n;
            EmojiCompat emojiCompat = this.f6989a;
            this.f6986b = new C1973g(c1978l2, interfaceC1959j, interfaceC1954e, emojiCompat.f6980i, emojiCompat.f6981j, AbstractC1969f.m9241a());
            this.f6989a.m9184o();
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$b */
    public static class C1951b {

        /* renamed from: a */
        public final EmojiCompat f6989a;

        public C1951b(EmojiCompat emojiCompat) {
            this.f6989a = emojiCompat;
        }

        /* renamed from: a */
        public abstract void mo9192a();

        /* renamed from: b */
        public abstract CharSequence mo9193b(CharSequence charSequence, int i11, int i12, int i13, boolean z11);

        /* renamed from: c */
        public abstract void mo9194c(EditorInfo editorInfo);
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$c */
    public static abstract class AbstractC1952c {

        /* renamed from: a */
        public final InterfaceC1957h f6990a;

        /* renamed from: b */
        public InterfaceC1959j f6991b;

        /* renamed from: c */
        public boolean f6992c;

        /* renamed from: d */
        public boolean f6993d;

        /* renamed from: e */
        public int[] f6994e;

        /* renamed from: f */
        public Set f6995f;

        /* renamed from: g */
        public boolean f6996g;

        /* renamed from: h */
        public int f6997h = -16711936;

        /* renamed from: i */
        public int f6998i = 0;

        /* renamed from: j */
        public InterfaceC1954e f6999j = new C1967d();

        public AbstractC1952c(InterfaceC1957h interfaceC1957h) {
            AbstractC1614i.m7169h(interfaceC1957h, "metadataLoader cannot be null.");
            this.f6990a = interfaceC1957h;
        }

        /* renamed from: a */
        public final InterfaceC1957h m9198a() {
            return this.f6990a;
        }

        /* renamed from: b */
        public AbstractC1952c m9199b(int i11) {
            this.f6998i = i11;
            return this;
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$d */
    public static class C1953d implements InterfaceC1959j {
        @Override // androidx.emoji2.text.EmojiCompat.InterfaceC1959j
        /* renamed from: a */
        public AbstractC1974h mo9200a(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            return new C1980n(typefaceEmojiRasterizer);
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$e */
    public interface InterfaceC1954e {
        /* renamed from: a */
        boolean mo9201a(CharSequence charSequence, int i11, int i12, int i13);
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$f */
    public static abstract class AbstractC1955f {
        /* renamed from: a */
        public void mo2087a(Throwable th2) {
        }

        /* renamed from: b */
        public void mo2088b() {
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$g */
    public static class RunnableC1956g implements Runnable {

        /* renamed from: a */
        public final List f7000a;

        /* renamed from: b */
        public final Throwable f7001b;

        /* renamed from: c */
        public final int f7002c;

        public RunnableC1956g(AbstractC1955f abstractC1955f, int i11) {
            this(Arrays.asList((AbstractC1955f) AbstractC1614i.m7169h(abstractC1955f, "initCallback cannot be null")), i11, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f7000a.size();
            int i11 = 0;
            if (this.f7002c != 1) {
                while (i11 < size) {
                    ((AbstractC1955f) this.f7000a.get(i11)).mo2087a(this.f7001b);
                    i11++;
                }
            } else {
                while (i11 < size) {
                    ((AbstractC1955f) this.f7000a.get(i11)).mo2088b();
                    i11++;
                }
            }
        }

        public RunnableC1956g(Collection collection, int i11) {
            this(collection, i11, null);
        }

        public RunnableC1956g(Collection collection, int i11, Throwable th2) {
            AbstractC1614i.m7169h(collection, "initCallbacks cannot be null");
            this.f7000a = new ArrayList(collection);
            this.f7002c = i11;
            this.f7001b = th2;
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$h */
    public interface InterfaceC1957h {
        /* renamed from: a */
        void mo9202a(AbstractC1958i abstractC1958i);
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$i */
    public static abstract class AbstractC1958i {
        /* renamed from: a */
        public abstract void mo9196a(Throwable th2);

        /* renamed from: b */
        public abstract void mo9197b(C1978l c1978l);
    }

    /* renamed from: androidx.emoji2.text.EmojiCompat$j */
    public interface InterfaceC1959j {
        /* renamed from: a */
        AbstractC1974h mo9200a(TypefaceEmojiRasterizer typefaceEmojiRasterizer);
    }

    public EmojiCompat(AbstractC1952c abstractC1952c) {
        this.f6979h = abstractC1952c.f6992c;
        this.f6980i = abstractC1952c.f6993d;
        this.f6981j = abstractC1952c.f6994e;
        this.f6982k = abstractC1952c.f6996g;
        this.f6983l = abstractC1952c.f6997h;
        this.f6977f = abstractC1952c.f6990a;
        this.f6984m = abstractC1952c.f6998i;
        this.f6985n = abstractC1952c.f6999j;
        C1379b c1379b = new C1379b();
        this.f6973b = c1379b;
        InterfaceC1959j interfaceC1959j = abstractC1952c.f6991b;
        this.f6978g = interfaceC1959j == null ? new C1953d() : interfaceC1959j;
        Set set = abstractC1952c.f6995f;
        if (set != null && !set.isEmpty()) {
            c1379b.addAll(abstractC1952c.f6995f);
        }
        this.f6976e = new C1950a(this);
        m9182m();
    }

    /* renamed from: c */
    public static EmojiCompat m9172c() {
        EmojiCompat emojiCompat;
        synchronized (f6969o) {
            emojiCompat = f6971q;
            AbstractC1614i.m7171j(emojiCompat != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return emojiCompat;
    }

    /* renamed from: f */
    public static boolean m9173f(InputConnection inputConnection, Editable editable, int i11, int i12, boolean z11) {
        return C1973g.m9267b(inputConnection, editable, i11, i12, z11);
    }

    /* renamed from: g */
    public static boolean m9174g(Editable editable, int i11, KeyEvent keyEvent) {
        return C1973g.m9268c(editable, i11, keyEvent);
    }

    /* renamed from: h */
    public static EmojiCompat m9175h(AbstractC1952c abstractC1952c) {
        EmojiCompat emojiCompat;
        EmojiCompat emojiCompat2 = f6971q;
        if (emojiCompat2 != null) {
            return emojiCompat2;
        }
        synchronized (f6969o) {
            try {
                emojiCompat = f6971q;
                if (emojiCompat == null) {
                    emojiCompat = new EmojiCompat(abstractC1952c);
                    f6971q = emojiCompat;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return emojiCompat;
    }

    /* renamed from: i */
    public static boolean m9176i() {
        return f6971q != null;
    }

    /* renamed from: d */
    public int m9177d() {
        return this.f6983l;
    }

    /* renamed from: e */
    public int m9178e() {
        this.f6972a.readLock().lock();
        try {
            return this.f6974c;
        } finally {
            this.f6972a.readLock().unlock();
        }
    }

    /* renamed from: j */
    public boolean m9179j() {
        return this.f6982k;
    }

    /* renamed from: k */
    public final boolean m9180k() {
        return m9178e() == 1;
    }

    /* renamed from: l */
    public void m9181l() {
        AbstractC1614i.m7171j(this.f6984m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m9180k()) {
            return;
        }
        this.f6972a.writeLock().lock();
        try {
            if (this.f6974c == 0) {
                return;
            }
            this.f6974c = 0;
            this.f6972a.writeLock().unlock();
            this.f6976e.mo9192a();
        } finally {
            this.f6972a.writeLock().unlock();
        }
    }

    /* renamed from: m */
    public final void m9182m() {
        this.f6972a.writeLock().lock();
        try {
            if (this.f6984m == 0) {
                this.f6974c = 0;
            }
            this.f6972a.writeLock().unlock();
            if (m9178e() == 0) {
                this.f6976e.mo9192a();
            }
        } catch (Throwable th2) {
            this.f6972a.writeLock().unlock();
            throw th2;
        }
    }

    /* renamed from: n */
    public void m9183n(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f6972a.writeLock().lock();
        try {
            this.f6974c = 2;
            arrayList.addAll(this.f6973b);
            this.f6973b.clear();
            this.f6972a.writeLock().unlock();
            this.f6975d.post(new RunnableC1956g(arrayList, this.f6974c, th2));
        } catch (Throwable th3) {
            this.f6972a.writeLock().unlock();
            throw th3;
        }
    }

    /* renamed from: o */
    public void m9184o() {
        ArrayList arrayList = new ArrayList();
        this.f6972a.writeLock().lock();
        try {
            this.f6974c = 1;
            arrayList.addAll(this.f6973b);
            this.f6973b.clear();
            this.f6972a.writeLock().unlock();
            this.f6975d.post(new RunnableC1956g(arrayList, this.f6974c));
        } catch (Throwable th2) {
            this.f6972a.writeLock().unlock();
            throw th2;
        }
    }

    /* renamed from: p */
    public CharSequence m9185p(CharSequence charSequence) {
        return m9186q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* renamed from: q */
    public CharSequence m9186q(CharSequence charSequence, int i11, int i12) {
        return m9187r(charSequence, i11, i12, Integer.MAX_VALUE);
    }

    /* renamed from: r */
    public CharSequence m9187r(CharSequence charSequence, int i11, int i12, int i13) {
        return m9188s(charSequence, i11, i12, i13, 0);
    }

    /* renamed from: s */
    public CharSequence m9188s(CharSequence charSequence, int i11, int i12, int i13, int i14) {
        AbstractC1614i.m7171j(m9180k(), "Not initialized yet");
        AbstractC1614i.m7166e(i11, "start cannot be negative");
        AbstractC1614i.m7166e(i12, "end cannot be negative");
        AbstractC1614i.m7166e(i13, "maxEmojiCount cannot be negative");
        AbstractC1614i.m7163b(i11 <= i12, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        AbstractC1614i.m7163b(i11 <= charSequence.length(), "start should be < than charSequence length");
        AbstractC1614i.m7163b(i12 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i11 == i12) {
            return charSequence;
        }
        return this.f6976e.mo9193b(charSequence, i11, i12, i13, i14 != 1 ? i14 != 2 ? this.f6979h : false : true);
    }

    /* renamed from: t */
    public void m9189t(AbstractC1955f abstractC1955f) {
        AbstractC1614i.m7169h(abstractC1955f, "initCallback cannot be null");
        this.f6972a.writeLock().lock();
        try {
            if (this.f6974c == 1 || this.f6974c == 2) {
                this.f6975d.post(new RunnableC1956g(abstractC1955f, this.f6974c));
            } else {
                this.f6973b.add(abstractC1955f);
            }
            this.f6972a.writeLock().unlock();
        } catch (Throwable th2) {
            this.f6972a.writeLock().unlock();
            throw th2;
        }
    }

    /* renamed from: u */
    public void m9190u(AbstractC1955f abstractC1955f) {
        AbstractC1614i.m7169h(abstractC1955f, "initCallback cannot be null");
        this.f6972a.writeLock().lock();
        try {
            this.f6973b.remove(abstractC1955f);
        } finally {
            this.f6972a.writeLock().unlock();
        }
    }

    /* renamed from: v */
    public void m9191v(EditorInfo editorInfo) {
        if (!m9180k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f6976e.mo9194c(editorInfo);
    }
}
