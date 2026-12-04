package com.safewatch.child.collectors;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: StorageCollector.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0010J\u001e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0010H\u0002J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/safewatch/child/collectors/StorageCollector;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "collect", "Lorg/json/JSONObject;", "getBreakdown", "Lorg/json/JSONArray;", "getFolderSize", "", "folder", "Ljava/io/File;", "getStorageInfo", "path", "listDirectory", "", "readFileOrUpload", "serverUrl", "token", "sanitizePath", "uploadLargeFile", "", "file", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class StorageCollector {
    private static final double GB = 1.073741824E9d;
    private static final long HARD_MAX_BYTES = 2147483648L;
    private static final double MB = 1048576.0d;
    private static final String TAG = "StorageCollector";
    private static final long WEBSOCKET_MAX_BYTES = 512000;
    private final Context context;

    public StorageCollector(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final JSONObject collect() {
        JSONObject jSONObject;
        File dataDirectory = Environment.getDataDirectory();
        Intrinsics.checkNotNullExpressionValue(dataDirectory, "getDataDirectory(...)");
        JSONObject storageInfo = getStorageInfo(dataDirectory);
        if (Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "getExternalStorageDirectory(...)");
            jSONObject = getStorageInfo(externalStorageDirectory);
        } else {
            jSONObject = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "storage");
        jSONObject2.put("internal", storageInfo);
        if (jSONObject != null) {
            jSONObject2.put("external", jSONObject);
        }
        jSONObject2.put("breakdown", getBreakdown());
        jSONObject2.put("ts", System.currentTimeMillis());
        return jSONObject2;
    }

    private final JSONObject getStorageInfo(File path) {
        try {
            StatFs statFs = new StatFs(path.getAbsolutePath());
            long totalBytes = statFs.getTotalBytes();
            long availableBytes = statFs.getAvailableBytes();
            long j = totalBytes - availableBytes;
            JSONObject jSONObject = new JSONObject();
            String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(totalBytes / GB)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            jSONObject.put("totalGB", Double.parseDouble(format));
            String format2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / GB)}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            jSONObject.put("usedGB", Double.parseDouble(format2));
            String format3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(availableBytes / GB)}, 1));
            Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
            jSONObject.put("freeGB", Double.parseDouble(format3));
            jSONObject.put("usedPercent", totalBytes > 0 ? (int) ((j * 100) / totalBytes) : 0);
            jSONObject.put("path", path.getAbsolutePath());
            return jSONObject;
        } catch (Exception e) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("error", e.getMessage());
            return jSONObject2;
        }
    }

    private final JSONArray getBreakdown() {
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry entry : MapsKt.mapOf(TuplesKt.to("Pictures", Environment.DIRECTORY_PICTURES), TuplesKt.to("Music", Environment.DIRECTORY_MUSIC), TuplesKt.to("Downloads", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("DCIM", Environment.DIRECTORY_DCIM), TuplesKt.to("Movies", Environment.DIRECTORY_MOVIES), TuplesKt.to("Documents", Environment.DIRECTORY_DOCUMENTS)).entrySet()) {
                String str = (String) entry.getKey();
                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory((String) entry.getValue());
                if (externalStoragePublicDirectory.exists()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("category", str);
                    Intrinsics.checkNotNull(externalStoragePublicDirectory);
                    String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(getFolderSize(externalStoragePublicDirectory) / MB)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    jSONObject.put("sizeMB", Double.parseDouble(format));
                    jSONObject.put("path", externalStoragePublicDirectory.getAbsolutePath());
                    jSONArray.put(jSONObject);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Breakdown error: " + e.getMessage());
        }
        return jSONArray;
    }

    public final JSONObject listDirectory(String path) {
        File file;
        double d;
        Intrinsics.checkNotNullParameter(path, "path");
        JSONArray jSONArray = new JSONArray();
        String sanitizePath = sanitizePath(path);
        try {
            file = new File(sanitizePath);
        } catch (SecurityException unused) {
            Log.e(TAG, "Permission denied listing: " + sanitizePath);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "file_list");
            jSONObject.put("path", sanitizePath);
            jSONObject.put("error", "Permission denied");
            jSONObject.put("files", jSONArray);
            return jSONObject;
        } catch (Exception e) {
            Log.e(TAG, "List dir error: " + e.getMessage());
        }
        if (file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                listFiles = new File[0];
            }
            final Comparator comparator = new Comparator() { // from class: com.safewatch.child.collectors.StorageCollector$listDirectory$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(((File) t2).isDirectory()), Boolean.valueOf(((File) t).isDirectory()));
                }
            };
            for (File file2 : ArraysKt.sortedWith(listFiles, new Comparator() { // from class: com.safewatch.child.collectors.StorageCollector$listDirectory$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int compare = comparator.compare(t, t2);
                    return compare != 0 ? compare : ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                }
            })) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", file2.getName());
                jSONObject2.put("path", file2.getAbsolutePath());
                jSONObject2.put("isDir", file2.isDirectory());
                jSONObject2.put("size", file2.isFile() ? file2.length() : 0L);
                if (file2.isFile()) {
                    String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(file2.length() / MB)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    d = Double.parseDouble(format);
                } else {
                    d = 0.0d;
                }
                jSONObject2.put("sizeMB", d);
                jSONObject2.put("modified", file2.lastModified());
                jSONObject2.put("readable", file2.canRead());
                jSONArray.put(jSONObject2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", "file_list");
            jSONObject3.put("path", sanitizePath);
            String parent = new File(sanitizePath).getParent();
            if (parent == null) {
                parent = "";
            } else {
                Intrinsics.checkNotNull(parent);
            }
            jSONObject3.put("parent", parent);
            jSONObject3.put("files", jSONArray);
            jSONObject3.put("count", jSONArray.length());
            jSONObject3.put("ts", System.currentTimeMillis());
            return jSONObject3;
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("type", "file_list");
        jSONObject4.put("path", sanitizePath);
        jSONObject4.put("error", "Not a directory or does not exist");
        jSONObject4.put("files", jSONArray);
        return jSONObject4;
    }

    public final JSONObject readFileOrUpload(String path, String serverUrl, String token) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(token, "token");
        String sanitizePath = sanitizePath(path);
        File file = new File(sanitizePath);
        if (!file.exists() || !file.isFile()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "file_content");
            jSONObject2.put("path", sanitizePath);
            jSONObject2.put("error", "File not found");
            return jSONObject2;
        }
        if (!file.canRead()) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", "file_content");
            jSONObject3.put("path", sanitizePath);
            jSONObject3.put("error", "Permission denied");
            return jSONObject3;
        }
        long length = file.length();
        if (length > HARD_MAX_BYTES) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("type", "file_content");
            jSONObject4.put("path", sanitizePath);
            StringBuilder sb = new StringBuilder("File too large (max 2 GB). Size: ");
            String format = String.format("%,.0f", Arrays.copyOf(new Object[]{Double.valueOf(length / MB)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            jSONObject4.put("error", sb.append(format).append(" MB").toString());
            return jSONObject4;
        }
        if (length <= WEBSOCKET_MAX_BYTES) {
            try {
                String encodeToString = Base64.encodeToString(FilesKt.readBytes(file), 2);
                jSONObject = new JSONObject();
                jSONObject.put("type", "file_content");
                jSONObject.put("path", sanitizePath);
                jSONObject.put("name", file.getName());
                jSONObject.put("size", length);
                jSONObject.put("data", encodeToString);
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                Log.e(TAG, "Read small file error: " + e.getMessage());
                jSONObject = new JSONObject();
                jSONObject.put("type", "file_content");
                jSONObject.put("path", sanitizePath);
                String message = e.getMessage();
                if (message == null) {
                    message = "Read failed";
                }
                jSONObject.put("error", message);
            }
            return jSONObject;
        }
        uploadLargeFile(file, serverUrl, token);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("type", "file_upload_started");
        jSONObject5.put("path", sanitizePath);
        jSONObject5.put("name", file.getName());
        jSONObject5.put("size", length);
        String format2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(length / MB)}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        jSONObject5.put("sizeMB", format2);
        jSONObject5.put("message", "Large file upload started. You will be notified when ready.");
        jSONObject5.put("ts", System.currentTimeMillis());
        return jSONObject5;
    }

    private final void uploadLargeFile(final File file, final String serverUrl, final String token) {
        Thread thread = new Thread(new Runnable() { // from class: com.safewatch.child.collectors.StorageCollector$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StorageCollector.uploadLargeFile$lambda$22(file, serverUrl, token);
            }
        }, "FileUpload-" + file.getName());
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadLargeFile$lambda$22(File file, String serverUrl, String token) {
        HttpURLConnection httpURLConnection;
        Intrinsics.checkNotNullParameter(file, "$file");
        Intrinsics.checkNotNullParameter(serverUrl, "$serverUrl");
        Intrinsics.checkNotNullParameter(token, "$token");
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                StringBuilder append = new StringBuilder("Uploading ").append(file.getName()).append(" (");
                String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(file.length() / MB)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                Log.i(TAG, append.append(format).append(" MB)").toString());
                URLConnection openConnection = new URL(serverUrl + "/api/upload?token=" + token).openConnection();
                Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(600000);
                httpURLConnection.setChunkedStreamingMode(65536);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String str = "SafeWatchBoundary-" + System.currentTimeMillis();
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
            FileInputStream bufferedOutputStream = outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, 65536);
            try {
                BufferedOutputStream bufferedOutputStream2 = bufferedOutputStream;
                byte[] bytes = ("--" + str + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"" + file.getName() + "\"\r\nContent-Type: application/octet-stream\r\n\r\n").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                bufferedOutputStream2.write(bytes);
                bufferedOutputStream = new FileInputStream(file);
                try {
                    FileInputStream fileInputStream = bufferedOutputStream;
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        } else {
                            bufferedOutputStream2.write(bArr, 0, read);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedOutputStream, null);
                    byte[] bytes2 = ("\r\n--" + str + "--\r\n").getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    bufferedOutputStream2.write(bytes2);
                    bufferedOutputStream2.flush();
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedOutputStream, null);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (200 <= responseCode && responseCode < 300) {
                        Log.i(TAG, "Upload complete: " + file.getName() + " → HTTP " + responseCode);
                    } else {
                        Log.e(TAG, "Upload failed: HTTP " + responseCode);
                    }
                    httpURLConnection.disconnect();
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                }
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            Log.e(TAG, "Upload error for " + file.getName() + ": " + e.getMessage());
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    private final long getFolderSize(File folder) {
        if (!folder.exists()) {
            return 0L;
        }
        try {
            Iterator it = SequencesKt.filter(FilesKt.walkTopDown(folder), new Function1<File, Boolean>() { // from class: com.safewatch.child.collectors.StorageCollector$getFolderSize$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(File it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return Boolean.valueOf(it2.isFile());
                }
            }).iterator();
            long j = 0;
            while (it.hasNext()) {
                j += ((File) it.next()).length();
            }
            return j;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private final String sanitizePath(String path) {
        String str;
        try {
            str = new File(path).getCanonicalPath();
        } catch (Exception unused) {
            str = "/sdcard";
        }
        List<String> listOf = CollectionsKt.listOf((Object[]) new String[]{"/sdcard", "/storage", "/mnt"});
        if ((listOf instanceof Collection) && listOf.isEmpty()) {
            return "/sdcard";
        }
        for (String str2 : listOf) {
            Intrinsics.checkNotNull(str);
            if (StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                Intrinsics.checkNotNull(str);
                return str;
            }
        }
        return "/sdcard";
    }
}
