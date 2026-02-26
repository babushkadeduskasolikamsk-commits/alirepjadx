package com.aliexpress.app.init.fusion.function;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.mediapicker.processor.ImageProcessor;
import com.aliexpress.aer.core.mediapicker.processor.InterfaceC4932a;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.fusion.functions.InterfaceC8684c;
import com.google.gson.annotations.SerializedName;
import gh.AbstractC14850c;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kw.InterfaceC18801k;
import org.jetbrains.annotations.NotNull;
import p185ed.InterfaceC14221a;
import ph.C20195i;

/* loaded from: classes.dex */
public final class MultipartRequestFusionFunction implements InterfaceC8684c {

    /* renamed from: d */
    public static final C7699a f23755d = new C7699a(null);

    /* renamed from: a */
    public final ClientCompat f23756a = AbstractC4595a.m19235a(C4603d.f16735t.m19291n());

    /* renamed from: b */
    public final InterfaceC4932a f23757b = new ImageProcessor();

    /* renamed from: c */
    public final String f23758c = "multipartRequest";

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/app/init/fusion/function/MultipartRequestFusionFunction$CannotDeleteSelectedImageFileException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "filePath", "", "<init>", "(Ljava/lang/String;)V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class CannotDeleteSelectedImageFileException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CannotDeleteSelectedImageFileException(@NotNull String filePath) {
            super("Cannot delete selected image file = " + filePath);
            Intrinsics.checkNotNullParameter(filePath, "filePath");
        }
    }

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/app/init/fusion/function/MultipartRequestFusionFunction$NetworkResponse;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final /* data */ class NetworkResponse {

        @SerializedName("url")
        @NotNull
        private final String url;

        public NetworkResponse(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NetworkResponse) && Intrinsics.areEqual(this.url, ((NetworkResponse) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "NetworkResponse(url=" + this.url + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/app/init/fusion/function/MultipartRequestFusionFunction$UndefinedCompressImageException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class UndefinedCompressImageException extends Exception {
        public UndefinedCompressImageException() {
            super("Something went wrong when compress image");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/app/init/fusion/function/MultipartRequestFusionFunction$UndefinedUploadImageException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class UndefinedUploadImageException extends Exception {

        @NotNull
        private final Throwable cause;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UndefinedUploadImageException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
        }

        @Override // java.lang.Throwable
        @NotNull
        public Throwable getCause() {
            return this.cause;
        }
    }

    /* renamed from: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$a */
    public static final class C7699a {
        public /* synthetic */ C7699a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7699a() {
        }
    }

    /* renamed from: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$b */
    /* loaded from: classes4.dex */
    public static final class C7700b extends AbstractC14850c {

        /* renamed from: d */
        public final Class f23759d;

        /* renamed from: e */
        public final Task.Post f23760e;

        /* renamed from: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$b$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ String f23761a;

            /* renamed from: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$b$a$a, reason: collision with other inner class name */
            public static final class C23674a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ String f23762a;

                public C23674a(String str) {
                    this.f23762a = str;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return this.f23762a;
                }
            }

            public a(String str) {
                this.f23761a = str;
            }

            /* renamed from: a */
            public final void m29165a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new C23674a(this.f23761a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m29165a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C7700b(String path, File file) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(file, "file");
            this.f23759d = C7702d.class;
            new C20195i();
            this.f23760e = new Task.Post(new DataType.MultipartForm(file));
            m52098a(new a(path));
        }

        @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Task.Post getTask() {
            return this.f23760e;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f23759d;
        }
    }

    /* renamed from: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$c */
    /* loaded from: classes4.dex */
    public static final class C7701c implements InterfaceC0180a {

        /* renamed from: i */
        public static final a f23763i = new a(null);

        /* renamed from: a */
        public final String f23764a;

        /* renamed from: b */
        public InterfaceC14221a f23765b;

        /* renamed from: c */
        public final int f23766c;

        /* renamed from: d */
        public final Unit f23767d;

        /* renamed from: e */
        public final Class f23768e;

        /* renamed from: f */
        public final Map f23769f;

        /* renamed from: g */
        public final String f23770g;

        /* renamed from: h */
        public final Method f23771h;

        /* renamed from: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public C7701c(String url, InterfaceC14221a interfaceC14221a) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f23764a = url;
            this.f23765b = interfaceC14221a;
            this.f23767d = Unit.INSTANCE;
            this.f23768e = NetworkResponse.class;
            this.f23769f = MapsKt.emptyMap();
            this.f23770g = "UploadFile";
            this.f23771h = Method.POST;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit getBody() {
            return this.f23767d;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f23766c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f23765b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f23769f;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f23770g;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f23771h;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f23768e;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f23764a;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f23765b = interfaceC14221a;
        }
    }

    /* renamed from: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$d */
    /* loaded from: classes4.dex */
    public static final class C7702d {
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new MultipartRequestFusionFunction$eval$1(args, this, uiController, null), 3, null);
        return null;
    }

    /* renamed from: e */
    public final boolean m29162e(File file, int i11) {
        return file.length() / ((long) 1024) > ((long) (i11 * 1024));
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23758c;
    }
}
