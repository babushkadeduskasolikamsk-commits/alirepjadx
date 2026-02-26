package com.aliexpress.aer.core.network.model.request.parts;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p519qh.AbstractC20480c;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "", "mimeType", "", "<init>", "(Ljava/lang/String;)V", "getMimeType", "()Ljava/lang/String;", "Plain", "Json", "Form", "MultipartForm", "File", "RequestBody", "EmptyBody", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType$EmptyBody;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType$File;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType$Form;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType$Json;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType$MultipartForm;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType$Plain;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType$RequestBody;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class DataType {

    @NotNull
    private final String mimeType;

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/DataType$EmptyBody;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class EmptyBody extends DataType {

        @NotNull
        public static final EmptyBody INSTANCE = new EmptyBody();

        private EmptyBody() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof EmptyBody);
        }

        public int hashCode() {
            return -645941737;
        }

        @NotNull
        public String toString() {
            return "EmptyBody";
        }
    }

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/DataType$File;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getFile", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class File extends DataType {

        @NotNull
        private final java.io.File file;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public File(@NotNull java.io.File file) {
            super(String.valueOf(AbstractC20480c.m65481a(file)), null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
        }

        public static /* synthetic */ File copy$default(File file, java.io.File file2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                file2 = file.file;
            }
            return file.copy(file2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final java.io.File getFile() {
            return this.file;
        }

        @NotNull
        public final File copy(@NotNull java.io.File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new File(file);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof File) && Intrinsics.areEqual(this.file, ((File) other).file);
        }

        @NotNull
        public final java.io.File getFile() {
            return this.file;
        }

        public int hashCode() {
            return this.file.hashCode();
        }

        @NotNull
        public String toString() {
            return "File(file=" + this.file + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/DataType$Form;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", AgooConstants.MESSAGE_BODY, "", "<init>", "(Ljava/util/Map;)V", "getBody", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Form extends DataType {

        @NotNull
        private final Map<?, ?> body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Form(@NotNull Map<?, ?> body) {
            super(MimeType.FORM, null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.body = body;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Form copy$default(Form form, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                map = form.body;
            }
            return form.copy(map);
        }

        @NotNull
        public final Map<?, ?> component1() {
            return this.body;
        }

        @NotNull
        public final Form copy(@NotNull Map<?, ?> body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new Form(body);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Form) && Intrinsics.areEqual(this.body, ((Form) other).body);
        }

        @NotNull
        public final Map<?, ?> getBody() {
            return this.body;
        }

        public int hashCode() {
            return this.body.hashCode();
        }

        @NotNull
        public String toString() {
            return "Form(body=" + this.body + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/DataType$Json;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", AgooConstants.MESSAGE_BODY, "", "<init>", "(Ljava/lang/Object;)V", "getBody", "()Ljava/lang/Object;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Json extends DataType {

        @NotNull
        private final Object body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Json(@NotNull Object body) {
            super(MimeType.JSON, null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.body = body;
        }

        public static /* synthetic */ Json copy$default(Json json, Object obj, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                obj = json.body;
            }
            return json.copy(obj);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Object getBody() {
            return this.body;
        }

        @NotNull
        public final Json copy(@NotNull Object body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new Json(body);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Json) && Intrinsics.areEqual(this.body, ((Json) other).body);
        }

        @NotNull
        public final Object getBody() {
            return this.body;
        }

        public int hashCode() {
            return this.body.hashCode();
        }

        @NotNull
        public String toString() {
            return "Json(body=" + this.body + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/DataType$MultipartForm;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getFile", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class MultipartForm extends DataType {

        @NotNull
        private final java.io.File file;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipartForm(@NotNull java.io.File file) {
            super(MimeType.MULTIPART_FORM, null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
        }

        public static /* synthetic */ MultipartForm copy$default(MultipartForm multipartForm, java.io.File file, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                file = multipartForm.file;
            }
            return multipartForm.copy(file);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final java.io.File getFile() {
            return this.file;
        }

        @NotNull
        public final MultipartForm copy(@NotNull java.io.File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new MultipartForm(file);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultipartForm) && Intrinsics.areEqual(this.file, ((MultipartForm) other).file);
        }

        @NotNull
        public final java.io.File getFile() {
            return this.file;
        }

        public int hashCode() {
            return this.file.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultipartForm(file=" + this.file + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/DataType$Plain;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", AgooConstants.MESSAGE_BODY, "", "<init>", "(Ljava/lang/Object;)V", "getBody", "()Ljava/lang/Object;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Plain extends DataType {

        @NotNull
        private final Object body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Plain(@NotNull Object body) {
            super(MimeType.TEXT, null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.body = body;
        }

        public static /* synthetic */ Plain copy$default(Plain plain, Object obj, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                obj = plain.body;
            }
            return plain.copy(obj);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Object getBody() {
            return this.body;
        }

        @NotNull
        public final Plain copy(@NotNull Object body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new Plain(body);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Plain) && Intrinsics.areEqual(this.body, ((Plain) other).body);
        }

        @NotNull
        public final Object getBody() {
            return this.body;
        }

        public int hashCode() {
            return this.body.hashCode();
        }

        @NotNull
        public String toString() {
            return "Plain(body=" + this.body + ")";
        }
    }

    @Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/DataType$RequestBody;", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "Lokhttp3/z;", "Lcom/aliexpress/aer/core/network/network/OkRequestBody;", "requestBody", "<init>", "(Lokhttp3/z;)V", "component1", "()Lokhttp3/z;", "copy", "(Lokhttp3/z;)Lcom/aliexpress/aer/core/network/model/request/parts/DataType$RequestBody;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lokhttp3/z;", "getRequestBody", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody extends DataType {

        @NotNull
        private final AbstractC19771z requestBody;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestBody(@NotNull AbstractC19771z requestBody) {
            super(null, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            this.requestBody = requestBody;
        }

        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, AbstractC19771z abstractC19771z, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                abstractC19771z = requestBody.requestBody;
            }
            return requestBody.copy(abstractC19771z);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final AbstractC19771z getRequestBody() {
            return this.requestBody;
        }

        @NotNull
        public final RequestBody copy(@NotNull AbstractC19771z requestBody) {
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            return new RequestBody(requestBody);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestBody) && Intrinsics.areEqual(this.requestBody, ((RequestBody) other).requestBody);
        }

        @NotNull
        public final AbstractC19771z getRequestBody() {
            return this.requestBody;
        }

        public int hashCode() {
            return this.requestBody.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestBody(requestBody=" + this.requestBody + ")";
        }
    }

    public /* synthetic */ DataType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getMimeType() {
        return this.mimeType;
    }

    private DataType(String str) {
        this.mimeType = str;
    }

    public /* synthetic */ DataType(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, null);
    }
}
