package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C0281a();

    /* renamed from: a */
    public final int f677a;

    /* renamed from: b */
    public final long f678b;

    /* renamed from: c */
    public final long f679c;

    /* renamed from: d */
    public final float f680d;

    /* renamed from: e */
    public final long f681e;

    /* renamed from: f */
    public final int f682f;

    /* renamed from: g */
    public final CharSequence f683g;

    /* renamed from: h */
    public final long f684h;

    /* renamed from: i */
    public List f685i;

    /* renamed from: j */
    public final long f686j;

    /* renamed from: k */
    public final Bundle f687k;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Actions {
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C0280a();

        /* renamed from: a */
        public final String f688a;

        /* renamed from: b */
        public final CharSequence f689b;

        /* renamed from: c */
        public final int f690c;

        /* renamed from: d */
        public final Bundle f691d;

        /* renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$a */
        public class C0280a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i11) {
                return new CustomAction[i11];
            }
        }

        public CustomAction(Parcel parcel) {
            this.f688a = parcel.readString();
            this.f689b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f690c = parcel.readInt();
            this.f691d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f689b) + ", mIcon=" + this.f690c + ", mExtras=" + this.f691d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.f688a);
            TextUtils.writeToParcel(this.f689b, parcel, i11);
            parcel.writeInt(this.f690c);
            parcel.writeBundle(this.f691d);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface MediaKeyAction {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface RepeatMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShuffleMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface State {
    }

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$a */
    public class C0281a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i11) {
            return new PlaybackStateCompat[i11];
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f677a = parcel.readInt();
        this.f678b = parcel.readLong();
        this.f680d = parcel.readFloat();
        this.f684h = parcel.readLong();
        this.f679c = parcel.readLong();
        this.f681e = parcel.readLong();
        this.f683g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f685i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f686j = parcel.readLong();
        this.f687k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f682f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f677a + ", position=" + this.f678b + ", buffered position=" + this.f679c + ", speed=" + this.f680d + ", updated=" + this.f684h + ", actions=" + this.f681e + ", error code=" + this.f682f + ", error message=" + this.f683g + ", custom actions=" + this.f685i + ", active item id=" + this.f686j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f677a);
        parcel.writeLong(this.f678b);
        parcel.writeFloat(this.f680d);
        parcel.writeLong(this.f684h);
        parcel.writeLong(this.f679c);
        parcel.writeLong(this.f681e);
        TextUtils.writeToParcel(this.f683g, parcel, i11);
        parcel.writeTypedList(this.f685i);
        parcel.writeLong(this.f686j);
        parcel.writeBundle(this.f687k);
        parcel.writeInt(this.f682f);
    }
}
