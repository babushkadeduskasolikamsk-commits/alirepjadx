package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0266a();

    /* renamed from: a */
    public final String f630a;

    /* renamed from: b */
    public final CharSequence f631b;

    /* renamed from: c */
    public final CharSequence f632c;

    /* renamed from: d */
    public final CharSequence f633d;

    /* renamed from: e */
    public final Bitmap f634e;

    /* renamed from: f */
    public final Uri f635f;

    /* renamed from: g */
    public final Bundle f636g;

    /* renamed from: h */
    public final Uri f637h;

    /* renamed from: i */
    public MediaDescription f638i;

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    public class C0266a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.m819a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i11) {
            return new MediaDescriptionCompat[i11];
        }
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    public static class C0267b {
        /* renamed from: a */
        public static MediaDescription m823a(MediaDescription.Builder builder) {
            return builder.build();
        }

        /* renamed from: b */
        public static MediaDescription.Builder m824b() {
            return new MediaDescription.Builder();
        }

        /* renamed from: c */
        public static CharSequence m825c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        /* renamed from: d */
        public static Bundle m826d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        /* renamed from: e */
        public static Bitmap m827e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        /* renamed from: f */
        public static Uri m828f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        /* renamed from: g */
        public static String m829g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        /* renamed from: h */
        public static CharSequence m830h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        /* renamed from: i */
        public static CharSequence m831i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        /* renamed from: j */
        public static void m832j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        /* renamed from: k */
        public static void m833k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        /* renamed from: l */
        public static void m834l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        /* renamed from: m */
        public static void m835m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        /* renamed from: n */
        public static void m836n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        /* renamed from: o */
        public static void m837o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        /* renamed from: p */
        public static void m838p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$c */
    public static class C0268c {
        /* renamed from: a */
        public static Uri m839a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        /* renamed from: b */
        public static void m840b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$d */
    public static final class C0269d {

        /* renamed from: a */
        public String f639a;

        /* renamed from: b */
        public CharSequence f640b;

        /* renamed from: c */
        public CharSequence f641c;

        /* renamed from: d */
        public CharSequence f642d;

        /* renamed from: e */
        public Bitmap f643e;

        /* renamed from: f */
        public Uri f644f;

        /* renamed from: g */
        public Bundle f645g;

        /* renamed from: h */
        public Uri f646h;

        /* renamed from: a */
        public MediaDescriptionCompat m841a() {
            return new MediaDescriptionCompat(this.f639a, this.f640b, this.f641c, this.f642d, this.f643e, this.f644f, this.f645g, this.f646h);
        }

        /* renamed from: b */
        public C0269d m842b(CharSequence charSequence) {
            this.f642d = charSequence;
            return this;
        }

        /* renamed from: c */
        public C0269d m843c(Bundle bundle) {
            this.f645g = bundle;
            return this;
        }

        /* renamed from: d */
        public C0269d m844d(Bitmap bitmap) {
            this.f643e = bitmap;
            return this;
        }

        /* renamed from: e */
        public C0269d m845e(Uri uri) {
            this.f644f = uri;
            return this;
        }

        /* renamed from: f */
        public C0269d m846f(String str) {
            this.f639a = str;
            return this;
        }

        /* renamed from: g */
        public C0269d m847g(Uri uri) {
            this.f646h = uri;
            return this;
        }

        /* renamed from: h */
        public C0269d m848h(CharSequence charSequence) {
            this.f641c = charSequence;
            return this;
        }

        /* renamed from: i */
        public C0269d m849i(CharSequence charSequence) {
            this.f640b = charSequence;
            return this;
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f630a = str;
        this.f631b = charSequence;
        this.f632c = charSequence2;
        this.f633d = charSequence3;
        this.f634e = bitmap;
        this.f635f = uri;
        this.f636g = bundle;
        this.f637h = uri2;
    }

    /* renamed from: a */
    public static MediaDescriptionCompat m819a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        int i11 = Build.VERSION.SDK_INT;
        C0269d c0269d = new C0269d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        c0269d.m846f(C0267b.m829g(mediaDescription));
        c0269d.m849i(C0267b.m831i(mediaDescription));
        c0269d.m848h(C0267b.m830h(mediaDescription));
        c0269d.m842b(C0267b.m825c(mediaDescription));
        c0269d.m844d(C0267b.m827e(mediaDescription));
        c0269d.m845e(C0267b.m828f(mediaDescription));
        Bundle bundleM826d = C0267b.m826d(mediaDescription);
        if (bundleM826d != null) {
            bundleM826d = MediaSessionCompat.m873b(bundleM826d);
        }
        Uri uri = bundleM826d != null ? (Uri) bundleM826d.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleM826d;
        } else if (!bundleM826d.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleM826d.size() != 2) {
            bundleM826d.remove("android.support.v4.media.description.MEDIA_URI");
            bundleM826d.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleM826d;
        }
        c0269d.m843c(bundle);
        if (uri != null) {
            c0269d.m847g(uri);
        } else if (i11 >= 23) {
            c0269d.m847g(C0268c.m839a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatM841a = c0269d.m841a();
        mediaDescriptionCompatM841a.f638i = mediaDescription;
        return mediaDescriptionCompatM841a;
    }

    /* renamed from: b */
    public Object m820b() {
        Bundle bundle;
        MediaDescription mediaDescription = this.f638i;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        int i11 = Build.VERSION.SDK_INT;
        MediaDescription.Builder builderM824b = C0267b.m824b();
        C0267b.m836n(builderM824b, this.f630a);
        C0267b.m838p(builderM824b, this.f631b);
        C0267b.m837o(builderM824b, this.f632c);
        C0267b.m832j(builderM824b, this.f633d);
        C0267b.m834l(builderM824b, this.f634e);
        C0267b.m835m(builderM824b, this.f635f);
        if (i11 >= 23 || this.f637h == null) {
            C0267b.m833k(builderM824b, this.f636g);
        } else {
            if (this.f636g == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            } else {
                bundle = new Bundle(this.f636g);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f637h);
            C0267b.m833k(builderM824b, bundle);
        }
        if (i11 >= 23) {
            C0268c.m840b(builderM824b, this.f637h);
        }
        MediaDescription mediaDescriptionM823a = C0267b.m823a(builderM824b);
        this.f638i = mediaDescriptionM823a;
        return mediaDescriptionM823a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f631b) + AVFSCacheConstants.COMMA_SEP + ((Object) this.f632c) + AVFSCacheConstants.COMMA_SEP + ((Object) this.f633d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        ((MediaDescription) m820b()).writeToParcel(parcel, i11);
    }
}
