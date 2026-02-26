package org.jetbrains.kotlin.konan.util;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.p369io.CloseableKt;
import kotlin.p369io.FileAlreadyExistsException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 72\u00020\u0001:\u0004789:Bp\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012U\b\u0002\u0010\u0006\u001aO\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007j\u0004\u0018\u0001`\u000f¢\u0006\u0002\u0010\u0010J8\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J \u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020'2\b\b\u0002\u0010-\u001a\u00020.J \u0010/\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u00102\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020#2\u0006\u0010&\u001a\u00020'H\u0002J(\u00103\u001a\u00020\u000e*\u0002012\u0006\u0010\"\u001a\u00020#2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020)05H\u0002J\u001e\u00103\u001a\u00020\u000e*\u0002012\u0006\u00106\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020#H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cRW\u0010\u001d\u001aK\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007j\u0002`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001e\u001a\u00020\b*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006;"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyDownloader;", "", "maxAttempts", "", "attemptIntervalMs", "", "customProgressCallback", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "url", "currentBytes", "totalBytes", "", "Lorg/jetbrains/kotlin/konan/util/ProgressCallback;", "(IJLkotlin/jvm/functions/Function3;)V", "getAttemptIntervalMs", "()J", "setAttemptIntervalMs", "(J)V", "executor", "Ljava/util/concurrent/ExecutorCompletionService;", "getExecutor", "()Ljava/util/concurrent/ExecutorCompletionService;", "getMaxAttempts", "()I", "setMaxAttempts", "(I)V", "progressCallback", "humanReadable", "getHumanReadable", "(J)Ljava/lang/String;", "doDownload", "originalUrl", "Ljava/net/URL;", "connection", "Ljava/net/URLConnection;", "tmpFile", "Ljava/io/File;", "append", "", "download", "source", "destination", "replace", "Lorg/jetbrains/kotlin/konan/util/DependencyDownloader$ReplacingMode;", "resumeDownload", "originalConnection", "Ljava/net/HttpURLConnection;", "tryDownload", "checkHTTPResponse", "predicate", "Lkotlin/Function1;", "expected", "Companion", "DownloadingProgress", "HTTPResponseException", "ReplacingMode", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class DependencyDownloader {
    public static final long DEFAULT_ATTEMPT_INTERVAL_MS = 3000;
    public static final int DEFAULT_MAX_ATTEMPTS = 10;

    @NotNull
    public static final String TMP_SUFFIX = "part";
    private long attemptIntervalMs;

    @NotNull
    private final ExecutorCompletionService<Unit> executor;
    private int maxAttempts;

    @NotNull
    private final Function3<String, Long, Long, Unit> progressCallback;

    @Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\f"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyDownloader$DownloadingProgress;", "", "currentBytes", "", "(J)V", "getCurrentBytes", "()J", "setCurrentBytes", "update", "", "readBytes", "", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DownloadingProgress {
        private volatile long currentBytes;

        public DownloadingProgress(long j11) {
            this.currentBytes = j11;
        }

        public final long getCurrentBytes() {
            return this.currentBytes;
        }

        public final void setCurrentBytes(long j11) {
            this.currentBytes = j11;
        }

        public final void update(int readBytes) {
            this.currentBytes += readBytes;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyDownloader$HTTPResponseException;", "Ljava/io/IOException;", "url", "Ljava/net/URL;", "responseCode", "", "(Ljava/net/URL;I)V", "getResponseCode", "()I", "getUrl", "()Ljava/net/URL;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class HTTPResponseException extends IOException {
        private final int responseCode;

        @NotNull
        private final URL url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HTTPResponseException(@NotNull URL url, int i11) {
            super("Server returned HTTP response code: " + i11 + " for URL: " + url);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.responseCode = i11;
        }

        public final int getResponseCode() {
            return this.responseCode;
        }

        @NotNull
        public final URL getUrl() {
            return this.url;
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyDownloader$ReplacingMode;", "", "(Ljava/lang/String;I)V", "REPLACE", "THROW", "RETURN_EXISTING", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public enum ReplacingMode {
        REPLACE,
        THROW,
        RETURN_EXISTING
    }

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReplacingMode.values().length];
            try {
                iArr[ReplacingMode.RETURN_EXISTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReplacingMode.THROW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReplacingMode.REPLACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DependencyDownloader() {
        this(0, 0L, null, 7, null);
    }

    private final void checkHTTPResponse(HttpURLConnection httpURLConnection, int i11, URL url) throws HTTPResponseException {
        if (httpURLConnection.getResponseCode() != i11) {
            throw new HTTPResponseException(url, httpURLConnection.getResponseCode());
        }
    }

    public static /* synthetic */ void checkHTTPResponse$default(DependencyDownloader dependencyDownloader, HttpURLConnection httpURLConnection, int i11, URL url, int i12, Object obj) throws HTTPResponseException {
        if ((i12 & 2) != 0) {
            url = httpURLConnection.getURL();
            Intrinsics.checkNotNullExpressionValue(url, "url");
        }
        dependencyDownloader.checkHTTPResponse(httpURLConnection, i11, url);
    }

    private final void doDownload(URL originalUrl, final URLConnection connection, final File tmpFile, long currentBytes, final long totalBytes, final boolean append) throws Throwable {
        Future<Unit> futurePoll;
        final DownloadingProgress downloadingProgress = new DownloadingProgress(currentBytes);
        this.executor.submit(new Callable() { // from class: org.jetbrains.kotlin.konan.util.DependencyDownloader.doDownload.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() throws IOException {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() throws IOException {
                InputStream inputStream = connection.getInputStream();
                File file = tmpFile;
                boolean z11 = append;
                DownloadingProgress downloadingProgress2 = downloadingProgress;
                long j11 = totalBytes;
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file, z11);
                    try {
                        byte[] bArr = new byte[8192];
                        for (int i11 = inputStream.read(bArr); i11 != -1; i11 = inputStream.read(bArr)) {
                            if (Thread.interrupted()) {
                                throw new InterruptedException();
                            }
                            fileOutputStream.write(bArr, 0, i11);
                            downloadingProgress2.update(i11);
                        }
                        if (downloadingProgress2.getCurrentBytes() != j11) {
                            throw new EOFException("The stream closed before end of downloading.");
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStream, null);
                    } finally {
                    }
                } finally {
                }
            }
        });
        do {
            Function3<String, Long, Long, Unit> function3 = this.progressCallback;
            String string = originalUrl.toString();
            Intrinsics.checkNotNullExpressionValue(string, "originalUrl.toString()");
            function3.invoke(string, Long.valueOf(downloadingProgress.getCurrentBytes()), Long.valueOf(totalBytes));
            futurePoll = this.executor.poll(1L, TimeUnit.SECONDS);
        } while (futurePoll == null);
        Function3<String, Long, Long, Unit> function32 = this.progressCallback;
        String string2 = originalUrl.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "originalUrl.toString()");
        function32.invoke(string2, Long.valueOf(downloadingProgress.getCurrentBytes()), Long.valueOf(totalBytes));
        try {
            futurePoll.get();
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }

    public static /* synthetic */ File download$default(DependencyDownloader dependencyDownloader, URL url, File file, ReplacingMode replacingMode, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            replacingMode = ReplacingMode.RETURN_EXISTING;
        }
        return dependencyDownloader.download(url, file, replacingMode);
    }

    private final String getHumanReadable(long j11) {
        if (j11 < 0) {
            return "-";
        }
        if (j11 < 1024) {
            return j11 + " bytes";
        }
        double d11 = j11;
        int iLog = (int) (Math.log(d11) / Math.log(1024.0d));
        String str = String.format("%.1f %siB", Arrays.copyOf(new Object[]{Double.valueOf(d11 / Math.pow(1024.0d, iLog)), Character.valueOf("kMGTPE".charAt(iLog - 1))}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void resumeDownload(URL originalUrl, HttpURLConnection originalConnection, File tmpFile) throws Throwable {
        originalConnection.connect();
        long contentLengthLong = originalConnection.getContentLengthLong();
        long length = tmpFile.length();
        if (length >= contentLengthLong || !Intrinsics.areEqual(originalConnection.getHeaderField("Accept-Ranges"), "bytes")) {
            doDownload(originalUrl, originalConnection, tmpFile, 0L, contentLengthLong, false);
            return;
        }
        originalConnection.disconnect();
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(originalUrl.openConnection());
        Intrinsics.checkNotNull(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        httpURLConnection.setRequestProperty("range", "bytes=" + length + '-');
        httpURLConnection.connect();
        checkHTTPResponse(httpURLConnection, originalUrl, new Function1<Integer, Boolean>() { // from class: org.jetbrains.kotlin.konan.util.DependencyDownloader.resumeDownload.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Boolean invoke(int i11) {
                return Boolean.valueOf(i11 == 206 || i11 == 200);
            }
        });
        doDownload(originalUrl, httpURLConnection, tmpFile, length, contentLengthLong, true);
    }

    private final void tryDownload(URL url, File tmpFile) throws Throwable {
        URLConnection connection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
        boolean z11 = connection instanceof HttpURLConnection;
        HttpURLConnection httpURLConnection = z11 ? (HttpURLConnection) connection : null;
        if (httpURLConnection != null) {
            checkHTTPResponse(httpURLConnection, 200, url);
        }
        if (z11 && tmpFile.exists()) {
            resumeDownload(url, (HttpURLConnection) connection, tmpFile);
            return;
        }
        connection.connect();
        long contentLengthLong = connection.getContentLengthLong();
        Intrinsics.checkNotNullExpressionValue(connection, "connection");
        doDownload(url, connection, tmpFile, 0L, contentLengthLong, false);
    }

    @NotNull
    public final File download(@NotNull final URL source, @NotNull File destination, @NotNull ReplacingMode replace) throws Throwable {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(replace, "replace");
        if (destination.exists()) {
            int i11 = WhenMappings.$EnumSwitchMapping$0[replace.ordinal()];
            if (i11 == 1) {
                return destination;
            }
            if (i11 == 2) {
                throw new FileAlreadyExistsException(destination, null, null, 6, null);
            }
        }
        File file = new File(destination.getCanonicalPath() + ".part");
        if (file.isDirectory()) {
            throw new IllegalStateException(("A temporary file is a directory: " + file.getCanonicalPath() + ". Remove it and try again.").toString());
        }
        if (destination.isDirectory()) {
            throw new IllegalStateException(("The destination file is a directory: " + destination.getCanonicalPath() + ". Remove it and try again.").toString());
        }
        System.out.println((Object) ("Downloading dependency " + source + " to " + destination));
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        final Ref.LongRef longRef = new Ref.LongRef();
        Function1<Exception, Unit> function1 = new Function1<Exception, Unit>() { // from class: org.jetbrains.kotlin.konan.util.DependencyDownloader$download$handleException$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) throws Exception {
                invoke2(exc);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Exception e11) throws Exception {
                Intrinsics.checkNotNullParameter(e11, "e");
                if (intRef.element >= this.getMaxAttempts()) {
                    throw e11;
                }
                intRef.element++;
                longRef.element += this.getAttemptIntervalMs();
                System.out.println((Object) ("Cannot download a dependency " + source + ": " + e11 + "\nWaiting " + (longRef.element / 1000) + " sec and trying again (attempt: " + intRef.element + '/' + this.getMaxAttempts() + ")."));
                Thread.sleep(longRef.element);
            }
        };
        while (true) {
            try {
                tryDownload(source, file);
                Files.move(file.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                System.out.println((Object) "Done.");
                return destination;
            } catch (HTTPResponseException e11) {
                if (e11.getResponseCode() < 500) {
                    throw e11;
                }
                function1.invoke(e11);
            } catch (IOException e12) {
                function1.invoke(e12);
            }
        }
    }

    public final long getAttemptIntervalMs() {
        return this.attemptIntervalMs;
    }

    @NotNull
    public final ExecutorCompletionService<Unit> getExecutor() {
        return this.executor;
    }

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final void setAttemptIntervalMs(long j11) {
        this.attemptIntervalMs = j11;
    }

    public final void setMaxAttempts(int i11) {
        this.maxAttempts = i11;
    }

    public /* synthetic */ DependencyDownloader(int i11, long j11, Function3 function3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 10 : i11, (i12 & 2) != 0 ? DEFAULT_ATTEMPT_INTERVAL_MS : j11, (i12 & 4) != 0 ? null : function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DependencyDownloader(int i11, long j11, @Nullable Function3<? super String, ? super Long, ? super Long, Unit> function3) {
        this.maxAttempts = i11;
        this.attemptIntervalMs = j11;
        if (function3 != 0) {
            this.progressCallback = function3;
            this.executor = new ExecutorCompletionService<>(Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: org.jetbrains.kotlin.konan.util.DependencyDownloader$executor$1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable r11) {
                    Thread thread = new Thread(r11);
                    thread.setName("konan-dependency-downloader");
                    thread.setDaemon(true);
                    return thread;
                }
            }));
            return;
        }
        throw new NotImplementedError(null, 1, null);
    }

    private final void checkHTTPResponse(HttpURLConnection httpURLConnection, URL url, Function1<? super Integer, Boolean> function1) throws HTTPResponseException {
        if (!function1.invoke(Integer.valueOf(httpURLConnection.getResponseCode())).booleanValue()) {
            throw new HTTPResponseException(url, httpURLConnection.getResponseCode());
        }
    }
}
