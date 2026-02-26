package com.aliexpress.aer.webview.presentation.fragment;

import android.net.Uri;
import com.aliexpress.aer.core.mediapicker.model.GalleryInput;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18514w;
import p194eo.AbstractC14282g;
import p194eo.C14283h;
import p350k0.C17622e;

/* renamed from: com.aliexpress.aer.webview.presentation.fragment.a */
/* loaded from: classes4.dex */
public interface InterfaceC7582a {

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$a */
    public static final class a implements InterfaceC7582a {

        /* renamed from: a */
        public static final a f23517a = new a();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -1767754433;
        }

        public String toString() {
            return "Back";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$b */
    public static final class b implements InterfaceC7582a {

        /* renamed from: a */
        public final Uri f23518a;

        public b(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f23518a = uri;
        }

        /* renamed from: a */
        public final Uri m28875a() {
            return this.f23518a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$c */
    public static final class c implements InterfaceC7582a {

        /* renamed from: a */
        public static final c f23519a = new c();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -340784824;
        }

        public String toString() {
            return "CaptchaVerifySuccess";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$d */
    public static final class d implements InterfaceC7582a {

        /* renamed from: a */
        public static final d f23520a = new d();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return 1035450528;
        }

        public String toString() {
            return "Close";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$e */
    public static final class e implements InterfaceC7582a {

        /* renamed from: a */
        public final String f23521a;

        public e(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.f23521a = text;
        }

        /* renamed from: a */
        public final String m28876a() {
            return this.f23521a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$f */
    public static final class f implements InterfaceC7582a {

        /* renamed from: a */
        public static final f f23522a = new f();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return -724084464;
        }

        public String toString() {
            return "LaunchCamera";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$g */
    public static final class g implements InterfaceC7582a {

        /* renamed from: a */
        public final GalleryInput f23523a;

        public g(GalleryInput galleryInput) {
            Intrinsics.checkNotNullParameter(galleryInput, "galleryInput");
            this.f23523a = galleryInput;
        }

        /* renamed from: a */
        public final GalleryInput m28877a() {
            return this.f23523a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$h */
    public static final class h implements InterfaceC7582a {

        /* renamed from: a */
        public final C17622e.d f23524a;

        /* renamed from: b */
        public final boolean f23525b;

        public h(C17622e.d mediaType, boolean z11) {
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            this.f23524a = mediaType;
            this.f23525b = z11;
        }

        /* renamed from: a */
        public final C17622e.d m28878a() {
            return this.f23524a;
        }

        /* renamed from: b */
        public final boolean m28879b() {
            return this.f23525b;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$i */
    public static final class i implements InterfaceC7582a {

        /* renamed from: a */
        public final String f23526a;

        public i(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f23526a = url;
        }

        /* renamed from: a */
        public final String m28880a() {
            return this.f23526a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$j */
    public static final class j implements InterfaceC7582a {

        /* renamed from: a */
        public final MediaResult f23527a;

        public j(MediaResult mediaResult) {
            Intrinsics.checkNotNullParameter(mediaResult, "mediaResult");
            this.f23527a = mediaResult;
        }

        /* renamed from: a */
        public final MediaResult m28881a() {
            return this.f23527a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$k */
    public static final class k implements InterfaceC7582a {

        /* renamed from: a */
        public static final k f23528a = new k();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof k);
        }

        public int hashCode() {
            return -1580129950;
        }

        public String toString() {
            return "OpenAppSettings";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$l */
    public static final class l implements InterfaceC7582a {

        /* renamed from: a */
        public final File f23529a;

        /* renamed from: b */
        public final String f23530b;

        public l(File file, String mimeType) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.f23529a = file;
            this.f23530b = mimeType;
        }

        /* renamed from: a */
        public final File m28882a() {
            return this.f23529a;
        }

        /* renamed from: b */
        public final String m28883b() {
            return this.f23530b;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$m */
    public static final class m implements InterfaceC7582a {

        /* renamed from: a */
        public final String f23531a;

        public m(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f23531a = url;
        }

        /* renamed from: a */
        public final String m28884a() {
            return this.f23531a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$n */
    public static final class n implements InterfaceC7582a {

        /* renamed from: a */
        public final AbstractC14282g f23532a;

        /* renamed from: b */
        public final String f23533b;

        /* renamed from: c */
        public final String f23534c;

        public n(AbstractC14282g reason, String url, String toolbarColorHex) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(toolbarColorHex, "toolbarColorHex");
            this.f23532a = reason;
            this.f23533b = url;
            this.f23534c = toolbarColorHex;
        }

        /* renamed from: a */
        public final AbstractC14282g m28885a() {
            return this.f23532a;
        }

        /* renamed from: b */
        public final String m28886b() {
            return this.f23534c;
        }

        /* renamed from: c */
        public final String m28887c() {
            return this.f23533b;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$o */
    public static final class o implements InterfaceC7582a {

        /* renamed from: a */
        public final String f23535a;

        /* renamed from: b */
        public final byte[] f23536b;

        public o(String url, byte[] postData) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(postData, "postData");
            this.f23535a = url;
            this.f23536b = postData;
        }

        /* renamed from: a */
        public final byte[] m28888a() {
            return this.f23536b;
        }

        /* renamed from: b */
        public final String m28889b() {
            return this.f23535a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$p */
    public static final class p implements InterfaceC7582a {

        /* renamed from: a */
        public static final p f23537a = new p();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof p);
        }

        public int hashCode() {
            return -1708474190;
        }

        public String toString() {
            return "RefreshPage";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$q */
    public static final class q implements InterfaceC7582a {

        /* renamed from: a */
        public final Continuation f23538a;

        public q(Continuation onRequestResponded) {
            Intrinsics.checkNotNullParameter(onRequestResponded, "onRequestResponded");
            this.f23538a = onRequestResponded;
        }

        /* renamed from: a */
        public final Continuation m28890a() {
            return this.f23538a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$r */
    public static final class r implements InterfaceC7582a {

        /* renamed from: a */
        public static final r f23539a = new r();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof r);
        }

        public int hashCode() {
            return -1378632502;
        }

        public String toString() {
            return "SessionVerifyFinish";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$s */
    public static final class s implements InterfaceC7582a {

        /* renamed from: a */
        public static final s f23540a = new s();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof s);
        }

        public int hashCode() {
            return -1201519167;
        }

        public String toString() {
            return "SessionVerifyLogout";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$t */
    public static final class t implements InterfaceC7582a {

        /* renamed from: a */
        public final C14283h f23541a;

        /* renamed from: b */
        public final File f23542b;

        /* renamed from: c */
        public final String f23543c;

        public t(C14283h share, File file, String mimeType) {
            Intrinsics.checkNotNullParameter(share, "share");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.f23541a = share;
            this.f23542b = file;
            this.f23543c = mimeType;
        }

        /* renamed from: a */
        public final File m28891a() {
            return this.f23542b;
        }

        /* renamed from: b */
        public final String m28892b() {
            return this.f23543c;
        }

        /* renamed from: c */
        public final C14283h m28893c() {
            return this.f23541a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$u */
    public static final class u implements InterfaceC7582a {

        /* renamed from: a */
        public final C14283h f23544a;

        public u(C14283h share) {
            Intrinsics.checkNotNullParameter(share, "share");
            this.f23544a = share;
        }

        /* renamed from: a */
        public final C14283h m28894a() {
            return this.f23544a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$v */
    public static final class v implements InterfaceC7582a {

        /* renamed from: a */
        public final C14283h f23545a;

        public v(C14283h share) {
            Intrinsics.checkNotNullParameter(share, "share");
            this.f23545a = share;
        }

        /* renamed from: a */
        public final C14283h m28895a() {
            return this.f23545a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$w */
    public static final class w implements InterfaceC7582a {

        /* renamed from: a */
        public final InterfaceC18514w f23546a;

        public w(InterfaceC18514w result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.f23546a = result;
        }

        /* renamed from: a */
        public final InterfaceC18514w m28896a() {
            return this.f23546a;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.a$x */
    public static final class x implements InterfaceC7582a {

        /* renamed from: a */
        public static final x f23547a = new x();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof x);
        }

        public int hashCode() {
            return -947993421;
        }

        public String toString() {
            return "ShowSomethingWentWrongToast";
        }
    }
}
