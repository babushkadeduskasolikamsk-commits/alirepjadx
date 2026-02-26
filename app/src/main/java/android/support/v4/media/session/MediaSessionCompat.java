package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
import androidx.core.os.BuildCompat;
import com.p125uc.webview.export.extension.UCExtension;
import p288i4.InterfaceC15305c;

/* loaded from: classes3.dex */
public abstract class MediaSessionCompat {

    /* renamed from: a */
    public static final int f664a;

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new C0276a();

        /* renamed from: a */
        public final MediaDescriptionCompat f665a;

        /* renamed from: b */
        public final long f666b;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$a */
        public class C0276a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i11) {
                return new QueueItem[i11];
            }
        }

        public QueueItem(Parcel parcel) {
            this.f665a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f666b = parcel.readLong();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.f665a + ", Id=" + this.f666b + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            this.f665a.writeToParcel(parcel, i11);
            parcel.writeLong(this.f666b);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new C0277a();

        /* renamed from: a */
        public ResultReceiver f667a;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a */
        public class C0277a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i11) {
                return new ResultReceiverWrapper[i11];
            }
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.f667a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            this.f667a.writeToParcel(parcel, i11);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new C0278a();

        /* renamed from: a */
        public final Object f668a;

        /* renamed from: b */
        public final Object f669b;

        /* renamed from: c */
        public InterfaceC0283b f670c;

        /* renamed from: d */
        public InterfaceC15305c f671d;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$Token$a */
        public class C0278a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i11) {
                return new Token[i11];
            }
        }

        public Token(Object obj) {
            this(obj, null, null);
        }

        /* renamed from: a */
        public static Token m878a(Object obj) {
            return m879b(obj, null);
        }

        /* renamed from: b */
        public static Token m879b(Object obj, InterfaceC0283b interfaceC0283b) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof MediaSession.Token) {
                return new Token(obj, interfaceC0283b);
            }
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
        }

        /* renamed from: c */
        public InterfaceC0283b m880c() {
            InterfaceC0283b interfaceC0283b;
            synchronized (this.f668a) {
                interfaceC0283b = this.f670c;
            }
            return interfaceC0283b;
        }

        /* renamed from: d */
        public Object m881d() {
            return this.f669b;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: e */
        public void m882e(InterfaceC0283b interfaceC0283b) {
            synchronized (this.f668a) {
                this.f670c = interfaceC0283b;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.f669b;
            if (obj2 == null) {
                return token.f669b == null;
            }
            Object obj3 = token.f669b;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        /* renamed from: f */
        public void m883f(InterfaceC15305c interfaceC15305c) {
            synchronized (this.f668a) {
                this.f671d = interfaceC15305c;
            }
        }

        public int hashCode() {
            Object obj = this.f669b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeParcelable((Parcelable) this.f669b, i11);
        }

        public Token(Object obj, InterfaceC0283b interfaceC0283b) {
            this(obj, interfaceC0283b, null);
        }

        public Token(Object obj, InterfaceC0283b interfaceC0283b, InterfaceC15305c interfaceC15305c) {
            this.f668a = new Object();
            this.f669b = obj;
            this.f670c = interfaceC0283b;
            this.f671d = interfaceC15305c;
        }
    }

    static {
        f664a = BuildCompat.m7056b() ? UCExtension.EXTEND_INPUT_TYPE_IDCARD : 0;
    }

    /* renamed from: a */
    public static void m872a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    /* renamed from: b */
    public static Bundle m873b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        m872a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }
}
