package com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import androidx.core.app.C1550x;
import androidx.core.content.FileProvider;
import com.fusion.functions.InterfaceC8684c;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.p369io.FilesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kw.C18797g;
import kw.C18800j;
import kw.InterfaceC18801k;
import s30.C21415i;

/* loaded from: classes.dex */
public final class ShareImageFunction implements InterfaceC8684c {

    /* renamed from: d */
    public static final C5050a f17805d = new C5050a(null);

    /* renamed from: a */
    public final Context f17806a;

    /* renamed from: b */
    public final InterfaceC18448n0 f17807b;

    /* renamed from: c */
    public final String f17808c;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction$a */
    public static final class C5050a {
        public /* synthetic */ C5050a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5050a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction$b */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C5051b {

        /* renamed from: a */
        public static final /* synthetic */ EnumEntries f17809a = EnumEntriesKt.enumEntries(Bitmap.CompressFormat.values());
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction$c */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC5052c {

        /* renamed from: a */
        public final String f17810a;

        /* renamed from: b */
        public final String f17811b;

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction$c$a */
        public static final class a extends AbstractC5052c {

            /* renamed from: c */
            public final String f17812c;

            /* JADX WARN: Illegal instructions before constructor call */
            public a(String rawValue, String extension) {
                Intrinsics.checkNotNullParameter(rawValue, "rawValue");
                Intrinsics.checkNotNullParameter(extension, "extension");
                String strSubstring = rawValue.substring(0, 8);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                super(strSubstring, extension, null);
                this.f17812c = rawValue;
            }

            /* renamed from: b */
            public final String m20890b() {
                return this.f17812c;
            }
        }

        public /* synthetic */ AbstractC5052c(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        /* renamed from: a */
        public final String m20889a() {
            return this.f17811b;
        }

        public String toString() {
            return this.f17810a + "." + this.f17811b;
        }

        public AbstractC5052c(String str, String str2) {
            this.f17810a = str;
            this.f17811b = str2;
        }
    }

    public ShareImageFunction(Context context, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f17806a = context;
        this.f17807b = scope;
        this.f17808c = "share_image";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        String strM60492c;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j != null && (strM60492c = c18800j.m60492c()) != null) {
            InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
            C18797g c18797g = interfaceC18801kM32886e2 instanceof C18797g ? (C18797g) interfaceC18801kM32886e2 : null;
            Object objValueOf = c18797g != null ? Long.valueOf(c18797g.m60486c()) : 100;
            AbstractC5052c abstractC5052cM20888j = m20888j(strM60492c);
            if (abstractC5052cM20888j == null) {
                return null;
            }
            AbstractC18431j.m59116d(this.f17807b, C18527z0.m59437b(), null, new ShareImageFunction$eval$1(this, abstractC5052cM20888j, objValueOf, null), 2, null);
        }
        return null;
    }

    /* renamed from: e */
    public final void m20883e() {
        File file = new File(this.f17806a.getFilesDir(), "share-image");
        File[] fileArrListFiles = file.listFiles();
        long length = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                length += file2.length();
            }
        }
        if (length < 5120) {
            return;
        }
        FilesKt.deleteRecursively(file);
    }

    /* renamed from: f */
    public final boolean m20884f(String str) {
        return StringsKt.startsWith$default(str, "data:image", false, 2, (Object) null);
    }

    /* renamed from: g */
    public final void m20885g(Uri uri) {
        C1550x c1550xM6882a = new C1550x(this.f17806a).m6888g("image/*").m6882a(uri);
        c1550xM6882a.m6885d().addFlags(1);
        c1550xM6882a.m6889h();
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17808c;
    }

    /* renamed from: h */
    public final Uri m20886h(AbstractC5052c abstractC5052c, int i11) {
        Object next;
        Bitmap bitmapM20887i = m20887i(abstractC5052c);
        try {
            File file = new File(this.f17806a.getFilesDir(), "share-image");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, abstractC5052c.toString());
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                Iterator<E> it = C5051b.f17809a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String lowerCase = ((Bitmap.CompressFormat) next).name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase, abstractC5052c.m20889a())) {
                        break;
                    }
                }
                Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) next;
                if (compressFormat == null) {
                    compressFormat = Bitmap.CompressFormat.JPEG;
                }
                bitmapM20887i.compress(compressFormat, i11, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                Context context = this.f17806a;
                return FileProvider.getUriForFile(context, context.getPackageName() + ".share-image-file-provider", file2);
            } finally {
            }
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(e11);
            return null;
        }
    }

    /* renamed from: i */
    public final Bitmap m20887i(AbstractC5052c abstractC5052c) {
        if (!(abstractC5052c instanceof AbstractC5052c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        byte[] bArrDecode = Base64.decode(((AbstractC5052c.a) abstractC5052c).m20890b(), 0);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    /* renamed from: j */
    public final AbstractC5052c m20888j(String str) {
        if (!m20884f(str)) {
            C21415i.m68740b().m68743e(new UnsupportedOperationException("Share image supports only base64 format fow now"));
            return null;
        }
        String strSubstring = str.substring(StringsKt.indexOf$default((CharSequence) str, ',', 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring).toString();
        String strSubstring2 = str.substring(StringsKt.indexOf$default((CharSequence) str, "image/", 0, false, 6, (Object) null) + 6, StringsKt.indexOf$default((CharSequence) str, ';', 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return new AbstractC5052c.a(string, strSubstring2);
    }
}
