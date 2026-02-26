package ru.mail.libverify.p573h;

import android.os.Handler;
import android.os.Messenger;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.p573h.C21136f;

/* renamed from: ru.mail.libverify.h.a */
/* loaded from: classes6.dex */
public abstract class AbstractHandlerC21131a extends Handler {

    /* renamed from: a */
    public C21136f.d.a f62808a;

    /* renamed from: b */
    public Messenger f62809b;

    /* renamed from: c */
    public volatile boolean f62810c = false;

    /* renamed from: d */
    public Messenger f62811d;

    public AbstractHandlerC21131a(C21094q c21094q) {
    }

    /* renamed from: a */
    public final void m67966a() {
        this.f62810c = true;
        removeCallbacksAndMessages(null);
    }

    /* renamed from: b */
    public final Messenger m67967b() {
        if (this.f62811d == null) {
            this.f62811d = new Messenger(this);
        }
        return this.f62811d;
    }

    /* renamed from: c */
    public final boolean m67968c() {
        return this.f62810c;
    }

    /* renamed from: d */
    public abstract void mo67969d();
}
