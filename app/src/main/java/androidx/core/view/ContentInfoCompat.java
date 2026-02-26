package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p315j$.util.Objects;

/* loaded from: classes3.dex */
public final class ContentInfoCompat {

    /* renamed from: a */
    public final InterfaceC1622f f6282a;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Flags {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Source {
    }

    /* renamed from: androidx.core.view.ContentInfoCompat$a */
    public static final class C1617a {

        /* renamed from: a */
        public final InterfaceC1619c f6283a;

        public C1617a(ClipData clipData, int i11) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f6283a = new C1618b(clipData, i11);
            } else {
                this.f6283a = new C1620d(clipData, i11);
            }
        }

        /* renamed from: a */
        public ContentInfoCompat m7186a() {
            return this.f6283a.build();
        }

        /* renamed from: b */
        public C1617a m7187b(Bundle bundle) {
            this.f6283a.setExtras(bundle);
            return this;
        }

        /* renamed from: c */
        public C1617a m7188c(int i11) {
            this.f6283a.mo7191b(i11);
            return this;
        }

        /* renamed from: d */
        public C1617a m7189d(Uri uri) {
            this.f6283a.mo7190a(uri);
            return this;
        }
    }

    /* renamed from: androidx.core.view.ContentInfoCompat$b */
    public static final class C1618b implements InterfaceC1619c {

        /* renamed from: a */
        public final ContentInfo.Builder f6284a;

        public C1618b(ClipData clipData, int i11) {
            this.f6284a = AbstractC1672d.m7562a(clipData, i11);
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1619c
        /* renamed from: a */
        public void mo7190a(Uri uri) {
            this.f6284a.setLinkUri(uri);
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1619c
        /* renamed from: b */
        public void mo7191b(int i11) {
            this.f6284a.setFlags(i11);
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1619c
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new C1621e(this.f6284a.build()));
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1619c
        public void setExtras(Bundle bundle) {
            this.f6284a.setExtras(bundle);
        }
    }

    /* renamed from: androidx.core.view.ContentInfoCompat$c */
    public interface InterfaceC1619c {
        /* renamed from: a */
        void mo7190a(Uri uri);

        /* renamed from: b */
        void mo7191b(int i11);

        ContentInfoCompat build();

        void setExtras(Bundle bundle);
    }

    /* renamed from: androidx.core.view.ContentInfoCompat$d */
    public static final class C1620d implements InterfaceC1619c {

        /* renamed from: a */
        public ClipData f6285a;

        /* renamed from: b */
        public int f6286b;

        /* renamed from: c */
        public int f6287c;

        /* renamed from: d */
        public Uri f6288d;

        /* renamed from: e */
        public Bundle f6289e;

        public C1620d(ClipData clipData, int i11) {
            this.f6285a = clipData;
            this.f6286b = i11;
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1619c
        /* renamed from: a */
        public void mo7190a(Uri uri) {
            this.f6288d = uri;
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1619c
        /* renamed from: b */
        public void mo7191b(int i11) {
            this.f6287c = i11;
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1619c
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new C1623g(this));
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1619c
        public void setExtras(Bundle bundle) {
            this.f6289e = bundle;
        }
    }

    /* renamed from: androidx.core.view.ContentInfoCompat$e */
    public static final class C1621e implements InterfaceC1622f {

        /* renamed from: a */
        public final ContentInfo f6290a;

        public C1621e(ContentInfo contentInfo) {
            this.f6290a = C1670c.m7560a(AbstractC1614i.m7168g(contentInfo));
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1622f
        /* renamed from: a */
        public ContentInfo mo7192a() {
            return this.f6290a;
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1622f
        /* renamed from: b */
        public ClipData mo7193b() {
            return this.f6290a.getClip();
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1622f
        /* renamed from: c */
        public int mo7194c() {
            return this.f6290a.getFlags();
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1622f
        public int getSource() {
            return this.f6290a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f6290a + "}";
        }
    }

    /* renamed from: androidx.core.view.ContentInfoCompat$f */
    public interface InterfaceC1622f {
        /* renamed from: a */
        ContentInfo mo7192a();

        /* renamed from: b */
        ClipData mo7193b();

        /* renamed from: c */
        int mo7194c();

        int getSource();
    }

    /* renamed from: androidx.core.view.ContentInfoCompat$g */
    public static final class C1623g implements InterfaceC1622f {

        /* renamed from: a */
        public final ClipData f6291a;

        /* renamed from: b */
        public final int f6292b;

        /* renamed from: c */
        public final int f6293c;

        /* renamed from: d */
        public final Uri f6294d;

        /* renamed from: e */
        public final Bundle f6295e;

        public C1623g(C1620d c1620d) {
            this.f6291a = (ClipData) AbstractC1614i.m7168g(c1620d.f6285a);
            this.f6292b = AbstractC1614i.m7164c(c1620d.f6286b, 0, 5, "source");
            this.f6293c = AbstractC1614i.m7167f(c1620d.f6287c, 1);
            this.f6294d = c1620d.f6288d;
            this.f6295e = c1620d.f6289e;
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1622f
        /* renamed from: a */
        public ContentInfo mo7192a() {
            return null;
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1622f
        /* renamed from: b */
        public ClipData mo7193b() {
            return this.f6291a;
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1622f
        /* renamed from: c */
        public int mo7194c() {
            return this.f6293c;
        }

        @Override // androidx.core.view.ContentInfoCompat.InterfaceC1622f
        public int getSource() {
            return this.f6292b;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f6291a.getDescription());
            sb2.append(", source=");
            sb2.append(ContentInfoCompat.m7180e(this.f6292b));
            sb2.append(", flags=");
            sb2.append(ContentInfoCompat.m7179a(this.f6293c));
            if (this.f6294d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f6294d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f6295e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    public ContentInfoCompat(InterfaceC1622f interfaceC1622f) {
        this.f6282a = interfaceC1622f;
    }

    /* renamed from: a */
    public static String m7179a(int i11) {
        return (i11 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i11);
    }

    /* renamed from: e */
    public static String m7180e(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? String.valueOf(i11) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    /* renamed from: g */
    public static ContentInfoCompat m7181g(ContentInfo contentInfo) {
        return new ContentInfoCompat(new C1621e(contentInfo));
    }

    /* renamed from: b */
    public ClipData m7182b() {
        return this.f6282a.mo7193b();
    }

    /* renamed from: c */
    public int m7183c() {
        return this.f6282a.mo7194c();
    }

    /* renamed from: d */
    public int m7184d() {
        return this.f6282a.getSource();
    }

    /* renamed from: f */
    public ContentInfo m7185f() {
        ContentInfo contentInfoMo7192a = this.f6282a.mo7192a();
        Objects.requireNonNull(contentInfoMo7192a);
        C1670c.m7560a(contentInfoMo7192a);
        return contentInfoMo7192a;
    }

    public String toString() {
        return this.f6282a.toString();
    }
}
