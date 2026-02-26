package ru.mail.libverify.p573h;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import hh0.AbstractC15131a;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.ipc.IpcNotificationService;

/* renamed from: ru.mail.libverify.h.d */
/* loaded from: classes6.dex */
public final class HandlerC21134d extends AbstractHandlerC21131a {

    /* renamed from: e */
    public final c f62817e;

    /* renamed from: f */
    public final String f62818f;

    /* renamed from: ru.mail.libverify.h.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62819a;

        static {
            int[] iArr = new int[c.values().length];
            f62819a = iArr;
            try {
                iArr[c.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62819a[c.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.h.d$b */
    public static class b implements InterfaceC21135e {

        /* renamed from: a */
        public final C21094q f62820a;

        /* renamed from: b */
        public final Context f62821b;

        /* renamed from: c */
        public final c f62822c;

        public b(C21094q c21094q, Context context, c cVar) {
            this.f62820a = c21094q;
            this.f62821b = context;
            this.f62822c = cVar;
        }

        @Override // ru.mail.libverify.p573h.InterfaceC21135e
        /* renamed from: a */
        public final Class mo67970a() {
            return IpcNotificationService.class;
        }

        @Override // ru.mail.libverify.p573h.InterfaceC21135e
        /* renamed from: b */
        public final AbstractHandlerC21131a mo67971b() {
            return new HandlerC21134d(this.f62820a, this.f62822c, this.f62821b.getPackageName());
        }
    }

    /* renamed from: ru.mail.libverify.h.d$c */
    public enum c {
        STARTED,
        STOPPED
    }

    @Override // ru.mail.libverify.p573h.AbstractHandlerC21131a
    /* renamed from: d */
    public final void mo67969d() {
        try {
            this.f62809b.send(m67972e(this.f62817e));
            this.f62808a.m67989a(true);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("FetcherState", "postDataToService", th2);
        }
    }

    /* renamed from: e */
    public final Message m67972e(c cVar) {
        Message messageObtain;
        int i11 = a.f62819a[cVar.ordinal()];
        if (i11 == 1) {
            messageObtain = Message.obtain(this, 6);
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException("unknown fetcher state");
            }
            messageObtain = Message.obtain(this, 7);
        }
        messageObtain.replyTo = m67967b();
        Bundle bundle = new Bundle();
        bundle.putString("data", this.f62818f);
        messageObtain.setData(bundle);
        return messageObtain;
    }

    public HandlerC21134d(C21094q c21094q, c cVar, String str) {
        super(c21094q);
        this.f62817e = cVar;
        this.f62818f = str;
    }
}
