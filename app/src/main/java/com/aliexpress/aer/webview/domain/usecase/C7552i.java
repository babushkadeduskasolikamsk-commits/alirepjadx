package com.aliexpress.aer.webview.domain.usecase;

import android.webkit.WebChromeClient;
import com.aliexpress.aer.core.mediapicker.model.GalleryInput;
import com.aliexpress.aer.core.mediapicker.model.MediaInputType;
import io.C16826b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import no.InterfaceC19490a;
import no.InterfaceC19492c;
import p248go.C14936a;
import p350k0.C17622e;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.i */
/* loaded from: classes4.dex */
public final class C7552i {

    /* renamed from: a */
    public final InterfaceC19490a f23421a;

    /* renamed from: b */
    public final InterfaceC19492c f23422b;

    /* renamed from: c */
    public final C14936a f23423c;

    public C7552i(InterfaceC19490a mediaProvider, InterfaceC19492c toastProvider, C14936a analyticsService) {
        Intrinsics.checkNotNullParameter(mediaProvider, "mediaProvider");
        Intrinsics.checkNotNullParameter(toastProvider, "toastProvider");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.f23421a = mediaProvider;
        this.f23422b = toastProvider;
        this.f23423c = analyticsService;
    }

    /* renamed from: a */
    public final boolean m28604a(WebChromeClient.FileChooserParams fileChooserParams) {
        Object obj;
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        Intrinsics.checkNotNullExpressionValue(acceptTypes, "getAcceptTypes(...)");
        int length = acceptTypes.length;
        int i11 = 0;
        while (true) {
            obj = null;
            if (i11 >= length) {
                break;
            }
            String str = acceptTypes[i11];
            Iterator it = C16826b.f49181a.m55696a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Intrinsics.checkNotNull(str);
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) next, false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
            if (obj != null) {
                obj = str;
                break;
            }
            i11++;
        }
        return obj != null;
    }

    /* renamed from: b */
    public final boolean m28605b(WebChromeClient.FileChooserParams fileChooserParams) {
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        Intrinsics.checkNotNullExpressionValue(acceptTypes, "getAcceptTypes(...)");
        return ArraysKt.contains(acceptTypes, ".pdf");
    }

    /* renamed from: c */
    public final boolean m28606c(WebChromeClient.FileChooserParams fileChooserParams) {
        Object obj;
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        Intrinsics.checkNotNullExpressionValue(acceptTypes, "getAcceptTypes(...)");
        int length = acceptTypes.length;
        int i11 = 0;
        while (true) {
            obj = null;
            if (i11 >= length) {
                break;
            }
            String str = acceptTypes[i11];
            Iterator it = C16826b.f49181a.m55697b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Intrinsics.checkNotNull(str);
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) next, false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
            if (obj != null) {
                obj = str;
                break;
            }
            i11++;
        }
        return obj != null;
    }

    /* renamed from: d */
    public final boolean m28607d(WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkNotNullParameter(fileChooserParams, "fileChooserParams");
        try {
            if (fileChooserParams.isCaptureEnabled()) {
                this.f23421a.mo28872b();
            } else {
                boolean zM28608e = m28608e(fileChooserParams);
                boolean zM28604a = m28604a(fileChooserParams);
                boolean zM28606c = m28606c(fileChooserParams);
                boolean zM28605b = m28605b(fileChooserParams);
                if ((zM28604a || zM28606c) && !zM28605b) {
                    this.f23421a.mo28873c(zM28606c ? C17622e.b.f50815a : C17622e.c.f50816a, zM28608e);
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (zM28604a) {
                        arrayList.add(MediaInputType.IMAGE);
                    }
                    if (zM28606c) {
                        arrayList.add(MediaInputType.VIDEO);
                    }
                    if (zM28605b) {
                        arrayList.add(MediaInputType.PDF);
                    }
                    this.f23421a.mo28871a(new GalleryInput(zM28608e, true, arrayList));
                }
            }
            return true;
        } catch (Exception e11) {
            this.f23423c.m52292c("handleShowFileChooser failed: cannot open media launcher", e11);
            this.f23422b.mo28874a();
            return false;
        }
    }

    /* renamed from: e */
    public final boolean m28608e(WebChromeClient.FileChooserParams fileChooserParams) {
        return fileChooserParams.getMode() == 1;
    }
}
