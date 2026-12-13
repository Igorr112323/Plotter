package com.example.xie.workbench.fonts;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.AtomicFile;
import androidx.autofill.HintConstants;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.BundledFontCatalog;
import com.example.xie.workbench.DefaultFontPack;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.SessionLog;
import com.example.xie.workbench.auth.AuthorizationFailure;
import com.example.xie.workbench.auth.FontCloudClient;
import com.example.xie.workbench.auth.FontCloudClientKt;
import com.example.xie.workbench.auth.MembershipClient;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GfontReader;
import com.example.xie.workbench.writing.GfontWriter;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.UserCursiveProfile;
import com.tencent.p005mm.opensdk.constants.ConstantsAPI;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.interactive.annotation.PDAnnotationRubberStamp;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.FilesKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: FontWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000Î\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bG\b\u0007\u0018\u0000 Ï\u00042\u00020\u0001:\u0006Í\u0004Î\u0004Ï\u0004B]\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0084\u0002\u001a\u0004\u0018\u00010\f2\t\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u001eH\u0002J\u000f\u0010\u0086\u0002\u001a\u00020\u000eH\u0000¢\u0006\u0003\b\u0087\u0002J\u001f\u0010\u0088\u0002\u001a\u00020\u000e2\u000e\u0010\u0089\u0002\u001a\t\u0012\u0005\u0012\u00030\u008a\u00020\u001dH\u0000¢\u0006\u0003\b\u008b\u0002J\u0010\u0010\u008c\u0002\u001a\u00020\u000e2\u0007\u0010\u008d\u0002\u001a\u00020\fJ\u0011\u0010\u008e\u0002\u001a\u00020\u000e2\b\u0010\u008f\u0002\u001a\u00030\u0081\u0001J\u0011\u0010\u0090\u0002\u001a\u00020\u000e2\b\u0010\u0091\u0002\u001a\u00030\u0081\u0001J\u0007\u0010\u0092\u0002\u001a\u00020\u000eJ\u0007\u0010\u0093\u0002\u001a\u00020\u000eJ \u0010\u0094\u0002\u001a\u00020\u000e2\u000f\b\u0002\u0010\u0095\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0000¢\u0006\u0003\b\u0096\u0002J\u0017\u0010\u0097\u0002\u001a\u00020\u000e2\u000e\u0010\u0089\u0002\u001a\t\u0012\u0005\u0012\u00030\u008a\u00020\u001dJ1\u0010\u0098\u0002\u001a\u00020\u000e2\b\u0010\u0099\u0002\u001a\u00030\u0081\u00012\u0007\u0010\u009a\u0002\u001a\u00020\b2\r\u0010\u009b\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0000¢\u0006\u0003\b\u009c\u0002J\u001a\u0010\u009d\u0002\u001a\u00030\u0081\u00012\b\u0010\u009e\u0002\u001a\u00030®\u0001H\u0000¢\u0006\u0003\b\u009f\u0002J\u0019\u0010 \u0002\u001a\u00020\b2\b\u0010\u009e\u0002\u001a\u00030®\u0001H\u0000¢\u0006\u0003\b¡\u0002J9\u0010¢\u0002\u001a\u00020\u000e2\t\b\u0002\u0010£\u0002\u001a\u00020\b2\u0012\b\u0002\u0010¤\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u00010\u001d2\u000f\b\u0002\u0010\u0095\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0002J?\u0010¥\u0002\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00012\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\u000e\u0010¦\u0002\u001a\t\u0012\u0005\u0012\u00030×\u00010\u001d2\u0007\u0010\u009a\u0002\u001a\u00020\bH\u0002J#\u0010§\u0002\u001a\u00020\u000e2\b\u0010\u008f\u0002\u001a\u00030\u0081\u00012\b\u0010¨\u0002\u001a\u00030×\u0001H\u0000¢\u0006\u0003\b©\u0002J\u0007\u0010ª\u0002\u001a\u00020\u000eJ\u0007\u0010«\u0002\u001a\u00020\u000eJ\u0013\u0010¼\u0003\u001a\u00020\u000e2\b\u0010½\u0003\u001a\u00030¹\u0001H\u0002J(\u0010¾\u0003\u001a\u00020\u000e2\b\u0010¿\u0003\u001a\u00030À\u00032\b\u0010Á\u0003\u001a\u00030¹\u00012\t\b\u0002\u0010Â\u0003\u001a\u00020\fH\u0002J\u001f\u0010Õ\u0003\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0ã\u00012\u0007\u0010Ö\u0003\u001a\u00020\fH\u0002J\u0012\u0010×\u0003\u001a\u0004\u0018\u00010\u001e2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u000b\u0010Û\u0003\u001a\u0004\u0018\u00010\u001eH\u0002J\u0014\u0010Ü\u0003\u001a\u0004\u0018\u00010\f2\u0007\u0010Ø\u0003\u001a\u00020\bH\u0002J\u0010\u0010Ý\u0003\u001a\u00020P2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u0017\u0010Þ\u0003\u001a\t\u0012\u0005\u0012\u00030ä\u00010\u001d2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u0010\u0010ß\u0003\u001a\u00020\b2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u001f\u0010à\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\r\u0010D\u001a\t\u0012\u0005\u0012\u00030ä\u00010\u001dJ\u001f\u0010á\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\r\u0010D\u001a\t\u0012\u0005\u0012\u00030â\u00030\u001dJ\u0010\u0010ã\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u001a\u0010ä\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\b\u0010å\u0003\u001a\u00030â\u0003J\u0019\u0010æ\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\u0007\u0010ç\u0003\u001a\u00020PJ\u0010\u0010è\u0003\u001a\u00020\f2\u0007\u0010Ø\u0003\u001a\u00020\bJ#\u0010é\u0003\u001a\u00020\u000e2\r\u0010ê\u0003\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\t\b\u0002\u0010ë\u0003\u001a\u00020\fH\u0002J\u0007\u0010ì\u0003\u001a\u00020\u000eJ\u0010\u0010í\u0003\u001a\u00020\u000e2\u0007\u0010î\u0003\u001a\u00020\fJ\u0010\u0010ï\u0003\u001a\u00020\u000e2\u0007\u0010Ö\u0003\u001a\u00020\fJ\u0010\u0010ð\u0003\u001a\u00020\u000e2\u0007\u0010Ö\u0003\u001a\u00020\fJ\u0010\u0010ñ\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u0019\u0010ò\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\u0007\u0010\u008d\u0002\u001a\u00020\fJ\u0010\u0010ó\u0003\u001a\u00020\u000e2\u0007\u0010Ö\u0003\u001a\u00020\fJ\u0007\u0010ô\u0003\u001a\u00020\u000eJ%\u0010õ\u0003\u001a\u00020\u001e2\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\u000b\b\u0002\u0010ö\u0003\u001a\u0004\u0018\u00010PH\u0002¢\u0006\u0003\u0010÷\u0003J\u0010\u0010ø\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\bJ5\u0010ù\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\t\b\u0002\u0010ú\u0003\u001a\u00020\b2\u0018\b\u0002\u0010û\u0003\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0018\u00010µ\u0003J\u0007\u0010ü\u0003\u001a\u00020\u000eJ\u0007\u0010ý\u0003\u001a\u00020\u000eJ\u0011\u0010þ\u0003\u001a\u00020\u000e2\b\u0010ÿ\u0003\u001a\u00030¹\u0001J\u0012\u0010\u0080\u0004\u001a\u00020\u000e2\t\b\u0002\u0010\u0081\u0004\u001a\u00020\bJ\u001b\u0010\u0082\u0004\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\t\b\u0002\u0010\u0083\u0004\u001a\u00020\bJ\u001f\u0010\u0084\u0004\u001a\u00020\f2\t\b\u0002\u0010Ø\u0003\u001a\u00020\b2\t\b\u0002\u0010\u0083\u0004\u001a\u00020\bH\u0002J,\u0010\u0085\u0004\u001a\u00020\u000e2\u0007\u0010\u0086\u0004\u001a\u00020\f2\r\u0010\u0087\u0004\u001a\b0\u0088\u0004j\u0003`\u0089\u00042\t\b\u0002\u0010\u008a\u0004\u001a\u00020\fH\u0002J\u001b\u0010\u008b\u0004\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\u0007\u0010\u0083\u0004\u001a\u00020\bH\u0002J5\u0010\u008c\u0004\u001a\u00020\b2\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\b\u0010\u008d\u0004\u001a\u00030¹\u00012\u0007\u0010\u008e\u0004\u001a\u00020\n2\u0007\u0010î\u0003\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010\u008f\u0004J\u0007\u0010\u0090\u0004\u001a\u00020\u000eJ\u0007\u0010\u0091\u0004\u001a\u00020\u000eJ\u0007\u0010\u0092\u0004\u001a\u00020\u000eJ\u0012\u0010\u0093\u0004\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u001eH\u0002J\u0014\u0010\u0094\u0004\u001a\u00030¹\u00012\b\u0010\u0095\u0004\u001a\u00030¹\u0001H\u0002J\u001c\u0010\u0096\u0004\u001a\u00020\u000e2\u0007\u0010\u0097\u0004\u001a\u00020\f2\b\u0010\u0098\u0004\u001a\u00030¹\u0001H\u0002J\u0007\u0010\u0099\u0004\u001a\u00020\u000eJ'\u0010\u009a\u0004\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00012\b\u0010\u0098\u0004\u001a\u00030¹\u0001H\u0002J\u0012\u0010\u009b\u0004\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u001eH\u0002J+\u0010\u009c\u0004\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\u0007\u0010î\u0003\u001a\u00020\f2\u0007\u0010\u008e\u0004\u001a\u00020\nH\u0082@¢\u0006\u0003\u0010\u009d\u0004J:\u0010\u009e\u0004\u001a\u00020\u000e2\f\b\u0002\u0010\u009f\u0004\u001a\u0005\u0018\u00010\u0081\u00012\t\b\u0002\u0010 \u0004\u001a\u00020\b2\r\u0010¡\u0004\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0000¢\u0006\u0006\b¢\u0004\u0010£\u0004J\u0007\u0010¤\u0004\u001a\u00020\u000eJ\u0010\u0010¥\u0004\u001a\u00020\u000eH\u0086@¢\u0006\u0003\u0010¦\u0004J\u0012\u0010§\u0004\u001a\u00020\u000e2\u0007\u0010D\u001a\u00030¹\u0001H\u0002J\u001a\u0010¨\u0004\u001a\u00020\u000e2\u0007\u0010©\u0004\u001a\u00020\f2\b\u0010ª\u0004\u001a\u00030\u0081\u0001J\u0007\u0010«\u0004\u001a\u00020\u000eJ\u0007\u0010¬\u0004\u001a\u00020\u000eJ \u0010\u00ad\u0004\u001a\u00020\u000e2\u000b\b\u0002\u0010®\u0004\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010ª\u0004\u001a\u00030\u0081\u0001J\u0007\u0010¯\u0004\u001a\u00020\u000eJ\u001d\u0010°\u0004\u001a\u00020\b2\b\u0010Á\u0003\u001a\u00030¹\u00012\b\u0010±\u0004\u001a\u00030\u0081\u0001H\u0002J>\u0010²\u0004\u001a\u00020\u000e2\u0007\u0010³\u0004\u001a\u00020\f2\u001b\u0010´\u0004\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00012\u0007\u0010Ø\u0003\u001a\u00020\bH\u0000¢\u0006\u0003\bµ\u0004J\u001d\u0010¶\u0004\u001a\u00020\u000e2\b\u0010\u0099\u0002\u001a\u00030\u0081\u00012\n\b\u0002\u0010\u009e\u0002\u001a\u00030®\u0001J\u0007\u0010·\u0004\u001a\u00020\u000eJ\u0007\u0010¸\u0004\u001a\u00020\u000eJ\u0015\u0010¹\u0004\u001a\u00020\u000e2\f\b\u0002\u0010\u009e\u0002\u001a\u0005\u0018\u00010®\u0001J\u0007\u0010º\u0004\u001a\u00020\u000eJ\u0011\u0010»\u0004\u001a\u00020\u000e2\b\u0010\u008f\u0002\u001a\u00030\u0081\u0001J\u0007\u0010¼\u0004\u001a\u00020\u000eJ\u0018\u0010½\u0004\u001a\u00020\u000e2\u000f\b\u0002\u0010û\u0003\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007J\"\u0010¾\u0004\u001a\u00020\u000e2\u0007\u0010î\u0003\u001a\u00020\f2\u0007\u0010\u0097\u0004\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010¿\u0004J\u0011\u0010À\u0004\u001a\u00020\b2\b\u0010\u008f\u0002\u001a\u00030\u0081\u0001J\u0010\u0010Á\u0004\u001a\u00020\u000e2\u0007\u0010î\u0003\u001a\u00020\fJ\u0019\u0010Â\u0004\u001a\u00020\u000e2\u000e\u0010Ã\u0004\u001a\t\u0012\u0005\u0012\u00030°\u00020\u001dH\u0002J\u000f\u0010Ä\u0004\u001a\u00020\u000eH\u0000¢\u0006\u0003\bÅ\u0004J\u0012\u0010Æ\u0004\u001a\u00020\f2\u0007\u0010Ö\u0003\u001a\u00020\fH\u0002J\u0007\u0010Ç\u0004\u001a\u00020\u000eJ\u0010\u0010È\u0004\u001a\u00020\u000e2\u0007\u0010®\u0004\u001a\u00020\fJ\u0018\u0010É\u0004\u001a\u00020\u000e2\r\u0010Ê\u0004\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0002JS\u0010Ë\u0004\u001a\u00020\u000e2\u0007\u0010\u008a\u0004\u001a\u00020\f2\u0018\b\u0002\u0010¡\u0004\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0018\u00010µ\u00032\u001f\u0010Ê\u0004\u001a\u001a\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000e0¶\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010µ\u0003H\u0002¢\u0006\u0003\u0010Ì\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R+\u0010&\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010-\u001a\u00020,2\u0006\u0010\u001c\u001a\u00020,8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010%\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00103\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010%\u001a\u0004\b4\u00105\"\u0004\b6\u00107R+\u0010:\u001a\u0002092\u0006\u0010\u001c\u001a\u0002098B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010%\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R+\u0010@\u001a\u0002092\u0006\u0010\u001c\u001a\u0002098B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010%\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R$\u0010E\u001a\u0002092\u0006\u0010D\u001a\u0002098B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bF\u0010<\"\u0004\bG\u0010>R$\u0010H\u001a\u00020,2\u0006\u0010D\u001a\u00020,8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010/\"\u0004\bJ\u00101R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F¢\u0006\u0006\u001a\u0004\bL\u0010!R(\u0010M\u001a\u0004\u0018\u00010\f2\b\u0010D\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010(\"\u0004\bO\u0010*R$\u0010Q\u001a\u00020P2\u0006\u0010D\u001a\u00020P8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR+\u0010V\u001a\u00020P2\u0006\u0010\u001c\u001a\u00020P8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010%\u001a\u0004\bW\u0010S\"\u0004\bX\u0010UR+\u0010[\u001a\u00020Z2\u0006\u0010\u001c\u001a\u00020Z8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010%\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010a\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010(\"\u0004\bc\u0010*R$\u0010d\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010(\"\u0004\bf\u0010*R$\u0010g\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010(\"\u0004\bi\u0010*R$\u0010j\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u0010(\"\u0004\bl\u0010*R+\u0010m\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bp\u0010%\u001a\u0004\bn\u0010(\"\u0004\bo\u0010*R/\u0010q\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u0010%\u001a\u0004\br\u0010(\"\u0004\bs\u0010*R/\u0010u\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010%\u001a\u0004\bv\u0010(\"\u0004\bw\u0010*R+\u0010y\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u0010%\u001a\u0004\bz\u00105\"\u0004\b{\u00107R0\u0010}\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0013\n\u0005\b\u0080\u0001\u0010%\u001a\u0004\b~\u0010(\"\u0004\b\u007f\u0010*R4\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R4\u0010\u0089\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u0088\u0001\u001a\u0006\b\u008a\u0001\u0010\u0084\u0001\"\u0006\b\u008b\u0001\u0010\u0086\u0001R/\u0010\u008d\u0001\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010%\u001a\u0005\b\u008e\u0001\u00105\"\u0005\b\u008f\u0001\u00107R\u0012\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0093\u0001\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R3\u0010\u0094\u0001\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010%\u001a\u0005\b\u0095\u0001\u0010(\"\u0005\b\u0096\u0001\u0010*R\u000f\u0010\u0098\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u009a\u0001\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020P0\u009c\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u0001\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0005\n\u0003\u0010¡\u0001R\u000f\u0010¢\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010£\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b¦\u0001\u0010\u0088\u0001\u001a\u0006\b¤\u0001\u0010\u0084\u0001\"\u0006\b¥\u0001\u0010\u0086\u0001R\u0015\u0010§\u0001\u001a\u00030\u0081\u00018F¢\u0006\b\u001a\u0006\b¨\u0001\u0010\u0084\u0001R\u0013\u0010©\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\bª\u0001\u0010(R\u0013\u0010«\u0001\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\b¬\u0001\u00105R\u001a\u0010\u00ad\u0001\u001a\u0005\u0018\u00010®\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001R/\u0010±\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b´\u0001\u0010%\u001a\u0005\b²\u0001\u0010(\"\u0005\b³\u0001\u0010*R/\u0010µ\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¸\u0001\u0010%\u001a\u0005\b¶\u0001\u0010(\"\u0005\b·\u0001\u0010*R=\u0010º\u0001\u001a\t\u0012\u0005\u0012\u00030¹\u00010\u001d2\r\u0010\u001c\u001a\t\u0012\u0005\u0012\u00030¹\u00010\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b½\u0001\u0010%\u001a\u0005\b»\u0001\u0010!\"\u0005\b¼\u0001\u0010#R\u000f\u0010¾\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010¿\u0001\u001a\u0005\u0018\u00010¹\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010¹\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÄ\u0001\u0010%\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R7\u0010Æ\u0001\u001a\u0005\u0018\u00010Å\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010Å\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bË\u0001\u0010%\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R/\u0010Ì\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÏ\u0001\u0010%\u001a\u0005\bÍ\u0001\u0010(\"\u0005\bÎ\u0001\u0010*R4\u0010Ð\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÓ\u0001\u0010\u0088\u0001\u001a\u0006\bÑ\u0001\u0010\u0084\u0001\"\u0006\bÒ\u0001\u0010\u0086\u0001R\u0012\u0010Ô\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Õ\u0001\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Ö\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R=\u0010Ø\u0001\u001a\t\u0012\u0005\u0012\u00030×\u00010\u001d2\r\u0010\u001c\u001a\t\u0012\u0005\u0012\u00030×\u00010\u001d8@@BX\u0080\u008e\u0002¢\u0006\u0015\n\u0005\bÛ\u0001\u0010%\u001a\u0005\bÙ\u0001\u0010!\"\u0005\bÚ\u0001\u0010#R/\u0010Ü\u0001\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bß\u0001\u0010%\u001a\u0005\bÝ\u0001\u00105\"\u0005\bÞ\u0001\u00107R\u0011\u0010à\u0001\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010á\u0001\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010â\u0001\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R=\u0010æ\u0001\u001a\t\u0012\u0005\u0012\u00030å\u00010\u001d2\r\u0010\u001c\u001a\t\u0012\u0005\u0012\u00030å\u00010\u001d8@@BX\u0080\u008e\u0002¢\u0006\u0015\n\u0005\bé\u0001\u0010%\u001a\u0005\bç\u0001\u0010!\"\u0005\bè\u0001\u0010#R/\u0010ê\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bí\u0001\u0010%\u001a\u0005\bë\u0001\u0010(\"\u0005\bì\u0001\u0010*R4\u0010î\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bñ\u0001\u0010\u0088\u0001\u001a\u0006\bï\u0001\u0010\u0084\u0001\"\u0006\bð\u0001\u0010\u0086\u0001R/\u0010ò\u0001\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bõ\u0001\u0010%\u001a\u0005\bó\u0001\u00105\"\u0005\bô\u0001\u00107R/\u0010ö\u0001\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bù\u0001\u0010%\u001a\u0005\b÷\u0001\u00105\"\u0005\bø\u0001\u00107R4\u0010ú\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bý\u0001\u0010\u0088\u0001\u001a\u0006\bû\u0001\u0010\u0084\u0001\"\u0006\bü\u0001\u0010\u0086\u0001R\u0012\u0010þ\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010ÿ\u0001\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0080\u0002\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0082\u0002\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0083\u0002\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010¬\u0002\u001a\u00030\u00ad\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010®\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030°\u00020\u001d0¯\u0002X\u0082\u0004¢\u0006\u0005\n\u0003\u0010±\u0002R=\u0010²\u0002\u001a\t\u0012\u0005\u0012\u00030°\u00020\u001d2\r\u0010\u001c\u001a\t\u0012\u0005\u0012\u00030°\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bµ\u0002\u0010%\u001a\u0005\b³\u0002\u0010!\"\u0005\b´\u0002\u0010#R7\u0010·\u0002\u001a\u0005\u0018\u00010¶\u00022\t\u0010\u001c\u001a\u0005\u0018\u00010¶\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\b¼\u0002\u0010%\u001a\u0006\b¸\u0002\u0010¹\u0002\"\u0006\bº\u0002\u0010»\u0002R\u001a\u0010½\u0002\u001a\u0005\u0018\u00010¶\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b¾\u0002\u0010¹\u0002R\u0013\u0010¿\u0002\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\bÀ\u0002\u00105R&\u0010Á\u0002\u001a\t\u0012\u0005\u0012\u00030®\u00010\u001d8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bÃ\u0002\u0010Ä\u0002\u001a\u0005\bÂ\u0002\u0010!R\u001a\u0010Å\u0002\u001a\u0005\u0018\u00010®\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÆ\u0002\u0010°\u0001R-\u0010Ç\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030°\u00020È\u00020\u001d8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bÊ\u0002\u0010Ä\u0002\u001a\u0005\bÉ\u0002\u0010!R4\u0010Ë\u0002\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÎ\u0002\u0010\u0088\u0001\u001a\u0006\bÌ\u0002\u0010\u0084\u0001\"\u0006\bÍ\u0002\u0010\u0086\u0001R4\u0010Ï\u0002\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÒ\u0002\u0010\u0088\u0001\u001a\u0006\bÐ\u0002\u0010\u0084\u0001\"\u0006\bÑ\u0002\u0010\u0086\u0001R\u0018\u0010Ó\u0002\u001a\u00030Ô\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÕ\u0002\u0010Ö\u0002R/\u0010×\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÚ\u0002\u0010%\u001a\u0005\bØ\u0002\u00105\"\u0005\bÙ\u0002\u00107R/\u0010Û\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÞ\u0002\u0010%\u001a\u0005\bÜ\u0002\u00105\"\u0005\bÝ\u0002\u00107RA\u0010ß\u0002\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u009c\u00012\u000e\u0010\u001c\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u009c\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bä\u0002\u0010%\u001a\u0006\bà\u0002\u0010á\u0002\"\u0006\bâ\u0002\u0010ã\u0002R7\u0010å\u0002\u001a\u0005\u0018\u00010Å\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010Å\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bè\u0002\u0010%\u001a\u0006\bæ\u0002\u0010È\u0001\"\u0006\bç\u0002\u0010Ê\u0001R7\u0010é\u0002\u001a\u0005\u0018\u00010\u0081\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bî\u0002\u0010%\u001a\u0006\bê\u0002\u0010ë\u0002\"\u0006\bì\u0002\u0010í\u0002R/\u0010ï\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bò\u0002\u0010%\u001a\u0005\bð\u0002\u00105\"\u0005\bñ\u0002\u00107R3\u0010ó\u0002\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bö\u0002\u0010%\u001a\u0005\bô\u0002\u0010(\"\u0005\bõ\u0002\u0010*R\u0012\u0010÷\u0002\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010ø\u0002\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010ù\u0002\u001a\u0005\u0018\u00010¹\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010¹\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bü\u0002\u0010%\u001a\u0006\bú\u0002\u0010Á\u0001\"\u0006\bû\u0002\u0010Ã\u0001R/\u0010ý\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0080\u0003\u0010%\u001a\u0005\bþ\u0002\u00105\"\u0005\bÿ\u0002\u00107R/\u0010\u0081\u0003\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0084\u0003\u0010%\u001a\u0005\b\u0082\u0003\u00105\"\u0005\b\u0083\u0003\u00107R\u0010\u0010\u0085\u0003\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\u0086\u0003\u001a\u0005\u0018\u00010¹\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010¹\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0089\u0003\u0010%\u001a\u0006\b\u0087\u0003\u0010Á\u0001\"\u0006\b\u0088\u0003\u0010Ã\u0001R/\u0010\u008a\u0003\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008d\u0003\u0010%\u001a\u0005\b\u008b\u0003\u00105\"\u0005\b\u008c\u0003\u00107R3\u0010\u008e\u0003\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0091\u0003\u0010%\u001a\u0005\b\u008f\u0003\u0010(\"\u0005\b\u0090\u0003\u0010*R4\u0010\u0092\u0003\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0095\u0003\u0010\u0088\u0001\u001a\u0006\b\u0093\u0003\u0010\u0084\u0001\"\u0006\b\u0094\u0003\u0010\u0086\u0001R\u0010\u0010\u0096\u0003\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0097\u0003\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0098\u0003\u001a\u00030\u0099\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0003\u0010\u009d\u0003\u001a\u0006\b\u009a\u0003\u0010\u009b\u0003R/\u0010\u009e\u0003\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¡\u0003\u0010%\u001a\u0005\b\u009f\u0003\u00105\"\u0005\b \u0003\u00107RY\u0010¢\u0003\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00012\u001a\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b§\u0003\u0010%\u001a\u0006\b£\u0003\u0010¤\u0003\"\u0006\b¥\u0003\u0010¦\u0003R\u0012\u0010¨\u0003\u001a\u0005\u0018\u00010¹\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010©\u0003\u001a\u00030ª\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010«\u0003\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010¬\u0003\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00030\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b®\u0003\u0010!R%\u0010¯\u0003\u001a\u0011\u0012\r\u0012\u000b °\u0003*\u0004\u0018\u00010\f0\f0\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b±\u0003\u0010!R\u0019\u0010²\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8F¢\u0006\u0007\u001a\u0005\b³\u0003\u0010!R,\u0010´\u0003\u001a\u001c\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000e0¶\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010µ\u0003X\u0082\u000e¢\u0006\u0005\n\u0003\u0010·\u0003R\u0013\u0010¸\u0003\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\b¹\u0003\u00105R\u0010\u0010º\u0003\u001a\u00030»\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010Ã\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8F¢\u0006\u0007\u001a\u0005\bÄ\u0003\u0010!RC\u0010Å\u0003\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u009c\u00012\u000f\u0010\u001c\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u009c\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÈ\u0003\u0010%\u001a\u0006\bÆ\u0003\u0010á\u0002\"\u0006\bÇ\u0003\u0010ã\u0002R#\u0010É\u0003\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0Ê\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010Ë\u0003\u001a\u001c\u0012\u0004\u0012\u00020\f\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0\u001d0Ì\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010Í\u0003\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0ã\u0001¢\u0006\n\n\u0000\u001a\u0006\bÎ\u0003\u0010¤\u0003R!\u0010Ï\u0003\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0ã\u0001¢\u0006\n\n\u0000\u001a\u0006\bÐ\u0003\u0010¤\u0003R\u0015\u0010Ñ\u0003\u001a\u00030Ò\u00038F¢\u0006\b\u001a\u0006\bÓ\u0003\u0010Ô\u0003R\u0013\u0010Ù\u0003\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\bÚ\u0003\u00105¨\u0006Ð\u0004"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontWorkspace;", "", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "editable", "Lkotlin/Function0;", "", "cloud", "Lcom/example/xie/workbench/auth/FontCloudClient;", "serverUrl", "", "onChanged", "", "demo", "Lcom/example/xie/workbench/fonts/FontProjectStore$Saved;", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/fonts/FontProjectStore$Saved;)V", "sessionLog", "Lcom/example/xie/workbench/SessionLog;", "getSessionLog$app", "()Lcom/example/xie/workbench/SessionLog;", "setSessionLog$app", "(Lcom/example/xie/workbench/SessionLog;)V", "store", "Lcom/example/xie/workbench/fonts/FontProjectStore;", "saved", "<set-?>", "", "Lcom/example/xie/workbench/fonts/GlyphProject;", "projects", "getProjects", "()Ljava/util/List;", "setProjects", "(Ljava/util/List;)V", "projects$delegate", "Landroidx/compose/runtime/MutableState;", "activeFormula", "getActiveFormula", "()Ljava/lang/String;", "setActiveFormula", "(Ljava/lang/String;)V", "activeFormula$delegate", "Lcom/example/xie/workbench/fonts/FontManagerPage;", "currentPage", "getCurrentPage", "()Lcom/example/xie/workbench/fonts/FontManagerPage;", "setCurrentPage", "(Lcom/example/xie/workbench/fonts/FontManagerPage;)V", "currentPage$delegate", "editingAi", "getEditingAi", "()Z", "setEditingAi", "(Z)V", "editingAi$delegate", "Lcom/example/xie/workbench/fonts/FontEntryState;", "aiEntry", "getAiEntry", "()Lcom/example/xie/workbench/fonts/FontEntryState;", "setAiEntry", "(Lcom/example/xie/workbench/fonts/FontEntryState;)V", "aiEntry$delegate", "recordingEntry", "getRecordingEntry", "setRecordingEntry", "recordingEntry$delegate", "value", "entry", "getEntry", "setEntry", "page", "getPage", "setPage", "entryProjects", "getEntryProjects", "selectedProject", "getSelectedProject", "setSelectedProject", "", "selectedCharacter", "getSelectedCharacter", "()C", "setSelectedCharacter", "(C)V", "formulaCharacter", "getFormulaCharacter", "setFormulaCharacter", "formulaCharacter$delegate", "Lcom/example/xie/workbench/fonts/GlyphTool;", "tool", "getTool", "()Lcom/example/xie/workbench/fonts/GlyphTool;", "setTool", "(Lcom/example/xie/workbench/fonts/GlyphTool;)V", "tool$delegate", "nameInput", "getNameInput", "setNameInput", "authorInput", "getAuthorInput", "setAuthorInput", "passwordInput", "getPasswordInput", "setPasswordInput", "entryType", "getEntryType", "setEntryType", "formulaType", "getFormulaType", "setFormulaType", "formulaType$delegate", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "status$delegate", "error", "getError", "setError", "error$delegate", "busy", "getBusy", "setBusy", "busy$delegate", "captureUrl", "getCaptureUrl", "setCaptureUrl", "captureUrl$delegate", "", "captureCount", "getCaptureCount", "()I", "setCaptureCount", "(I)V", "captureCount$delegate", "Landroidx/compose/runtime/MutableIntState;", "captureTotal", "getCaptureTotal", "setCaptureTotal", "captureTotal$delegate", "capturePaused", "getCapturePaused", "setCapturePaused", "capturePaused$delegate", "captureJob", "Lkotlinx/coroutines/Job;", "captureClient", "captureId", "getCaptureId", "setCaptureId", "captureId$delegate", "captureFormula", "captureFormulaType", "captureFormulaRevision", "captureFormulaReceived", "", "captureCursive", "captureComponent", "captureProject", "captureCharacter", "Ljava/lang/Character;", "captureAi", "aiCaptureTarget", "getAiCaptureTarget", "setAiCaptureTarget", "aiCaptureTarget$delegate", "aiCaptureRecorded", "getAiCaptureRecorded", "aiCaptureStatus", "getAiCaptureStatus", "capturing", "getCapturing", "aiCaptureMethod", "Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "getAiCaptureMethod$app", "()Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "downloadQuery", "getDownloadQuery", "setDownloadQuery", "downloadQuery$delegate", "downloadSort", "getDownloadSort", "setDownloadSort", "downloadSort$delegate", "Lorg/json/JSONObject;", "catalog", "getCatalog", "setCatalog", "catalog$delegate", "downloadCatalogRequested", "selectedDownload", "getSelectedDownload", "()Lorg/json/JSONObject;", "setSelectedDownload", "(Lorg/json/JSONObject;)V", "selectedDownload$delegate", "Lcom/example/xie/workbench/writing/GfontData;", "downloadedPreview", "getDownloadedPreview", "()Lcom/example/xie/workbench/writing/GfontData;", "setDownloadedPreview", "(Lcom/example/xie/workbench/writing/GfontData;)V", "downloadedPreview$delegate", "downloadPassword", "getDownloadPassword", "setDownloadPassword", "downloadPassword$delegate", "previewRevision", "getPreviewRevision", "setPreviewRevision", "previewRevision$delegate", "previewJob", "downloadPreviewRequest", "operation", "Lcom/example/xie/workbench/fonts/PhotoSample;", "photoSamples", "getPhotoSamples$app", "setPhotoSamples", "photoSamples$delegate", "photoSamplesSaved", "getPhotoSamplesSaved", "setPhotoSamplesSaved", "photoSamplesSaved$delegate", "photoProject", "automaticPhotoBase", "automaticPhotoInk", "", "Lcom/example/xie/workbench/writing/PenStroke;", "Lcom/example/xie/workbench/fonts/PhotoSource;", "articlePhotos", "getArticlePhotos$app", "setArticlePhotos", "articlePhotos$delegate", "articleTranscript", "getArticleTranscript", "setArticleTranscript", "articleTranscript$delegate", "articlePhotoIndex", "getArticlePhotoIndex", "setArticlePhotoIndex", "articlePhotoIndex$delegate", "photoWorking", "getPhotoWorking", "setPhotoWorking", "photoWorking$delegate", "templatePending", "getTemplatePending", "setTemplatePending", "templatePending$delegate", "templateProgress", "getTemplateProgress", "setTemplateProgress", "templateProgress$delegate", "photoOperation", "articleOwner", "templateOwner", "articleAnalyzed", "articleSaved", "articlePrevious", "photoIdentity", "p", "preparePhotoDialog", "preparePhotoDialog$app", "selectArticlePhotos", "uris", "Landroid/net/Uri;", "selectArticlePhotos$app", "updateArticleTranscript", TextBundle.TEXT_ENTRY, "showArticlePhoto", "index", "rotateArticlePhoto", "degrees", "cancelPhotoOperation", "recognizeArticle", "analyzeArticleContent", "onReady", "analyzeArticleContent$app", "uploadTemplatePhotos", "generateFromPhotos", "count", "template", "onStarted", "generateFromPhotos$app", "aiSampleCount", "method", "aiSampleCount$app", "aiInputReady", "aiInputReady$app", "processPhotos", "recognize", "templateUris", "saveAutomaticPhotos", "samples", "updatePhoto", "sample", "updatePhoto$app", "acceptPhotos", "discardPhotos", "resultStore", "Lcom/example/xie/workbench/fonts/AiGenerationHistory;", "restoredResults", "Lkotlin/Result;", "Lcom/example/xie/workbench/fonts/FontWorkspace$GeneratedStyle;", "Ljava/lang/Object;", "generatedStyles", "getGeneratedStyles", "setGeneratedStyles", "generatedStyles$delegate", "Lcom/example/xie/workbench/fonts/FontWorkspace$ResultsView;", "resultsView", "getResultsView", "()Lcom/example/xie/workbench/fonts/FontWorkspace$ResultsView;", "setResultsView", "(Lcom/example/xie/workbench/fonts/FontWorkspace$ResultsView;)V", "resultsView$delegate", "activeResultsView", "getActiveResultsView", "generationResultsOpen", "getGenerationResultsOpen", "projectGenerationMethods", "getProjectGenerationMethods$app", "projectGenerationMethods$delegate", "Landroidx/compose/runtime/State;", "resultHistoryMethod", "getResultHistoryMethod$app", "visibleGenerationResults", "Lkotlin/collections/IndexedValue;", "getVisibleGenerationResults$app", "visibleGenerationResults$delegate", "generationProgress", "getGenerationProgress", "setGenerationProgress", "generationProgress$delegate", "generationStyleCount", "getGenerationStyleCount", "setGenerationStyleCount", "generationStyleCount$delegate", "generationVisual", "Lcom/example/xie/workbench/fonts/AiGenerationVisualState;", "getGenerationVisual$app", "()Lcom/example/xie/workbench/fonts/AiGenerationVisualState;", "generating", "getGenerating", "setGenerating", "generating$delegate", "generationCancelling", "getGenerationCancelling", "setGenerationCancelling", "generationCancelling$delegate", "selectedStyles", "getSelectedStyles", "()Ljava/util/Set;", "setSelectedStyles", "(Ljava/util/Set;)V", "selectedStyles$delegate", "stylePreview", "getStylePreview", "setStylePreview", "stylePreview$delegate", "stylePreviewIndex", "getStylePreviewIndex", "()Ljava/lang/Integer;", "setStylePreviewIndex", "(Ljava/lang/Integer;)V", "stylePreviewIndex$delegate", "stylePreviewLoading", "getStylePreviewLoading", "setStylePreviewLoading", "stylePreviewLoading$delegate", "stylePreviewError", "getStylePreviewError", "setStylePreviewError", "stylePreviewError$delegate", "stylePreviewJob", "stylePreviewRequest", "entitlement", "getEntitlement", "setEntitlement", "entitlement$delegate", "entitlementLoading", "getEntitlementLoading", "setEntitlementLoading", "entitlementLoading$delegate", "entitlementError", "getEntitlementError", "setEntitlementError", "entitlementError$delegate", "entitlementRevision", "paymentOrder", "getPaymentOrder", "setPaymentOrder", "paymentOrder$delegate", "fontPurchaseOpen", "getFontPurchaseOpen", "setFontPurchaseOpen", "fontPurchaseOpen$delegate", "fontPurchaseMessage", "getFontPurchaseMessage", "setFontPurchaseMessage", "fontPurchaseMessage$delegate", "fontPurchaseQuantity", "getFontPurchaseQuantity", "setFontPurchaseQuantity", "fontPurchaseQuantity$delegate", "fontPurchaseRevision", "generationJob", "composer", "Lcom/example/xie/workbench/fonts/ComponentComposer;", "getComposer", "()Lcom/example/xie/workbench/fonts/ComponentComposer;", "composer$delegate", "Lkotlin/Lazy;", "componentMode", "getComponentMode", "setComponentMode", "componentMode$delegate", "componentSamples", "getComponentSamples", "()Ljava/util/Map;", "setComponentSamples", "(Ljava/util/Map;)V", "componentSamples$delegate", "componentSnapshot", "componentSync", "Lkotlinx/coroutines/sync/Mutex;", "componentServer", "componentItems", "Lcom/example/xie/workbench/fonts/ComponentComposer$Item;", "getComponentItems$app", "componentStyles", "kotlin.jvm.PlatformType", "getComponentStyles$app", "missingComponents", "getMissingComponents", "pendingCommit", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/jvm/functions/Function1;", "hasPendingCommit", "getHasPendingCommit", "commitRecord", "Landroid/util/AtomicFile;", "installCommit", "record", "stageCommit", "font", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "reservation", "resultId", "candidateNames", "getCandidateNames", "candidateSelection", "getCandidateSelection", "setCandidateSelection", "candidateSelection$delegate", "drafts", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "history", "", "handwritingSets", "getHandwritingSets", "formulaSets", "getFormulaSets", "formulaSettings", "Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "getFormulaSettings", "()Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "readSets", "name", "project", "formula", "identityConfirmed", "getIdentityConfirmed", "confirmed", "key", "character", "strokes", "dirty", "setStrokes", "addStroke", "Lcom/example/xie/workbench/writing/PenPoint;", "undo", "erase", "point", "selectCharacter", OperatorName.CURVE_TO, "characters", "change", "next", "active", "confirmEntry", "openProject", "id", "createFormula", "renameFormula", "deleteProject", "addRoots", "chooseFormulaFont", "restoreFormula", "applyDrafts", "only", "(Lcom/example/xie/workbench/fonts/GlyphProject;Ljava/lang/Character;)Lcom/example/xie/workbench/fonts/GlyphProject;", "complete", "save", "publish", "onSaved", "ensureDownloadCatalog", "loadCatalog", "selectDownload", "item", "download", "preview", "startCapture", "ai", "captureLabel", "captureProblem", "stage", "failure", "Ljava/lang/Exception;", "Lkotlin/Exception;", AnnotatedPrivateKey.LABEL, "pollCapture", "receiveFormulaCapture", "result", "api", "(Lcom/example/xie/workbench/fonts/GlyphProject;Lorg/json/JSONObject;Lcom/example/xie/workbench/auth/FontCloudClient;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelCapture", "retryCapture", "startCursive", "pollCursive", "uppercaseKeys", "o", "saveComponents", "fontId", "snapshot", "openComponents", "componentInk", "pollComponents", "syncComponents", "(Lcom/example/xie/workbench/fonts/GlyphProject;Ljava/lang/String;Lcom/example/xie/workbench/auth/FontCloudClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishComponents", "styleCount", "closeMode", "onFinished", "finishComponents$app", "(Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;)V", "leaveComponents", "refreshEntitlement", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEntitlement", "createOrder", "provider", "quantity", "refreshOrder", "dismissOrder", "openFontPurchase", "message", "closeFontPurchase", "generationQuotaGranted", "remaining", "saveCapturedGlyphs", "projectId", "additions", "saveCapturedGlyphs$app", "generateStyles", "retryCommit", "cancelGeneration", "openGenerationResults", "closeGenerationResults", "previewStyle", "closeStylePreview", "saveSelectedStyles", "markStyleSaved", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "styleSaved", "deleteGenerationResult", "removeGenerationResults", "removed", "discardStyles", "discardStyles$app", "validName", "dismissError", "fail", "attempt", "action", "run", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "GeneratedStyle", "ResultsView", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontWorkspace {

    /* JADX INFO: renamed from: activeFormula$delegate, reason: from kotlin metadata */
    private final MutableState activeFormula;

    /* JADX INFO: renamed from: aiCaptureTarget$delegate, reason: from kotlin metadata */
    private final MutableIntState aiCaptureTarget;

    /* JADX INFO: renamed from: aiEntry$delegate, reason: from kotlin metadata */
    private final MutableState aiEntry;
    private boolean articleAnalyzed;
    private String articleOwner;

    /* JADX INFO: renamed from: articlePhotoIndex$delegate, reason: from kotlin metadata */
    private final MutableIntState articlePhotoIndex;

    /* JADX INFO: renamed from: articlePhotos$delegate, reason: from kotlin metadata */
    private final MutableState articlePhotos;
    private Map<Character, ? extends List<PenStroke>> articlePrevious;
    private Map<Character, ? extends List<PenStroke>> articleSaved;

    /* JADX INFO: renamed from: articleTranscript$delegate, reason: from kotlin metadata */
    private final MutableState articleTranscript;
    private GlyphProject automaticPhotoBase;
    private Map<Character, ? extends List<PenStroke>> automaticPhotoInk;

    /* JADX INFO: renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;

    /* JADX INFO: renamed from: candidateSelection$delegate, reason: from kotlin metadata */
    private final MutableState candidateSelection;
    private boolean captureAi;
    private Character captureCharacter;
    private FontCloudClient captureClient;
    private boolean captureComponent;

    /* JADX INFO: renamed from: captureCount$delegate, reason: from kotlin metadata */
    private final MutableIntState captureCount;
    private boolean captureCursive;
    private boolean captureFormula;
    private Set<Character> captureFormulaReceived;
    private int captureFormulaRevision;
    private String captureFormulaType;

    /* JADX INFO: renamed from: captureId$delegate, reason: from kotlin metadata */
    private final MutableState captureId;
    private Job captureJob;

    /* JADX INFO: renamed from: capturePaused$delegate, reason: from kotlin metadata */
    private final MutableState capturePaused;
    private GlyphProject captureProject;

    /* JADX INFO: renamed from: captureTotal$delegate, reason: from kotlin metadata */
    private final MutableIntState captureTotal;

    /* JADX INFO: renamed from: captureUrl$delegate, reason: from kotlin metadata */
    private final MutableState captureUrl;

    /* JADX INFO: renamed from: catalog$delegate, reason: from kotlin metadata */
    private final MutableState catalog;
    private final Function0<FontCloudClient> cloud;
    private final AtomicFile commitRecord;

    /* JADX INFO: renamed from: componentMode$delegate, reason: from kotlin metadata */
    private final MutableState componentMode;

    /* JADX INFO: renamed from: componentSamples$delegate, reason: from kotlin metadata */
    private final MutableState componentSamples;
    private String componentServer;
    private JSONObject componentSnapshot;
    private final Mutex componentSync;

    /* JADX INFO: renamed from: composer$delegate, reason: from kotlin metadata */
    private final Lazy composer;
    private final Context context;

    /* JADX INFO: renamed from: currentPage$delegate, reason: from kotlin metadata */
    private final MutableState currentPage;
    private final FontProjectStore.Saved demo;
    private boolean downloadCatalogRequested;

    /* JADX INFO: renamed from: downloadPassword$delegate, reason: from kotlin metadata */
    private final MutableState downloadPassword;
    private int downloadPreviewRequest;

    /* JADX INFO: renamed from: downloadQuery$delegate, reason: from kotlin metadata */
    private final MutableState downloadQuery;

    /* JADX INFO: renamed from: downloadSort$delegate, reason: from kotlin metadata */
    private final MutableState downloadSort;

    /* JADX INFO: renamed from: downloadedPreview$delegate, reason: from kotlin metadata */
    private final MutableState downloadedPreview;
    private final SnapshotStateMap<String, List<PenStroke>> drafts;
    private final Function0<Boolean> editable;

    /* JADX INFO: renamed from: editingAi$delegate, reason: from kotlin metadata */
    private final MutableState editingAi;

    /* JADX INFO: renamed from: entitlement$delegate, reason: from kotlin metadata */
    private final MutableState entitlement;

    /* JADX INFO: renamed from: entitlementError$delegate, reason: from kotlin metadata */
    private final MutableState entitlementError;

    /* JADX INFO: renamed from: entitlementLoading$delegate, reason: from kotlin metadata */
    private final MutableState entitlementLoading;
    private int entitlementRevision;

    /* JADX INFO: renamed from: error$delegate, reason: from kotlin metadata */
    private final MutableState error;

    /* JADX INFO: renamed from: fontPurchaseMessage$delegate, reason: from kotlin metadata */
    private final MutableState fontPurchaseMessage;

    /* JADX INFO: renamed from: fontPurchaseOpen$delegate, reason: from kotlin metadata */
    private final MutableState fontPurchaseOpen;

    /* JADX INFO: renamed from: fontPurchaseQuantity$delegate, reason: from kotlin metadata */
    private final MutableIntState fontPurchaseQuantity;
    private int fontPurchaseRevision;

    /* JADX INFO: renamed from: formulaCharacter$delegate, reason: from kotlin metadata */
    private final MutableState formulaCharacter;
    private final Map<String, String> formulaSets;

    /* JADX INFO: renamed from: formulaType$delegate, reason: from kotlin metadata */
    private final MutableState formulaType;

    /* JADX INFO: renamed from: generatedStyles$delegate, reason: from kotlin metadata */
    private final MutableState generatedStyles;

    /* JADX INFO: renamed from: generating$delegate, reason: from kotlin metadata */
    private final MutableState generating;

    /* JADX INFO: renamed from: generationCancelling$delegate, reason: from kotlin metadata */
    private final MutableState generationCancelling;
    private Job generationJob;

    /* JADX INFO: renamed from: generationProgress$delegate, reason: from kotlin metadata */
    private final MutableIntState generationProgress;

    /* JADX INFO: renamed from: generationStyleCount$delegate, reason: from kotlin metadata */
    private final MutableIntState generationStyleCount;
    private final AiGenerationVisualState generationVisual;
    private final Map<String, String> handwritingSets;
    private final Map<String, List<List<PenStroke>>> history;
    private final Function0<Unit> onChanged;
    private Job operation;

    /* JADX INFO: renamed from: paymentOrder$delegate, reason: from kotlin metadata */
    private final MutableState paymentOrder;
    private Function1<? super Continuation<? super Unit>, ? extends Object> pendingCommit;
    private Job photoOperation;
    private String photoProject;

    /* JADX INFO: renamed from: photoSamples$delegate, reason: from kotlin metadata */
    private final MutableState photoSamples;

    /* JADX INFO: renamed from: photoSamplesSaved$delegate, reason: from kotlin metadata */
    private final MutableState photoSamplesSaved;

    /* JADX INFO: renamed from: photoWorking$delegate, reason: from kotlin metadata */
    private final MutableState photoWorking;
    private Job previewJob;

    /* JADX INFO: renamed from: previewRevision$delegate, reason: from kotlin metadata */
    private final MutableIntState previewRevision;

    /* JADX INFO: renamed from: projectGenerationMethods$delegate, reason: from kotlin metadata */
    private final State projectGenerationMethods;

    /* JADX INFO: renamed from: projects$delegate, reason: from kotlin metadata */
    private final MutableState projects;

    /* JADX INFO: renamed from: recordingEntry$delegate, reason: from kotlin metadata */
    private final MutableState recordingEntry;
    private final Object restoredResults;
    private final AiGenerationHistory resultStore;

    /* JADX INFO: renamed from: resultsView$delegate, reason: from kotlin metadata */
    private final MutableState resultsView;
    private final FontProjectStore.Saved saved;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: selectedDownload$delegate, reason: from kotlin metadata */
    private final MutableState selectedDownload;

    /* JADX INFO: renamed from: selectedStyles$delegate, reason: from kotlin metadata */
    private final MutableState selectedStyles;
    private final Function0<String> serverUrl;
    private SessionLog sessionLog;

    /* JADX INFO: renamed from: status$delegate, reason: from kotlin metadata */
    private final MutableState status;
    private final FontProjectStore store;

    /* JADX INFO: renamed from: stylePreview$delegate, reason: from kotlin metadata */
    private final MutableState stylePreview;

    /* JADX INFO: renamed from: stylePreviewError$delegate, reason: from kotlin metadata */
    private final MutableState stylePreviewError;

    /* JADX INFO: renamed from: stylePreviewIndex$delegate, reason: from kotlin metadata */
    private final MutableState stylePreviewIndex;
    private Job stylePreviewJob;

    /* JADX INFO: renamed from: stylePreviewLoading$delegate, reason: from kotlin metadata */
    private final MutableState stylePreviewLoading;
    private int stylePreviewRequest;
    private String templateOwner;

    /* JADX INFO: renamed from: templatePending$delegate, reason: from kotlin metadata */
    private final MutableState templatePending;

    /* JADX INFO: renamed from: templateProgress$delegate, reason: from kotlin metadata */
    private final MutableIntState templateProgress;

    /* JADX INFO: renamed from: tool$delegate, reason: from kotlin metadata */
    private final MutableState tool;

    /* JADX INFO: renamed from: visibleGenerationResults$delegate, reason: from kotlin metadata */
    private final State visibleGenerationResults;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiCaptureMethod.values().length];
            try {
                iArr[AiCaptureMethod.Scan.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiCaptureMethod.Template.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiCaptureMethod.Photo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiCaptureMethod.Components.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$markStyleSaved$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace", m455f = "FontWorkspace.kt", m456i = {0, 0, 0}, m457l = {Imgcodecs.IMWRITE_GIF_COLORTABLE}, m458m = "markStyleSaved", m459n = {"id", "fontId", "next"}, m460s = {"L$0", "L$1", "L$2"})
    static final class C20391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C20391(Continuation<? super C20391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FontWorkspace.this.markStyleSaved(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$receiveFormulaCapture$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {667, 675}, m458m = "receiveFormulaCapture", m459n = {"p", "result", "api", "id", "roots", "samples", "additions", "current", "extra", "next", "updated", "active", "revision", "p", "result", "api", "id", "roots", "samples", "additions", "current", "extra", "next", "revision"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"})
    static final class C20471 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C20471(Continuation<? super C20471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FontWorkspace.this.receiveFormulaCapture(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$refreshEntitlement$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace", m455f = "FontWorkspace.kt", m456i = {0, 0}, m457l = {815}, m458m = "refreshEntitlement", m459n = {"api", "revision"}, m460s = {"L$0", "I$0"})
    static final class C20501 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C20501(Continuation<? super C20501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FontWorkspace.this.refreshEntitlement(this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$syncComponents$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, m457l = {1109, 773, 783, 787}, m458m = "syncComponents", m459n = {"p", "id", "api", "$this$withLock_u24default$iv", "$i$f$withLock", "p", "id", "api", "$this$withLock_u24default$iv", "previous", "$i$f$withLock", "$i$a$-withLock$default-FontWorkspace$syncComponents$2", "revision", "p", "id", "api", "$this$withLock_u24default$iv", "previous", "result", "old", "merged", "additions", "ids", "next", "ink", "$i$f$withLock", "$i$a$-withLock$default-FontWorkspace$syncComponents$2", "revision", "nextRevision", "p", "id", "api", "$this$withLock_u24default$iv", "previous", "result", "old", "merged", "additions", "ids", "next", "ink", "$i$f$withLock", "$i$a$-withLock$default-FontWorkspace$syncComponents$2", "revision", "nextRevision"}, m460s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "J$1"})
    static final class C20601 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C20601(Continuation<? super C20601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FontWorkspace.this.syncComponents(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0348 A[Catch: all -> 0x0377, TryCatch #3 {all -> 0x0377, blocks: (B:44:0x0329, B:46:0x0348, B:48:0x0353, B:50:0x035e, B:55:0x0373, B:56:0x0376, B:47:0x034b, B:49:0x0355, B:53:0x0371), top: B:70:0x0329, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x034b A[Catch: all -> 0x0377, TryCatch #3 {all -> 0x0377, blocks: (B:44:0x0329, B:46:0x0348, B:48:0x0353, B:50:0x035e, B:55:0x0373, B:56:0x0376, B:47:0x034b, B:49:0x0355, B:53:0x0371), top: B:70:0x0329, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0388  */
    /* JADX WARN: Code duplicated, block: B:70:0x0329 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public FontWorkspace(Context context, CoroutineScope scope, Function0<Boolean> editable, Function0<FontCloudClient> cloud, Function0<String> serverUrl, Function0<Unit> onChanged, FontProjectStore.Saved saved) {
        Object next;
        Object next2;
        Object objM8696constructorimpl;
        Object objM8696constructorimpl2;
        Reader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(editable, "editable");
        Intrinsics.checkNotNullParameter(cloud, "cloud");
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        this.context = context;
        this.scope = scope;
        this.editable = editable;
        this.cloud = cloud;
        this.serverUrl = serverUrl;
        this.onChanged = onChanged;
        this.demo = saved;
        FontProjectStore fontProjectStore = new FontProjectStore(new File(context.getFilesDir(), "font-manager"));
        this.store = fontProjectStore;
        saved = saved == null ? fontProjectStore.load() : saved;
        this.saved = saved;
        this.projects = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(saved.getProjects(), null, 2, null);
        this.activeFormula = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(saved.getActiveFormula(), null, 2, null);
        this.currentPage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(FontManagerPage.Preview, null, 2, null);
        this.editingAi = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        FontEntryState.Companion companion = FontEntryState.INSTANCE;
        Iterator<T> it = getProjects().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            GlyphProject glyphProject = (GlyphProject) next;
            if (!glyphProject.getFormula() && glyphProject.getAi()) {
                break;
            }
        }
        this.aiEntry = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(companion.from((GlyphProject) next), null, 2, null);
        FontEntryState.Companion companion2 = FontEntryState.INSTANCE;
        Iterator<T> it2 = getProjects().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            GlyphProject glyphProject2 = (GlyphProject) next2;
            if (!glyphProject2.getFormula() && !glyphProject2.getAi()) {
                break;
            }
        }
        this.recordingEntry = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(companion2.from((GlyphProject) next2), null, 2, null);
        this.formulaCharacter = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default('+', null, 2, null);
        this.tool = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(GlyphTool.Hand, null, 2, null);
        this.formulaType = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("数学字符", null, 2, null);
        this.status = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.error = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.busy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.captureUrl = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.captureCount = SnapshotIntStateKt.mutableIntStateOf(0);
        this.captureTotal = SnapshotIntStateKt.mutableIntStateOf(0);
        this.capturePaused = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.captureId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.captureFormulaType = "";
        this.captureFormulaReceived = SetsKt.emptySet();
        this.aiCaptureTarget = SnapshotIntStateKt.mutableIntStateOf(0);
        this.downloadQuery = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.downloadSort = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("popular", null, 2, null);
        this.catalog = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.selectedDownload = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.downloadedPreview = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.downloadPassword = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.previewRevision = SnapshotIntStateKt.mutableIntStateOf(0);
        this.photoSamples = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.photoSamplesSaved = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.automaticPhotoInk = MapsKt.emptyMap();
        this.articlePhotos = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.articleTranscript = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.articlePhotoIndex = SnapshotIntStateKt.mutableIntStateOf(0);
        this.photoWorking = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.templatePending = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.templateProgress = SnapshotIntStateKt.mutableIntStateOf(0);
        this.articleSaved = MapsKt.emptyMap();
        this.articlePrevious = MapsKt.emptyMap();
        this.resultStore = new AiGenerationHistory(new File(this.context.getFilesDir(), "font-manager/ai-results"));
        try {
            Result.Companion companion3 = Result.INSTANCE;
            FontWorkspace fontWorkspace = this;
            objM8696constructorimpl = Result.m8696constructorimpl(this.demo == null ? this.resultStore.load() : CollectionsKt.emptyList());
        } catch (Throwable th) {
            Result.Companion companion4 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl) != null) {
            setError("生成记录读取失败，请保留本机数据");
        }
        this.restoredResults = objM8696constructorimpl;
        this.generatedStyles = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Result.m8702isFailureimpl(objM8696constructorimpl) ? CollectionsKt.emptyList() : objM8696constructorimpl, null, 2, null);
        this.resultsView = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.projectGenerationMethods = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.projectGenerationMethods_delegate$lambda$48(this.f$0);
            }
        });
        this.visibleGenerationResults = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.visibleGenerationResults_delegate$lambda$51(this.f$0);
            }
        });
        this.generationProgress = SnapshotIntStateKt.mutableIntStateOf(0);
        this.generationStyleCount = SnapshotIntStateKt.mutableIntStateOf(1);
        this.generationVisual = new AiGenerationVisualState();
        this.generating = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.generationCancelling = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.selectedStyles = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
        this.stylePreview = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.stylePreviewIndex = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.stylePreviewLoading = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.stylePreviewError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.entitlement = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.entitlementLoading = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.entitlementError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.paymentOrder = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.fontPurchaseOpen = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.fontPurchaseMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.fontPurchaseQuantity = SnapshotIntStateKt.mutableIntStateOf(1);
        this.composer = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.composer_delegate$lambda$52(this.f$0);
            }
        });
        this.componentMode = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.componentSamples = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
        this.componentSync = MutexKt.Mutex$default(false, 1, null);
        this.componentServer = "";
        AtomicFile atomicFile = new AtomicFile(new File(this.context.getFilesDir(), "font-manager/pending-commit.json"));
        this.commitRecord = atomicFile;
        if (this.demo == null) {
            if (atomicFile.getBaseFile().exists()) {
                Result.Companion companion5 = Result.INSTANCE;
                FontWorkspace fontWorkspace2 = this;
                FileInputStream fileInputStreamOpenRead = this.commitRecord.openRead();
                Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead, "openRead(...)");
                inputStreamReader = new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8);
                if (inputStreamReader instanceof BufferedReader) {
                    bufferedReader = (BufferedReader) inputStreamReader;
                } else {
                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                }
                bufferedReader2 = bufferedReader;
                String text = TextStreamsKt.readText(bufferedReader2);
                CloseableKt.closeFinally(bufferedReader2, null);
                installCommit(new JSONObject(text));
                objM8696constructorimpl2 = Result.m8696constructorimpl(Unit.INSTANCE);
                if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl2) != null) {
                    setError("额度确认记录读取失败，请保留本机字体并重试");
                }
            } else {
                if (new File(atomicFile.getBaseFile().getPath() + ".bak").exists()) {
                    try {
                        Result.Companion companion6 = Result.INSTANCE;
                        FontWorkspace fontWorkspace3 = this;
                        FileInputStream fileInputStreamOpenRead2 = this.commitRecord.openRead();
                        Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead2, "openRead(...)");
                        inputStreamReader = new InputStreamReader(fileInputStreamOpenRead2, Charsets.UTF_8);
                        if (inputStreamReader instanceof BufferedReader) {
                            bufferedReader = (BufferedReader) inputStreamReader;
                        } else {
                            bufferedReader = new BufferedReader(inputStreamReader, 8192);
                        }
                        bufferedReader2 = bufferedReader;
                        try {
                            String text2 = TextStreamsKt.readText(bufferedReader2);
                            CloseableKt.closeFinally(bufferedReader2, null);
                            installCommit(new JSONObject(text2));
                            objM8696constructorimpl2 = Result.m8696constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(bufferedReader2, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        Result.Companion companion7 = Result.INSTANCE;
                        objM8696constructorimpl2 = Result.m8696constructorimpl(ResultKt.createFailure(th4));
                    }
                    if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl2) != null) {
                        setError("额度确认记录读取失败，请保留本机字体并重试");
                    }
                }
            }
        }
        this.candidateSelection = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.drafts = SnapshotStateKt.mutableStateMapOf();
        this.history = new LinkedHashMap();
        this.handwritingSets = readSets("character-sets");
        this.formulaSets = readSets("formula-sets");
    }

    public /* synthetic */ FontWorkspace(Context context, CoroutineScope coroutineScope, Function0 function0, Function0 function1, Function0 function2, Function0 function3, FontProjectStore.Saved saved, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, coroutineScope, function0, function1, function2, function3, (i & 64) != 0 ? null : saved);
    }

    /* JADX INFO: renamed from: getSessionLog$app, reason: from getter */
    public final SessionLog getSessionLog() {
        return this.sessionLog;
    }

    public final void setSessionLog$app(SessionLog sessionLog) {
        this.sessionLog = sessionLog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProjects(List<GlyphProject> list) {
        this.projects.setValue(list);
    }

    public final List<GlyphProject> getProjects() {
        return (List) this.projects.getValue();
    }

    private final void setActiveFormula(String str) {
        this.activeFormula.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getActiveFormula() {
        return (String) this.activeFormula.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FontManagerPage getCurrentPage() {
        return (FontManagerPage) this.currentPage.getValue();
    }

    private final void setCurrentPage(FontManagerPage fontManagerPage) {
        this.currentPage.setValue(fontManagerPage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getEditingAi() {
        return ((Boolean) this.editingAi.getValue()).booleanValue();
    }

    private final void setEditingAi(boolean z) {
        this.editingAi.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FontEntryState getAiEntry() {
        return (FontEntryState) this.aiEntry.getValue();
    }

    private final void setAiEntry(FontEntryState fontEntryState) {
        this.aiEntry.setValue(fontEntryState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FontEntryState getRecordingEntry() {
        return (FontEntryState) this.recordingEntry.getValue();
    }

    private final void setRecordingEntry(FontEntryState fontEntryState) {
        this.recordingEntry.setValue(fontEntryState);
    }

    private final FontEntryState getEntry() {
        return getEditingAi() ? getAiEntry() : getRecordingEntry();
    }

    private final void setEntry(FontEntryState fontEntryState) {
        if (getEditingAi()) {
            if (!Intrinsics.areEqual(getAiEntry().getProjectId(), fontEntryState.getProjectId())) {
                closeGenerationResults();
            }
            setAiEntry(fontEntryState);
            return;
        }
        setRecordingEntry(fontEntryState);
    }

    public final FontManagerPage getPage() {
        return getCurrentPage();
    }

    public final void setPage(FontManagerPage value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value == FontManagerPage.Ai || value == FontManagerPage.Recording) {
            boolean z = value == FontManagerPage.Ai;
            if (getEditingAi() != z) {
                setError(null);
                setStatus(null);
            }
            if (z && Result.m8702isFailureimpl(this.restoredResults)) {
                setError("生成记录读取失败，请保留本机数据");
            }
            setEditingAi(z);
        }
        setCurrentPage(value);
    }

    public final List<GlyphProject> getEntryProjects() {
        List<GlyphProject> projects = getProjects();
        ArrayList arrayList = new ArrayList();
        for (Object obj : projects) {
            GlyphProject glyphProject = (GlyphProject) obj;
            if (!glyphProject.getFormula() && glyphProject.getAi() == getEditingAi()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String getSelectedProject() {
        return getEntry().getProjectId();
    }

    public final void setSelectedProject(String str) {
        setEntry(FontEntryState.copy$default(getEntry(), str, null, null, null, null, (char) 0, 62, null));
    }

    public final char getSelectedCharacter() {
        return getEntry().getCharacter();
    }

    public final void setSelectedCharacter(char c) {
        setEntry(FontEntryState.copy$default(getEntry(), null, null, null, null, null, c, 31, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final char getFormulaCharacter() {
        return ((Character) this.formulaCharacter.getValue()).charValue();
    }

    public final void setFormulaCharacter(char c) {
        this.formulaCharacter.setValue(Character.valueOf(c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GlyphTool getTool() {
        return (GlyphTool) this.tool.getValue();
    }

    public final void setTool(GlyphTool glyphTool) {
        Intrinsics.checkNotNullParameter(glyphTool, "<set-?>");
        this.tool.setValue(glyphTool);
    }

    public final String getNameInput() {
        return getEntry().getName();
    }

    public final void setNameInput(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEntry(FontEntryState.copy$default(getEntry(), null, value, null, null, null, (char) 0, 61, null));
    }

    public final String getAuthorInput() {
        return getEntry().getAuthor();
    }

    public final void setAuthorInput(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEntry(FontEntryState.copy$default(getEntry(), null, null, value, null, null, (char) 0, 59, null));
    }

    public final String getPasswordInput() {
        return getEntry().getPassword();
    }

    public final void setPasswordInput(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEntry(FontEntryState.copy$default(getEntry(), null, null, null, value, null, (char) 0, 55, null));
    }

    public final String getEntryType() {
        return getEntry().getEntryType();
    }

    public final void setEntryType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEntry(FontEntryState.copy$default(getEntry(), null, null, null, null, value, (char) 0, 47, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getFormulaType() {
        return (String) this.formulaType.getValue();
    }

    public final void setFormulaType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formulaType.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatus(String str) {
        this.status.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getStatus() {
        return (String) this.status.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setError(String str) {
        this.error.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getError() {
        return (String) this.error.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBusy(boolean z) {
        this.busy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBusy() {
        return ((Boolean) this.busy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCaptureUrl(String str) {
        this.captureUrl.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getCaptureUrl() {
        return (String) this.captureUrl.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCaptureCount(int i) {
        this.captureCount.setIntValue(i);
    }

    public final int getCaptureCount() {
        return this.captureCount.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCaptureTotal(int i) {
        this.captureTotal.setIntValue(i);
    }

    public final int getCaptureTotal() {
        return this.captureTotal.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCapturePaused(boolean z) {
        this.capturePaused.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getCapturePaused() {
        return ((Boolean) this.capturePaused.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final String getCaptureId() {
        return (String) this.captureId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCaptureId(String str) {
        this.captureId.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAiCaptureTarget(int i) {
        this.aiCaptureTarget.setIntValue(i);
    }

    public final int getAiCaptureTarget() {
        return this.aiCaptureTarget.getIntValue();
    }

    public final int getAiCaptureRecorded() {
        AiInputSamples aiInputs;
        Map<Character, List<PenStroke>> scan;
        GlyphProject glyphProjectProject = project(false);
        if (glyphProjectProject == null || (aiInputs = glyphProjectProject.getAiInputs()) == null || (scan = aiInputs.getScan()) == null) {
            return 0;
        }
        return scan.size();
    }

    public final String getAiCaptureStatus() {
        if (getAiCaptureTarget() <= 0) {
            return "正在生成二维码…";
        }
        if (getAiCaptureRecorded() >= getAiCaptureTarget()) {
            return "累计已保存" + getAiCaptureRecorded() + "/" + getAiCaptureTarget() + "字 · 推荐样本已录满，可生成字体";
        }
        return "已录入" + getAiCaptureRecorded() + "/" + getAiCaptureTarget() + "字";
    }

    public final boolean getCapturing() {
        return getCaptureId() != null;
    }

    public final AiCaptureMethod getAiCaptureMethod$app() {
        if (!getCapturing()) {
            return null;
        }
        if (this.captureComponent) {
            return AiCaptureMethod.Components;
        }
        if (this.captureAi) {
            return AiCaptureMethod.Scan;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDownloadQuery() {
        return (String) this.downloadQuery.getValue();
    }

    public final void setDownloadQuery(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadQuery.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDownloadSort() {
        return (String) this.downloadSort.getValue();
    }

    public final void setDownloadSort(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadSort.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCatalog(List<? extends JSONObject> list) {
        this.catalog.setValue(list);
    }

    public final List<JSONObject> getCatalog() {
        return (List) this.catalog.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelectedDownload(JSONObject jSONObject) {
        this.selectedDownload.setValue(jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject getSelectedDownload() {
        return (JSONObject) this.selectedDownload.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDownloadedPreview(GfontData gfontData) {
        this.downloadedPreview.setValue(gfontData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GfontData getDownloadedPreview() {
        return (GfontData) this.downloadedPreview.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDownloadPassword() {
        return (String) this.downloadPassword.getValue();
    }

    public final void setDownloadPassword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadPassword.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPreviewRevision(int i) {
        this.previewRevision.setIntValue(i);
    }

    public final int getPreviewRevision() {
        return this.previewRevision.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPhotoSamples(List<PhotoSample> list) {
        this.photoSamples.setValue(list);
    }

    public final List<PhotoSample> getPhotoSamples$app() {
        return (List) this.photoSamples.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPhotoSamplesSaved(boolean z) {
        this.photoSamplesSaved.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getPhotoSamplesSaved() {
        return ((Boolean) this.photoSamplesSaved.getValue()).booleanValue();
    }

    private final void setArticlePhotos(List<PhotoSource> list) {
        this.articlePhotos.setValue(list);
    }

    public final List<PhotoSource> getArticlePhotos$app() {
        return (List) this.articlePhotos.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setArticleTranscript(String str) {
        this.articleTranscript.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getArticleTranscript() {
        return (String) this.articleTranscript.getValue();
    }

    private final void setArticlePhotoIndex(int i) {
        this.articlePhotoIndex.setIntValue(i);
    }

    public final int getArticlePhotoIndex() {
        return this.articlePhotoIndex.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPhotoWorking(boolean z) {
        this.photoWorking.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getPhotoWorking() {
        return ((Boolean) this.photoWorking.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTemplatePending(boolean z) {
        this.templatePending.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getTemplatePending() {
        return ((Boolean) this.templatePending.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTemplateProgress(int i) {
        this.templateProgress.setIntValue(i);
    }

    public final int getTemplateProgress() {
        return this.templateProgress.getIntValue();
    }

    private final String photoIdentity(GlyphProject p) {
        if (p == null) {
            return null;
        }
        return p.getId() + "\u0000" + p.getName() + "\u0000" + p.getAuthor() + "\u0000" + p.getEntryType();
    }

    public final void preparePhotoDialog$app() {
        GlyphProject glyphProjectProject = project(false);
        String strPhotoIdentity = photoIdentity(glyphProjectProject);
        if (!Intrinsics.areEqual(this.articleOwner, strPhotoIdentity)) {
            setArticlePhotos(CollectionsKt.emptyList());
            setArticleTranscript("");
            setArticlePhotoIndex(0);
            this.articleAnalyzed = false;
            this.articleSaved = MapsKt.emptyMap();
            this.articlePrevious = MapsKt.emptyMap();
            this.articleOwner = strPhotoIdentity;
            discardPhotos();
        }
        if (!Intrinsics.areEqual(this.templateOwner, strPhotoIdentity)) {
            setTemplatePending(false);
            setTemplateProgress(0);
            this.templateOwner = strPhotoIdentity;
        }
        if (Intrinsics.areEqual(this.photoProject, glyphProjectProject != null ? glyphProjectProject.getId() : null)) {
            return;
        }
        discardPhotos();
    }

    public final void selectArticlePhotos$app(List<? extends Uri> uris) {
        GlyphProject glyphProjectConfirmed;
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (glyphProjectConfirmed = confirmed()) == null) {
            return;
        }
        int size = uris.size();
        if (1 > size || size >= 11) {
            fail("每次请选择1至10张照片");
            return;
        }
        preparePhotoDialog$app();
        this.articleOwner = photoIdentity(glyphProjectConfirmed);
        List<? extends Uri> list = uris;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new PhotoSource((Uri) it.next(), 0, 2, null));
        }
        setArticlePhotos(arrayList);
        setArticlePhotoIndex(0);
        this.articleAnalyzed = false;
        this.articleSaved = MapsKt.emptyMap();
        this.articlePrevious = MapsKt.emptyMap();
        discardPhotos();
        setError(null);
        setStatus("已选择 " + uris.size() + " 张照片");
    }

    public final void updateArticleTranscript(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (getBusy()) {
            return;
        }
        setArticleTranscript(StringsKt.take(text, ProgressIndicatorKt.CircularAnimationProgressDuration));
        this.articleAnalyzed = false;
        PhotoSample photoSample = (PhotoSample) CollectionsKt.firstOrNull((List) getPhotoSamples$app());
        if (photoSample == null || !photoSample.getMatchingOnly()) {
            return;
        }
        discardPhotos();
    }

    public final void showArticlePhoto(int index) {
        if (getBusy() || index < 0 || index >= getArticlePhotos$app().size()) {
            return;
        }
        setArticlePhotoIndex(index);
    }

    public final void rotateArticlePhoto(int degrees) {
        if (getBusy()) {
            return;
        }
        int size = getArticlePhotos$app().size();
        int articlePhotoIndex = getArticlePhotoIndex();
        if (articlePhotoIndex < 0 || articlePhotoIndex >= size) {
            return;
        }
        List<PhotoSource> articlePhotos$app = getArticlePhotos$app();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(articlePhotos$app, 10));
        int i = 0;
        for (Object obj : articlePhotos$app) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PhotoSource photoSourceCopy$default = (PhotoSource) obj;
            if (i == getArticlePhotoIndex()) {
                photoSourceCopy$default = PhotoSource.copy$default(photoSourceCopy$default, null, (photoSourceCopy$default.getRotation() + degrees) % 360, 1, null);
            }
            arrayList.add(photoSourceCopy$default);
            i = i2;
        }
        setArticlePhotos(arrayList);
        this.articleAnalyzed = false;
        discardPhotos();
        setStatus("照片已旋转，请重新识别或核对内容");
    }

    public final void cancelPhotoOperation() {
        Job job = this.photoOperation;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void recognizeArticle() {
        processPhotos$default(this, true, null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void analyzeArticleContent$app$default(FontWorkspace fontWorkspace, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        fontWorkspace.analyzeArticleContent$app(function0);
    }

    public final void analyzeArticleContent$app(Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        processPhotos$default(this, false, null, onReady, 3, null);
    }

    public final void uploadTemplatePhotos(List<? extends Uri> uris) {
        GlyphProject glyphProjectConfirmed;
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (glyphProjectConfirmed = confirmed()) == null) {
            return;
        }
        if (uris.size() != 5) {
            fail("请一次选择5张图片，顺序为第1页到第5页");
            return;
        }
        this.templateOwner = photoIdentity(glyphProjectConfirmed);
        setTemplatePending(true);
        setTemplateProgress(0);
        processPhotos$default(this, false, uris, null, 5, null);
    }

    public final void generateFromPhotos$app(final int count, boolean template, final Function0<Unit> onStarted) {
        Intrinsics.checkNotNullParameter(onStarted, "onStarted");
        if (getBusy() || getGenerating()) {
            return;
        }
        final AiCaptureMethod aiCaptureMethod = template ? AiCaptureMethod.Template : AiCaptureMethod.Photo;
        if (template && getTemplatePending()) {
            fail("请先成功上传5页书写图片");
            return;
        }
        if (!template && !getArticlePhotos$app().isEmpty() && !this.articleAnalyzed) {
            if (StringsKt.isBlank(getArticleTranscript())) {
                fail("请先识别并核对文字内容");
                return;
            } else {
                analyzeArticleContent$app(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontWorkspace.generateFromPhotos$lambda$7(this.f$0, count, aiCaptureMethod, onStarted);
                    }
                });
                return;
            }
        }
        generateStyles(count, aiCaptureMethod);
        if (getGenerating()) {
            onStarted.invoke();
        }
    }

    static final Unit generateFromPhotos$lambda$7(FontWorkspace fontWorkspace, int i, AiCaptureMethod aiCaptureMethod, Function0 function0) {
        fontWorkspace.generateStyles(i, aiCaptureMethod);
        if (fontWorkspace.getGenerating()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public final int aiSampleCount$app(AiCaptureMethod method) {
        AiInputSamples aiInputs;
        Map<Character, List<PenStroke>> template;
        Map<Character, List<PenStroke>> matchingOnly;
        Intrinsics.checkNotNullParameter(method, "method");
        int i = WhenMappings.$EnumSwitchMapping$0[method.ordinal()];
        if (i == 1) {
            return getAiCaptureRecorded();
        }
        int i2 = 0;
        if (i == 2) {
            GlyphProject glyphProjectProject = project(false);
            if (glyphProjectProject == null || (aiInputs = glyphProjectProject.getAiInputs()) == null || (template = aiInputs.getTemplate()) == null) {
                return 0;
            }
            return template.size();
        }
        if (i == 3) {
            GlyphProject glyphProjectProject2 = project(false);
            if (glyphProjectProject2 == null || (matchingOnly = glyphProjectProject2.getMatchingOnly()) == null) {
                return 0;
            }
            return matchingOnly.size();
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        List<ComponentComposer.Item> componentItems$app = getComponentItems$app();
        if (!(componentItems$app instanceof Collection) || !componentItems$app.isEmpty()) {
            Iterator<T> it = componentItems$app.iterator();
            while (it.hasNext()) {
                if (((ComponentComposer.Item) it.next()).getRequired() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i2 - getMissingComponents().size();
    }

    public final boolean aiInputReady$app(AiCaptureMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        int i = WhenMappings.$EnumSwitchMapping$0[method.ordinal()];
        if (i == 1) {
            return aiSampleCount$app(method) >= 50;
        }
        if (i == 2) {
            return !getTemplatePending() && aiSampleCount$app(method) >= 50;
        }
        if (i != 3) {
            if (i == 4) {
                return getComponentMode() && getMissingComponents().isEmpty();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (getArticlePhotos$app().isEmpty() || this.articleAnalyzed) {
            return aiSampleCount$app(method) >= 50;
        }
        return !StringsKt.isBlank(getArticleTranscript());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void processPhotos$default(FontWorkspace fontWorkspace, boolean z, List list, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        fontWorkspace.processPhotos(z, list, function0);
    }

    private final void processPhotos(boolean recognize, List<? extends Uri> templateUris, Function0<Unit> onReady) {
        GlyphProject glyphProjectConfirmed;
        String str;
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (glyphProjectConfirmed = confirmed()) == null) {
            return;
        }
        List list = CollectionsKt.toList(getArticlePhotos$app());
        if (templateUris == null && (list.isEmpty() || !Intrinsics.areEqual(this.articleOwner, photoIdentity(glyphProjectConfirmed)))) {
            fail("请先选择文章照片");
            return;
        }
        boolean z = templateUris != null;
        if (z) {
            discardPhotos();
        }
        setBusy(true);
        setPhotoWorking(true);
        setError(null);
        if (z) {
            str = "正在提取5页模板…";
        } else {
            str = recognize ? "正在识别内容…" : "正在按内容更新字形…";
        }
        setStatus(str);
        this.photoOperation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20462(recognize, this, glyphProjectConfirmed, z, onReady, list, templateUris, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 1, 1, 1, 1}, m457l = {210, 214}, m458m = "invokeSuspend", m459n = {"$this$launch", "extracted", "success", "$this$launch", "extracted", TextBundle.TEXT_ENTRY, "success"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"})
    static final class C20462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onReady;

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f279$p;
        final /* synthetic */ boolean $recognize;
        final /* synthetic */ List<PhotoSource> $sources;
        final /* synthetic */ boolean $template;
        final /* synthetic */ List<Uri> $templateUris;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20462(boolean z, FontWorkspace fontWorkspace, GlyphProject glyphProject, boolean z2, Function0<Unit> function0, List<PhotoSource> list, List<? extends Uri> list2, Continuation<? super C20462> continuation) {
            super(2, continuation);
            this.$recognize = z;
            this.this$0 = fontWorkspace;
            this.f279$p = glyphProject;
            this.$template = z2;
            this.$onReady = function0;
            this.$sources = list;
            this.$templateUris = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20462 c20462 = new C20462(this.$recognize, this.this$0, this.f279$p, this.$template, this.$onReady, this.$sources, this.$templateUris, continuation);
            c20462.L$0 = obj;
            return c20462;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0088 A[Catch: Exception -> 0x009b, all -> 0x0198, TryCatch #1 {Exception -> 0x009b, blocks: (B:27:0x007a, B:29:0x0088, B:30:0x008e, B:31:0x009a), top: B:94:0x007a }] */
        /* JADX WARN: Code duplicated, block: B:30:0x008e A[Catch: Exception -> 0x009b, all -> 0x0198, TryCatch #1 {Exception -> 0x009b, blocks: (B:27:0x007a, B:29:0x0088, B:30:0x008e, B:31:0x009a), top: B:94:0x007a }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[Catch: Exception -> 0x0025, all -> 0x0198, TryCatch #3 {all -> 0x0198, blocks: (B:7:0x0020, B:40:0x00d6, B:42:0x00e1, B:44:0x00e9, B:46:0x00f9, B:48:0x0107, B:50:0x0115, B:52:0x0123, B:55:0x0163, B:56:0x0167, B:61:0x0184, B:62:0x0190, B:71:0x019c, B:74:0x01a2, B:75:0x01a9, B:78:0x01b2, B:27:0x007a, B:29:0x0088, B:30:0x008e, B:31:0x009a, B:21:0x0052, B:23:0x0056), top: B:97:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00f9 A[Catch: Exception -> 0x0025, all -> 0x0198, TryCatch #3 {all -> 0x0198, blocks: (B:7:0x0020, B:40:0x00d6, B:42:0x00e1, B:44:0x00e9, B:46:0x00f9, B:48:0x0107, B:50:0x0115, B:52:0x0123, B:55:0x0163, B:56:0x0167, B:61:0x0184, B:62:0x0190, B:71:0x019c, B:74:0x01a2, B:75:0x01a9, B:78:0x01b2, B:27:0x007a, B:29:0x0088, B:30:0x008e, B:31:0x009a, B:21:0x0052, B:23:0x0056), top: B:97:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x0163 A[Catch: Exception -> 0x0025, all -> 0x0198, TRY_ENTER, TryCatch #3 {all -> 0x0198, blocks: (B:7:0x0020, B:40:0x00d6, B:42:0x00e1, B:44:0x00e9, B:46:0x00f9, B:48:0x0107, B:50:0x0115, B:52:0x0123, B:55:0x0163, B:56:0x0167, B:61:0x0184, B:62:0x0190, B:71:0x019c, B:74:0x01a2, B:75:0x01a9, B:78:0x01b2, B:27:0x007a, B:29:0x0088, B:30:0x008e, B:31:0x009a, B:21:0x0052, B:23:0x0056), top: B:97:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x0167 A[Catch: Exception -> 0x0025, all -> 0x0198, TRY_LEAVE, TryCatch #3 {all -> 0x0198, blocks: (B:7:0x0020, B:40:0x00d6, B:42:0x00e1, B:44:0x00e9, B:46:0x00f9, B:48:0x0107, B:50:0x0115, B:52:0x0123, B:55:0x0163, B:56:0x0167, B:61:0x0184, B:62:0x0190, B:71:0x019c, B:74:0x01a2, B:75:0x01a9, B:78:0x01b2, B:27:0x007a, B:29:0x0088, B:30:0x008e, B:31:0x009a, B:21:0x0052, B:23:0x0056), top: B:97:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0176 A[LOOP:0: B:58:0x0170->B:60:0x0176, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:74:0x01a2 A[Catch: all -> 0x0198, TRY_ENTER, TryCatch #3 {all -> 0x0198, blocks: (B:7:0x0020, B:40:0x00d6, B:42:0x00e1, B:44:0x00e9, B:46:0x00f9, B:48:0x0107, B:50:0x0115, B:52:0x0123, B:55:0x0163, B:56:0x0167, B:61:0x0184, B:62:0x0190, B:71:0x019c, B:74:0x01a2, B:75:0x01a9, B:78:0x01b2, B:27:0x007a, B:29:0x0088, B:30:0x008e, B:31:0x009a, B:21:0x0052, B:23:0x0056), top: B:97:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x01a9 A[Catch: all -> 0x0198, TryCatch #3 {all -> 0x0198, blocks: (B:7:0x0020, B:40:0x00d6, B:42:0x00e1, B:44:0x00e9, B:46:0x00f9, B:48:0x0107, B:50:0x0115, B:52:0x0123, B:55:0x0163, B:56:0x0167, B:61:0x0184, B:62:0x0190, B:71:0x019c, B:74:0x01a2, B:75:0x01a9, B:78:0x01b2, B:27:0x007a, B:29:0x0088, B:30:0x008e, B:31:0x009a, B:21:0x0052, B:23:0x0056), top: B:97:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x01af  */
        /* JADX WARN: Code duplicated, block: B:82:0x01c6 A[LOOP:1: B:80:0x01c0->B:82:0x01c6, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:91:0x01f9 A[LOOP:2: B:89:0x01f3->B:91:0x01f9, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v23 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Iterator it;
            ArrayList arrayList;
            int i;
            Object objWithContext;
            List list;
            String articleTranscript;
            String str;
            boolean z;
            FontWorkspace fontWorkspace;
            String message;
            Iterator it2;
            GlyphProject glyphProjectProject;
            GlyphProject glyphProject;
            boolean z2;
            FontWorkspace fontWorkspace2;
            Iterator it3;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r3 = this.label;
            int i2 = 1;
            try {
                if (r3 != 0) {
                    if (r3 == 1) {
                        int i3 = this.I$0;
                        List list2 = (List) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            i = i3;
                            arrayList = list2;
                            objWithContext = obj;
                            try {
                                str = (String) objWithContext;
                                CoroutineScopeKt.ensureActive(coroutineScope);
                                if (!StringsKt.isBlank(str)) {
                                    throw new IllegalArgumentException("未识别到文字，请换用清晰照片或填写内容".toString());
                                }
                                this.this$0.setArticleTranscript(str);
                                list = arrayList;
                                try {
                                    articleTranscript = this.this$0.getArticleTranscript();
                                    this.L$0 = coroutineScope;
                                    this.L$1 = list;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(articleTranscript);
                                    this.I$0 = i;
                                    this.label = 2;
                                    if (BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(this.this$0, this.$templateUris, list, this.$sources, articleTranscript, null), this) != coroutine_suspended) {
                                        arrayList = list;
                                        CoroutineScopeKt.ensureActive(coroutineScope);
                                        if (this.this$0.getIdentityConfirmed()) {
                                            glyphProject = this.f279$p;
                                            if (Intrinsics.areEqual(glyphProjectProject.getId(), glyphProject.getId())) {
                                                Map mapSaveAutomaticPhotos = this.this$0.saveAutomaticPhotos(this.f279$p, arrayList, this.$template);
                                                this.this$0.discardPhotos();
                                                this.this$0.photoProject = this.f279$p.getId();
                                                this.this$0.setPhotoSamples(CollectionsKt.toList(arrayList));
                                                this.this$0.setPhotoSamplesSaved(true);
                                                this.this$0.automaticPhotoBase = this.f279$p;
                                                this.this$0.automaticPhotoInk = mapSaveAutomaticPhotos;
                                                arrayList.clear();
                                                z2 = this.$template;
                                                fontWorkspace2 = this.this$0;
                                                if (z2) {
                                                    fontWorkspace2.setTemplatePending(false);
                                                } else {
                                                    fontWorkspace2.articleAnalyzed = true;
                                                }
                                                it3 = arrayList.iterator();
                                                while (it3.hasNext()) {
                                                    ((PhotoSample) it3.next()).getImage().recycle();
                                                }
                                            }
                                        }
                                        throw new IllegalArgumentException("当前字体已变化，请重新导入照片".toString());
                                    }
                                    return coroutine_suspended;
                                } catch (Exception e) {
                                    e = e;
                                    i2 = i;
                                    arrayList = list;
                                    z = e instanceof CancellationException;
                                    fontWorkspace = this.this$0;
                                    if (z) {
                                        fontWorkspace.setStatus("已取消，本次样本未保存");
                                    } else {
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "照片处理失败";
                                        }
                                        fontWorkspace.setError(message);
                                        this.this$0.setStatus(null);
                                    }
                                    it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        ((PhotoSample) it2.next()).getImage().recycle();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    r3 = list;
                                    it = ((Iterable) r3).iterator();
                                    while (it.hasNext()) {
                                        ((PhotoSample) it.next()).getImage().recycle();
                                    }
                                    this.this$0.setPhotoWorking(false);
                                    this.this$0.setBusy(false);
                                    this.this$0.photoOperation = null;
                                    throw th;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                i2 = i;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i2 = i3;
                            arrayList = list2;
                        } catch (Throwable th2) {
                            th = th2;
                            r3 = list2;
                            it = ((Iterable) r3).iterator();
                            while (it.hasNext()) {
                                ((PhotoSample) it.next()).getImage().recycle();
                            }
                            this.this$0.setPhotoWorking(false);
                            this.this$0.setBusy(false);
                            this.this$0.photoOperation = null;
                            throw th;
                        }
                    } else {
                        if (r3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i4 = this.I$0;
                        arrayList = (List) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            CoroutineScopeKt.ensureActive(coroutineScope);
                            if (this.this$0.getIdentityConfirmed() && (glyphProjectProject = this.this$0.project(false)) != null) {
                                glyphProject = this.f279$p;
                                if (Intrinsics.areEqual(glyphProjectProject.getId(), glyphProject.getId()) && Intrinsics.areEqual(glyphProjectProject.getName(), glyphProject.getName()) && Intrinsics.areEqual(glyphProjectProject.getAuthor(), glyphProject.getAuthor()) && Intrinsics.areEqual(glyphProjectProject.getEntryType(), glyphProject.getEntryType())) {
                                    Map mapSaveAutomaticPhotos2 = this.this$0.saveAutomaticPhotos(this.f279$p, arrayList, this.$template);
                                    this.this$0.discardPhotos();
                                    this.this$0.photoProject = this.f279$p.getId();
                                    this.this$0.setPhotoSamples(CollectionsKt.toList(arrayList));
                                    this.this$0.setPhotoSamplesSaved(true);
                                    this.this$0.automaticPhotoBase = this.f279$p;
                                    this.this$0.automaticPhotoInk = mapSaveAutomaticPhotos2;
                                    arrayList.clear();
                                    z2 = this.$template;
                                    fontWorkspace2 = this.this$0;
                                    if (z2) {
                                        fontWorkspace2.setTemplatePending(false);
                                    } else {
                                        fontWorkspace2.articleAnalyzed = true;
                                    }
                                    it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        ((PhotoSample) it3.next()).getImage().recycle();
                                    }
                                }
                            }
                            throw new IllegalArgumentException("当前字体已变化，请重新导入照片".toString());
                        } catch (Exception e4) {
                            e = e4;
                            i2 = i4;
                            z = e instanceof CancellationException;
                            fontWorkspace = this.this$0;
                            if (z) {
                                fontWorkspace.setStatus("已取消，本次样本未保存");
                            } else {
                                message = e.getMessage();
                                if (message == null) {
                                    message = "照片处理失败";
                                }
                                fontWorkspace.setError(message);
                                this.this$0.setStatus(null);
                            }
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                ((PhotoSample) it2.next()).getImage().recycle();
                            }
                        }
                    }
                    z = e instanceof CancellationException;
                    fontWorkspace = this.this$0;
                    if (z) {
                        fontWorkspace.setStatus("已取消，本次样本未保存");
                    } else {
                        message = e.getMessage();
                        if (message == null) {
                            message = "照片处理失败";
                        }
                        fontWorkspace.setError(message);
                        this.this$0.setStatus(null);
                    }
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((PhotoSample) it2.next()).getImage().recycle();
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    arrayList = new ArrayList();
                    try {
                        if (this.$recognize) {
                            this.L$0 = coroutineScope;
                            this.L$1 = arrayList;
                            this.I$0 = 0;
                            this.label = 1;
                            objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$processPhotos$2$text$1(this.this$0, this.$sources, null), this);
                            if (objWithContext != coroutine_suspended) {
                                i = 0;
                                str = (String) objWithContext;
                                CoroutineScopeKt.ensureActive(coroutineScope);
                                if (!StringsKt.isBlank(str)) {
                                    throw new IllegalArgumentException("未识别到文字，请换用清晰照片或填写内容".toString());
                                }
                                this.this$0.setArticleTranscript(str);
                                list = arrayList;
                                articleTranscript = this.this$0.getArticleTranscript();
                                this.L$0 = coroutineScope;
                                this.L$1 = list;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(articleTranscript);
                                this.I$0 = i;
                                this.label = 2;
                                if (BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(this.this$0, this.$templateUris, list, this.$sources, articleTranscript, null), this) != coroutine_suspended) {
                                    arrayList = list;
                                    CoroutineScopeKt.ensureActive(coroutineScope);
                                    if (this.this$0.getIdentityConfirmed()) {
                                        glyphProject = this.f279$p;
                                        if (Intrinsics.areEqual(glyphProjectProject.getId(), glyphProject.getId())) {
                                            Map mapSaveAutomaticPhotos3 = this.this$0.saveAutomaticPhotos(this.f279$p, arrayList, this.$template);
                                            this.this$0.discardPhotos();
                                            this.this$0.photoProject = this.f279$p.getId();
                                            this.this$0.setPhotoSamples(CollectionsKt.toList(arrayList));
                                            this.this$0.setPhotoSamplesSaved(true);
                                            this.this$0.automaticPhotoBase = this.f279$p;
                                            this.this$0.automaticPhotoInk = mapSaveAutomaticPhotos3;
                                            arrayList.clear();
                                            z2 = this.$template;
                                            fontWorkspace2 = this.this$0;
                                            if (z2) {
                                                fontWorkspace2.setTemplatePending(false);
                                            } else {
                                                fontWorkspace2.articleAnalyzed = true;
                                            }
                                            it3 = arrayList.iterator();
                                            while (it3.hasNext()) {
                                                ((PhotoSample) it3.next()).getImage().recycle();
                                            }
                                        }
                                    }
                                    throw new IllegalArgumentException("当前字体已变化，请重新导入照片".toString());
                                }
                            }
                        } else {
                            i = 0;
                            list = arrayList;
                            articleTranscript = this.this$0.getArticleTranscript();
                            this.L$0 = coroutineScope;
                            this.L$1 = list;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(articleTranscript);
                            this.I$0 = i;
                            this.label = 2;
                            if (BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(this.this$0, this.$templateUris, list, this.$sources, articleTranscript, null), this) != coroutine_suspended) {
                                arrayList = list;
                                CoroutineScopeKt.ensureActive(coroutineScope);
                                if (this.this$0.getIdentityConfirmed()) {
                                    glyphProject = this.f279$p;
                                    if (Intrinsics.areEqual(glyphProjectProject.getId(), glyphProject.getId())) {
                                        Map mapSaveAutomaticPhotos4 = this.this$0.saveAutomaticPhotos(this.f279$p, arrayList, this.$template);
                                        this.this$0.discardPhotos();
                                        this.this$0.photoProject = this.f279$p.getId();
                                        this.this$0.setPhotoSamples(CollectionsKt.toList(arrayList));
                                        this.this$0.setPhotoSamplesSaved(true);
                                        this.this$0.automaticPhotoBase = this.f279$p;
                                        this.this$0.automaticPhotoInk = mapSaveAutomaticPhotos4;
                                        arrayList.clear();
                                        z2 = this.$template;
                                        fontWorkspace2 = this.this$0;
                                        if (z2) {
                                            fontWorkspace2.setTemplatePending(false);
                                        } else {
                                            fontWorkspace2.articleAnalyzed = true;
                                        }
                                        it3 = arrayList.iterator();
                                        while (it3.hasNext()) {
                                            ((PhotoSample) it3.next()).getImage().recycle();
                                        }
                                    }
                                }
                                throw new IllegalArgumentException("当前字体已变化，请重新导入照片".toString());
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e5) {
                        e = e5;
                        i2 = 0;
                    }
                }
                this.this$0.setPhotoWorking(false);
                this.this$0.setBusy(false);
                this.this$0.photoOperation = null;
                if (i2 != 0) {
                    this.$onReady.invoke();
                }
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2$2, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2$2", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<PhotoSample> $extracted;
            final /* synthetic */ List<PhotoSource> $sources;
            final /* synthetic */ List<Uri> $templateUris;
            final /* synthetic */ String $text;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(FontWorkspace fontWorkspace, List<? extends Uri> list, List<PhotoSample> list2, List<PhotoSource> list3, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = fontWorkspace;
                this.$templateUris = list;
                this.$extracted = list2;
                this.$sources = list3;
                this.$text = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$templateUris, this.$extracted, this.$sources, this.$text, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PhotoSampler photoSampler = new PhotoSampler(this.this$0.context);
                List<Uri> list = this.$templateUris;
                if (list != null) {
                    FontWorkspace fontWorkspace = this.this$0;
                    List<PhotoSample> list2 = this.$extracted;
                    int i = 0;
                    for (Object obj2 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Uri uri = (Uri) obj2;
                        CoroutineScopeKt.ensureActive(coroutineScope);
                        fontWorkspace.setStatus("正在提取第 " + i2 + " / 5 页…");
                        try {
                            CollectionsKt.addAll(list2, photoSampler.template(uri, i));
                            fontWorkspace.setTemplateProgress(i2);
                            i = i2;
                        } catch (Exception e) {
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            throw new IllegalArgumentException("第" + i2 + "页：" + e.getMessage(), e);
                        }
                    }
                } else {
                    List<PhotoSample> list3 = this.$extracted;
                    List<PhotoSource> list4 = this.$sources;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it = list4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((PhotoSource) it.next()).getUri());
                    }
                    ArrayList arrayList2 = arrayList;
                    String str = this.$text;
                    List<PhotoSource> list5 = this.$sources;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                    Iterator<T> it2 = list5.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Boxing.boxInt(((PhotoSource) it2.next()).getRotation()));
                    }
                    CollectionsKt.addAll(list3, photoSampler.article(arrayList2, str, arrayList3));
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<Character, List<PenStroke>> saveAutomaticPhotos(GlyphProject p, List<PhotoSample> samples, boolean template) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : samples) {
            PhotoSample photoSample = (PhotoSample) obj;
            if (!photoSample.getStrokes().isEmpty() && (template || photoSample.getConfidence() >= 0.55f)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            Character chValueOf = Character.valueOf(((PhotoSample) obj2).getCharacter());
            Object obj3 = linkedHashMap.get(chValueOf);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(chValueOf, obj3);
            }
            ((List) obj3).add(obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                float confidence = ((PhotoSample) next).getConfidence();
                do {
                    Object next2 = it.next();
                    float confidence2 = ((PhotoSample) next2).getConfidence();
                    if (Float.compare(confidence, confidence2) < 0) {
                        next = next2;
                        confidence = confidence2;
                    }
                } while (it.hasNext());
            }
            linkedHashMap2.put(key, (PhotoSample) next);
        }
        if (linkedHashMap2.isEmpty()) {
            throw new IllegalArgumentException("没有提取到可用字形，请换用清晰照片".toString());
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            linkedHashMap3.put(entry2.getKey(), ((PhotoSample) entry2.getValue()).getStrokes());
        }
        if (template) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                if (((PhotoSample) entry3.getValue()).getConfidence() < 0.62f) {
                    linkedHashMap4.put(entry3.getKey(), entry3.getValue());
                }
            }
            Set setKeySet = linkedHashMap4.keySet();
            List<GlyphProject> projects = getProjects();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
            for (GlyphProject glyphProjectCopy$default : projects) {
                if (Intrinsics.areEqual(glyphProjectCopy$default.getId(), p.getId())) {
                    glyphProjectCopy$default = GlyphProject.copy$default(glyphProjectCopy$default, null, null, false, null, null, null, null, MapsKt.plus(glyphProjectCopy$default.getGlyphs(), linkedHashMap3), null, SetsKt.minus((Set) glyphProjectCopy$default.getGenerated(), (Iterable) linkedHashMap3.keySet()), null, SetsKt.plus((Set) glyphProjectCopy$default.getUnsavedGlyphs(), (Iterable) linkedHashMap3.keySet()), null, SetsKt.plus(SetsKt.minus((Set) glyphProjectCopy$default.getPhotoReview(), (Iterable) linkedHashMap3.keySet()), (Iterable) setKeySet), AiInputSamples.copy$default(glyphProjectCopy$default.getAiInputs(), null, linkedHashMap3, setKeySet, null, 9, null), false, 38271, null);
                }
                arrayList2.add(glyphProjectCopy$default);
            }
            change$default(this, arrayList2, null, 2, null);
            setStatus("已自动保存 " + linkedHashMap3.size() + " 字" + (setKeySet.isEmpty() ? "" : " · " + setKeySet.size() + "字需复核"));
            return linkedHashMap3;
        }
        GlyphProject glyphProjectProject = project(false);
        Intrinsics.checkNotNull(glyphProjectProject);
        Map mutableMap = MapsKt.toMutableMap(glyphProjectProject.getMatchingOnly());
        for (Map.Entry<Character, ? extends List<PenStroke>> entry4 : this.articleSaved.entrySet()) {
            char cCharValue = entry4.getKey().charValue();
            if (Intrinsics.areEqual(mutableMap.get(Character.valueOf(cCharValue)), entry4.getValue())) {
                mutableMap.remove(Character.valueOf(cCharValue));
                List<PenStroke> list = this.articlePrevious.get(Character.valueOf(cCharValue));
                if (list != null) {
                    mutableMap.put(Character.valueOf(cCharValue), list);
                }
            }
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        for (Map.Entry entry5 : mutableMap.entrySet()) {
            if (linkedHashMap3.containsKey(Character.valueOf(((Character) entry5.getKey()).charValue()))) {
                linkedHashMap5.put(entry5.getKey(), entry5.getValue());
            }
        }
        LinkedHashMap linkedHashMap6 = linkedHashMap5;
        mutableMap.putAll(linkedHashMap3);
        List<GlyphProject> projects2 = getProjects();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects2, 10));
        for (GlyphProject glyphProjectCopy$default2 : projects2) {
            if (Intrinsics.areEqual(glyphProjectCopy$default2.getId(), p.getId())) {
                glyphProjectCopy$default2 = GlyphProject.copy$default(glyphProjectCopy$default2, null, null, false, null, null, null, null, null, null, null, MapsKt.toMap(mutableMap), null, null, null, null, false, 64511, null);
            }
            arrayList3.add(glyphProjectCopy$default2);
        }
        change$default(this, arrayList3, null, 2, null);
        this.articlePrevious = linkedHashMap6;
        this.articleSaved = linkedHashMap3;
        setStatus("已识别 " + linkedHashMap3.size() + " 字，请核对内容后生成");
        return linkedHashMap3;
    }

    public final void updatePhoto$app(int index, PhotoSample sample) {
        Intrinsics.checkNotNullParameter(sample, "sample");
        if (getBusy() || !this.editable.invoke().booleanValue() || index < 0 || index >= getPhotoSamples$app().size()) {
            return;
        }
        List<PhotoSample> mutableList = CollectionsKt.toMutableList((Collection) getPhotoSamples$app());
        mutableList.set(index, sample);
        setPhotoSamples(mutableList);
    }

    public final void acceptPhotos() {
        final GlyphProject glyphProjectConfirmed;
        if (!this.editable.invoke().booleanValue() || getBusy() || (glyphProjectConfirmed = confirmed()) == null) {
            return;
        }
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.acceptPhotos$lambda$42(this.f$0, glyphProjectConfirmed);
            }
        });
    }

    static final Unit acceptPhotos$lambda$42(FontWorkspace fontWorkspace, GlyphProject glyphProject) {
        String str;
        Map<Character, List<PenStroke>> map;
        Map<Character, List<PenStroke>> map2;
        List<PenStroke> list;
        Map<Character, List<PenStroke>> glyphs;
        List<PenStroke> list2;
        if (!Intrinsics.areEqual(fontWorkspace.photoProject, glyphProject.getId())) {
            throw new IllegalArgumentException("采样字体已变化，请重新导入照片".toString());
        }
        List<PhotoSample> photoSamples$app = fontWorkspace.getPhotoSamples$app();
        ArrayList arrayList = new ArrayList();
        for (Object obj : photoSamples$app) {
            if (((PhotoSample) obj).getSelected()) {
                arrayList.add(obj);
            }
        }
        ArrayList<PhotoSample> arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("请先复核并勾选字形".toString());
        }
        ArrayList arrayList3 = arrayList2;
        boolean z = arrayList3 instanceof Collection;
        if (!z || !arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                if (((PhotoSample) it.next()).getStrokes().isEmpty()) {
                    throw new IllegalArgumentException("空字形不能导入".toString());
                }
            }
        }
        Map<Character, List<PenStroke>> glyphs2 = glyphProject.getGlyphs();
        Map<Character, List<PenStroke>> matchingOnly = glyphProject.getMatchingOnly();
        Set<Character> generated = glyphProject.getGenerated();
        Set<Character> unsavedGlyphs = glyphProject.getUnsavedGlyphs();
        Set<Character> photoReview = glyphProject.getPhotoReview();
        ArrayList<PhotoSample> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            PhotoSample photoSample = (PhotoSample) obj2;
            if (photoSample.getCharacter() != photoSample.getOriginalCharacter()) {
                arrayList4.add(obj2);
            }
        }
        for (PhotoSample photoSample2 : arrayList4) {
            char originalCharacter = photoSample2.getOriginalCharacter();
            List<PhotoSample> photoSamples$app2 = fontWorkspace.getPhotoSamples$app();
            if (!(photoSamples$app2 instanceof Collection) || !photoSamples$app2.isEmpty()) {
                Iterator<T> it2 = photoSamples$app2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        PhotoSample photoSample3 = (PhotoSample) it2.next();
                        if (photoSample3.getCharacter() != originalCharacter || photoSample3.getStrokes().isEmpty()) {
                        }
                    }
                }
            }
            if (photoSample2.getMatchingOnly() && Intrinsics.areEqual(matchingOnly.get(Character.valueOf(originalCharacter)), fontWorkspace.automaticPhotoInk.get(Character.valueOf(originalCharacter)))) {
                matchingOnly = MapsKt.minus(matchingOnly, Character.valueOf(originalCharacter));
                List<PenStroke> list3 = fontWorkspace.articlePrevious.get(Character.valueOf(originalCharacter));
                if (list3 != null) {
                    matchingOnly = MapsKt.plus(matchingOnly, TuplesKt.m451to(Character.valueOf(originalCharacter), list3));
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                fontWorkspace.articleSaved = MapsKt.minus(fontWorkspace.articleSaved, Character.valueOf(originalCharacter));
            } else if (!photoSample2.getMatchingOnly() && Intrinsics.areEqual(glyphs2.get(Character.valueOf(originalCharacter)), fontWorkspace.automaticPhotoInk.get(Character.valueOf(originalCharacter)))) {
                GlyphProject glyphProject2 = fontWorkspace.automaticPhotoBase;
                glyphs2 = MapsKt.minus(glyphs2, Character.valueOf(originalCharacter));
                if (glyphProject2 != null && (glyphs = glyphProject2.getGlyphs()) != null && (list2 = glyphs.get(Character.valueOf(originalCharacter))) != null) {
                    glyphs2 = MapsKt.plus(glyphs2, TuplesKt.m451to(Character.valueOf(originalCharacter), list2));
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                Set setMinus = SetsKt.minus(generated, Character.valueOf(originalCharacter));
                Set<Character> generated2 = glyphProject2 != null ? glyphProject2.getGenerated() : null;
                if (generated2 == null) {
                    generated2 = SetsKt.emptySet();
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : generated2) {
                    if (((Character) obj3).charValue() == originalCharacter) {
                        arrayList5.add(obj3);
                    }
                }
                generated = SetsKt.plus(setMinus, (Iterable) arrayList5);
                Set setMinus2 = SetsKt.minus(unsavedGlyphs, Character.valueOf(originalCharacter));
                Set<Character> unsavedGlyphs2 = glyphProject2 != null ? glyphProject2.getUnsavedGlyphs() : null;
                if (unsavedGlyphs2 == null) {
                    unsavedGlyphs2 = SetsKt.emptySet();
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj4 : unsavedGlyphs2) {
                    if (((Character) obj4).charValue() == originalCharacter) {
                        arrayList6.add(obj4);
                    }
                }
                unsavedGlyphs = SetsKt.plus(setMinus2, (Iterable) arrayList6);
                Set setMinus3 = SetsKt.minus(photoReview, Character.valueOf(originalCharacter));
                Set<Character> photoReview2 = glyphProject2 != null ? glyphProject2.getPhotoReview() : null;
                if (photoReview2 == null) {
                    photoReview2 = SetsKt.emptySet();
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj5 : photoReview2) {
                    if (((Character) obj5).charValue() == originalCharacter) {
                        arrayList7.add(obj5);
                    }
                }
                photoReview = SetsKt.plus(setMinus3, (Iterable) arrayList7);
            }
        }
        for (PhotoSample photoSample4 : arrayList2) {
            if (photoSample4.getMatchingOnly()) {
                if (!fontWorkspace.articleSaved.containsKey(Character.valueOf(photoSample4.getCharacter())) && (list = matchingOnly.get(Character.valueOf(photoSample4.getCharacter()))) != null) {
                    fontWorkspace.articlePrevious = MapsKt.plus(fontWorkspace.articlePrevious, TuplesKt.m451to(Character.valueOf(photoSample4.getCharacter()), list));
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                matchingOnly = MapsKt.plus(matchingOnly, TuplesKt.m451to(Character.valueOf(photoSample4.getCharacter()), photoSample4.getStrokes()));
                fontWorkspace.articleSaved = MapsKt.plus(fontWorkspace.articleSaved, TuplesKt.m451to(Character.valueOf(photoSample4.getCharacter()), photoSample4.getStrokes()));
            } else {
                glyphs2 = MapsKt.plus(glyphs2, TuplesKt.m451to(Character.valueOf(photoSample4.getCharacter()), photoSample4.getStrokes()));
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj6 : arrayList3) {
            if (!((PhotoSample) obj6).getMatchingOnly()) {
                arrayList8.add(obj6);
            }
        }
        ArrayList arrayList9 = arrayList8;
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
        Iterator it3 = arrayList9.iterator();
        while (it3.hasNext()) {
            arrayList10.add(Character.valueOf(((PhotoSample) it3.next()).getCharacter()));
        }
        Set set = CollectionsKt.toSet(arrayList10);
        Map mutableMap = MapsKt.toMutableMap(glyphProject.getAiInputs().getTemplate());
        ArrayList<PhotoSample> arrayList11 = new ArrayList();
        for (Object obj7 : arrayList3) {
            if (!((PhotoSample) obj7).getMatchingOnly()) {
                arrayList11.add(obj7);
            }
        }
        for (PhotoSample photoSample5 : arrayList11) {
            if (photoSample5.getCharacter() != photoSample5.getOriginalCharacter()) {
                List<PhotoSample> photoSamples$app3 = fontWorkspace.getPhotoSamples$app();
                if (!(photoSamples$app3 instanceof Collection) || !photoSamples$app3.isEmpty()) {
                    Iterator<T> it4 = photoSamples$app3.iterator();
                    do {
                        if (!it4.hasNext()) {
                            mutableMap.remove(Character.valueOf(photoSample5.getOriginalCharacter()));
                            break;
                        }
                    } while (((PhotoSample) it4.next()).getCharacter() != photoSample5.getOriginalCharacter());
                } else {
                    mutableMap.remove(Character.valueOf(photoSample5.getOriginalCharacter()));
                    break;
                    break;
                }
            }
            mutableMap.put(Character.valueOf(photoSample5.getCharacter()), photoSample5.getStrokes());
        }
        List<GlyphProject> projects = fontWorkspace.getProjects();
        ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProjectCopy$default : projects) {
            if (Intrinsics.areEqual(glyphProjectCopy$default.getId(), glyphProject.getId())) {
                Set set2 = set;
                map = glyphs2;
                map2 = matchingOnly;
                glyphProjectCopy$default = GlyphProject.copy$default(glyphProjectCopy$default, null, null, false, null, null, null, null, map, null, SetsKt.minus((Set) generated, (Iterable) set2), map2, SetsKt.plus((Set) unsavedGlyphs, (Iterable) set2), null, SetsKt.minus((Set) photoReview, (Iterable) set2), AiInputSamples.copy$default(glyphProjectCopy$default.getAiInputs(), null, MapsKt.toMap(mutableMap), SetsKt.minus((Set) glyphProjectCopy$default.getAiInputs().getTemplateReview(), (Iterable) set2), null, 9, null), false, 37247, null);
            } else {
                map = glyphs2;
                map2 = matchingOnly;
            }
            arrayList12.add(glyphProjectCopy$default);
            glyphs2 = map;
            matchingOnly = map2;
        }
        change$default(fontWorkspace, arrayList12, null, 2, null);
        int size = arrayList2.size();
        if (z && arrayList3.isEmpty()) {
            str = "";
        } else {
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                if (((PhotoSample) it5.next()).getMatchingOnly()) {
                    str = " · 文章样本仅用于匹配";
                }
            }
            str = "";
        }
        fontWorkspace.setStatus("已导入 " + size + " 字" + str);
        fontWorkspace.discardPhotos();
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b3\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0013HÆ\u0003J\t\u0010?\u001a\u00020\u0015HÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J³\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0003HÆ\u0001J\u0013\u0010D\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\bHÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0016\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001c¨\u0006H"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontWorkspace$GeneratedStyle;", "", "name", "", "file", "Ljava/io/File;", "source", "count", "", "missing", "review", "saved", "", "id", "projectId", "projectName", "author", "entryType", "method", "Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "createdAt", "", "batchSize", "originals", "savedFontId", "<init>", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/fonts/AiCaptureMethod;JILjava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getFile", "()Ljava/io/File;", "getSource", "getCount", "()I", "getMissing", "getReview", "getSaved", "()Z", "getId", "getProjectId", "getProjectName", "getAuthor", "getEntryType", "getMethod", "()Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "getCreatedAt", "()J", "getBatchSize", "getOriginals", "getSavedFontId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class GeneratedStyle {
        public static final int $stable = 8;
        private final String author;
        private final int batchSize;
        private final int count;
        private final long createdAt;
        private final String entryType;
        private final File file;
        private final String id;
        private final AiCaptureMethod method;
        private final String missing;
        private final String name;
        private final String originals;
        private final String projectId;
        private final String projectName;
        private final String review;
        private final boolean saved;
        private final String savedFontId;
        private final String source;

        public static /* synthetic */ GeneratedStyle copy$default(GeneratedStyle generatedStyle, String str, File file, String str2, int i, String str3, String str4, boolean z, String str5, String str6, String str7, String str8, String str9, AiCaptureMethod aiCaptureMethod, long j, int i2, String str10, String str11, int i3, Object obj) {
            String str12;
            String str13;
            String str14 = (i3 & 1) != 0 ? generatedStyle.name : str;
            File file2 = (i3 & 2) != 0 ? generatedStyle.file : file;
            String str15 = (i3 & 4) != 0 ? generatedStyle.source : str2;
            int i4 = (i3 & 8) != 0 ? generatedStyle.count : i;
            String str16 = (i3 & 16) != 0 ? generatedStyle.missing : str3;
            String str17 = (i3 & 32) != 0 ? generatedStyle.review : str4;
            boolean z2 = (i3 & 64) != 0 ? generatedStyle.saved : z;
            String str18 = (i3 & 128) != 0 ? generatedStyle.id : str5;
            String str19 = (i3 & 256) != 0 ? generatedStyle.projectId : str6;
            String str20 = (i3 & 512) != 0 ? generatedStyle.projectName : str7;
            String str21 = (i3 & 1024) != 0 ? generatedStyle.author : str8;
            String str22 = (i3 & 2048) != 0 ? generatedStyle.entryType : str9;
            AiCaptureMethod aiCaptureMethod2 = (i3 & 4096) != 0 ? generatedStyle.method : aiCaptureMethod;
            String str23 = str14;
            File file3 = file2;
            long j2 = (i3 & 8192) != 0 ? generatedStyle.createdAt : j;
            int i5 = (i3 & 16384) != 0 ? generatedStyle.batchSize : i2;
            String str24 = (i3 & 32768) != 0 ? generatedStyle.originals : str10;
            if ((i3 & 65536) != 0) {
                str13 = str24;
                str12 = generatedStyle.savedFontId;
            } else {
                str12 = str11;
                str13 = str24;
            }
            return generatedStyle.copy(str23, file3, str15, i4, str16, str17, z2, str18, str19, str20, str21, str22, aiCaptureMethod2, j2, i5, str13, str12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getProjectName() {
            return this.projectName;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getAuthor() {
            return this.author;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getEntryType() {
            return this.entryType;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final AiCaptureMethod getMethod() {
            return this.method;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final int getBatchSize() {
            return this.batchSize;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getOriginals() {
            return this.originals;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getSavedFontId() {
            return this.savedFontId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMissing() {
            return this.missing;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getReview() {
            return this.review;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getSaved() {
            return this.saved;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getProjectId() {
            return this.projectId;
        }

        public final GeneratedStyle copy(String name, File file, String source, int count, String missing, String review, boolean saved, String id, String projectId, String projectName, String author, String entryType, AiCaptureMethod method, long createdAt, int batchSize, String originals, String savedFontId) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(missing, "missing");
            Intrinsics.checkNotNullParameter(review, "review");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(projectId, "projectId");
            Intrinsics.checkNotNullParameter(projectName, "projectName");
            Intrinsics.checkNotNullParameter(author, "author");
            Intrinsics.checkNotNullParameter(entryType, "entryType");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(originals, "originals");
            Intrinsics.checkNotNullParameter(savedFontId, "savedFontId");
            return new GeneratedStyle(name, file, source, count, missing, review, saved, id, projectId, projectName, author, entryType, method, createdAt, batchSize, originals, savedFontId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeneratedStyle)) {
                return false;
            }
            GeneratedStyle generatedStyle = (GeneratedStyle) other;
            return Intrinsics.areEqual(this.name, generatedStyle.name) && Intrinsics.areEqual(this.file, generatedStyle.file) && Intrinsics.areEqual(this.source, generatedStyle.source) && this.count == generatedStyle.count && Intrinsics.areEqual(this.missing, generatedStyle.missing) && Intrinsics.areEqual(this.review, generatedStyle.review) && this.saved == generatedStyle.saved && Intrinsics.areEqual(this.id, generatedStyle.id) && Intrinsics.areEqual(this.projectId, generatedStyle.projectId) && Intrinsics.areEqual(this.projectName, generatedStyle.projectName) && Intrinsics.areEqual(this.author, generatedStyle.author) && Intrinsics.areEqual(this.entryType, generatedStyle.entryType) && this.method == generatedStyle.method && this.createdAt == generatedStyle.createdAt && this.batchSize == generatedStyle.batchSize && Intrinsics.areEqual(this.originals, generatedStyle.originals) && Intrinsics.areEqual(this.savedFontId, generatedStyle.savedFontId);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.name.hashCode() * 31) + this.file.hashCode()) * 31) + this.source.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.missing.hashCode()) * 31) + this.review.hashCode()) * 31) + Boolean.hashCode(this.saved)) * 31) + this.id.hashCode()) * 31) + this.projectId.hashCode()) * 31) + this.projectName.hashCode()) * 31) + this.author.hashCode()) * 31) + this.entryType.hashCode()) * 31) + this.method.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Integer.hashCode(this.batchSize)) * 31) + this.originals.hashCode()) * 31) + this.savedFontId.hashCode();
        }

        public String toString() {
            return "GeneratedStyle(name=" + this.name + ", file=" + this.file + ", source=" + this.source + ", count=" + this.count + ", missing=" + this.missing + ", review=" + this.review + ", saved=" + this.saved + ", id=" + this.id + ", projectId=" + this.projectId + ", projectName=" + this.projectName + ", author=" + this.author + ", entryType=" + this.entryType + ", method=" + this.method + ", createdAt=" + this.createdAt + ", batchSize=" + this.batchSize + ", originals=" + this.originals + ", savedFontId=" + this.savedFontId + ")";
        }

        public GeneratedStyle(String name, File file, String source, int i, String missing, String review, boolean z, String id, String projectId, String projectName, String author, String entryType, AiCaptureMethod method, long j, int i2, String originals, String savedFontId) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(missing, "missing");
            Intrinsics.checkNotNullParameter(review, "review");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(projectId, "projectId");
            Intrinsics.checkNotNullParameter(projectName, "projectName");
            Intrinsics.checkNotNullParameter(author, "author");
            Intrinsics.checkNotNullParameter(entryType, "entryType");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(originals, "originals");
            Intrinsics.checkNotNullParameter(savedFontId, "savedFontId");
            this.name = name;
            this.file = file;
            this.source = source;
            this.count = i;
            this.missing = missing;
            this.review = review;
            this.saved = z;
            this.id = id;
            this.projectId = projectId;
            this.projectName = projectName;
            this.author = author;
            this.entryType = entryType;
            this.method = method;
            this.createdAt = j;
            this.batchSize = i2;
            this.originals = originals;
            this.savedFontId = savedFontId;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ GeneratedStyle(String str, File file, String str2, int i, String str3, String str4, boolean z, String str5, String str6, String str7, String str8, String str9, AiCaptureMethod aiCaptureMethod, long j, int i2, String str10, String str11, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            String str12;
            String str13 = (i3 & 32) != 0 ? "" : str4;
            boolean z2 = (i3 & 64) != 0 ? false : z;
            if ((i3 & 128) != 0) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                str12 = string;
            } else {
                str12 = str5;
            }
            this(str, file, str2, i, str3, str13, z2, str12, (i3 & 256) != 0 ? "" : str6, (i3 & 512) != 0 ? "" : str7, (i3 & 1024) != 0 ? "" : str8, (i3 & 2048) != 0 ? "" : str9, (i3 & 4096) != 0 ? AiCaptureMethod.Scan : aiCaptureMethod, (i3 & 8192) != 0 ? 0L : j, (i3 & 16384) != 0 ? 1 : i2, (32768 & i3) != 0 ? "" : str10, (i3 & 65536) != 0 ? "" : str11);
        }

        public final int getCount() {
            return this.count;
        }

        public final File getFile() {
            return this.file;
        }

        public final String getMissing() {
            return this.missing;
        }

        public final String getName() {
            return this.name;
        }

        public final String getReview() {
            return this.review;
        }

        public final boolean getSaved() {
            return this.saved;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getAuthor() {
            return this.author;
        }

        public final String getEntryType() {
            return this.entryType;
        }

        public final String getId() {
            return this.id;
        }

        public final String getProjectId() {
            return this.projectId;
        }

        public final String getProjectName() {
            return this.projectName;
        }

        public final int getBatchSize() {
            return this.batchSize;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final AiCaptureMethod getMethod() {
            return this.method;
        }

        public final String getOriginals() {
            return this.originals;
        }

        public final String getSavedFontId() {
            return this.savedFontId;
        }
    }

    public final void discardPhotos() {
        setPhotoSamples(CollectionsKt.emptyList());
        this.photoProject = null;
        setPhotoSamplesSaved(false);
        this.automaticPhotoBase = null;
        this.automaticPhotoInk = MapsKt.emptyMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontWorkspace$ResultsView;", "", "projectId", "", "method", "Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "batchIds", "", "<init>", "(Ljava/lang/String;Lcom/example/xie/workbench/fonts/AiCaptureMethod;Ljava/util/Set;)V", "getProjectId", "()Ljava/lang/String;", "getMethod", "()Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "getBatchIds", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class ResultsView {
        private final Set<String> batchIds;
        private final AiCaptureMethod method;
        private final String projectId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ResultsView copy$default(ResultsView resultsView, String str, AiCaptureMethod aiCaptureMethod, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resultsView.projectId;
            }
            if ((i & 2) != 0) {
                aiCaptureMethod = resultsView.method;
            }
            if ((i & 4) != 0) {
                set = resultsView.batchIds;
            }
            return resultsView.copy(str, aiCaptureMethod, set);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProjectId() {
            return this.projectId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AiCaptureMethod getMethod() {
            return this.method;
        }

        public final Set<String> component3() {
            return this.batchIds;
        }

        public final ResultsView copy(String projectId, AiCaptureMethod method, Set<String> batchIds) {
            Intrinsics.checkNotNullParameter(projectId, "projectId");
            Intrinsics.checkNotNullParameter(method, "method");
            return new ResultsView(projectId, method, batchIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResultsView)) {
                return false;
            }
            ResultsView resultsView = (ResultsView) other;
            return Intrinsics.areEqual(this.projectId, resultsView.projectId) && this.method == resultsView.method && Intrinsics.areEqual(this.batchIds, resultsView.batchIds);
        }

        public int hashCode() {
            int iHashCode = ((this.projectId.hashCode() * 31) + this.method.hashCode()) * 31;
            Set<String> set = this.batchIds;
            return iHashCode + (set == null ? 0 : set.hashCode());
        }

        public String toString() {
            return "ResultsView(projectId=" + this.projectId + ", method=" + this.method + ", batchIds=" + this.batchIds + ")";
        }

        public ResultsView(String projectId, AiCaptureMethod method, Set<String> set) {
            Intrinsics.checkNotNullParameter(projectId, "projectId");
            Intrinsics.checkNotNullParameter(method, "method");
            this.projectId = projectId;
            this.method = method;
            this.batchIds = set;
        }

        public /* synthetic */ ResultsView(String str, AiCaptureMethod aiCaptureMethod, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, aiCaptureMethod, (i & 4) != 0 ? null : set);
        }

        public final Set<String> getBatchIds() {
            return this.batchIds;
        }

        public final AiCaptureMethod getMethod() {
            return this.method;
        }

        public final String getProjectId() {
            return this.projectId;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGeneratedStyles(List<GeneratedStyle> list) {
        this.generatedStyles.setValue(list);
    }

    public final List<GeneratedStyle> getGeneratedStyles() {
        return (List) this.generatedStyles.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ResultsView getResultsView() {
        return (ResultsView) this.resultsView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResultsView(ResultsView resultsView) {
        this.resultsView.setValue(resultsView);
    }

    private final ResultsView getActiveResultsView() {
        ResultsView resultsView = getResultsView();
        if (resultsView == null || !Intrinsics.areEqual(resultsView.getProjectId(), getSelectedProject())) {
            return null;
        }
        return resultsView;
    }

    public final boolean getGenerationResultsOpen() {
        return getActiveResultsView() != null;
    }

    public final List<AiCaptureMethod> getProjectGenerationMethods$app() {
        return (List) this.projectGenerationMethods.getValue();
    }

    static final List projectGenerationMethods_delegate$lambda$48(FontWorkspace fontWorkspace) {
        final String selectedProject = fontWorkspace.getSelectedProject();
        return SequencesKt.toList(SequencesKt.distinct(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(fontWorkspace.getGeneratedStyles()), new Function1() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FontWorkspace.projectGenerationMethods_delegate$lambda$48$lambda$46(selectedProject, (FontWorkspace.GeneratedStyle) obj));
            }
        }), new Function1() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FontWorkspace.projectGenerationMethods_delegate$lambda$48$lambda$47((FontWorkspace.GeneratedStyle) obj);
            }
        })));
    }

    static final boolean projectGenerationMethods_delegate$lambda$48$lambda$46(String str, GeneratedStyle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getProjectId(), str);
    }

    static final AiCaptureMethod projectGenerationMethods_delegate$lambda$48$lambda$47(GeneratedStyle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMethod();
    }

    public final AiCaptureMethod getResultHistoryMethod$app() {
        ResultsView activeResultsView = getActiveResultsView();
        if (activeResultsView != null) {
            if (activeResultsView.getBatchIds() != null) {
                activeResultsView = null;
            }
            if (activeResultsView != null) {
                return activeResultsView.getMethod();
            }
        }
        return null;
    }

    public final List<IndexedValue<GeneratedStyle>> getVisibleGenerationResults$app() {
        return (List) this.visibleGenerationResults.getValue();
    }

    static final List visibleGenerationResults_delegate$lambda$51(FontWorkspace fontWorkspace) {
        ResultsView activeResultsView = fontWorkspace.getActiveResultsView();
        if (activeResultsView == null) {
            return CollectionsKt.emptyList();
        }
        Iterable iterableWithIndex = CollectionsKt.withIndex(fontWorkspace.getGeneratedStyles());
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableWithIndex) {
            GeneratedStyle generatedStyle = (GeneratedStyle) ((IndexedValue) obj).component2();
            if (Intrinsics.areEqual(generatedStyle.getProjectId(), activeResultsView.getProjectId()) && generatedStyle.getMethod() == activeResultsView.getMethod() && (activeResultsView.getBatchIds() == null || activeResultsView.getBatchIds().contains(generatedStyle.getId()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGenerationProgress(int i) {
        this.generationProgress.setIntValue(i);
    }

    public final int getGenerationProgress() {
        return this.generationProgress.getIntValue();
    }

    private final void setGenerationStyleCount(int i) {
        this.generationStyleCount.setIntValue(i);
    }

    public final int getGenerationStyleCount() {
        return this.generationStyleCount.getIntValue();
    }

    /* JADX INFO: renamed from: getGenerationVisual$app, reason: from getter */
    public final AiGenerationVisualState getGenerationVisual() {
        return this.generationVisual;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGenerating(boolean z) {
        this.generating.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getGenerating() {
        return ((Boolean) this.generating.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGenerationCancelling(boolean z) {
        this.generationCancelling.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getGenerationCancelling() {
        return ((Boolean) this.generationCancelling.getValue()).booleanValue();
    }

    public final Set<Integer> getSelectedStyles() {
        return (Set) this.selectedStyles.getValue();
    }

    public final void setSelectedStyles(Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.selectedStyles.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStylePreview(GfontData gfontData) {
        this.stylePreview.setValue(gfontData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GfontData getStylePreview() {
        return (GfontData) this.stylePreview.getValue();
    }

    private final void setStylePreviewIndex(Integer num) {
        this.stylePreviewIndex.setValue(num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer getStylePreviewIndex() {
        return (Integer) this.stylePreviewIndex.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStylePreviewLoading(boolean z) {
        this.stylePreviewLoading.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getStylePreviewLoading() {
        return ((Boolean) this.stylePreviewLoading.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStylePreviewError(String str) {
        this.stylePreviewError.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getStylePreviewError() {
        return (String) this.stylePreviewError.getValue();
    }

    private final void setEntitlement(JSONObject jSONObject) {
        this.entitlement.setValue(jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject getEntitlement() {
        return (JSONObject) this.entitlement.getValue();
    }

    private final void setEntitlementLoading(boolean z) {
        this.entitlementLoading.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getEntitlementLoading() {
        return ((Boolean) this.entitlementLoading.getValue()).booleanValue();
    }

    private final void setEntitlementError(boolean z) {
        this.entitlementError.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getEntitlementError() {
        return ((Boolean) this.entitlementError.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPaymentOrder(JSONObject jSONObject) {
        this.paymentOrder.setValue(jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject getPaymentOrder() {
        return (JSONObject) this.paymentOrder.getValue();
    }

    private final void setFontPurchaseOpen(boolean z) {
        this.fontPurchaseOpen.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getFontPurchaseOpen() {
        return ((Boolean) this.fontPurchaseOpen.getValue()).booleanValue();
    }

    private final void setFontPurchaseMessage(String str) {
        this.fontPurchaseMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getFontPurchaseMessage() {
        return (String) this.fontPurchaseMessage.getValue();
    }

    private final void setFontPurchaseQuantity(int i) {
        this.fontPurchaseQuantity.setIntValue(i);
    }

    public final int getFontPurchaseQuantity() {
        return this.fontPurchaseQuantity.getIntValue();
    }

    static final ComponentComposer composer_delegate$lambda$52(FontWorkspace fontWorkspace) {
        AssetManager assets = fontWorkspace.context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        return new ComponentComposer(assets);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComponentComposer getComposer() {
        return (ComponentComposer) this.composer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setComponentMode(boolean z) {
        this.componentMode.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getComponentMode() {
        return ((Boolean) this.componentMode.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setComponentSamples(Map<String, ? extends List<PenStroke>> map) {
        this.componentSamples.setValue(map);
    }

    public final Map<String, List<PenStroke>> getComponentSamples() {
        return (Map) this.componentSamples.getValue();
    }

    public final List<ComponentComposer.Item> getComponentItems$app() {
        return getComposer().getItems();
    }

    public final List<String> getComponentStyles$app() {
        return getComposer().getStyles();
    }

    public final List<String> getMissingComponents() {
        return getComposer().missingRequired(getComponentSamples());
    }

    public final boolean getHasPendingCommit() {
        return this.pendingCommit != null;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$installCommit$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$installCommit$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 1, 1, 2, 2}, m457l = {346, 348, 349}, m458m = "invokeSuspend", m459n = {"font", "it", "$i$a$-let-FontWorkspace$installCommit$1$2", "font", "api", "font", "api"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$0", "L$1"})
    static final class C20371 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $fontId;
        final /* synthetic */ String $id;
        final /* synthetic */ JSONObject $record;
        final /* synthetic */ String $token;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20371(JSONObject jSONObject, FontWorkspace fontWorkspace, String str, String str2, String str3, Continuation<? super C20371> continuation) {
            super(1, continuation);
            this.$record = jSONObject;
            this.this$0 = fontWorkspace;
            this.$fontId = str;
            this.$token = str2;
            this.$id = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C20371(this.$record, this.this$0, this.$fontId, this.$token, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20371) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00f9, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.NonCancellable.INSTANCE, new com.example.xie.workbench.fonts.FontWorkspace.C20371.AnonymousClass4(r9.this$0, null), r9) == r0) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 268
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.C20371.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$installCommit$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$installCommit$1$4", m455f = "FontWorkspace.kt", m456i = {}, m457l = {349}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(FontWorkspace fontWorkspace, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = fontWorkspace;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$installCommit$1$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: FontWorkspace.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$installCommit$1$4$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ FontWorkspace this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(FontWorkspace fontWorkspace, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = fontWorkspace;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.commitRecord.delete();
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.pendingCommit = null;
                return Unit.INSTANCE;
            }
        }

        static final JSONObject invokeSuspend$lambda$3(FontCloudClient fontCloudClient, String str, FontManager.ImportedFont importedFont, String str2) {
            Intrinsics.checkNotNull(str);
            File file = FontManager.INSTANCE.file(importedFont);
            int glyphCount = importedFont.getGlyphCount();
            Intrinsics.checkNotNull(str2);
            return fontCloudClient.commit(str, file, glyphCount, str2);
        }
    }

    private final void installCommit(JSONObject record) throws JSONException {
        this.pendingCommit = new C20371(record, this, record.getString("fontId"), record.getString("token"), record.getString("generationId"), null);
    }

    static /* synthetic */ void stageCommit$default(FontWorkspace fontWorkspace, FontManager.ImportedFont importedFont, JSONObject jSONObject, String str, int i, Object obj) throws Exception {
        if ((i & 4) != 0) {
            str = "";
        }
        fontWorkspace.stageCommit(importedFont, jSONObject, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stageCommit(FontManager.ImportedFont font, JSONObject reservation, String resultId) throws Exception {
        JSONObject jSONObjectPut = new JSONObject().put("token", reservation.getString("reservationToken")).put("generationId", reservation.getString("generationId")).put("fontId", font.getId()).put("resultId", resultId);
        File parentFile = this.commitRecord.getBaseFile().getParentFile();
        Intrinsics.checkNotNull(parentFile);
        parentFile.mkdirs();
        FileOutputStream fileOutputStreamStartWrite = this.commitRecord.startWrite();
        try {
            String string = jSONObjectPut.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            this.commitRecord.finishWrite(fileOutputStreamStartWrite);
            Intrinsics.checkNotNull(jSONObjectPut);
            installCommit(jSONObjectPut);
        } catch (Exception e) {
            this.commitRecord.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }

    public final List<String> getCandidateNames() {
        List<DefaultFontPack.Entry> entries = DefaultFontPack.INSTANCE.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (Intrinsics.areEqual(((DefaultFontPack.Entry) obj).getCategory(), "手写")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((DefaultFontPack.Entry) it.next()).getName());
        }
        ArrayList arrayList4 = arrayList3;
        List<FontManager.ImportedFont> listEntries = FontManager.INSTANCE.entries();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : listEntries) {
            FontManager.ImportedFont importedFont = (FontManager.ImportedFont) obj2;
            if (Intrinsics.areEqual(importedFont.getFormat(), "gfont") && !importedFont.getEditable()) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList7.add(((FontManager.ImportedFont) it2.next()).getName());
        }
        return CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList7);
    }

    public final Set<String> getCandidateSelection() {
        return (Set) this.candidateSelection.getValue();
    }

    public final void setCandidateSelection(Set<String> set) {
        this.candidateSelection.setValue(set);
    }

    public final Map<String, String> getHandwritingSets() {
        return this.handwritingSets;
    }

    public final Map<String, String> getFormulaSets() {
        return this.formulaSets;
    }

    public final FormulaGlyphSettings getFormulaSettings() {
        GlyphProject glyphProjectProject = project(true);
        return glyphProjectProject != null ? new FormulaGlyphSettings(BundledFontCatalog.INSTANCE.migrateName(glyphProjectProject.getFormulaFont()), glyphProjectProject.getGlyphs()) : new FormulaGlyphSettings(null, null, 3, null);
    }

    private final Map<String, String> readSets(String name) throws JSONException, IOException {
        InputStream inputStreamOpen = this.context.getAssets().open("fonts/" + name + ".json");
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JSONArray jSONArray = new JSONArray(text);
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10)), 16));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                Pair pairM451to = TuplesKt.m451to(jSONObject.getString("name"), jSONObject.getString("characters"));
                linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
            }
            return linkedHashMap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final GlyphProject project(boolean formula) {
        Object obj = null;
        if (!formula) {
            for (Object obj2 : getEntryProjects()) {
                if (Intrinsics.areEqual(((GlyphProject) obj2).getId(), getSelectedProject())) {
                    obj = obj2;
                    break;
                }
            }
            return (GlyphProject) obj;
        }
        for (Object obj3 : getProjects()) {
            GlyphProject glyphProject = (GlyphProject) obj3;
            if (Intrinsics.areEqual(glyphProject.getId(), getActiveFormula()) && glyphProject.getFormula()) {
                obj = obj3;
                break;
            }
        }
        return (GlyphProject) obj;
    }

    public final boolean getIdentityConfirmed() {
        GlyphProject glyphProjectProject = project(false);
        return glyphProjectProject != null && Intrinsics.areEqual(glyphProjectProject.getName(), StringsKt.trim((CharSequence) getNameInput()).toString()) && Intrinsics.areEqual(glyphProjectProject.getAuthor(), StringsKt.trim((CharSequence) getAuthorInput()).toString()) && Intrinsics.areEqual(glyphProjectProject.getEntryType(), getEntryType());
    }

    private final GlyphProject confirmed() {
        if (getIdentityConfirmed()) {
            return project(false);
        }
        fail("字体信息已变化，请先点确认");
        return null;
    }

    private final String key(boolean formula) {
        GlyphProject glyphProjectProject = project(formula);
        if (glyphProjectProject == null) {
            return null;
        }
        return glyphProjectProject.getId() + ":" + character(formula);
    }

    public final char character(boolean formula) {
        return formula ? getFormulaCharacter() : getSelectedCharacter();
    }

    public final List<PenStroke> strokes(boolean formula) {
        Map<Character, List<PenStroke>> glyphs;
        List<PenStroke> list;
        String strKey = key(formula);
        if (strKey != null && (list = this.drafts.get(strKey)) != null) {
            return list;
        }
        GlyphProject glyphProjectProject = project(formula);
        List<PenStroke> list2 = (glyphProjectProject == null || (glyphs = glyphProjectProject.getGlyphs()) == null) ? null : glyphs.get(Character.valueOf(character(formula)));
        return list2 == null ? CollectionsKt.emptyList() : list2;
    }

    public final boolean dirty(boolean formula) {
        GlyphProject glyphProjectProject = project(formula);
        if (glyphProjectProject != null) {
            SnapshotStateMap<String, List<PenStroke>> snapshotStateMap = this.drafts;
            if (!snapshotStateMap.isEmpty()) {
                for (Map.Entry<String, List<PenStroke>> entry : snapshotStateMap.entrySet()) {
                    String key = entry.getKey();
                    List<PenStroke> value = entry.getValue();
                    if (StringsKt.startsWith$default(key, glyphProjectProject.getId() + ":", false, 2, (Object) null)) {
                        List<PenStroke> listEmptyList = glyphProjectProject.getGlyphs().get(Character.valueOf(StringsKt.last(key)));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (!Intrinsics.areEqual(value, listEmptyList)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void setStrokes(boolean formula, List<PenStroke> value) {
        String strKey;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing()) {
            return;
        }
        if ((formula || confirmed() != null) && (strKey = key(formula)) != null) {
            Map<String, List<List<PenStroke>>> map = this.history;
            List<List<PenStroke>> listEmptyList = map.get(strKey);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            map.put(strKey, CollectionsKt.takeLast(CollectionsKt.plus((Collection) listEmptyList, (Iterable) CollectionsKt.listOf(strokes(formula))), 50));
            this.drafts.put(strKey, value);
        }
    }

    public final void addStroke(boolean formula, List<PenPoint> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.size() > 1) {
            setStrokes(formula, CollectionsKt.plus((Collection<? extends PenStroke>) strokes(formula), new PenStroke(value, null, null, 0, 14, null)));
        }
    }

    public final void undo(boolean formula) {
        String strKey = key(formula);
        if (strKey == null) {
            return;
        }
        List<List<PenStroke>> listEmptyList = this.history.get(strKey);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        this.drafts.put(strKey, CollectionsKt.last((List) listEmptyList));
        this.history.put(strKey, CollectionsKt.dropLast(listEmptyList, 1));
    }

    public final void erase(boolean formula, PenPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        List<PenStroke> listStrokes = strokes(formula);
        Integer numValueOf = null;
        float f = 0.04f;
        int i = 0;
        for (Object obj : listStrokes) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            for (Pair pair : CollectionsKt.zipWithNext(((PenStroke) obj).getPoints())) {
                PenPoint penPoint = (PenPoint) pair.component1();
                PenPoint penPoint2 = (PenPoint) pair.component2();
                float x = penPoint2.getX() - penPoint.getX();
                float y = penPoint2.getY() - penPoint.getY();
                float f2 = (x * x) + (y * y);
                float x2 = f2 < 1.0E-6f ? 0.0f : (((point.getX() - penPoint.getX()) * x) + ((point.getY() - penPoint.getY()) * y)) / f2;
                float fHypot = (float) Math.hypot((point.getX() - penPoint.getX()) - (x * RangesKt.coerceIn(x2, 0.0f, 1.0f)), (point.getY() - penPoint.getY()) - (y * RangesKt.coerceIn(x2, 0.0f, 1.0f)));
                if (fHypot < f) {
                    numValueOf = Integer.valueOf(i);
                    f = fHypot;
                }
            }
            i = i2;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            setStrokes(formula, CollectionsKt.plus((Collection) CollectionsKt.take(listStrokes, iIntValue), (Iterable) CollectionsKt.drop(listStrokes, iIntValue + 1)));
        }
    }

    public final void selectCharacter(boolean formula, char c) {
        if (CharsKt.isSurrogate(c) || Character.isISOControl(c) || CharsKt.isWhitespace(c)) {
            throw new IllegalArgumentException("请选择单个有效字符".toString());
        }
        if (formula) {
            setFormulaCharacter(c);
        } else {
            setSelectedCharacter(c);
        }
    }

    public final String characters(boolean formula) {
        String entryType;
        Map<String, String> roots;
        GlyphProject glyphProjectProject = project(formula);
        if (formula) {
            entryType = getFormulaType();
        } else if (glyphProjectProject == null || (entryType = glyphProjectProject.getEntryType()) == null) {
            entryType = getEntryType();
        }
        String str = (formula ? this.formulaSets : this.handwritingSets).get(entryType);
        if (str == null) {
            str = "";
        }
        String str2 = (glyphProjectProject == null || (roots = glyphProjectProject.getRoots()) == null) ? null : roots.get(entryType);
        if (str2 == null) {
            str2 = "";
        }
        return CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(str + str2)), "", null, null, 0, null, null, 62, null);
    }

    static /* synthetic */ void change$default(FontWorkspace fontWorkspace, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = fontWorkspace.getActiveFormula();
        }
        fontWorkspace.change(list, str);
    }

    private final void change(List<GlyphProject> next, String active) {
        if (this.demo != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.store.save(new FontProjectStore.Saved(next, active));
        setProjects(next);
        setActiveFormula(active);
        this.onChanged.invoke();
    }

    public final void confirmEntry() {
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.confirmEntry$lambda$84(this.f$0);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0199  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v46 */
    static final Unit confirmEntry$lambda$84(FontWorkspace fontWorkspace) {
        Object next;
        String str;
        GlyphProject glyphProject;
        ?? r1;
        ArrayList arrayList;
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy()) {
            throw new IllegalStateException("请等待当前操作结束".toString());
        }
        String string = StringsKt.trim((CharSequence) fontWorkspace.getNameInput()).toString();
        String string2 = StringsKt.trim((CharSequence) fontWorkspace.getAuthorInput()).toString();
        int length = string.length();
        if (1 <= length && length < 33) {
            String str2 = string;
            for (int i = 0; i < str2.length(); i++) {
                if (!Character.isISOControl(str2.charAt(i))) {
                }
            }
            Iterator<T> it = fontWorkspace.getProjects().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                GlyphProject glyphProject2 = (GlyphProject) next;
                if (!glyphProject2.getFormula() && StringsKt.equals(glyphProject2.getName(), string, true)) {
                    break;
                }
            }
            GlyphProject glyphProject3 = (GlyphProject) next;
            if (glyphProject3 != null) {
                String id = glyphProject3.getId();
                GlyphProject glyphProjectProject = fontWorkspace.project(false);
                if (!Intrinsics.areEqual(id, glyphProjectProject != null ? glyphProjectProject.getId() : null)) {
                    throw new IllegalArgumentException(FontWorkspaceKt.FONT_NAME_EXISTS_MESSAGE.toString());
                }
            }
            int length2 = string2.length();
            if (1 <= length2 && length2 < 5) {
                String str3 = string2;
                for (int i2 = 0; i2 < str3.length(); i2++) {
                    if (!Character.isISOControl(str3.charAt(i2))) {
                    }
                }
                if (fontWorkspace.getPasswordInput().length() != 0 && fontWorkspace.getPasswordInput().length() != 6) {
                    throw new IllegalArgumentException("下载密码需6位".toString());
                }
                if (!fontWorkspace.handwritingSets.containsKey(fontWorkspace.getEntryType())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (glyphProject3 != null) {
                    str = string2;
                    glyphProject = GlyphProject.copy$default(glyphProject3, null, null, false, str, fontWorkspace.getEntryType(), null, null, null, null, null, null, null, fontWorkspace.getPasswordInput(), null, null, false, 61415, null);
                    if (glyphProject != null) {
                        r1 = 0;
                    }
                    if (!fontWorkspace.getCapturing()) {
                        throw new IllegalStateException("请先结束扫码录入".toString());
                    }
                    if (fontWorkspace.getEditingAi() && !Intrinsics.areEqual(fontWorkspace.getSelectedProject(), glyphProject.getId())) {
                        fontWorkspace.setComponentMode(r1);
                        fontWorkspace.setComponentSamples(MapsKt.emptyMap());
                        fontWorkspace.componentSnapshot = null;
                        fontWorkspace.setAiCaptureTarget(r1);
                    }
                    List<GlyphProject> projects = fontWorkspace.getProjects();
                    arrayList = new ArrayList();
                    for (Object obj : projects) {
                        if (!Intrinsics.areEqual(((GlyphProject) obj).getId(), glyphProject.getId())) {
                            arrayList.add(obj);
                        }
                    }
                    change$default(fontWorkspace, CollectionsKt.plus((Collection<? extends GlyphProject>) arrayList, glyphProject), null, 2, null);
                    fontWorkspace.setSelectedProject(glyphProject.getId());
                    fontWorkspace.setNameInput(glyphProject.getName());
                    fontWorkspace.setStatus("可以开始录入");
                    return Unit.INSTANCE;
                }
                str = string2;
                String string3 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                r1 = 0;
                glyphProject = new GlyphProject(string3, string, false, str, fontWorkspace.getEntryType(), null, null, null, null, null, null, null, fontWorkspace.getPasswordInput(), null, null, fontWorkspace.getEditingAi(), 28644, null);
                if (!fontWorkspace.getCapturing()) {
                    throw new IllegalStateException("请先结束扫码录入".toString());
                }
                if (fontWorkspace.getEditingAi()) {
                    fontWorkspace.setComponentMode(r1);
                    fontWorkspace.setComponentSamples(MapsKt.emptyMap());
                    fontWorkspace.componentSnapshot = null;
                    fontWorkspace.setAiCaptureTarget(r1);
                }
                List<GlyphProject> projects2 = fontWorkspace.getProjects();
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    if (!Intrinsics.areEqual(((GlyphProject) obj).getId(), glyphProject.getId())) {
                        arrayList.add(obj);
                    }
                }
                change$default(fontWorkspace, CollectionsKt.plus((Collection<? extends GlyphProject>) arrayList, glyphProject), null, 2, null);
                fontWorkspace.setSelectedProject(glyphProject.getId());
                fontWorkspace.setNameInput(glyphProject.getName());
                fontWorkspace.setStatus("可以开始录入");
                return Unit.INSTANCE;
            }
            throw new IllegalArgumentException("作者需1–4字".toString());
        }
        throw new IllegalArgumentException("字体名称需1–32字".toString());
    }

    static final Unit openProject$lambda$87(FontWorkspace fontWorkspace, String str) {
        if (fontWorkspace.getBusy() || fontWorkspace.getCapturing()) {
            throw new IllegalStateException("Check failed.");
        }
        for (GlyphProject glyphProject : fontWorkspace.getProjects()) {
            if (Intrinsics.areEqual(glyphProject.getId(), str)) {
                if (glyphProject.getFormula()) {
                    fontWorkspace.change(fontWorkspace.getProjects(), glyphProject.getId());
                } else {
                    if (glyphProject.getAi() != fontWorkspace.getEditingAi()) {
                        throw new IllegalArgumentException("请在对应页面选择字体".toString());
                    }
                    if (fontWorkspace.getEditingAi() && !Intrinsics.areEqual(fontWorkspace.getSelectedProject(), str)) {
                        fontWorkspace.setComponentMode(false);
                        fontWorkspace.setComponentSamples(MapsKt.emptyMap());
                        fontWorkspace.componentSnapshot = null;
                        fontWorkspace.setAiCaptureTarget(0);
                    }
                    fontWorkspace.setEntry(FontEntryState.INSTANCE.from(glyphProject));
                }
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void openProject(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.openProject$lambda$87(this.f$0, id);
            }
        });
    }

    static final Unit createFormula$lambda$90(FontWorkspace fontWorkspace, String str) {
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy()) {
            throw new IllegalStateException("Check failed.");
        }
        String strValidName = fontWorkspace.validName(str);
        List<GlyphProject> projects = fontWorkspace.getProjects();
        if (!(projects instanceof Collection) || !projects.isEmpty()) {
            for (GlyphProject glyphProject : projects) {
                if (glyphProject.getFormula() && StringsKt.equals(glyphProject.getName(), strValidName, true)) {
                    throw new IllegalArgumentException("方案名称已存在".toString());
                }
            }
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        GlyphProject glyphProject2 = new GlyphProject(string, strValidName, true, null, null, null, null, null, null, null, null, null, null, null, null, false, 65528, null);
        fontWorkspace.change(CollectionsKt.plus((Collection<? extends GlyphProject>) fontWorkspace.getProjects(), glyphProject2), glyphProject2.getId());
        return Unit.INSTANCE;
    }

    public final void createFormula(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.createFormula$lambda$90(this.f$0, name);
            }
        });
    }

    static final Unit renameFormula$lambda$95(FontWorkspace fontWorkspace, String str) {
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy()) {
            throw new IllegalStateException("Check failed.");
        }
        if (fontWorkspace.project(true) == null) {
            throw new IllegalStateException("请先新建字体".toString());
        }
        String strValidName = fontWorkspace.validName(str);
        List<GlyphProject> projects = fontWorkspace.getProjects();
        if (!(projects instanceof Collection) || !projects.isEmpty()) {
            for (GlyphProject glyphProject : projects) {
                if (glyphProject.getFormula() && !Intrinsics.areEqual(glyphProject.getId(), fontWorkspace.getActiveFormula()) && StringsKt.equals(glyphProject.getName(), strValidName, true)) {
                    throw new IllegalArgumentException("方案名称已存在".toString());
                }
            }
        }
        List<GlyphProject> projects2 = fontWorkspace.getProjects();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects2, 10));
        for (GlyphProject glyphProjectCopy$default : projects2) {
            if (Intrinsics.areEqual(glyphProjectCopy$default.getId(), fontWorkspace.getActiveFormula())) {
                glyphProjectCopy$default = GlyphProject.copy$default(glyphProjectCopy$default, null, strValidName, false, null, null, null, null, null, null, null, null, null, null, null, null, false, 65533, null);
            }
            arrayList.add(glyphProjectCopy$default);
        }
        change$default(fontWorkspace, arrayList, null, 2, null);
        return Unit.INSTANCE;
    }

    public final void renameFormula(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.renameFormula$lambda$95(this.f$0, name);
            }
        });
    }

    static final Unit deleteProject$lambda$103(FontWorkspace fontWorkspace, boolean z) {
        String activeFormula;
        String libraryName;
        Object next;
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy() || fontWorkspace.getCapturing()) {
            throw new IllegalStateException("Check failed.");
        }
        if (fontWorkspace.getHasPendingCommit()) {
            throw new IllegalStateException("请先重试额度确认".toString());
        }
        GlyphProject glyphProjectProject = fontWorkspace.project(z);
        if (glyphProjectProject == null) {
            throw new IllegalStateException("请选择字体".toString());
        }
        List<GlyphProject> projects = fontWorkspace.getProjects();
        ArrayList arrayList = new ArrayList();
        for (Object obj : projects) {
            if (!Intrinsics.areEqual(((GlyphProject) obj).getId(), glyphProjectProject.getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (z) {
            Iterator it = arrayList2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((GlyphProject) next).getFormula());
            GlyphProject glyphProject = (GlyphProject) next;
            activeFormula = glyphProject != null ? glyphProject.getId() : null;
            if (activeFormula == null) {
                activeFormula = "";
            }
        } else {
            activeFormula = fontWorkspace.getActiveFormula();
        }
        if (!z && (libraryName = glyphProjectProject.getLibraryName()) != null) {
            FontManager.INSTANCE.remove(libraryName);
        }
        fontWorkspace.change(arrayList2, activeFormula);
        Set<String> setKeySet = fontWorkspace.drafts.keySet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : setKeySet) {
            if (StringsKt.startsWith$default((String) obj2, glyphProjectProject.getId() + ":", false, 2, (Object) null)) {
                arrayList3.add(obj2);
            }
        }
        for (String str : CollectionsKt.toList(arrayList3)) {
            fontWorkspace.drafts.remove(str);
            fontWorkspace.history.remove(str);
        }
        if (!z) {
            Set<Integer> selectedStyles = fontWorkspace.getSelectedStyles();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : selectedStyles) {
                GeneratedStyle generatedStyle = (GeneratedStyle) CollectionsKt.getOrNull(fontWorkspace.getGeneratedStyles(), ((Number) obj3).intValue());
                if (!Intrinsics.areEqual(generatedStyle != null ? generatedStyle.getProjectId() : null, glyphProjectProject.getId())) {
                    arrayList4.add(obj3);
                }
            }
            fontWorkspace.setSelectedStyles(CollectionsKt.toSet(arrayList4));
        }
        if (!z) {
            fontWorkspace.setEntry(FontEntryState.INSTANCE.from((GlyphProject) CollectionsKt.firstOrNull((List) fontWorkspace.getEntryProjects())));
            if (fontWorkspace.getEditingAi()) {
                fontWorkspace.setComponentMode(false);
                fontWorkspace.setComponentSamples(MapsKt.emptyMap());
                fontWorkspace.componentSnapshot = null;
            }
        }
        fontWorkspace.setStatus("已删除");
        return Unit.INSTANCE;
    }

    public final void deleteProject(final boolean formula) {
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.deleteProject$lambda$103(this.f$0, formula);
            }
        });
    }

    static final Unit addRoots$lambda$109(FontWorkspace fontWorkspace, String str, boolean z) throws IOException {
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy()) {
            throw new IllegalStateException("Check failed.");
        }
        if (str.length() > 4096) {
            throw new IllegalArgumentException("每次最多4096字".toString());
        }
        String str2 = str;
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (CharsKt.isSurrogate(cCharAt) || (Character.isISOControl(cCharAt) && !CharsKt.isWhitespace(cCharAt))) {
                throw new IllegalArgumentException("含有不支持的字符".toString());
            }
        }
        GlyphProject glyphProjectProject = fontWorkspace.project(z);
        if (glyphProjectProject == null) {
            throw new IllegalStateException("请先确认字体信息".toString());
        }
        String formulaType = z ? fontWorkspace.getFormulaType() : glyphProjectProject.getEntryType();
        String str3 = glyphProjectProject.getRoots().get(formulaType);
        if (str3 == null) {
            str3 = "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str2.length(); i2++) {
            char cCharAt2 = str2.charAt(i2);
            if (!CharsKt.isWhitespace(cCharAt2)) {
                sb.append(cCharAt2);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(str3 + sb.toString())), "", null, null, 0, null, null, 62, null);
        List<GlyphProject> projects = fontWorkspace.getProjects();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProjectCopy$default : projects) {
            if (Intrinsics.areEqual(glyphProjectCopy$default.getId(), glyphProjectProject.getId())) {
                glyphProjectCopy$default = GlyphProject.copy$default(glyphProjectCopy$default, null, null, false, null, null, null, null, null, MapsKt.plus(glyphProjectCopy$default.getRoots(), TuplesKt.m451to(formulaType, strJoinToString$default)), null, null, null, null, null, null, false, 65279, null);
            }
            arrayList.add(glyphProjectCopy$default);
        }
        change$default(fontWorkspace, arrayList, null, 2, null);
        fontWorkspace.setStatus("字根已添加");
        return Unit.INSTANCE;
    }

    public final void addRoots(final boolean formula, final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.addRoots$lambda$109(this.f$0, text, formula);
            }
        });
    }

    static final Unit chooseFormulaFont$lambda$112(FontWorkspace fontWorkspace, String str) {
        ArrayList arrayList;
        FontWorkspace fontWorkspace2 = fontWorkspace;
        String str2 = str;
        if (!fontWorkspace2.editable.invoke().booleanValue() || fontWorkspace2.getBusy()) {
            throw new IllegalStateException("Check failed.");
        }
        if (fontWorkspace2.project(true) == null) {
            throw new IllegalStateException("请先新建字体".toString());
        }
        if (!StringsKt.isBlank(str2) && !BundledFontCatalog.INSTANCE.contains(str2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<GlyphProject> projects = fontWorkspace2.getProjects();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProjectCopy$default : projects) {
            if (Intrinsics.areEqual(glyphProjectCopy$default.getId(), fontWorkspace2.getActiveFormula())) {
                arrayList = arrayList2;
                glyphProjectCopy$default = GlyphProject.copy$default(glyphProjectCopy$default, null, null, false, null, null, null, str2, null, null, null, null, null, null, null, null, false, 65471, null);
            } else {
                arrayList = arrayList2;
            }
            arrayList.add(glyphProjectCopy$default);
            str2 = str;
            arrayList2 = arrayList;
            fontWorkspace2 = fontWorkspace;
        }
        change$default(fontWorkspace, arrayList2, null, 2, null);
        return Unit.INSTANCE;
    }

    public final void chooseFormulaFont(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.chooseFormulaFont$lambda$112(this.f$0, name);
            }
        });
    }

    static final Unit restoreFormula$lambda$115(FontWorkspace fontWorkspace) {
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy()) {
            throw new IllegalStateException("Check failed.");
        }
        GlyphProject glyphProjectProject = fontWorkspace.project(true);
        Intrinsics.checkNotNull(glyphProjectProject);
        char formulaCharacter = fontWorkspace.getFormulaCharacter();
        List<GlyphProject> projects = fontWorkspace.getProjects();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProjectCopy$default : projects) {
            if (Intrinsics.areEqual(glyphProjectCopy$default.getId(), glyphProjectProject.getId())) {
                glyphProjectCopy$default = GlyphProject.copy$default(glyphProjectCopy$default, null, null, false, null, null, null, null, MapsKt.minus(glyphProjectCopy$default.getGlyphs(), Character.valueOf(formulaCharacter)), null, null, null, null, null, null, null, false, 65407, null);
            }
            arrayList.add(glyphProjectCopy$default);
        }
        change$default(fontWorkspace, arrayList, null, 2, null);
        String strKey = fontWorkspace.key(true);
        if (strKey != null) {
            fontWorkspace.drafts.remove(strKey);
            fontWorkspace.history.remove(strKey);
        }
        fontWorkspace.setStatus("已恢复内置字形");
        return Unit.INSTANCE;
    }

    public final void restoreFormula() {
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.restoreFormula$lambda$115(this.f$0);
            }
        });
    }

    private final GlyphProject applyDrafts(GlyphProject p, Character only) {
        AiInputSamples aiInputSamplesCopy$default;
        Map<Character, List<PenStroke>> glyphs = p.getGlyphs();
        SnapshotStateMap<String, List<PenStroke>> snapshotStateMap = this.drafts;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<PenStroke>> entry : snapshotStateMap.entrySet()) {
            String key = entry.getKey();
            if (StringsKt.startsWith$default(key, p.getId() + ":", false, 2, (Object) null) && (only == null || StringsKt.last(key) == only.charValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            List list = (List) entry2.getValue();
            if (!list.isEmpty()) {
                glyphs = MapsKt.plus(glyphs, TuplesKt.m451to(Character.valueOf(StringsKt.last(str)), list));
            }
        }
        SnapshotStateMap<String, List<PenStroke>> snapshotStateMap2 = this.drafts;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, List<PenStroke>> entry3 : snapshotStateMap2.entrySet()) {
            String key2 = entry3.getKey();
            List<PenStroke> value = entry3.getValue();
            if (StringsKt.startsWith$default(key2, p.getId() + ":", false, 2, (Object) null) && (only == null || StringsKt.last(key2) == only.charValue())) {
                if (!value.isEmpty()) {
                    linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                }
            }
        }
        Set setKeySet = linkedHashMap2.keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(StringsKt.last((String) it.next())));
        }
        Set set = CollectionsKt.toSet(arrayList);
        Set set2 = set;
        Set setMinus = SetsKt.minus((Set) p.getGenerated(), (Iterable) set2);
        Set setPlus = SetsKt.plus((Set) p.getUnsavedGlyphs(), (Iterable) set2);
        Set setMinus2 = SetsKt.minus((Set) p.getPhotoReview(), (Iterable) set2);
        if (p.getFormula()) {
            aiInputSamplesCopy$default = p.getAiInputs();
        } else {
            AiInputSamples aiInputs = p.getAiInputs();
            Map<Character, List<PenStroke>> legacy = p.getAiInputs().getLegacy();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<Character, List<PenStroke>> entry4 : glyphs.entrySet()) {
                if (set.contains(Character.valueOf(entry4.getKey().charValue()))) {
                    linkedHashMap3.put(entry4.getKey(), entry4.getValue());
                }
            }
            aiInputSamplesCopy$default = AiInputSamples.copy$default(aiInputs, null, null, null, MapsKt.plus(legacy, linkedHashMap3), 7, null);
        }
        return GlyphProject.copy$default(p, null, null, false, null, null, null, null, glyphs, null, setMinus, null, setPlus, null, setMinus2, aiInputSamplesCopy$default, false, 38271, null);
    }

    static /* synthetic */ GlyphProject applyDrafts$default(FontWorkspace fontWorkspace, GlyphProject glyphProject, Character ch, int i, Object obj) {
        if ((i & 2) != 0) {
            ch = null;
        }
        return fontWorkspace.applyDrafts(glyphProject, ch);
    }

    public final void complete(final boolean formula) {
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing()) {
            return;
        }
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.complete$lambda$123(this.f$0, formula);
            }
        });
    }

    static final Unit complete$lambda$123(FontWorkspace fontWorkspace, boolean z) {
        GlyphProject glyphProjectProject = fontWorkspace.project(z);
        if (glyphProjectProject == null) {
            throw new IllegalStateException("请先确认字体信息".toString());
        }
        char cCharacter = fontWorkspace.character(z);
        if (!z && !fontWorkspace.getIdentityConfirmed()) {
            throw new IllegalStateException("字体信息已变化，请先点确认".toString());
        }
        if (fontWorkspace.strokes(z).isEmpty()) {
            throw new IllegalArgumentException("请先书写当前字符".toString());
        }
        GlyphProject glyphProjectApplyDrafts = fontWorkspace.applyDrafts(glyphProjectProject, Character.valueOf(cCharacter));
        run$default(fontWorkspace, "保存中…", null, new FontWorkspace$complete$1$3(fontWorkspace, fontWorkspace.getProjects(), fontWorkspace.key(z), fontWorkspace.characters(z), cCharacter, z, glyphProjectProject, glyphProjectApplyDrafts, fontWorkspace.getActiveFormula(), null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void save$default(FontWorkspace fontWorkspace, boolean z, boolean z2, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        fontWorkspace.save(z, z2, function1);
    }

    public final void save(boolean formula, boolean publish, Function1<? super Boolean, Unit> onSaved) {
        if (!this.editable.invoke().booleanValue() || getBusy()) {
            if (onSaved != null) {
                onSaved.invoke(false);
                return;
            }
            return;
        }
        GlyphProject glyphProjectProject = formula ? project(true) : confirmed();
        if (glyphProjectProject == null) {
            if (onSaved != null) {
                onSaved.invoke(false);
            }
        } else {
            if (formula || !publish || getPasswordInput().length() <= 0 || getPasswordInput().length() == 6) {
                run("保存中…", onSaved, new C20551(glyphProjectProject, formula, publish, onSaved, null));
                return;
            }
            fail("下载密码需6位");
            if (onSaved != null) {
                onSaved.invoke(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$save$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$save$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 1, 2, 2, 2, 2}, m457l = {Videoio.CAP_PROP_XI_IMAGE_IS_COLOR, Videoio.CAP_PROP_XI_CC_MATRIX_03, Videoio.CAP_PROP_XI_CC_MATRIX_11}, m458m = "invokeSuspend", m459n = {"next", "updated", "next", "next", "font", "updated", "api"}, m460s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$3"})
    static final class C20551 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $formula;
        final /* synthetic */ Function1<Boolean, Unit> $onSaved;

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f280$p;
        final /* synthetic */ boolean $publish;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20551(GlyphProject glyphProject, boolean z, boolean z2, Function1<? super Boolean, Unit> function1, Continuation<? super C20551> continuation) {
            super(1, continuation);
            this.f280$p = glyphProject;
            this.$formula = z;
            this.$publish = z2;
            this.$onSaved = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FontWorkspace.this.new C20551(this.f280$p, this.$formula, this.$publish, this.$onSaved, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20551) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x016a  */
        /* JADX WARN: Code duplicated, block: B:41:0x017e  */
        /* JADX WARN: Code duplicated, block: B:45:0x0194 A[Catch: Exception -> 0x01e1, TRY_ENTER, TryCatch #0 {Exception -> 0x01e1, blocks: (B:8:0x0026, B:48:0x01d6, B:45:0x0194), top: B:71:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:81:0x017f A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x01d3, code lost:
        
            if (r2 == r1) goto L47;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r29) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 642
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.C20551.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$save$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$save$1$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FontManager.ImportedFont>, Object> {
            final /* synthetic */ GlyphProject $next;

            /* JADX INFO: renamed from: $p */
            final /* synthetic */ GlyphProject f281$p;
            final /* synthetic */ List<GlyphProject> $updated;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(FontWorkspace fontWorkspace, List<GlyphProject> list, GlyphProject glyphProject, GlyphProject glyphProject2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = fontWorkspace;
                this.$updated = list;
                this.f281$p = glyphProject;
                this.$next = glyphProject2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$updated, this.f281$p, this.$next, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FontManager.ImportedFont> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.store.save(new FontProjectStore.Saved(this.$updated, this.this$0.getActiveFormula()));
                    return FontManager.INSTANCE.saveFormula$app(this.f281$p.getId(), this.f281$p.getName(), this.$next.getGlyphs());
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$save$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$save$1$3", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
            final /* synthetic */ FontCloudClient $api;
            final /* synthetic */ FontManager.ImportedFont $font;
            final /* synthetic */ GlyphProject $updated;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(FontCloudClient fontCloudClient, GlyphProject glyphProject, FontManager.ImportedFont importedFont, FontWorkspace fontWorkspace, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$api = fontCloudClient;
                this.$updated = glyphProject;
                this.$font = importedFont;
                this.this$0 = fontWorkspace;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$api, this.$updated, this.$font, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return FontCloudClient.publish$default(this.$api, this.$updated.getName(), this.$updated.getAuthor(), FontManager.INSTANCE.file(this.$font), this.this$0.getPasswordInput(), null, 16, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$loadCatalog$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$loadCatalog$1", m455f = "FontWorkspace.kt", m456i = {0}, m457l = {Videoio.CAP_PROP_XI_CC_MATRIX_30}, m458m = "invokeSuspend", m459n = {"api"}, m460s = {"L$0"})
    static final class C20381 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C20381(Continuation<? super C20381> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FontWorkspace.this.new C20381(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20381) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$loadCatalog$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$loadCatalog$1$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends JSONObject>>, Object> {
            final /* synthetic */ FontCloudClient $api;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(FontCloudClient fontCloudClient, FontWorkspace fontWorkspace, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$api = fontCloudClient;
                this.this$0 = fontWorkspace;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$api, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends JSONObject>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.$api.search(this.this$0.getDownloadQuery(), this.this$0.getDownloadSort());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FontWorkspace fontWorkspace;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FontCloudClient fontCloudClient = (FontCloudClient) FontWorkspace.this.cloud.invoke();
                FontWorkspace fontWorkspace2 = FontWorkspace.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(fontCloudClient);
                this.L$1 = fontWorkspace2;
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(fontCloudClient, FontWorkspace.this, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fontWorkspace = fontWorkspace2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fontWorkspace = (FontWorkspace) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            fontWorkspace.setCatalog((List) obj);
            FontWorkspace.this.setStatus(null);
            FontWorkspace.this.setSelectedDownload(null);
            FontWorkspace.this.setDownloadedPreview(null);
            return Unit.INSTANCE;
        }
    }

    public final void ensureDownloadCatalog() {
        if (this.downloadCatalogRequested) {
            return;
        }
        loadCatalog();
    }

    public final void loadCatalog() {
        if (this.demo != null || getBusy()) {
            return;
        }
        this.downloadCatalogRequested = true;
        Job job = this.previewJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.downloadPreviewRequest++;
        run$default(this, "加载字体…", null, new C20381(null), 2, null);
    }

    public final void selectDownload(JSONObject item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setError(null);
        setStatus(null);
        setSelectedDownload(item);
        setDownloadedPreview(null);
        setDownloadPassword("");
        Job job = this.previewJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.downloadPreviewRequest++;
    }

    public static /* synthetic */ void download$default(FontWorkspace fontWorkspace, boolean z, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            z = false;
        }
        fontWorkspace.download(z);
    }

    public final void download(boolean preview) throws JSONException {
        JSONObject selectedDownload;
        if (this.demo != null || getBusy() || (selectedDownload = getSelectedDownload()) == null) {
            return;
        }
        String string = selectedDownload.getString("id");
        Job job = this.previewJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        int i = this.downloadPreviewRequest + 1;
        this.downloadPreviewRequest = i;
        run$default(this, preview ? "加载预览…" : "下载字体…", null, new C20351(preview, selectedDownload, i, string, null), 2, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$download$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$download$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, m457l = {500, 504, Videoio.CAP_PROP_XI_DEBOUNCE_EN}, m458m = "invokeSuspend", m459n = {"api", HintConstants.AUTOFILL_HINT_PASSWORD, "api", HintConstants.AUTOFILL_HINT_PASSWORD, "bytes", "api", HintConstants.AUTOFILL_HINT_PASSWORD, "bytes", "data"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class C20351 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ JSONObject $item;
        final /* synthetic */ boolean $preview;
        final /* synthetic */ int $request;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20351(boolean z, JSONObject jSONObject, int i, String str, Continuation<? super C20351> continuation) {
            super(1, continuation);
            this.$preview = z;
            this.$item = jSONObject;
            this.$request = i;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FontWorkspace.this.new C20351(this.$preview, this.$item, this.$request, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20351) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x015a  */
        /* JADX WARN: Code duplicated, block: B:43:0x0162  */
        /* JADX WARN: Code duplicated, block: B:44:0x0167  */
        /* JADX WARN: Code duplicated, block: B:47:0x0170  */
        /* JADX WARN: Code duplicated, block: B:50:0x0185  */
        /* JADX WARN: Code duplicated, block: B:52:0x018f  */
        /* JADX WARN: Code duplicated, block: B:54:0x0197  */
        /* JADX WARN: Code duplicated, block: B:57:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:58:0x01ac  */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x01da, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.fonts.FontWorkspace.C20351.AnonymousClass3(r2, null), r21) == r1) goto L60;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 497
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.C20351.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final CharSequence invokeSuspend$lambda$2(byte b) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$download$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$download$1$3", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends FontManager.ImportedFont>>, Object> {
            final /* synthetic */ byte[] $bytes;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(byte[] bArr, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$bytes = bArr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$bytes, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends FontManager.ImportedFont>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super List<FontManager.ImportedFont>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<FontManager.ImportedFont>> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return FontManager.INSTANCE.m8612import(new ByteArrayInputStream(this.$bytes), "font.gfont");
            }
        }
    }

    public static /* synthetic */ void startCapture$default(FontWorkspace fontWorkspace, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        fontWorkspace.startCapture(z, z2);
    }

    public final void startCapture(boolean formula, boolean ai) {
        if (!this.editable.invoke().booleanValue() || getBusy()) {
            return;
        }
        GlyphProject glyphProjectProject = formula ? project(true) : confirmed();
        if (glyphProjectProject == null) {
            return;
        }
        if (!formula && getPasswordInput().length() > 0 && getPasswordInput().length() != 6) {
            fail("下载密码需6位");
            return;
        }
        char formulaCharacter = getFormulaCharacter();
        String formulaType = getFormulaType();
        String passwordInput = getPasswordInput();
        if (getCapturing()) {
            retryCapture();
            return;
        }
        setBusy(true);
        setError(null);
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("扫码录入", captureLabel(formula, ai) + "：创建会话");
        }
        if (ai) {
            setAiCaptureTarget(0);
            setStatus("正在生成二维码…");
        }
        this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20581(ai, glyphProjectProject, formula, formulaType, formulaCharacter, passwordInput, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$startCapture$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$startCapture$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 0}, m457l = {Videoio.CAP_PROP_XI_SENSOR_CLOCK_FREQ_INDEX}, m458m = "invokeSuspend", m459n = {"api", "characters", "recorded"}, m460s = {"L$0", "L$1", "L$2"})
    static final class C20581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $ai;
        final /* synthetic */ char $character;
        final /* synthetic */ boolean $formula;
        final /* synthetic */ String $formulaSet;

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f282$p;
        final /* synthetic */ String $password;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20581(boolean z, GlyphProject glyphProject, boolean z2, String str, char c, String str2, Continuation<? super C20581> continuation) {
            super(2, continuation);
            this.$ai = z;
            this.f282$p = glyphProject;
            this.$formula = z2;
            this.$formulaSet = str;
            this.$character = c;
            this.$password = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FontWorkspace.this.new C20581(this.$ai, this.f282$p, this.$formula, this.$formulaSet, this.$character, this.$password, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FontCloudClient fontCloudClient;
            String strCharacters;
            Object objWithContext;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        fontCloudClient = (FontCloudClient) FontWorkspace.this.cloud.invoke();
                        String str2 = "";
                        if (this.$ai) {
                            InputStream inputStreamOpen = FontWorkspace.this.context.getAssets().open("fonts/sample-planner.json");
                            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            try {
                                String text = TextStreamsKt.readText(bufferedReader);
                                CloseableKt.closeFinally(bufferedReader, null);
                                JSONObject jSONObject = new JSONObject(text);
                                HandwritingSamplePlan handwritingSamplePlan = HandwritingSamplePlan.INSTANCE;
                                String entryType = this.f282$p.getEntryType();
                                String str3 = FontWorkspace.this.getHandwritingSets().get(this.f282$p.getEntryType());
                                if (str3 != null) {
                                    str2 = str3;
                                }
                                HandwritingSamplePlan.Plan plan = handwritingSamplePlan.plan(entryType, str2, this.f282$p.getAiInputs().getScan().keySet(), jSONObject);
                                FontWorkspace.this.setAiCaptureTarget(plan.getTargetCount());
                                if (plan.getTargetReached() && plan.getRecordedCount() >= 50) {
                                    FontWorkspace fontWorkspace = FontWorkspace.this;
                                    fontWorkspace.setStatus(fontWorkspace.getAiCaptureStatus());
                                    Unit unit = Unit.INSTANCE;
                                    FontWorkspace.this.setBusy(false);
                                    return unit;
                                }
                                if (!plan.getCanCapture()) {
                                    throw new IllegalArgumentException("当前字库可用样本不足100字，请使用字体录入".toString());
                                }
                                strCharacters = plan.getCharacters();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        } else {
                            boolean z = this.$formula;
                            FontWorkspace fontWorkspace2 = FontWorkspace.this;
                            if (z) {
                                String str4 = fontWorkspace2.getFormulaSets().get(this.$formulaSet);
                                if (str4 == null) {
                                    str4 = "";
                                }
                                String str5 = this.f282$p.getRoots().get(this.$formulaSet);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                strCharacters = CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(str4 + str5 + this.$character)), "", null, null, 0, null, null, 62, null);
                            } else {
                                strCharacters = fontWorkspace2.characters(false);
                            }
                        }
                        String str6 = strCharacters;
                        boolean z2 = this.$ai;
                        GlyphProject glyphProject = this.f282$p;
                        Set<Character> setKeySet = z2 ? glyphProject.getAiInputs().getScan().keySet() : SetsKt.minus((Set) glyphProject.getGlyphs().keySet(), (Iterable) this.f282$p.getGenerated());
                        this.L$0 = fontCloudClient;
                        this.L$1 = str6;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(setKeySet);
                        this.label = 1;
                        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$startCapture$1$response$1(this.$formula, fontCloudClient, this.$character, this.f282$p, str6, this.$ai, setKeySet, null), this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = str6;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = (String) this.L$1;
                        FontCloudClient fontCloudClient2 = (FontCloudClient) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        fontCloudClient = fontCloudClient2;
                        objWithContext = obj;
                    }
                    JSONObject jSONObject2 = (JSONObject) objWithContext;
                    if (!Intrinsics.areEqual(jSONObject2.getString("profileName"), this.f282$p.getName())) {
                        throw new IllegalArgumentException("录入会话字体不匹配".toString());
                    }
                    String string = jSONObject2.getString("sessionId");
                    Intrinsics.checkNotNull(string);
                    if (StringsKt.isBlank(string) || string.length() > 128) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    String string2 = jSONObject2.getString("captureToken");
                    Intrinsics.checkNotNull(string2);
                    if (StringsKt.isBlank(string2) || string2.length() > 2048) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (Instant.parse(jSONObject2.getString("expiresAtUtc")).compareTo(Instant.now()) <= 0) {
                        throw new IllegalArgumentException("录入会话已过期".toString());
                    }
                    URI uri = new URI((String) FontWorkspace.this.serverUrl.invoke());
                    if (CollectionsKt.listOf((Object[]) new String[]{"localhost", "127.0.0.1", "::1"}).contains(uri.getHost())) {
                        uri = new URI(jSONObject2.getString("mobileBaseUrl"));
                    }
                    if (CollectionsKt.listOf((Object[]) new String[]{"https", "http"}).contains(uri.getScheme()) && uri.getRawUserInfo() == null && uri.getHost() != null) {
                        FontWorkspace.this.captureFormula = this.$formula;
                        FontWorkspace.this.captureFormulaType = this.$formulaSet;
                        FontWorkspace.this.captureFormulaRevision = 0;
                        FontWorkspace.this.captureFormulaReceived = SetsKt.emptySet();
                        FontWorkspace.this.captureCursive = false;
                        FontWorkspace.this.captureComponent = false;
                        FontWorkspace.this.captureProject = GlyphProject.copy$default(this.f282$p, null, null, false, null, null, null, null, null, null, null, null, null, this.$password, null, null, false, 61439, null);
                        FontWorkspace.this.captureCharacter = Boxing.boxChar(this.$character);
                        FontWorkspace.this.captureAi = this.$ai;
                        FontWorkspace.this.setCaptureId(string);
                        FontWorkspace.this.captureClient = fontCloudClient;
                        FontWorkspace.this.setCaptureCount(0);
                        FontWorkspace.this.setCaptureTotal(str.length());
                        FontWorkspace.this.setCaptureUrl(new URI(uri.getScheme(), null, uri.getHost(), uri.getPort(), this.$formula ? "/glyph-capture.html" : "/handwriting-batch.html", null, null).toASCIIString() + "#id=" + FontCloudClient.INSTANCE.encode(string) + "&token=" + FontCloudClient.INSTANCE.encode(string2));
                        if (this.$ai) {
                            FontWorkspace fontWorkspace3 = FontWorkspace.this;
                            fontWorkspace3.setStatus(fontWorkspace3.getAiCaptureStatus());
                        }
                        FontWorkspace fontWorkspace4 = FontWorkspace.this;
                        GlyphProject glyphProject2 = fontWorkspace4.captureProject;
                        Intrinsics.checkNotNull(glyphProject2);
                        fontWorkspace4.pollCapture(glyphProject2, this.$ai);
                        FontWorkspace.this.setBusy(false);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalArgumentException("录入地址无效".toString());
                } catch (Exception e) {
                    if (!(e instanceof CancellationException)) {
                        FontWorkspace fontWorkspace5 = FontWorkspace.this;
                        fontWorkspace5.captureProblem("创建会话", e, fontWorkspace5.captureLabel(this.$formula, this.$ai));
                        FontWorkspace fontWorkspace6 = FontWorkspace.this;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "无法开始录入";
                        }
                        fontWorkspace6.setError(message);
                    } else {
                        throw e;
                    }
                }
            } catch (Throwable th3) {
                FontWorkspace.this.setBusy(false);
                throw th3;
            }
        }
    }

    static /* synthetic */ String captureLabel$default(FontWorkspace fontWorkspace, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fontWorkspace.captureFormula;
        }
        if ((i & 2) != 0) {
            z2 = fontWorkspace.captureAi;
        }
        return fontWorkspace.captureLabel(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String captureLabel(boolean formula, boolean ai) {
        if (formula) {
            return "公式录入";
        }
        return ai ? "AI样本录入" : "字体录入";
    }

    static /* synthetic */ void captureProblem$default(FontWorkspace fontWorkspace, String str, Exception exc, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = captureLabel$default(fontWorkspace, false, false, 3, null);
        }
        fontWorkspace.captureProblem(str, exc, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void captureProblem(final String stage, Exception failure, final String label) {
        final String simpleName;
        AuthorizationFailure authorizationFailure = failure instanceof AuthorizationFailure ? (AuthorizationFailure) failure : null;
        if (authorizationFailure == null || (simpleName = authorizationFailure.getCode()) == null) {
            simpleName = failure.getClass().getSimpleName();
        }
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.recordDiagnostic$app("扫码异常", new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FontWorkspace.captureProblem$lambda$125(label, stage, this, simpleName);
                }
            });
        }
    }

    static final String captureProblem$lambda$125(String str, String str2, FontWorkspace fontWorkspace, String str3) {
        return str + "；阶段=" + str2 + "；已收到=" + fontWorkspace.getCaptureCount() + "/" + fontWorkspace.getCaptureTotal() + "；" + str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pollCapture(GlyphProject p, boolean ai) {
        String captureId;
        Character ch;
        FontCloudClient fontCloudClient = this.captureClient;
        if (fontCloudClient == null || (captureId = getCaptureId()) == null || (ch = this.captureCharacter) == null) {
            return;
        }
        char cCharValue = ch.charValue();
        setCapturePaused(false);
        this.captureJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20421(captureId, ai, p, fontCloudClient, cCharValue, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7}, m457l = {567, 577, Videoio.CAP_PROP_XI_TEST_PATTERN_GENERATOR_SELECTOR, Videoio.CAP_PROP_XI_ROW_FPN_CORRECTION, 617, 624, 627, Imgcodecs.IMWRITE_JPEGXL_QUALITY}, m458m = "invokeSuspend", m459n = {"$this$launch", "cursor", "retryDelay", "stage", "finished", "$this$launch", "cursor", "retryDelay", "stage", "e", "finished", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "finished", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "finished", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "additions", "next", "finished", "completed", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "additions", "next", "font", "finished", "completed", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "additions", "next", "font", "finished", "completed", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "additions", "finished", "completed"}, m460s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1"})
    static final class C20421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $ai;
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ char $char;
        final /* synthetic */ String $id;

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f275$p;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        boolean Z$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20421(String str, boolean z, GlyphProject glyphProject, FontCloudClient fontCloudClient, char c, Continuation<? super C20421> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$ai = z;
            this.f275$p = glyphProject;
            this.$api = fontCloudClient;
            this.$char = c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20421 c20421 = FontWorkspace.this.new C20421(this.$id, this.$ai, this.f275$p, this.$api, this.$char, continuation);
            c20421.L$0 = obj;
            return c20421;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:108:0x0383 A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:141:0x04c2 A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:145:0x04dd A[Catch: all -> 0x006d, Exception -> 0x0a85, TRY_ENTER, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:147:0x04ea A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:149:0x04fa A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:150:0x0518 A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:152:0x0522 A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:154:0x052e A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:156:0x0538 A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:160:0x056e A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:162:0x058d A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:170:0x05dc A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:173:0x0601 A[Catch: all -> 0x006d, Exception -> 0x0a85, LOOP:0: B:171:0x05fb->B:173:0x0601, LOOP_END, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:176:0x065d A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:179:0x0674 A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:181:0x06b4 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:195:0x06ed A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:268:0x09bd A[Catch: all -> 0x006d, Exception -> 0x0a85, TRY_ENTER, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:270:0x09cd  */
        /* JADX WARN: Code duplicated, block: B:271:0x09cf A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:273:0x09e7 A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:275:0x09ef A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:276:0x09fd A[Catch: all -> 0x006d, Exception -> 0x0a85, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:284:0x0a64  */
        /* JADX WARN: Code duplicated, block: B:292:0x0a95  */
        /* JADX WARN: Code duplicated, block: B:420:0x023f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:443:0x029d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:463:0x05c7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x022f A[Catch: all -> 0x0c5f, Exception -> 0x0c62, TRY_LEAVE, TryCatch #27 {Exception -> 0x0c62, blocks: (B:54:0x0229, B:56:0x022f), top: B:433:0x0229 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0283  */
        /* JADX WARN: Code duplicated, block: B:78:0x02a3  */
        /* JADX WARN: Code duplicated, block: B:94:0x030f A[Catch: Exception -> 0x0ab2, all -> 0x0acc, TryCatch #16 {Exception -> 0x0ab2, blocks: (B:79:0x02ae, B:88:0x02f8, B:90:0x02fd, B:91:0x02ff, B:92:0x0301, B:94:0x030f, B:96:0x0321, B:290:0x0a88, B:291:0x0a94), top: B:417:0x02ae }] */
        /* JADX WARN: Code duplicated, block: B:96:0x0321 A[Catch: Exception -> 0x0ab2, all -> 0x0acc, TRY_LEAVE, TryCatch #16 {Exception -> 0x0ab2, blocks: (B:79:0x02ae, B:88:0x02f8, B:90:0x02fd, B:91:0x02ff, B:92:0x0301, B:94:0x030f, B:96:0x0321, B:290:0x0a88, B:291:0x0a94), top: B:417:0x02ae }] */
        /* JADX WARN: Code duplicated, block: B:99:0x0353 A[Catch: all -> 0x006d, Exception -> 0x0a85, TRY_LEAVE, TryCatch #14 {all -> 0x006d, blocks: (B:7:0x0053, B:97:0x034d, B:99:0x0353, B:374:0x0c69, B:376:0x0c6d, B:379:0x0c80, B:382:0x0c93, B:389:0x0cad, B:106:0x037b, B:108:0x0383, B:112:0x0390, B:139:0x04ba, B:141:0x04c2, B:142:0x04c8, B:145:0x04dd, B:147:0x04ea, B:149:0x04fa, B:168:0x05d6, B:170:0x05dc, B:171:0x05fb, B:173:0x0601, B:174:0x0655, B:176:0x065d, B:177:0x0663, B:179:0x0674, B:183:0x06b8, B:185:0x06c6, B:187:0x06ca, B:190:0x06d1, B:191:0x06dd, B:192:0x06de, B:193:0x06ea, B:195:0x06ed, B:197:0x06f5, B:199:0x06ff, B:201:0x0707, B:202:0x0715, B:204:0x071b, B:206:0x0730, B:207:0x0735, B:249:0x093b, B:250:0x0942, B:268:0x09bd, B:271:0x09cf, B:272:0x09e6, B:273:0x09e7, B:275:0x09ef, B:277:0x0a28, B:279:0x0a3c, B:281:0x0a40, B:276:0x09fd, B:150:0x0518, B:151:0x0521, B:152:0x0522, B:154:0x052e, B:156:0x0538, B:157:0x053d, B:158:0x0568, B:160:0x056e, B:162:0x058d, B:164:0x0598, B:165:0x05c7, B:166:0x05d0, B:331:0x0b7a, B:333:0x0b7e, B:335:0x0b8c, B:338:0x0b94, B:340:0x0ba2, B:343:0x0bb8, B:345:0x0bc1, B:346:0x0bca, B:355:0x0c27), top: B:397:0x0053 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 22, insn: 0x01ba: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:41:0x01ba */
        /* JADX WARN: Not initialized variable reg: 22, insn: 0x01c1: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:43:0x01bf */
        /* JADX WARN: Path cross not found for [B:108:0x0383, B:138:0x04ad], limit reached: 449 */
        /* JADX WARN: Path cross not found for [B:195:0x06ed, B:266:0x09b3], limit reached: 449 */
        /* JADX WARN: Path cross not found for [B:443:0x029d, B:86:0x02ef], limit reached: 449 */
        /* JADX WARN: Type inference failed for: r14v1 */
        /* JADX WARN: Type inference failed for: r14v11 */
        /* JADX WARN: Type inference failed for: r14v12 */
        /* JADX WARN: Type inference failed for: r14v13 */
        /* JADX WARN: Type inference failed for: r14v14 */
        /* JADX WARN: Type inference failed for: r14v19 */
        /* JADX WARN: Type inference failed for: r14v2 */
        /* JADX WARN: Type inference failed for: r14v26 */
        /* JADX WARN: Type inference failed for: r14v29 */
        /* JADX WARN: Type inference failed for: r14v3 */
        /* JADX WARN: Type inference failed for: r14v31 */
        /* JADX WARN: Type inference failed for: r14v32 */
        /* JADX WARN: Type inference failed for: r14v35 */
        /* JADX WARN: Type inference failed for: r14v36 */
        /* JADX WARN: Type inference failed for: r14v37 */
        /* JADX WARN: Type inference failed for: r14v4 */
        /* JADX WARN: Type inference failed for: r14v41 */
        /* JADX WARN: Type inference failed for: r14v42 */
        /* JADX WARN: Type inference failed for: r14v43 */
        /* JADX WARN: Type inference failed for: r14v44 */
        /* JADX WARN: Type inference failed for: r14v45 */
        /* JADX WARN: Type inference failed for: r14v46 */
        /* JADX WARN: Type inference failed for: r14v48 */
        /* JADX WARN: Type inference failed for: r14v49 */
        /* JADX WARN: Type inference failed for: r14v5 */
        /* JADX WARN: Type inference failed for: r14v50 */
        /* JADX WARN: Type inference failed for: r14v51 */
        /* JADX WARN: Type inference failed for: r14v53 */
        /* JADX WARN: Type inference failed for: r14v55, types: [boolean] */
        /* JADX WARN: Type inference failed for: r14v59 */
        /* JADX WARN: Type inference failed for: r14v6 */
        /* JADX WARN: Type inference failed for: r14v60 */
        /* JADX WARN: Type inference failed for: r14v61 */
        /* JADX WARN: Type inference failed for: r14v62 */
        /* JADX WARN: Type inference failed for: r14v65 */
        /* JADX WARN: Type inference failed for: r14v66 */
        /* JADX WARN: Type inference failed for: r14v68, types: [boolean] */
        /* JADX WARN: Type inference failed for: r14v7 */
        /* JADX WARN: Type inference failed for: r14v78 */
        /* JADX WARN: Type inference failed for: r14v79 */
        /* JADX WARN: Type inference failed for: r14v80 */
        /* JADX WARN: Type inference failed for: r14v81 */
        /* JADX WARN: Type inference failed for: r14v82 */
        /* JADX WARN: Type inference failed for: r14v83 */
        /* JADX WARN: Type inference failed for: r14v84 */
        /* JADX WARN: Type inference failed for: r14v85 */
        /* JADX WARN: Type inference failed for: r14v86 */
        /* JADX WARN: Type inference failed for: r14v87 */
        /* JADX WARN: Type inference failed for: r14v88 */
        /* JADX WARN: Type inference failed for: r14v89 */
        /* JADX WARN: Type inference failed for: r14v90 */
        /* JADX WARN: Type inference failed for: r8v103 */
        /* JADX WARN: Type inference failed for: r8v104 */
        /* JADX WARN: Type inference failed for: r8v105 */
        /* JADX WARN: Type inference failed for: r8v13 */
        /* JADX WARN: Type inference failed for: r8v4 */
        /* JADX WARN: Type inference failed for: r8v43 */
        /* JADX WARN: Type inference failed for: r8v94 */
        /* JADX WARN: Type inference failed for: r8v96 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x048d -> B:433:0x0229). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:284:0x0a64 -> B:9:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:351:0x0c09 -> B:433:0x0229). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r55) {
            /*
                Method dump skipped, instruction units count: 3312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.C20421.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$6", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FontCloudClient $api;
            final /* synthetic */ String $id;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(FontCloudClient fontCloudClient, String str, FontWorkspace fontWorkspace, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.$api = fontCloudClient;
                this.$id = str;
                this.this$0 = fontWorkspace;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass6(this.$api, this.$id, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$api.batchSynced(this.$id, this.this$0.getCaptureCount());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$7, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$7", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
            final /* synthetic */ FontCloudClient $api;
            final /* synthetic */ FontManager.ImportedFont $font;
            final /* synthetic */ String $id;
            final /* synthetic */ GlyphProject $next;

            /* JADX INFO: renamed from: $p */
            final /* synthetic */ GlyphProject f276$p;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(FontCloudClient fontCloudClient, GlyphProject glyphProject, FontManager.ImportedFont importedFont, GlyphProject glyphProject2, String str, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.$api = fontCloudClient;
                this.$next = glyphProject;
                this.$font = importedFont;
                this.f276$p = glyphProject2;
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.$api, this.$next, this.$font, this.f276$p, this.$id, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.$api.publish(this.$next.getName(), this.$next.getAuthor(), FontManager.INSTANCE.file(this.$font), this.f276$p.getDownloadPassword(), this.$id);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x03ce A[LOOP:0: B:107:0x03c8->B:109:0x03ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x0457  */
    /* JADX WARN: Code duplicated, block: B:114:0x045e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0464  */
    /* JADX WARN: Code duplicated, block: B:119:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:122:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object receiveFormulaCapture(GlyphProject glyphProject, JSONObject jSONObject, FontCloudClient fontCloudClient, String str, Continuation<? super Boolean> continuation) throws JSONException, IOException {
        C20471 c20471;
        String string;
        int i;
        LinkedHashMap linkedHashMap;
        Object next;
        JSONArray jSONArray;
        String strJoinToString$default;
        GlyphProject glyphProjectCopy$default;
        GlyphProject glyphProject2;
        GlyphProject glyphProject3;
        JSONObject jSONObject2;
        FontCloudClient fontCloudClient2;
        String str2;
        ArrayList arrayList;
        int i2;
        GlyphProject glyphProject4;
        Iterator it;
        String str3;
        GlyphProject glyphProject5;
        CoroutineDispatcher io;
        C204812 c204812;
        boolean z;
        if (continuation instanceof C20471) {
            c20471 = (C20471) continuation;
            if ((c20471.label & Integer.MIN_VALUE) != 0) {
                c20471.label -= Integer.MIN_VALUE;
            } else {
                c20471 = new C20471(continuation);
            }
        } else {
            c20471 = new C20471(continuation);
        }
        Object obj = c20471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c20471.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            string = jSONObject.getString("characters");
            int length = string.length();
            if (1 <= length && length < 65536) {
                Intrinsics.checkNotNull(string);
                String str4 = string;
                for (int i4 = 0; i4 < str4.length(); i4++) {
                    char cCharAt = str4.charAt(i4);
                    if (!CharsKt.isSurrogate(cCharAt) && !Character.isISOControl(cCharAt) && !CharsKt.isWhitespace(cCharAt)) {
                    }
                }
                i = jSONObject.getInt("revision");
                if (i < this.captureFormulaRevision) {
                    throw new IllegalArgumentException("公式录入进度异常，请重试接收".toString());
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("samples");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                JSONArray jSONArray2 = jSONArrayOptJSONArray;
                linkedHashMap = new LinkedHashMap();
                int length2 = jSONArray2.length();
                int i5 = 0;
                while (i5 < length2) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i5);
                    String string2 = jSONObject3.getString("character");
                    if (string2.length() == 1) {
                        Intrinsics.checkNotNull(string);
                        int i6 = length2;
                        int i7 = i5;
                        if (StringsKt.contains$default((CharSequence) string, string2.charAt(0), false, 2, (Object) null) && !linkedHashMap.containsKey(Boxing.boxChar(string2.charAt(0)))) {
                            Character chBoxChar = Boxing.boxChar(string2.charAt(0));
                            GlyphJson glyphJson = GlyphJson.INSTANCE;
                            JSONArray jSONArray3 = jSONObject3.getJSONArray("strokes");
                            Intrinsics.checkNotNullExpressionValue(jSONArray3, "getJSONArray(...)");
                            linkedHashMap.put(chBoxChar, glyphJson.decode(jSONArray3));
                            i5 = i7 + 1;
                            length2 = i6;
                        }
                    }
                    throw new IllegalArgumentException("公式录入结果与字根不匹配".toString());
                }
                if (i != this.captureFormulaRevision && linkedHashMap.isEmpty()) {
                    throw new IllegalArgumentException("公式字形结果不完整，请重试接收".toString());
                }
                Collection collectionValues = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Collection<List> collection = collectionValues;
                if (!collection.isEmpty()) {
                    for (List list : collection) {
                        Intrinsics.checkNotNull(list);
                        if (list.isEmpty()) {
                            throw new IllegalArgumentException("手机返回了空字形，请重新录入".toString());
                        }
                    }
                }
                Iterator<T> it2 = getProjects().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((GlyphProject) next).getId(), glyphProject.getId()));
                GlyphProject glyphProject6 = (GlyphProject) next;
                if (glyphProject6 == null) {
                    throw new IllegalStateException("录入字体已删除".toString());
                }
                String str5 = glyphProject6.getRoots().get(this.captureFormulaType);
                String str6 = "";
                if (str5 == null) {
                    str5 = "";
                }
                Intrinsics.checkNotNull(string);
                String str7 = string;
                StringBuilder sb = new StringBuilder();
                int i8 = 0;
                while (i8 < str7.length()) {
                    char cCharAt2 = str7.charAt(i8);
                    String str8 = str6;
                    String str9 = this.formulaSets.get(this.captureFormulaType);
                    if (str9 == null) {
                        str9 = str8;
                    }
                    String str10 = str7;
                    int i9 = i8;
                    JSONArray jSONArray4 = jSONArray2;
                    if (!StringsKt.contains$default((CharSequence) str9, cCharAt2, false, 2, (Object) null)) {
                        sb.append(cCharAt2);
                    }
                    i8 = i9 + 1;
                    str6 = str8;
                    str7 = str10;
                    jSONArray2 = jSONArray4;
                }
                jSONArray = jSONArray2;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(str5 + sb.toString())), str6, null, null, 0, null, null, 62, null);
                Map mapPlus = MapsKt.plus(glyphProject6.getGlyphs(), linkedHashMap);
                Set<Character> generated = glyphProject6.getGenerated();
                Set setKeySet = linkedHashMap.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                Set setMinus = SetsKt.minus((Set) generated, (Iterable) setKeySet);
                Set<Character> unsavedGlyphs = glyphProject6.getUnsavedGlyphs();
                Set setKeySet2 = linkedHashMap.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                Set setPlus = SetsKt.plus((Set) unsavedGlyphs, (Iterable) setKeySet2);
                Set<Character> photoReview = glyphProject6.getPhotoReview();
                Set setKeySet3 = linkedHashMap.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
                glyphProjectCopy$default = GlyphProject.copy$default(glyphProject6, null, null, false, null, null, null, null, mapPlus, strJoinToString$default.length() == 0 ? glyphProject6.getRoots() : MapsKt.plus(glyphProject6.getRoots(), TuplesKt.m451to(this.captureFormulaType, strJoinToString$default)), setMinus, null, setPlus, null, SetsKt.minus((Set) photoReview, (Iterable) setKeySet3), null, false, 54399, null);
                glyphProject2 = glyphProject6;
                if (!Intrinsics.areEqual(glyphProjectCopy$default, glyphProject2)) {
                    List<GlyphProject> projects = getProjects();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
                    for (GlyphProject glyphProject7 : projects) {
                        if (Intrinsics.areEqual(glyphProject7.getId(), glyphProject.getId())) {
                            glyphProject7 = glyphProjectCopy$default;
                        }
                        arrayList2.add(glyphProject7);
                    }
                    arrayList = arrayList2;
                    String activeFormula = getActiveFormula();
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    C20499 c20499 = new C20499(arrayList, activeFormula, null);
                    glyphProject3 = glyphProject;
                    c20471.L$0 = glyphProject3;
                    c20471.L$1 = jSONObject;
                    c20471.L$2 = fontCloudClient;
                    c20471.L$3 = str;
                    c20471.L$4 = string;
                    c20471.L$5 = SpillingKt.nullOutSpilledVariable(jSONArray);
                    c20471.L$6 = linkedHashMap;
                    c20471.L$7 = SpillingKt.nullOutSpilledVariable(glyphProject2);
                    c20471.L$8 = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
                    c20471.L$9 = SpillingKt.nullOutSpilledVariable(glyphProjectCopy$default);
                    c20471.L$10 = arrayList;
                    c20471.L$11 = SpillingKt.nullOutSpilledVariable(activeFormula);
                    c20471.I$0 = i;
                    c20471.label = 1;
                    if (BuildersKt.withContext(io2, c20499, c20471) != coroutine_suspended) {
                        jSONObject2 = jSONObject;
                        fontCloudClient2 = fontCloudClient;
                        str2 = str;
                        i2 = i;
                    }
                } else {
                    glyphProject3 = glyphProject;
                    jSONObject2 = jSONObject;
                    fontCloudClient2 = fontCloudClient;
                    str2 = str;
                    glyphProject4 = glyphProject2;
                    Set setKeySet4 = linkedHashMap.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet4, "<get-keys>(...)");
                    it = setKeySet4.iterator();
                    while (it.hasNext()) {
                        Character ch = (Character) it.next();
                        this.drafts.remove(glyphProject3.getId() + ":" + ch);
                        this.history.remove(glyphProject3.getId() + ":" + ch);
                        it = it;
                        string = string;
                        glyphProjectCopy$default = glyphProjectCopy$default;
                    }
                    str3 = string;
                    glyphProject5 = glyphProjectCopy$default;
                    this.captureFormulaRevision = i;
                    Set<Character> set = this.captureFormulaReceived;
                    Set setKeySet5 = linkedHashMap.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet5, "<get-keys>(...)");
                    Set<Character> setPlus2 = SetsKt.plus((Set) set, (Iterable) setKeySet5);
                    this.captureFormulaReceived = setPlus2;
                    setCaptureCount(setPlus2.size());
                    Intrinsics.checkNotNull(str3);
                    setCaptureTotal(StringsKt.toSet(str3).size());
                    if (!jSONObject2.optBoolean("finishRequested")) {
                        return Boxing.boxBoolean(false);
                    }
                    if (getCaptureCount() > 0) {
                        throw new IllegalStateException("请先录入公式字根".toString());
                    }
                    io = Dispatchers.getIO();
                    c204812 = new C204812(fontCloudClient2, str2, i, null);
                    c20471.L$0 = SpillingKt.nullOutSpilledVariable(glyphProject3);
                    c20471.L$1 = SpillingKt.nullOutSpilledVariable(jSONObject2);
                    c20471.L$2 = SpillingKt.nullOutSpilledVariable(fontCloudClient2);
                    c20471.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                    c20471.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                    c20471.L$5 = SpillingKt.nullOutSpilledVariable(jSONArray);
                    c20471.L$6 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
                    c20471.L$7 = SpillingKt.nullOutSpilledVariable(glyphProject4);
                    c20471.L$8 = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
                    c20471.L$9 = SpillingKt.nullOutSpilledVariable(glyphProject5);
                    c20471.L$10 = null;
                    c20471.L$11 = null;
                    c20471.I$0 = i;
                    c20471.label = 2;
                    if (BuildersKt.withContext(io, c204812, c20471) != coroutine_suspended) {
                        z = true;
                        return Boxing.boxBoolean(z);
                    }
                }
                return coroutine_suspended;
            }
            throw new IllegalArgumentException("公式字根列表无效".toString());
        }
        if (i3 == 1) {
            int i10 = c20471.I$0;
            arrayList = (List) c20471.L$10;
            glyphProjectCopy$default = (GlyphProject) c20471.L$9;
            strJoinToString$default = (String) c20471.L$8;
            glyphProject2 = (GlyphProject) c20471.L$7;
            linkedHashMap = (LinkedHashMap) c20471.L$6;
            JSONArray jSONArray5 = (JSONArray) c20471.L$5;
            string = (String) c20471.L$4;
            str2 = (String) c20471.L$3;
            fontCloudClient2 = (FontCloudClient) c20471.L$2;
            jSONObject2 = (JSONObject) c20471.L$1;
            GlyphProject glyphProject8 = (GlyphProject) c20471.L$0;
            ResultKt.throwOnFailure(obj);
            jSONArray = jSONArray5;
            glyphProject3 = glyphProject8;
            i2 = i10;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = c20471.I$0;
            ResultKt.throwOnFailure(obj);
            z = true;
        }
        return Boxing.boxBoolean(z);
        setProjects(arrayList);
        this.onChanged.invoke();
        i = i2;
        glyphProject4 = glyphProject2;
        Set setKeySet6 = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet6, "<get-keys>(...)");
        it = setKeySet6.iterator();
        while (it.hasNext()) {
            Character ch2 = (Character) it.next();
            this.drafts.remove(glyphProject3.getId() + ":" + ch2);
            this.history.remove(glyphProject3.getId() + ":" + ch2);
            it = it;
            string = string;
            glyphProjectCopy$default = glyphProjectCopy$default;
        }
        str3 = string;
        glyphProject5 = glyphProjectCopy$default;
        this.captureFormulaRevision = i;
        Set<Character> set2 = this.captureFormulaReceived;
        Set setKeySet7 = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet7, "<get-keys>(...)");
        Set<Character> setPlus3 = SetsKt.plus((Set) set2, (Iterable) setKeySet7);
        this.captureFormulaReceived = setPlus3;
        setCaptureCount(setPlus3.size());
        Intrinsics.checkNotNull(str3);
        setCaptureTotal(StringsKt.toSet(str3).size());
        if (!jSONObject2.optBoolean("finishRequested")) {
            return Boxing.boxBoolean(false);
        }
        if (getCaptureCount() > 0) {
            throw new IllegalStateException("请先录入公式字根".toString());
        }
        io = Dispatchers.getIO();
        c204812 = new C204812(fontCloudClient2, str2, i, null);
        c20471.L$0 = SpillingKt.nullOutSpilledVariable(glyphProject3);
        c20471.L$1 = SpillingKt.nullOutSpilledVariable(jSONObject2);
        c20471.L$2 = SpillingKt.nullOutSpilledVariable(fontCloudClient2);
        c20471.L$3 = SpillingKt.nullOutSpilledVariable(str2);
        c20471.L$4 = SpillingKt.nullOutSpilledVariable(str3);
        c20471.L$5 = SpillingKt.nullOutSpilledVariable(jSONArray);
        c20471.L$6 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
        c20471.L$7 = SpillingKt.nullOutSpilledVariable(glyphProject4);
        c20471.L$8 = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
        c20471.L$9 = SpillingKt.nullOutSpilledVariable(glyphProject5);
        c20471.L$10 = null;
        c20471.L$11 = null;
        c20471.I$0 = i;
        c20471.label = 2;
        if (BuildersKt.withContext(io, c204812, c20471) != coroutine_suspended) {
            z = true;
            return Boxing.boxBoolean(z);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$receiveFormulaCapture$9 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$receiveFormulaCapture$9", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20499 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $active;
        final /* synthetic */ List<GlyphProject> $updated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20499(List<GlyphProject> list, String str, Continuation<? super C20499> continuation) {
            super(2, continuation);
            this.$updated = list;
            this.$active = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FontWorkspace.this.new C20499(this.$updated, this.$active, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20499) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FontWorkspace.this.store.save(new FontProjectStore.Saved(this.$updated, this.$active));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$receiveFormulaCapture$12 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$receiveFormulaCapture$12", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C204812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ String $id;
        final /* synthetic */ int $revision;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C204812(FontCloudClient fontCloudClient, String str, int i, Continuation<? super C204812> continuation) {
            super(2, continuation);
            this.$api = fontCloudClient;
            this.$id = str;
            this.$revision = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C204812(this.$api, this.$id, this.$revision, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C204812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$api.acknowledgeGlyph(this.$id, this.$revision);
            return Unit.INSTANCE;
        }
    }

    public final void cancelCapture() {
        String captureId = getCaptureId();
        FontCloudClient fontCloudClient = this.captureClient;
        boolean z = this.captureFormula;
        boolean z2 = this.captureCursive;
        boolean z3 = this.captureComponent;
        Job job = this.captureJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.captureJob = null;
        setCaptureId(null);
        setCaptureUrl(null);
        this.captureClient = null;
        setCapturePaused(false);
        setStatus("已结束录入，已收到字形保留");
        if (captureId == null || fontCloudClient == null || z3) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20331(z2, fontCloudClient, captureId, z, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$cancelCapture$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$cancelCapture$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 0}, m457l = {681}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-FontWorkspace$cancelCapture$1$1"}, m460s = {"L$0", "L$1", "I$0"})
    static final class C20331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ boolean $cursive;
        final /* synthetic */ boolean $formula;
        final /* synthetic */ String $id;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20331(boolean z, FontCloudClient fontCloudClient, String str, boolean z2, Continuation<? super C20331> continuation) {
            super(2, continuation);
            this.$cursive = z;
            this.$api = fontCloudClient;
            this.$id = str;
            this.$formula = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20331 c20331 = new C20331(this.$cursive, this.$api, this.$id, this.$formula, continuation);
            c20331.L$0 = obj;
            return c20331;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.$cursive;
                    FontCloudClient fontCloudClient = this.$api;
                    String str = this.$id;
                    boolean z2 = this.$formula;
                    Result.Companion companion = Result.INSTANCE;
                    CoroutineDispatcher io = Dispatchers.getIO();
                    FontWorkspace$cancelCapture$1$1$1 fontWorkspace$cancelCapture$1$1$1 = new FontWorkspace$cancelCapture$1$1$1(z, fontCloudClient, str, z2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = 0;
                    this.label = 1;
                    if (BuildersKt.withContext(io, fontWorkspace$cancelCapture$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public final void retryCapture() {
        Job job = this.captureJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        GlyphProject glyphProject = this.captureProject;
        if (glyphProject == null) {
            return;
        }
        setError(null);
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("扫码录入", captureLabel$default(this, false, false, 3, null) + "：重试接收");
        }
        if (this.captureComponent) {
            pollComponents(glyphProject);
        } else if (this.captureCursive) {
            pollCursive(glyphProject);
        } else {
            pollCapture(glyphProject, this.captureAi);
        }
    }

    public final void startCursive() {
        GlyphProject glyphProjectConfirmed;
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (glyphProjectConfirmed = confirmed()) == null) {
            return;
        }
        if (glyphProjectConfirmed.getLibraryName() == null) {
            fail("请先保存当前个人字体");
        } else {
            run$default(this, "准备连笔录入…", null, new C20591(glyphProjectConfirmed, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$startCursive$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$startCursive$1", m455f = "FontWorkspace.kt", m456i = {0}, m457l = {689}, m458m = "invokeSuspend", m459n = {"api"}, m460s = {"L$0"})
    static final class C20591 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f284$p;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20591(GlyphProject glyphProject, Continuation<? super C20591> continuation) {
            super(1, continuation);
            this.f284$p = glyphProject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FontWorkspace.this.new C20591(this.f284$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20591) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException, UnsupportedEncodingException {
            FontCloudClient fontCloudClient;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FontCloudClient fontCloudClient2 = (FontCloudClient) FontWorkspace.this.cloud.invoke();
                this.L$0 = fontCloudClient2;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$startCursive$1$response$1(fontCloudClient2, this.f284$p, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fontCloudClient = fontCloudClient2;
                obj = objWithContext;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fontCloudClient = (FontCloudClient) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (!Intrinsics.areEqual(jSONObject.getString("profileName"), this.f284$p.getName())) {
                throw new IllegalArgumentException("连笔字体不匹配".toString());
            }
            JSONArray jSONArray = jSONObject.getJSONArray("phrases");
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray.getString(((IntIterator) it).nextInt()));
            }
            if (!Intrinsics.areEqual(arrayList, UserCursiveProfile.INSTANCE.getPhrases())) {
                throw new IllegalArgumentException("服务器短句版本不匹配".toString());
            }
            String string = jSONObject.getString("sessionId");
            UUID.fromString(string);
            String string2 = jSONObject.getString("captureToken");
            Intrinsics.checkNotNull(string2);
            if (StringsKt.isBlank(string2) || string2.length() > 2048) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            URI uri = new URI((String) FontWorkspace.this.serverUrl.invoke());
            if (CollectionsKt.listOf((Object[]) new String[]{"localhost", "127.0.0.1", "::1"}).contains(uri.getHost())) {
                uri = new URI(jSONObject.getString("mobileBaseUrl"));
            }
            if (!CollectionsKt.listOf((Object[]) new String[]{"http", "https"}).contains(uri.getScheme()) || uri.getHost() == null || uri.getRawUserInfo() != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            FontWorkspace.this.captureCursive = true;
            FontWorkspace.this.captureFormula = false;
            FontWorkspace.this.captureComponent = false;
            FontWorkspace.this.captureProject = this.f284$p;
            FontWorkspace.this.captureClient = fontCloudClient;
            FontWorkspace.this.setCaptureId(string);
            FontWorkspace.this.setCaptureCount(0);
            FontWorkspace.this.setCaptureTotal(8);
            FontWorkspace fontWorkspace = FontWorkspace.this;
            String aSCIIString = new URI(uri.getScheme(), null, uri.getHost(), uri.getPort(), "/cursive-capture.html", null, null).toASCIIString();
            FontCloudClient.Companion companion = FontCloudClient.INSTANCE;
            Intrinsics.checkNotNull(string);
            fontWorkspace.setCaptureUrl(aSCIIString + "#id=" + companion.encode(string) + "&token=" + FontCloudClient.INSTANCE.encode(string2));
            FontWorkspace.this.pollCursive(this.f284$p);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pollCursive(GlyphProject p) {
        String captureId;
        String libraryName;
        FontCloudClient fontCloudClient = this.captureClient;
        if (fontCloudClient == null || (captureId = getCaptureId()) == null || (libraryName = p.getLibraryName()) == null) {
            return;
        }
        setCapturePaused(false);
        this.captureJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20441(captureId, p, fontCloudClient, libraryName, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, m457l = {707, 713, 714, 716}, m458m = "invokeSuspend", m459n = {"$this$launch", "received", "$this$launch", "received", "result", "phrases", "samples", "sample", "completed", OperatorName.SET_FLATNESS, "$i$a$-repeat-FontWorkspace$pollCursive$1$3", "$this$launch", "received", "result", "phrases", "samples", "completed", "$this$launch", "received", "result", "phrases", "samples", "completed"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$7", "I$0", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class C20441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ String $id;
        final /* synthetic */ String $name;

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f278$p;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20441(String str, GlyphProject glyphProject, FontCloudClient fontCloudClient, String str2, Continuation<? super C20441> continuation) {
            super(2, continuation);
            this.$id = str;
            this.f278$p = glyphProject;
            this.$api = fontCloudClient;
            this.$name = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20441 c20441 = FontWorkspace.this.new C20441(this.$id, this.f278$p, this.$api, this.$name, continuation);
            c20441.L$0 = obj;
            return c20441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x009f A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d5 A[Catch: Exception -> 0x02d8, PHI: r4 r5 r8 r9
          0x00d5: PHI (r4v17 kotlin.jvm.internal.Ref$IntRef) = (r4v19 kotlin.jvm.internal.Ref$IntRef), (r4v22 kotlin.jvm.internal.Ref$IntRef) binds: [B:29:0x00d1, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE]
          0x00d5: PHI (r5v2 java.lang.Object) = (r5v11 java.lang.Object), (r5v12 java.lang.Object) binds: [B:29:0x00d1, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE]
          0x00d5: PHI (r8v9 int) = (r8v10 int), (r8v0 int) binds: [B:29:0x00d1, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE]
          0x00d5: PHI (r9v18 int) = (r9v19 int), (r9v0 int) binds: [B:29:0x00d1, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00ef A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x0110 A[Catch: Exception -> 0x02d8, LOOP:0: B:34:0x010a->B:36:0x0110, LOOP_END, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x012d A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0135  */
        /* JADX WARN: Code duplicated, block: B:48:0x0159 A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0172 A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:65:0x024f A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x025d A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:70:0x02ac  */
        /* JADX WARN: Code duplicated, block: B:72:0x02b2 A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:24:0x0099, B:26:0x009f, B:28:0x00ad, B:31:0x00d5, B:33:0x00ef, B:34:0x010a, B:36:0x0110, B:37:0x011f, B:39:0x012d, B:43:0x0139, B:45:0x0141, B:46:0x0146, B:48:0x0159, B:50:0x0172, B:54:0x01b3, B:55:0x01ce, B:56:0x01da, B:57:0x01db, B:59:0x01ef, B:61:0x01f5, B:64:0x023b, B:65:0x024f, B:67:0x025d, B:72:0x02b2, B:73:0x02be, B:74:0x02bf, B:75:0x02ca, B:76:0x02cb, B:77:0x02d7, B:14:0x0051, B:17:0x0078, B:20:0x008b, B:23:0x0094), top: B:88:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x01ce A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x01ae A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x02ac -> B:71:0x02ad). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Ref.IntRef intRef;
            JSONArray jSONArray;
            FontWorkspace fontWorkspace;
            String str;
            int i;
            int i2;
            JSONObject jSONObject;
            JSONArray jSONArray2;
            Ref.IntRef intRef2;
            int i3;
            JSONArray jSONArray3;
            int i4;
            int i5;
            Continuation continuation;
            int i6;
            JSONObject jSONObjectUppercaseKeys;
            CoroutineDispatcher io;
            JSONArray jSONArray4;
            FontWorkspace$pollCursive$1$3$2 fontWorkspace$pollCursive$1$3$2;
            Object objWithContext;
            JSONObject jSONObject2;
            ArrayList arrayList;
            Iterator<Integer> it;
            int i7;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i8 = this.label;
            int i9 = 0;
            int i10 = 1;
            Continuation continuation2 = null;
            try {
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj);
                    intRef = new Ref.IntRef();
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        this.L$0 = coroutineScope;
                        this.L$1 = intRef;
                        this.L$2 = continuation2;
                        this.L$3 = continuation2;
                        this.L$4 = continuation2;
                        this.label = i10;
                        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$pollCursive$1$result$1(this.$api, this.$id, intRef, continuation2), this);
                        if (objWithContext != coroutine_suspended) {
                            jSONObject2 = (JSONObject) objWithContext;
                            jSONArray2 = jSONObject2.getJSONArray("phrases");
                            if (Intrinsics.areEqual(jSONObject2.getString("profileName"), this.f278$p.getName())) {
                                IntRange intRangeUntil = RangesKt.until(i9, jSONArray2.length());
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                                it = intRangeUntil.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(jSONArray2.getString(((IntIterator) it).nextInt()));
                                }
                                if (Intrinsics.areEqual(arrayList, UserCursiveProfile.INSTANCE.getPhrases())) {
                                    i7 = jSONObject2.getInt("completedCount");
                                    if (i7 >= 0) {
                                    }
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                            }
                            throw new IllegalArgumentException("连笔短句或字体不匹配".toString());
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (i8 == 1) {
                    intRef = (Ref.IntRef) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    jSONObject2 = (JSONObject) objWithContext;
                    jSONArray2 = jSONObject2.getJSONArray("phrases");
                    if (Intrinsics.areEqual(jSONObject2.getString("profileName"), this.f278$p.getName())) {
                        IntRange intRangeUntil2 = RangesKt.until(i9, jSONArray2.length());
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                        it = intRangeUntil2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(jSONArray2.getString(((IntIterator) it).nextInt()));
                        }
                        if (Intrinsics.areEqual(arrayList, UserCursiveProfile.INSTANCE.getPhrases())) {
                            i7 = jSONObject2.getInt("completedCount");
                            if (i7 >= 0) {
                            }
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    throw new IllegalArgumentException("连笔短句或字体不匹配".toString());
                }
                if (i8 == 2) {
                    int i11 = this.I$2;
                    i2 = this.I$1;
                    i = this.I$0;
                    str = (String) this.L$6;
                    fontWorkspace = (FontWorkspace) this.L$5;
                    jSONArray = (JSONArray) this.L$4;
                    JSONArray jSONArray5 = (JSONArray) this.L$3;
                    JSONObject jSONObject3 = (JSONObject) this.L$2;
                    Ref.IntRef intRef3 = (Ref.IntRef) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    intRef2 = intRef3;
                    intRef2.element++;
                    fontWorkspace.setCaptureCount(intRef2.element);
                    fontWorkspace.onChanged.invoke();
                    i3 = i11 + 1;
                    i9 = 0;
                    jSONArray2 = jSONArray5;
                    jSONObject = jSONObject3;
                    i10 = 1;
                    while (i3 < i2) {
                        i6 = i10;
                        JSONObject jSONObject4 = jSONArray.getJSONObject(i3);
                        Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
                        jSONObjectUppercaseKeys = fontWorkspace.uppercaseKeys(jSONObject4);
                        if (jSONObjectUppercaseKeys.getInt("PhraseIndex") == intRef2.element) {
                            throw new IllegalArgumentException("连笔样本顺序不一致".toString());
                        }
                        io = Dispatchers.getIO();
                        jSONArray4 = jSONArray2;
                        fontWorkspace$pollCursive$1$3$2 = new FontWorkspace$pollCursive$1$3$2(str, jSONObjectUppercaseKeys, null);
                        this.L$0 = coroutineScope;
                        this.L$1 = intRef2;
                        this.L$2 = jSONObject;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(jSONArray4);
                        this.L$4 = jSONArray;
                        this.L$5 = fontWorkspace;
                        this.L$6 = str;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(jSONObjectUppercaseKeys);
                        this.I$0 = i;
                        this.I$1 = i2;
                        this.I$2 = i3;
                        this.I$3 = i3;
                        this.I$4 = 0;
                        this.label = 2;
                        if (BuildersKt.withContext(io, fontWorkspace$pollCursive$1$3$2, this) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        JSONObject jSONObject5 = jSONObject;
                        intRef2.element++;
                        fontWorkspace.setCaptureCount(intRef2.element);
                        fontWorkspace.onChanged.invoke();
                        i3++;
                        i9 = 0;
                        jSONArray2 = jSONArray4;
                        jSONObject = jSONObject5;
                        i10 = i6;
                    }
                    jSONArray3 = jSONArray2;
                    i4 = i9;
                    if (StringsKt.equals(jSONObject.optString(NotificationCompat.CATEGORY_STATUS), "Completed", i10)) {
                        i5 = 1;
                        if (StringsKt.equals(jSONObject.optString(NotificationCompat.CATEGORY_STATUS), PDAnnotationRubberStamp.NAME_EXPIRED, true)) {
                            throw new IllegalStateException("连笔采集已过期，已保存样本保留".toString());
                        }
                        FontWorkspace.this.setStatus("已收到 " + intRef2.element + " / 8 句");
                        this.L$0 = coroutineScope;
                        this.L$1 = intRef2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(jSONObject);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(jSONArray3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(jSONArray);
                        continuation = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.I$0 = i;
                        this.label = 4;
                        if (DelayKt.delay(1800L, this) != coroutine_suspended) {
                            intRef = intRef2;
                            i9 = i4;
                            continuation2 = continuation;
                            i10 = i5;
                            if (CoroutineScopeKt.isActive(coroutineScope)) {
                                this.L$0 = coroutineScope;
                                this.L$1 = intRef;
                                this.L$2 = continuation2;
                                this.L$3 = continuation2;
                                this.L$4 = continuation2;
                                this.label = i10;
                                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$pollCursive$1$result$1(this.$api, this.$id, intRef, continuation2), this);
                                if (objWithContext != coroutine_suspended) {
                                    jSONObject2 = (JSONObject) objWithContext;
                                    jSONArray2 = jSONObject2.getJSONArray("phrases");
                                    if (Intrinsics.areEqual(jSONObject2.getString("profileName"), this.f278$p.getName())) {
                                        IntRange intRangeUntil3 = RangesKt.until(i9, jSONArray2.length());
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil3, 10));
                                        it = intRangeUntil3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(jSONArray2.getString(((IntIterator) it).nextInt()));
                                        }
                                        if (Intrinsics.areEqual(arrayList, UserCursiveProfile.INSTANCE.getPhrases())) {
                                            i7 = jSONObject2.getInt("completedCount");
                                            if (i7 >= 0) {
                                            }
                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                        }
                                    }
                                    throw new IllegalArgumentException("连笔短句或字体不匹配".toString());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        i5 = 1;
                        if (StringsKt.equals(jSONObject.optString(NotificationCompat.CATEGORY_STATUS), PDAnnotationRubberStamp.NAME_EXPIRED, true)) {
                            throw new IllegalStateException("连笔采集已过期，已保存样本保留".toString());
                        }
                        FontWorkspace.this.setStatus("已收到 " + intRef2.element + " / 8 句");
                        this.L$0 = coroutineScope;
                        this.L$1 = intRef2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(jSONObject);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(jSONArray3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(jSONArray);
                        continuation = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.I$0 = i;
                        this.label = 4;
                        if (DelayKt.delay(1800L, this) != coroutine_suspended) {
                            intRef = intRef2;
                            i9 = i4;
                            continuation2 = continuation;
                            i10 = i5;
                            if (CoroutineScopeKt.isActive(coroutineScope)) {
                                this.L$0 = coroutineScope;
                                this.L$1 = intRef;
                                this.L$2 = continuation2;
                                this.L$3 = continuation2;
                                this.L$4 = continuation2;
                                this.label = i10;
                                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$pollCursive$1$result$1(this.$api, this.$id, intRef, continuation2), this);
                                if (objWithContext != coroutine_suspended) {
                                    jSONObject2 = (JSONObject) objWithContext;
                                    jSONArray2 = jSONObject2.getJSONArray("phrases");
                                    if (Intrinsics.areEqual(jSONObject2.getString("profileName"), this.f278$p.getName())) {
                                        IntRange intRangeUntil4 = RangesKt.until(i9, jSONArray2.length());
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil4, 10));
                                        it = intRangeUntil4.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(jSONArray2.getString(((IntIterator) it).nextInt()));
                                        }
                                        if (Intrinsics.areEqual(arrayList, UserCursiveProfile.INSTANCE.getPhrases())) {
                                            i7 = jSONObject2.getInt("completedCount");
                                            if (i7 >= 0) {
                                            }
                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                        }
                                    }
                                    throw new IllegalArgumentException("连笔短句或字体不匹配".toString());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i8 != 3) {
                    if (i8 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    intRef = (Ref.IntRef) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    i5 = 1;
                    i4 = 0;
                    continuation = null;
                    i9 = i4;
                    continuation2 = continuation;
                    i10 = i5;
                    if (CoroutineScopeKt.isActive(coroutineScope) && Intrinsics.areEqual(FontWorkspace.this.getCaptureId(), this.$id)) {
                        this.L$0 = coroutineScope;
                        this.L$1 = intRef;
                        this.L$2 = continuation2;
                        this.L$3 = continuation2;
                        this.L$4 = continuation2;
                        this.label = i10;
                        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$pollCursive$1$result$1(this.$api, this.$id, intRef, continuation2), this);
                        if (objWithContext != coroutine_suspended) {
                            jSONObject2 = (JSONObject) objWithContext;
                            jSONArray2 = jSONObject2.getJSONArray("phrases");
                            if (Intrinsics.areEqual(jSONObject2.getString("profileName"), this.f278$p.getName())) {
                                IntRange intRangeUntil5 = RangesKt.until(i9, jSONArray2.length());
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil5, 10));
                                it = intRangeUntil5.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(jSONArray2.getString(((IntIterator) it).nextInt()));
                                }
                                if (Intrinsics.areEqual(arrayList, UserCursiveProfile.INSTANCE.getPhrases())) {
                                    i7 = jSONObject2.getInt("completedCount");
                                    if (i7 >= 0 || i7 >= 9) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("samples");
                                    if (jSONArrayOptJSONArray == null) {
                                        jSONArrayOptJSONArray = new JSONArray();
                                    }
                                    int length = jSONArrayOptJSONArray.length();
                                    fontWorkspace = FontWorkspace.this;
                                    str = this.$name;
                                    jSONArray = jSONArrayOptJSONArray;
                                    i2 = length;
                                    i = i7;
                                    jSONObject = jSONObject2;
                                    intRef2 = intRef;
                                    i3 = i9;
                                    while (i3 < i2) {
                                        i6 = i10;
                                        JSONObject jSONObject6 = jSONArray.getJSONObject(i3);
                                        Intrinsics.checkNotNullExpressionValue(jSONObject6, "getJSONObject(...)");
                                        jSONObjectUppercaseKeys = fontWorkspace.uppercaseKeys(jSONObject6);
                                        if (jSONObjectUppercaseKeys.getInt("PhraseIndex") == intRef2.element) {
                                            throw new IllegalArgumentException("连笔样本顺序不一致".toString());
                                        }
                                        io = Dispatchers.getIO();
                                        jSONArray4 = jSONArray2;
                                        fontWorkspace$pollCursive$1$3$2 = new FontWorkspace$pollCursive$1$3$2(str, jSONObjectUppercaseKeys, null);
                                        this.L$0 = coroutineScope;
                                        this.L$1 = intRef2;
                                        this.L$2 = jSONObject;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(jSONArray4);
                                        this.L$4 = jSONArray;
                                        this.L$5 = fontWorkspace;
                                        this.L$6 = str;
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(jSONObjectUppercaseKeys);
                                        this.I$0 = i;
                                        this.I$1 = i2;
                                        this.I$2 = i3;
                                        this.I$3 = i3;
                                        this.I$4 = 0;
                                        this.label = 2;
                                        if (BuildersKt.withContext(io, fontWorkspace$pollCursive$1$3$2, this) != coroutine_suspended) {
                                            JSONObject jSONObject7 = jSONObject;
                                            intRef2.element++;
                                            fontWorkspace.setCaptureCount(intRef2.element);
                                            fontWorkspace.onChanged.invoke();
                                            i3++;
                                            i9 = 0;
                                            jSONArray2 = jSONArray4;
                                            jSONObject = jSONObject7;
                                            i10 = i6;
                                        }
                                    }
                                    jSONArray3 = jSONArray2;
                                    i4 = i9;
                                    if (StringsKt.equals(jSONObject.optString(NotificationCompat.CATEGORY_STATUS), "Completed", i10) || intRef2.element != 8) {
                                        i5 = 1;
                                        if (StringsKt.equals(jSONObject.optString(NotificationCompat.CATEGORY_STATUS), PDAnnotationRubberStamp.NAME_EXPIRED, true)) {
                                            throw new IllegalStateException("连笔采集已过期，已保存样本保留".toString());
                                        }
                                        FontWorkspace.this.setStatus("已收到 " + intRef2.element + " / 8 句");
                                        this.L$0 = coroutineScope;
                                        this.L$1 = intRef2;
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(jSONObject);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(jSONArray3);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(jSONArray);
                                        continuation = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.I$0 = i;
                                        this.label = 4;
                                        if (DelayKt.delay(1800L, this) != coroutine_suspended) {
                                            intRef = intRef2;
                                            i9 = i4;
                                            continuation2 = continuation;
                                            i10 = i5;
                                            if (CoroutineScopeKt.isActive(coroutineScope)) {
                                                this.L$0 = coroutineScope;
                                                this.L$1 = intRef;
                                                this.L$2 = continuation2;
                                                this.L$3 = continuation2;
                                                this.L$4 = continuation2;
                                                this.label = i10;
                                                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$pollCursive$1$result$1(this.$api, this.$id, intRef, continuation2), this);
                                                if (objWithContext != coroutine_suspended) {
                                                    jSONObject2 = (JSONObject) objWithContext;
                                                    jSONArray2 = jSONObject2.getJSONArray("phrases");
                                                    if (Intrinsics.areEqual(jSONObject2.getString("profileName"), this.f278$p.getName())) {
                                                        IntRange intRangeUntil6 = RangesKt.until(i9, jSONArray2.length());
                                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil6, 10));
                                                        it = intRangeUntil6.iterator();
                                                        while (it.hasNext()) {
                                                            arrayList.add(jSONArray2.getString(((IntIterator) it).nextInt()));
                                                        }
                                                        if (Intrinsics.areEqual(arrayList, UserCursiveProfile.INSTANCE.getPhrases())) {
                                                            i7 = jSONObject2.getInt("completedCount");
                                                            if (i7 >= 0) {
                                                            }
                                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(intRef2);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(jSONObject);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(jSONArray3);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(jSONArray);
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.I$0 = i;
                                        this.label = 3;
                                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass4(this.$api, this.$id, null), this) == coroutine_suspended) {
                                        }
                                    }
                                }
                            }
                            throw new IllegalArgumentException("连笔短句或字体不匹配".toString());
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                FontWorkspace.this.setCaptureId(null);
                FontWorkspace.this.setCaptureUrl(null);
                FontWorkspace.this.setStatus("8句已保存，可用于中文连笔");
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                FontWorkspace fontWorkspace2 = FontWorkspace.this;
                String message = e.getMessage();
                if (message == null) {
                    message = "接收暂停，请重试";
                }
                fontWorkspace2.setError(message);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1$4", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FontCloudClient $api;
            final /* synthetic */ String $id;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(FontCloudClient fontCloudClient, String str, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$api = fontCloudClient;
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$api, this.$id, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$api.finishCursive(this.$id, true);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject uppercaseKeys(JSONObject o) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = o.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            if (next.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(next.charAt(0));
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                StringBuilder sbAppend = sb.append((Object) upperCase);
                String strSubstring = next.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = sbAppend.append(strSubstring).toString();
            } else {
                string = next;
            }
            jSONObject.put(string, uppercaseKeys$lambda$143$lambda$142$convert(this, o.get(next)));
        }
        return jSONObject;
    }

    private static final Object uppercaseKeys$lambda$143$lambda$142$convert(FontWorkspace fontWorkspace, Object obj) {
        if (obj instanceof JSONObject) {
            return fontWorkspace.uppercaseKeys((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = (JSONArray) obj;
        int length = jSONArray2.length();
        for (int i = 0; i < length; i++) {
            jSONArray.put(uppercaseKeys$lambda$143$lambda$142$convert(fontWorkspace, jSONArray2.get(i)));
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveComponents(String fontId, JSONObject snapshot) throws Exception {
        JSONObject jSONObject;
        AtomicFile atomicFile = new AtomicFile(new File(this.context.getFilesDir(), "font-manager/components.json"));
        if (atomicFile.getBaseFile().exists()) {
            FileInputStream fileInputStreamOpenRead = atomicFile.openRead();
            Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead, "openRead(...)");
            Reader inputStreamReader = new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                jSONObject = new JSONObject(text);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put(fontId, snapshot);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }

    public final void openComponents() {
        GlyphProject glyphProjectConfirmed;
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (glyphProjectConfirmed = confirmed()) == null) {
            return;
        }
        setComponentMode(true);
        run$default(this, "准备笔划部件录入…", null, new C20411(glyphProjectConfirmed, null), 2, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$openComponents$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$openComponents$1", m455f = "FontWorkspace.kt", m456i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, m457l = {737, 742, 750}, m458m = "invokeSuspend", m459n = {"file", "file", "old", "snapshot", "api", "file", "old", "snapshot", "api", "response", "token", "configured", "base"}, m460s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class C20411 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f272$p;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20411(GlyphProject glyphProject, Continuation<? super C20411> continuation) {
            super(1, continuation);
            this.f272$p = glyphProject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FontWorkspace.this.new C20411(this.f272$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20411) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x019a  */
        /* JADX WARN: Code duplicated, block: B:33:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:35:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:37:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:38:0x0205  */
        /* JADX WARN: Code duplicated, block: B:65:0x0365  */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x034e, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.fonts.FontWorkspace.C20411.AnonymousClass5(r25.this$0, r25.f272$p, r11, null), r25) == r1) goto L60;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 918
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.C20411.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$openComponents$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$openComponents$1$5", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: $p */
            final /* synthetic */ GlyphProject f273$p;
            final /* synthetic */ JSONObject $snapshot;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(FontWorkspace fontWorkspace, GlyphProject glyphProject, JSONObject jSONObject, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = fontWorkspace;
                this.f273$p = glyphProject;
                this.$snapshot = jSONObject;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, this.f273$p, this.$snapshot, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                FontWorkspace fontWorkspace = this.this$0;
                String id = this.f273$p.getId();
                JSONObject jSONObject = this.$snapshot;
                Intrinsics.checkNotNull(jSONObject);
                fontWorkspace.saveComponents(id, jSONObject);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, List<PenStroke>> componentInk(JSONObject snapshot) throws JSONException {
        JSONArray jSONArrayOptJSONArray = snapshot.optJSONArray("samples");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10)), 16));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(((IntIterator) it).nextInt());
            String string = jSONObject.getString("itemId");
            GlyphJson glyphJson = GlyphJson.INSTANCE;
            JSONArray jSONArray = jSONObject.getJSONArray("strokes");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
            Pair pairM451to = TuplesKt.m451to(string, glyphJson.decode(jSONArray));
            linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
        }
        if (linkedHashMap.size() != jSONArrayOptJSONArray.length()) {
            throw new IllegalArgumentException("字根项目有重复记录".toString());
        }
        getComposer().validate(linkedHashMap);
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pollComponents(GlyphProject p) {
        FontCloudClient fontCloudClient;
        String captureId = getCaptureId();
        if (captureId == null || (fontCloudClient = this.captureClient) == null) {
            return;
        }
        setCapturePaused(false);
        this.captureJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20431(captureId, p, fontCloudClient, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollComponents$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollComponents$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 1}, m457l = {763, 765}, m458m = "invokeSuspend", m459n = {"$this$launch", "retrying", "$this$launch"}, m460s = {"L$0", "Z$0", "L$0"})
    static final class C20431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ String $id;

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f277$p;
        private /* synthetic */ Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20431(String str, GlyphProject glyphProject, FontCloudClient fontCloudClient, Continuation<? super C20431> continuation) {
            super(2, continuation);
            this.$id = str;
            this.f277$p = glyphProject;
            this.$api = fontCloudClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20431 c20431 = FontWorkspace.this.new C20431(this.$id, this.f277$p, this.$api, continuation);
            c20431.L$0 = obj;
            return c20431;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0026  */
        /* JADX WARN: Code duplicated, block: B:17:0x002c  */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: Exception -> 0x0021, TRY_LEAVE, TryCatch #0 {Exception -> 0x0021, blocks: (B:10:0x001d, B:22:0x0058, B:24:0x0060, B:19:0x003a), top: B:35:0x001d }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0085 -> B:15:0x0026). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            boolean capturePaused;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    capturePaused = this.Z$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Exception e) {
                        if (!(e instanceof CancellationException)) {
                            FontWorkspace.this.setCapturePaused(true);
                            FontWorkspace.this.setError("同步暂停，将自动重试；已有样本保留");
                            this.L$0 = coroutineScope;
                            this.label = 2;
                            if (DelayKt.delay(1800L, this) != coroutine_suspended) {
                                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                                }
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        }
                        throw e;
                    }
                } else if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FontWorkspace.this.setCapturePaused(false);
                if (capturePaused) {
                    FontWorkspace.this.setError(null);
                }
                this.L$0 = coroutineScope;
                this.label = 2;
                if (DelayKt.delay(1800L, this) != coroutine_suspended) {
                    if (!CoroutineScopeKt.isActive(coroutineScope) && Intrinsics.areEqual(FontWorkspace.this.getCaptureId(), this.$id)) {
                        capturePaused = FontWorkspace.this.getCapturePaused();
                        this.L$0 = coroutineScope;
                        this.Z$0 = capturePaused;
                        this.label = 1;
                        if (FontWorkspace.this.syncComponents(this.f277$p, this.$id, this.$api, this) != coroutine_suspended) {
                            FontWorkspace.this.setCapturePaused(false);
                            if (capturePaused) {
                                FontWorkspace.this.setError(null);
                            }
                            this.L$0 = coroutineScope;
                            this.label = 2;
                            if (DelayKt.delay(1800L, this) != coroutine_suspended) {
                                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else {
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x01ef A[Catch: all -> 0x010a, TryCatch #3 {all -> 0x010a, blocks: (B:90:0x0389, B:27:0x00f9, B:43:0x019b, B:45:0x01ac, B:47:0x01be, B:49:0x01ce, B:51:0x01ef, B:53:0x01f9, B:55:0x01ff, B:56:0x0204, B:57:0x0225, B:59:0x022b, B:60:0x023a, B:61:0x0257, B:64:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:80:0x02d4, B:82:0x02de, B:83:0x02ea, B:84:0x02eb, B:85:0x02f6, B:86:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:112:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01f9 A[Catch: all -> 0x010a, TryCatch #3 {all -> 0x010a, blocks: (B:90:0x0389, B:27:0x00f9, B:43:0x019b, B:45:0x01ac, B:47:0x01be, B:49:0x01ce, B:51:0x01ef, B:53:0x01f9, B:55:0x01ff, B:56:0x0204, B:57:0x0225, B:59:0x022b, B:60:0x023a, B:61:0x0257, B:64:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:80:0x02d4, B:82:0x02de, B:83:0x02ea, B:84:0x02eb, B:85:0x02f6, B:86:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:112:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01ff A[Catch: all -> 0x010a, TryCatch #3 {all -> 0x010a, blocks: (B:90:0x0389, B:27:0x00f9, B:43:0x019b, B:45:0x01ac, B:47:0x01be, B:49:0x01ce, B:51:0x01ef, B:53:0x01f9, B:55:0x01ff, B:56:0x0204, B:57:0x0225, B:59:0x022b, B:60:0x023a, B:61:0x0257, B:64:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:80:0x02d4, B:82:0x02de, B:83:0x02ea, B:84:0x02eb, B:85:0x02f6, B:86:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:112:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x022b A[Catch: all -> 0x010a, LOOP:0: B:57:0x0225->B:59:0x022b, LOOP_END, TryCatch #3 {all -> 0x010a, blocks: (B:90:0x0389, B:27:0x00f9, B:43:0x019b, B:45:0x01ac, B:47:0x01be, B:49:0x01ce, B:51:0x01ef, B:53:0x01f9, B:55:0x01ff, B:56:0x0204, B:57:0x0225, B:59:0x022b, B:60:0x023a, B:61:0x0257, B:64:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:80:0x02d4, B:82:0x02de, B:83:0x02ea, B:84:0x02eb, B:85:0x02f6, B:86:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:112:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x025f A[Catch: all -> 0x010a, LOOP:1: B:61:0x0257->B:64:0x025f, LOOP_END, TRY_ENTER, TryCatch #3 {all -> 0x010a, blocks: (B:90:0x0389, B:27:0x00f9, B:43:0x019b, B:45:0x01ac, B:47:0x01be, B:49:0x01ce, B:51:0x01ef, B:53:0x01f9, B:55:0x01ff, B:56:0x0204, B:57:0x0225, B:59:0x022b, B:60:0x023a, B:61:0x0257, B:64:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:80:0x02d4, B:82:0x02de, B:83:0x02ea, B:84:0x02eb, B:85:0x02f6, B:86:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:112:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x027e A[Catch: all -> 0x010a, TryCatch #3 {all -> 0x010a, blocks: (B:90:0x0389, B:27:0x00f9, B:43:0x019b, B:45:0x01ac, B:47:0x01be, B:49:0x01ce, B:51:0x01ef, B:53:0x01f9, B:55:0x01ff, B:56:0x0204, B:57:0x0225, B:59:0x022b, B:60:0x023a, B:61:0x0257, B:64:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:80:0x02d4, B:82:0x02de, B:83:0x02ea, B:84:0x02eb, B:85:0x02f6, B:86:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:112:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0293 A[Catch: all -> 0x010a, TryCatch #3 {all -> 0x010a, blocks: (B:90:0x0389, B:27:0x00f9, B:43:0x019b, B:45:0x01ac, B:47:0x01be, B:49:0x01ce, B:51:0x01ef, B:53:0x01f9, B:55:0x01ff, B:56:0x0204, B:57:0x0225, B:59:0x022b, B:60:0x023a, B:61:0x0257, B:64:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:80:0x02d4, B:82:0x02de, B:83:0x02ea, B:84:0x02eb, B:85:0x02f6, B:86:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:112:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0379  */
    /* JADX WARN: Code duplicated, block: B:89:0x037b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0415  */
    /* JADX WARN: Code duplicated, block: B:97:0x0452 A[Catch: all -> 0x010a, TRY_ENTER, TryCatch #3 {all -> 0x010a, blocks: (B:90:0x0389, B:27:0x00f9, B:43:0x019b, B:45:0x01ac, B:47:0x01be, B:49:0x01ce, B:51:0x01ef, B:53:0x01f9, B:55:0x01ff, B:56:0x0204, B:57:0x0225, B:59:0x022b, B:60:0x023a, B:61:0x0257, B:64:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:80:0x02d4, B:82:0x02de, B:83:0x02ea, B:84:0x02eb, B:85:0x02f6, B:86:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:112:0x00f9 }] */
    public final Object syncComponents(GlyphProject glyphProject, String str, FontCloudClient fontCloudClient, Continuation<? super Unit> continuation) throws Throwable {
        C20601 c20601;
        GlyphProject glyphProject2;
        String str2;
        FontCloudClient fontCloudClient2;
        Mutex mutex;
        int i;
        Mutex mutex2;
        FontCloudClient fontCloudClient3;
        int i2;
        int i3;
        Object obj;
        long j;
        Mutex mutex3;
        JSONObject jSONObject;
        GlyphProject glyphProject3;
        int i4;
        JSONObject jSONObject2;
        String[] strArr;
        long j2;
        long j3;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject3;
        ArrayList arrayList;
        Iterator<Integer> it;
        LinkedHashMap linkedHashMap;
        JSONArray jSONArray;
        Map mutableMap;
        JSONArray jSONArrayOptJSONArray2;
        LinkedHashSet linkedHashSet;
        int length;
        JSONObject jSONObject4;
        int i5;
        JSONArray jSONArray2;
        JSONObject jSONObjectPut;
        Map<String, List<PenStroke>> mapComponentInk;
        int i6;
        Object objWithContext;
        Object obj2;
        String str3;
        Map map;
        Set set;
        int i7;
        FontCloudClient fontCloudClient4;
        long j4;
        JSONArray jSONArray3;
        long j5;
        JSONArray jSONArray4;
        long j6;
        String str4;
        CoroutineDispatcher io;
        FontWorkspace$syncComponents$2$5 fontWorkspace$syncComponents$2$5;
        GlyphProject glyphProject4;
        String str5;
        if (continuation instanceof C20601) {
            c20601 = (C20601) continuation;
            if ((c20601.label & Integer.MIN_VALUE) != 0) {
                c20601.label -= Integer.MIN_VALUE;
            } else {
                c20601 = new C20601(continuation);
            }
        } else {
            c20601 = new C20601(continuation);
        }
        Object obj3 = c20601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = c20601.label;
        try {
            if (i8 == 0) {
                ResultKt.throwOnFailure(obj3);
                Mutex mutex4 = this.componentSync;
                glyphProject2 = glyphProject;
                c20601.L$0 = glyphProject2;
                str2 = str;
                c20601.L$1 = str2;
                c20601.L$2 = fontCloudClient;
                c20601.L$3 = mutex4;
                c20601.I$0 = 0;
                c20601.label = 1;
                if (mutex4.lock(null, c20601) != coroutine_suspended) {
                    fontCloudClient2 = fontCloudClient;
                    mutex = mutex4;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i8 != 1) {
                if (i8 == 2) {
                    long j7 = c20601.J$0;
                    int i9 = c20601.I$1;
                    i3 = c20601.I$0;
                    jSONObject = (JSONObject) c20601.L$4;
                    mutex3 = (Mutex) c20601.L$3;
                    fontCloudClient3 = (FontCloudClient) c20601.L$2;
                    String str6 = (String) c20601.L$1;
                    glyphProject3 = (GlyphProject) c20601.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        i2 = 0;
                        i4 = i9;
                        str2 = str6;
                        obj = obj3;
                        j = j7;
                        jSONObject2 = (JSONObject) obj;
                        syncComponents$lambda$155$checkIdentity(this, str2, glyphProject3);
                        if (Intrinsics.areEqual(jSONObject2.getString("projectId"), str2) && Intrinsics.areEqual(jSONObject2.getString("profileName"), glyphProject3.getName()) && Intrinsics.areEqual(jSONObject2.optString("author"), glyphProject3.getAuthor())) {
                            strArr = new String[2];
                            strArr[i2] = "component-core-v1";
                            strArr[1] = getComposer().getVersion();
                            if (CollectionsKt.listOf((Object[]) strArr).contains(jSONObject2.getString("catalogVersion"))) {
                                j2 = j;
                                j3 = jSONObject2.getLong("revision");
                                if (j3 >= j2) {
                                    throw new IllegalArgumentException("字根项目版本倒退".toString());
                                }
                                jSONArrayOptJSONArray = jSONObject.optJSONArray("samples");
                                if (jSONArrayOptJSONArray == null) {
                                    jSONArrayOptJSONArray = new JSONArray();
                                }
                                jSONObject3 = jSONObject;
                                IntRange intRangeUntil = RangesKt.until(i2, jSONArrayOptJSONArray.length());
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                                it = intRangeUntil.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(jSONArrayOptJSONArray.getJSONObject(((IntIterator) it).nextInt()));
                                }
                                ArrayList arrayList2 = arrayList;
                                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
                                for (Object obj4 : arrayList2) {
                                    linkedHashMap.put(((JSONObject) obj4).getString("itemId"), obj4);
                                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                }
                                jSONArray = jSONArrayOptJSONArray;
                                mutableMap = MapsKt.toMutableMap(linkedHashMap);
                                jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("samples");
                                if (jSONArrayOptJSONArray2 == null) {
                                    jSONArrayOptJSONArray2 = new JSONArray();
                                }
                                linkedHashSet = new LinkedHashSet();
                                length = jSONArrayOptJSONArray2.length();
                                jSONObject4 = jSONObject2;
                                i5 = 0;
                                while (i5 < length) {
                                    int i10 = length;
                                    JSONObject jSONObject5 = jSONArrayOptJSONArray2.getJSONObject(i5);
                                    j6 = jSONObject5.getLong("revision");
                                    if (1 <= j6 || j6 > j3) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    int i11 = i5;
                                    UUID.fromString(jSONObject5.getString("submissionId"));
                                    String string = jSONObject5.getString("itemId");
                                    Intrinsics.checkNotNull(string);
                                    if (!linkedHashSet.add(string)) {
                                        throw new IllegalArgumentException("字根返回重复记录".toString());
                                    }
                                    JSONArray jSONArray5 = jSONArrayOptJSONArray2;
                                    JSONObject jSONObject6 = (JSONObject) mutableMap.get(string);
                                    if (jSONObject6 == null || j6 >= jSONObject6.optLong("revision")) {
                                        mutableMap.put(string, jSONObject5);
                                    }
                                    i5 = i11 + 1;
                                    length = i10;
                                    jSONArrayOptJSONArray2 = jSONArray5;
                                }
                                jSONArray2 = jSONArrayOptJSONArray2;
                                jSONObjectPut = new JSONObject(jSONObject4.toString()).put("samples", new JSONArray((Collection) CollectionsKt.toList(mutableMap.values())));
                                Intrinsics.checkNotNull(jSONObjectPut);
                                mapComponentInk = componentInk(jSONObjectPut);
                                CoroutineDispatcher io2 = Dispatchers.getIO();
                                FontWorkspace$syncComponents$2$4 fontWorkspace$syncComponents$2$4 = new FontWorkspace$syncComponents$2$4(this, glyphProject3, jSONObjectPut, null);
                                c20601.L$0 = glyphProject3;
                                c20601.L$1 = str2;
                                c20601.L$2 = fontCloudClient3;
                                c20601.L$3 = mutex3;
                                c20601.L$4 = SpillingKt.nullOutSpilledVariable(jSONObject3);
                                c20601.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject4);
                                c20601.L$6 = SpillingKt.nullOutSpilledVariable(jSONArray);
                                c20601.L$7 = SpillingKt.nullOutSpilledVariable(mutableMap);
                                c20601.L$8 = SpillingKt.nullOutSpilledVariable(jSONArray2);
                                c20601.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashSet);
                                c20601.L$10 = jSONObjectPut;
                                c20601.L$11 = mapComponentInk;
                                c20601.I$0 = i3;
                                c20601.I$1 = i4;
                                i6 = i4;
                                c20601.J$0 = j2;
                                c20601.J$1 = j3;
                                c20601.label = 3;
                                objWithContext = BuildersKt.withContext(io2, fontWorkspace$syncComponents$2$4, c20601);
                                obj2 = coroutine_suspended;
                                if (objWithContext == obj2) {
                                    return obj2;
                                }
                                str3 = str2;
                                map = mutableMap;
                                set = linkedHashSet;
                                i7 = i3;
                                fontCloudClient4 = fontCloudClient3;
                                j4 = j3;
                                jSONArray3 = jSONArray2;
                                j5 = j2;
                                jSONArray4 = jSONArray;
                                syncComponents$lambda$155$checkIdentity(this, str3, glyphProject3);
                                this.componentSnapshot = jSONObjectPut;
                                setComponentSamples(mapComponentInk);
                                str4 = str3;
                                setCaptureCount(getCaptureTotal() - getComposer().missingRequired(mapComponentInk).size());
                                io = Dispatchers.getIO();
                                Map map2 = map;
                                fontWorkspace$syncComponents$2$5 = new FontWorkspace$syncComponents$2$5(fontCloudClient4, str4, j4, null);
                                c20601.L$0 = glyphProject3;
                                c20601.L$1 = str4;
                                c20601.L$2 = SpillingKt.nullOutSpilledVariable(fontCloudClient4);
                                c20601.L$3 = mutex3;
                                c20601.L$4 = SpillingKt.nullOutSpilledVariable(jSONObject3);
                                c20601.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject4);
                                c20601.L$6 = SpillingKt.nullOutSpilledVariable(jSONArray4);
                                c20601.L$7 = SpillingKt.nullOutSpilledVariable(map2);
                                c20601.L$8 = SpillingKt.nullOutSpilledVariable(jSONArray3);
                                c20601.L$9 = SpillingKt.nullOutSpilledVariable(set);
                                c20601.L$10 = SpillingKt.nullOutSpilledVariable(jSONObjectPut);
                                c20601.L$11 = SpillingKt.nullOutSpilledVariable(mapComponentInk);
                                c20601.I$0 = i7;
                                c20601.I$1 = i6;
                                c20601.J$0 = j5;
                                c20601.J$1 = j4;
                                c20601.label = 4;
                                if (BuildersKt.withContext(io, fontWorkspace$syncComponents$2$5, c20601) == obj2) {
                                    return obj2;
                                }
                                glyphProject4 = glyphProject3;
                                mutex2 = mutex3;
                                str5 = str4;
                                syncComponents$lambda$155$checkIdentity(this, str5, glyphProject4);
                                setStatus("已录入 " + getCaptureCount() + " / " + getCaptureTotal() + " 项");
                                Unit unit = Unit.INSTANCE;
                                mutex2.unlock(null);
                                return unit;
                            }
                        }
                        throw new IllegalArgumentException("返回的字根项目不匹配".toString());
                    } catch (Throwable th) {
                        th = th;
                        mutex2 = mutex3;
                    }
                } else if (i8 == 3) {
                    long j8 = c20601.J$1;
                    j5 = c20601.J$0;
                    int i12 = c20601.I$1;
                    i7 = c20601.I$0;
                    mapComponentInk = (Map) c20601.L$11;
                    jSONObjectPut = (JSONObject) c20601.L$10;
                    Set set2 = (Set) c20601.L$9;
                    jSONArray3 = (JSONArray) c20601.L$8;
                    map = (Map) c20601.L$7;
                    jSONArray4 = (JSONArray) c20601.L$6;
                    JSONObject jSONObject7 = (JSONObject) c20601.L$5;
                    JSONObject jSONObject8 = (JSONObject) c20601.L$4;
                    Mutex mutex5 = (Mutex) c20601.L$3;
                    FontCloudClient fontCloudClient5 = (FontCloudClient) c20601.L$2;
                    String str7 = (String) c20601.L$1;
                    GlyphProject glyphProject5 = (GlyphProject) c20601.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        jSONObject3 = jSONObject8;
                        j4 = j8;
                        fontCloudClient4 = fontCloudClient5;
                        glyphProject3 = glyphProject5;
                        i6 = i12;
                        obj2 = coroutine_suspended;
                        set = set2;
                        str3 = str7;
                        jSONObject4 = jSONObject7;
                        mutex3 = mutex5;
                        syncComponents$lambda$155$checkIdentity(this, str3, glyphProject3);
                        this.componentSnapshot = jSONObjectPut;
                        setComponentSamples(mapComponentInk);
                        str4 = str3;
                        setCaptureCount(getCaptureTotal() - getComposer().missingRequired(mapComponentInk).size());
                        io = Dispatchers.getIO();
                        Map map3 = map;
                        fontWorkspace$syncComponents$2$5 = new FontWorkspace$syncComponents$2$5(fontCloudClient4, str4, j4, null);
                        c20601.L$0 = glyphProject3;
                        c20601.L$1 = str4;
                        c20601.L$2 = SpillingKt.nullOutSpilledVariable(fontCloudClient4);
                        c20601.L$3 = mutex3;
                        c20601.L$4 = SpillingKt.nullOutSpilledVariable(jSONObject3);
                        c20601.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject4);
                        c20601.L$6 = SpillingKt.nullOutSpilledVariable(jSONArray4);
                        c20601.L$7 = SpillingKt.nullOutSpilledVariable(map3);
                        c20601.L$8 = SpillingKt.nullOutSpilledVariable(jSONArray3);
                        c20601.L$9 = SpillingKt.nullOutSpilledVariable(set);
                        c20601.L$10 = SpillingKt.nullOutSpilledVariable(jSONObjectPut);
                        c20601.L$11 = SpillingKt.nullOutSpilledVariable(mapComponentInk);
                        c20601.I$0 = i7;
                        c20601.I$1 = i6;
                        c20601.J$0 = j5;
                        c20601.J$1 = j4;
                        c20601.label = 4;
                        if (BuildersKt.withContext(io, fontWorkspace$syncComponents$2$5, c20601) == obj2) {
                            return obj2;
                        }
                        glyphProject4 = glyphProject3;
                        mutex2 = mutex3;
                        str5 = str4;
                        syncComponents$lambda$155$checkIdentity(this, str5, glyphProject4);
                        setStatus("已录入 " + getCaptureCount() + " / " + getCaptureTotal() + " 项");
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return unit2;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2 = mutex5;
                    }
                } else {
                    if (i8 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j9 = c20601.J$1;
                    long j10 = c20601.J$0;
                    int i13 = c20601.I$1;
                    int i14 = c20601.I$0;
                    mutex2 = (Mutex) c20601.L$3;
                    str5 = (String) c20601.L$1;
                    glyphProject4 = (GlyphProject) c20601.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        syncComponents$lambda$155$checkIdentity(this, str5, glyphProject4);
                        setStatus("已录入 " + getCaptureCount() + " / " + getCaptureTotal() + " 项");
                        Unit unit3 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return unit3;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                mutex2.unlock(null);
                throw th;
            }
            i = c20601.I$0;
            Mutex mutex6 = (Mutex) c20601.L$3;
            FontCloudClient fontCloudClient6 = (FontCloudClient) c20601.L$2;
            String str8 = (String) c20601.L$1;
            GlyphProject glyphProject6 = (GlyphProject) c20601.L$0;
            ResultKt.throwOnFailure(obj3);
            fontCloudClient2 = fontCloudClient6;
            str2 = str8;
            mutex = mutex6;
            glyphProject2 = glyphProject6;
            syncComponents$lambda$155$checkIdentity(this, str2, glyphProject2);
            JSONObject jSONObject9 = this.componentSnapshot;
            if (jSONObject9 == null) {
                throw new IllegalStateException("字根项目尚未读取".toString());
            }
            long jOptLong = jSONObject9.optLong("revision");
            CoroutineDispatcher io3 = Dispatchers.getIO();
            fontCloudClient3 = fontCloudClient2;
            FontWorkspace$syncComponents$2$result$1 fontWorkspace$syncComponents$2$result$1 = new FontWorkspace$syncComponents$2$result$1(fontCloudClient2, str2, jOptLong, null);
            c20601.L$0 = glyphProject2;
            c20601.L$1 = str2;
            c20601.L$2 = fontCloudClient3;
            c20601.L$3 = mutex;
            c20601.L$4 = jSONObject9;
            c20601.I$0 = i;
            c20601.I$1 = 0;
            c20601.J$0 = jOptLong;
            i2 = 0;
            c20601.label = 2;
            Object objWithContext2 = BuildersKt.withContext(io3, fontWorkspace$syncComponents$2$result$1, c20601);
            if (objWithContext2 != coroutine_suspended) {
                i3 = i;
                obj = objWithContext2;
                j = jOptLong;
                mutex3 = mutex;
                jSONObject = jSONObject9;
                glyphProject3 = glyphProject2;
                i4 = 0;
                jSONObject2 = (JSONObject) obj;
                syncComponents$lambda$155$checkIdentity(this, str2, glyphProject3);
                if (Intrinsics.areEqual(jSONObject2.getString("projectId"), str2)) {
                    strArr = new String[2];
                    strArr[i2] = "component-core-v1";
                    strArr[1] = getComposer().getVersion();
                    if (CollectionsKt.listOf((Object[]) strArr).contains(jSONObject2.getString("catalogVersion"))) {
                        j2 = j;
                        j3 = jSONObject2.getLong("revision");
                        if (j3 >= j2) {
                            throw new IllegalArgumentException("字根项目版本倒退".toString());
                        }
                        jSONArrayOptJSONArray = jSONObject.optJSONArray("samples");
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = new JSONArray();
                        }
                        jSONObject3 = jSONObject;
                        IntRange intRangeUntil2 = RangesKt.until(i2, jSONArrayOptJSONArray.length());
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                        it = intRangeUntil2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(jSONArrayOptJSONArray.getJSONObject(((IntIterator) it).nextInt()));
                        }
                        ArrayList arrayList3 = arrayList;
                        linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
                        while (r7.hasNext()) {
                            linkedHashMap.put(((JSONObject) obj4).getString("itemId"), obj4);
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                        }
                        jSONArray = jSONArrayOptJSONArray;
                        mutableMap = MapsKt.toMutableMap(linkedHashMap);
                        jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("samples");
                        if (jSONArrayOptJSONArray2 == null) {
                            jSONArrayOptJSONArray2 = new JSONArray();
                        }
                        linkedHashSet = new LinkedHashSet();
                        length = jSONArrayOptJSONArray2.length();
                        jSONObject4 = jSONObject2;
                        i5 = 0;
                        while (i5 < length) {
                            int i15 = length;
                            JSONObject jSONObject10 = jSONArrayOptJSONArray2.getJSONObject(i5);
                            j6 = jSONObject10.getLong("revision");
                            if (1 <= j6) {
                            }
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        jSONArray2 = jSONArrayOptJSONArray2;
                        jSONObjectPut = new JSONObject(jSONObject4.toString()).put("samples", new JSONArray((Collection) CollectionsKt.toList(mutableMap.values())));
                        Intrinsics.checkNotNull(jSONObjectPut);
                        mapComponentInk = componentInk(jSONObjectPut);
                        CoroutineDispatcher io4 = Dispatchers.getIO();
                        FontWorkspace$syncComponents$2$4 fontWorkspace$syncComponents$2$6 = new FontWorkspace$syncComponents$2$4(this, glyphProject3, jSONObjectPut, null);
                        c20601.L$0 = glyphProject3;
                        c20601.L$1 = str2;
                        c20601.L$2 = fontCloudClient3;
                        c20601.L$3 = mutex3;
                        c20601.L$4 = SpillingKt.nullOutSpilledVariable(jSONObject3);
                        c20601.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject4);
                        c20601.L$6 = SpillingKt.nullOutSpilledVariable(jSONArray);
                        c20601.L$7 = SpillingKt.nullOutSpilledVariable(mutableMap);
                        c20601.L$8 = SpillingKt.nullOutSpilledVariable(jSONArray2);
                        c20601.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashSet);
                        c20601.L$10 = jSONObjectPut;
                        c20601.L$11 = mapComponentInk;
                        c20601.I$0 = i3;
                        c20601.I$1 = i4;
                        i6 = i4;
                        c20601.J$0 = j2;
                        c20601.J$1 = j3;
                        c20601.label = 3;
                        objWithContext = BuildersKt.withContext(io4, fontWorkspace$syncComponents$2$6, c20601);
                        obj2 = coroutine_suspended;
                        if (objWithContext == obj2) {
                            return obj2;
                        }
                        str3 = str2;
                        map = mutableMap;
                        set = linkedHashSet;
                        i7 = i3;
                        fontCloudClient4 = fontCloudClient3;
                        j4 = j3;
                        jSONArray3 = jSONArray2;
                        j5 = j2;
                        jSONArray4 = jSONArray;
                        syncComponents$lambda$155$checkIdentity(this, str3, glyphProject3);
                        this.componentSnapshot = jSONObjectPut;
                        setComponentSamples(mapComponentInk);
                        str4 = str3;
                        setCaptureCount(getCaptureTotal() - getComposer().missingRequired(mapComponentInk).size());
                        io = Dispatchers.getIO();
                        Map map4 = map;
                        fontWorkspace$syncComponents$2$5 = new FontWorkspace$syncComponents$2$5(fontCloudClient4, str4, j4, null);
                        c20601.L$0 = glyphProject3;
                        c20601.L$1 = str4;
                        c20601.L$2 = SpillingKt.nullOutSpilledVariable(fontCloudClient4);
                        c20601.L$3 = mutex3;
                        c20601.L$4 = SpillingKt.nullOutSpilledVariable(jSONObject3);
                        c20601.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject4);
                        c20601.L$6 = SpillingKt.nullOutSpilledVariable(jSONArray4);
                        c20601.L$7 = SpillingKt.nullOutSpilledVariable(map4);
                        c20601.L$8 = SpillingKt.nullOutSpilledVariable(jSONArray3);
                        c20601.L$9 = SpillingKt.nullOutSpilledVariable(set);
                        c20601.L$10 = SpillingKt.nullOutSpilledVariable(jSONObjectPut);
                        c20601.L$11 = SpillingKt.nullOutSpilledVariable(mapComponentInk);
                        c20601.I$0 = i7;
                        c20601.I$1 = i6;
                        c20601.J$0 = j5;
                        c20601.J$1 = j4;
                        c20601.label = 4;
                        if (BuildersKt.withContext(io, fontWorkspace$syncComponents$2$5, c20601) == obj2) {
                            return obj2;
                        }
                        glyphProject4 = glyphProject3;
                        mutex2 = mutex3;
                        str5 = str4;
                        syncComponents$lambda$155$checkIdentity(this, str5, glyphProject4);
                        setStatus("已录入 " + getCaptureCount() + " / " + getCaptureTotal() + " 项");
                        Unit unit4 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return unit4;
                    }
                }
                throw new IllegalArgumentException("返回的字根项目不匹配".toString());
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th = th4;
            mutex2 = mutex;
        }
    }

    private static final void syncComponents$lambda$155$checkIdentity(FontWorkspace fontWorkspace, String str, GlyphProject glyphProject) {
        GlyphProject glyphProjectProject;
        if (!Intrinsics.areEqual(fontWorkspace.getCaptureId(), str) || !fontWorkspace.captureComponent || !fontWorkspace.editable.invoke().booleanValue() || !Intrinsics.areEqual(fontWorkspace.serverUrl.invoke(), fontWorkspace.componentServer) || !fontWorkspace.getIdentityConfirmed() || (glyphProjectProject = fontWorkspace.project(false)) == null || !Intrinsics.areEqual(glyphProjectProject.getId(), glyphProject.getId()) || !Intrinsics.areEqual(glyphProjectProject.getName(), glyphProject.getName()) || !Intrinsics.areEqual(glyphProjectProject.getAuthor(), glyphProject.getAuthor())) {
            throw new IllegalStateException("字体或账号状态已变化，请重新打开笔划生成".toString());
        }
    }

    public static /* synthetic */ void finishComponents$app$default(FontWorkspace fontWorkspace, Integer num, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        fontWorkspace.finishComponents$app(num, z, function0);
    }

    public final void finishComponents$app(Integer styleCount, boolean closeMode, Function0<Unit> onFinished) {
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        if (getBusy() || getGenerating()) {
            return;
        }
        GlyphProject glyphProject = this.captureProject;
        String captureId = getCaptureId();
        FontCloudClient fontCloudClient = this.captureClient;
        if (this.captureComponent && glyphProject != null && captureId != null && fontCloudClient != null) {
            setBusy(true);
            setError(null);
            setStatus("正在同步最新字根…");
            this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$finishComponents$1(this, glyphProject, captureId, fontCloudClient, styleCount, closeMode, onFinished, null), 3, null);
            return;
        }
        if (styleCount == null) {
            if (closeMode) {
                setComponentMode(false);
            }
            onFinished.invoke();
        } else {
            generateStyles(styleCount.intValue(), AiCaptureMethod.Components);
            if (getGenerating()) {
                onFinished.invoke();
            }
        }
    }

    public final void leaveComponents() {
        if (this.captureComponent && getCapturing()) {
            cancelCapture();
        }
        setComponentMode(false);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0094 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:25:0x0078, B:27:0x0081, B:35:0x0090, B:37:0x0094, B:39:0x0098, B:45:0x00a5), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0098 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:25:0x0078, B:27:0x0081, B:35:0x0090, B:37:0x0094, B:39:0x0098, B:45:0x00a5), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5 A[Catch: all -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:25:0x0078, B:27:0x0081, B:35:0x0090, B:37:0x0094, B:39:0x0098, B:45:0x00a5), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object refreshEntitlement(Continuation<? super Unit> continuation) throws Throwable {
        C20501 c20501;
        int i;
        Exception e;
        if (continuation instanceof C20501) {
            c20501 = (C20501) continuation;
            if ((c20501.label & Integer.MIN_VALUE) != 0) {
                c20501.label -= Integer.MIN_VALUE;
            } else {
                c20501 = new C20501(continuation);
            }
        } else {
            c20501 = new C20501(continuation);
        }
        Object obj = c20501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c20501.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                int i3 = this.entitlementRevision + 1;
                this.entitlementRevision = i3;
                setEntitlement(null);
                setEntitlementLoading(true);
                setEntitlementError(false);
                try {
                    FontCloudClient fontCloudClientInvoke = this.cloud.invoke();
                    CoroutineDispatcher io = Dispatchers.getIO();
                    FontWorkspace$refreshEntitlement$result$1 fontWorkspace$refreshEntitlement$result$1 = new FontWorkspace$refreshEntitlement$result$1(fontCloudClientInvoke, null);
                    c20501.L$0 = SpillingKt.nullOutSpilledVariable(fontCloudClientInvoke);
                    c20501.I$0 = i3;
                    c20501.label = 1;
                    Object objWithContext = BuildersKt.withContext(io, fontWorkspace$refreshEntitlement$result$1, c20501);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = i3;
                    obj = objWithContext;
                } catch (Exception e2) {
                    i = i3;
                    e = e2;
                    if (!(e instanceof CancellationException)) {
                        throw e;
                    }
                    if (i == this.entitlementRevision) {
                        setEntitlementError(true);
                    }
                    if (i == this.entitlementRevision) {
                        setEntitlementLoading(false);
                    }
                } catch (Throwable th) {
                    coroutine_suspended = i3;
                    th = th;
                    if (coroutine_suspended == this.entitlementRevision) {
                        setEntitlementLoading(false);
                    }
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c20501.I$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    if (!(e instanceof CancellationException)) {
                        throw e;
                    }
                    if (i == this.entitlementRevision) {
                        setEntitlementError(true);
                    }
                    if (i == this.entitlementRevision) {
                        setEntitlementLoading(false);
                    }
                }
            }
            JSONObject jSONObject = (JSONObject) obj;
            FontCloudClientKt.aiFontGenerationsRemaining(jSONObject);
            if (i == this.entitlementRevision) {
                setEntitlement(jSONObject);
            }
            if (i == this.entitlementRevision) {
                setEntitlementLoading(false);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateEntitlement(JSONObject value) {
        this.entitlementRevision++;
        setEntitlement(value);
        setEntitlementLoading(false);
        setEntitlementError(false);
    }

    public final void createOrder(String provider, int quantity) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!this.editable.invoke().booleanValue() || getBusy()) {
            return;
        }
        dismissOrder();
        int i = this.fontPurchaseRevision;
        setFontPurchaseQuantity(RangesKt.coerceIn(quantity, 1, 5));
        run$default(this, "创建额度订单…", null, new C20341(i, this, provider, quantity, null), 2, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$createOrder$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$createOrder$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {828}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20341 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $provider;
        final /* synthetic */ int $quantity;
        final /* synthetic */ int $revision;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20341(int i, FontWorkspace fontWorkspace, String str, int i2, Continuation<? super C20341> continuation) {
            super(1, continuation);
            this.$revision = i;
            this.this$0 = fontWorkspace;
            this.$provider = str;
            this.$quantity = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C20341(this.$revision, this.this$0, this.$provider, this.$quantity, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20341) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$createOrder$1$order$1(this.this$0, this.$provider, this.$quantity, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                JSONObject jSONObject = (JSONObject) obj;
                if (this.$revision != this.this$0.fontPurchaseRevision) {
                    return Unit.INSTANCE;
                }
                this.this$0.setPaymentOrder(jSONObject);
                FontWorkspace fontWorkspace = this.this$0;
                MembershipClient.Companion companion = MembershipClient.INSTANCE;
                String string = jSONObject.getString("paymentQrContent");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (companion.isAlipayCashier(string)) {
                    str = "付款后请返回此页查询结果";
                } else {
                    str = "请使用" + (Intrinsics.areEqual(this.$provider, ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE) ? "微信" : "支付宝") + "扫码支付";
                }
                fontWorkspace.setStatus(str);
                return Unit.INSTANCE;
            } catch (Exception e) {
                if ((e instanceof CancellationException) || this.$revision == this.this$0.fontPurchaseRevision) {
                    throw e;
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void refreshOrder() {
        JSONObject paymentOrder = getPaymentOrder();
        if (paymentOrder == null || getBusy()) {
            return;
        }
        run$default(this, "查询订单…", null, new C20511(this.fontPurchaseRevision, paymentOrder, null), 2, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$refreshOrder$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$refreshOrder$1", m455f = "FontWorkspace.kt", m456i = {0, 1, 1, 1}, m457l = {842, 846}, m458m = "invokeSuspend", m459n = {"api", "api", "result", "paid"}, m460s = {"L$0", "L$0", "L$1", "I$0"})
    static final class C20511 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $order;
        final /* synthetic */ int $revision;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20511(int i, JSONObject jSONObject, Continuation<? super C20511> continuation) {
            super(1, continuation);
            this.$revision = i;
            this.$order = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FontWorkspace.this.new C20511(this.$revision, this.$order, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20511) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00a4, code lost:
        
            if (r9 == r0) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.C20511.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void dismissOrder() {
        this.fontPurchaseRevision++;
        setPaymentOrder(null);
        setStatus(null);
        setError(null);
    }

    public static /* synthetic */ void openFontPurchase$default(FontWorkspace fontWorkspace, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            i = 1;
        }
        fontWorkspace.openFontPurchase(str, i);
    }

    public final void openFontPurchase(String message, int quantity) {
        dismissOrder();
        setFontPurchaseMessage(message);
        setFontPurchaseQuantity(RangesKt.coerceIn(quantity, 1, 5));
        setFontPurchaseOpen(true);
    }

    public final void closeFontPurchase() {
        dismissOrder();
        setFontPurchaseOpen(false);
        setFontPurchaseMessage(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean generationQuotaGranted(JSONObject reservation, int remaining) {
        JSONObject jSONObjectOptJSONObject = reservation.optJSONObject("entitlement");
        if (jSONObjectOptJSONObject != null) {
            updateEntitlement(jSONObjectOptJSONObject);
        }
        if (reservation.optBoolean("granted")) {
            return true;
        }
        String strOptString = reservation.optString("message");
        if (StringsKt.isBlank(strOptString)) {
            strOptString = "造字额度不足，请先购买额度";
        }
        String str = strOptString;
        setError(str);
        setStatus(null);
        if (!reservation.optBoolean("requiresPayment", true)) {
            return false;
        }
        openFontPurchase(str, remaining);
        return false;
    }

    public final void saveCapturedGlyphs$app(String projectId, Map<Character, ? extends List<PenStroke>> additions, boolean formula) {
        Object next;
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        Intrinsics.checkNotNullParameter(additions, "additions");
        Collection<? extends List<PenStroke>> collectionValues = additions.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((List) it.next()).isEmpty()) {
                    throw new IllegalArgumentException("手机返回了空字形，请重新录入".toString());
                }
            }
        }
        Iterator<T> it2 = getProjects().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((GlyphProject) next).getId(), projectId));
        GlyphProject glyphProject = (GlyphProject) next;
        if (glyphProject == null) {
            throw new IllegalStateException("录入字体已删除".toString());
        }
        GlyphProject glyphProjectCopy$default = GlyphProject.copy$default(glyphProject, null, null, false, null, null, null, null, MapsKt.plus(glyphProject.getGlyphs(), additions), null, SetsKt.minus((Set) glyphProject.getGenerated(), (Iterable) additions.keySet()), null, SetsKt.plus((Set) glyphProject.getUnsavedGlyphs(), (Iterable) additions.keySet()), null, null, formula ? glyphProject.getAiInputs() : AiInputSamples.copy$default(glyphProject.getAiInputs(), MapsKt.plus(glyphProject.getAiInputs().getScan(), additions), null, null, null, 14, null), false, 46463, null);
        List<GlyphProject> projects = getProjects();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProject2 : projects) {
            if (Intrinsics.areEqual(glyphProject2.getId(), projectId)) {
                glyphProject2 = glyphProjectCopy$default;
            }
            arrayList.add(glyphProject2);
        }
        change$default(this, arrayList, null, 2, null);
    }

    public static /* synthetic */ void generateStyles$default(FontWorkspace fontWorkspace, int i, AiCaptureMethod aiCaptureMethod, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            aiCaptureMethod = AiCaptureMethod.Scan;
        }
        fontWorkspace.generateStyles(i, aiCaptureMethod);
    }

    public final void generateStyles(int count, AiCaptureMethod method) {
        Map<Character, List<PenStroke>> scan;
        Map<Character, List<PenStroke>> map;
        Intrinsics.checkNotNullParameter(method, "method");
        if (!this.editable.invoke().booleanValue() || getBusy() || getGenerating() || getCapturing() || getHasPendingCommit()) {
            return;
        }
        if (Result.m8702isFailureimpl(this.restoredResults)) {
            fail("生成记录读取失败，请保留本机数据");
            return;
        }
        if (!CollectionsKt.listOf((Object[]) new Integer[]{1, 5}).contains(Integer.valueOf(count))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        GlyphProject glyphProjectConfirmed = confirmed();
        if (glyphProjectConfirmed == null) {
            return;
        }
        boolean z = method == AiCaptureMethod.Components;
        Map<String, ? extends List<PenStroke>> map2 = MapsKt.toMap(getComponentSamples());
        if (method == AiCaptureMethod.Template && getTemplatePending()) {
            fail("请先成功上传5页书写图片");
            return;
        }
        if (method == AiCaptureMethod.Photo && !getArticlePhotos$app().isEmpty() && !this.articleAnalyzed) {
            fail("请先识别并核对文字内容");
            return;
        }
        if (z && !getMissingComponents().isEmpty()) {
            fail("请先录齐160项字根，还缺 " + getMissingComponents().size() + " 项");
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[method.ordinal()];
        if (i == 1) {
            scan = glyphProjectConfirmed.getAiInputs().getScan();
        } else if (i == 2) {
            scan = glyphProjectConfirmed.getAiInputs().getTemplate();
        } else if (i == 3) {
            scan = MapsKt.emptyMap();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            scan = getComposer().whole(map2);
        }
        Map<Character, List<PenStroke>> map3 = scan;
        Map<Character, List<PenStroke>> matchingOnly = method == AiCaptureMethod.Photo ? glyphProjectConfirmed.getMatchingOnly() : map3;
        if (method == AiCaptureMethod.Template) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Character, List<PenStroke>> entry : map3.entrySet()) {
                if (!glyphProjectConfirmed.getAiInputs().getTemplateReview().contains(Character.valueOf(entry.getKey().charValue()))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            map = linkedHashMap;
        } else {
            map = matchingOnly;
        }
        if (matchingOnly.size() < 50) {
            fail("至少需要50字真实手写样本，当前 " + matchingOnly.size() + " 字");
            return;
        }
        String str = this.handwritingSets.get(glyphProjectConfirmed.getEntryType());
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = str2;
        if (StringsKt.isBlank(str3)) {
            fail("请选择字库");
            return;
        }
        if (!z && count == 5) {
            int i2 = 0;
            while (true) {
                if (i2 >= str3.length()) {
                    fail("当前字库已全部录入，请选择更大的字库");
                    return;
                } else if (!map3.containsKey(Character.valueOf(str3.charAt(i2)))) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        Set<String> candidateSelection = getCandidateSelection();
        if (candidateSelection == null) {
            candidateSelection = CollectionsKt.toSet(getCandidateNames());
        }
        List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.toList(candidateSelection), StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        if (!z && listSortedWith.isEmpty()) {
            fail("请选择候选字库");
            return;
        }
        List<GeneratedStyle> generatedStyles = getGeneratedStyles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(generatedStyles, 10));
        Iterator<T> it = generatedStyles.iterator();
        while (it.hasNext()) {
            arrayList.add(((GeneratedStyle) it.next()).getName());
        }
        ArrayList arrayList2 = arrayList;
        List<GlyphProject> projects = getProjects();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : projects) {
            if (!((GlyphProject) obj).getFormula()) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((GlyphProject) it2.next()).getName());
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList5);
        List<FontManager.ImportedFont> listEntries = FontManager.INSTANCE.entries();
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listEntries, 10));
        Iterator<T> it3 = listEntries.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((FontManager.ImportedFont) it3.next()).getFontName());
        }
        List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList6));
        IntRange intRangeUntil = RangesKt.until(0, count);
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it4 = intRangeUntil.iterator();
        while (it4.hasNext()) {
            int iNextInt = ((IntIterator) it4).nextInt();
            ArrayList arrayList8 = arrayList7;
            String strResultName$app$default = AiCaptureMethod.resultName$app$default(method, glyphProjectConfirmed.getName(), iNextInt, 0, 4, null);
            int i3 = 2;
            while (true) {
                List list = mutableList;
                if ((list instanceof Collection) && list.isEmpty()) {
                    break;
                }
                Iterator it5 = list.iterator();
                do {
                    if (!it5.hasNext()) {
                        break;
                    }
                } while (!StringsKt.equals((String) it5.next(), strResultName$app$default, true));
                strResultName$app$default = method.resultName$app(glyphProjectConfirmed.getName(), iNextInt, i3);
                i3++;
            }
            mutableList.add(strResultName$app$default);
            arrayList8.add(strResultName$app$default);
            arrayList7 = arrayList8;
        }
        setGenerationStyleCount(count);
        this.generationVisual.reset();
        setGenerating(true);
        setGenerationCancelling(false);
        setBusy(true);
        setError(null);
        setGenerationProgress(0);
        setStatus("匹配候选字库…");
        this.generationJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20362(str2, z, count, arrayList7, map3, map, listSortedWith, map2, glyphProjectConfirmed, method, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, m457l = {906, 912, 914, 918, 922, 923, 925, 935}, m458m = "invokeSuspend", m459n = {"$this$launch", "task", "scratch", "fonts", "missing", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "index", "$i$a$-repeat-FontWorkspace$generateStyles$2$2", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "result", "name", "file", "index", "$i$a$-repeat-FontWorkspace$generateStyles$2$2", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "name", "file", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "match", "index", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "match", "result", "index", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "match", "result", "name", "file", "index", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "records", "createdAt"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$14", "L$15", "L$16", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "L$12", "L$13", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0"})
    static final class C20362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $chars;
        final /* synthetic */ boolean $component;
        final /* synthetic */ Map<String, List<PenStroke>> $components;
        final /* synthetic */ int $count;
        final /* synthetic */ AiCaptureMethod $method;
        final /* synthetic */ List<String> $names;
        final /* synthetic */ Map<Character, List<PenStroke>> $originals;

        /* JADX INFO: renamed from: $p */
        final /* synthetic */ GlyphProject f270$p;
        final /* synthetic */ Map<Character, List<PenStroke>> $reliable;
        final /* synthetic */ List<String> $resultNames;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20362(String str, boolean z, int i, List<String> list, Map<Character, ? extends List<PenStroke>> map, Map<Character, ? extends List<PenStroke>> map2, List<String> list2, Map<String, ? extends List<PenStroke>> map3, GlyphProject glyphProject, AiCaptureMethod aiCaptureMethod, Continuation<? super C20362> continuation) {
            super(2, continuation);
            this.$chars = str;
            this.$component = z;
            this.$count = i;
            this.$resultNames = list;
            this.$originals = map;
            this.$reliable = map2;
            this.$names = list2;
            this.$components = map3;
            this.f270$p = glyphProject;
            this.$method = aiCaptureMethod;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20362 c20362 = FontWorkspace.this.new C20362(this.$chars, this.$component, this.$count, this.$resultNames, this.$originals, this.$reliable, this.$names, this.$components, this.f270$p, this.$method, continuation);
            c20362.L$0 = obj;
            return c20362;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:105:0x0466  */
        /* JADX WARN: Code duplicated, block: B:111:0x0514  */
        /* JADX WARN: Code duplicated, block: B:112:0x0517  */
        /* JADX WARN: Code duplicated, block: B:115:0x0575  */
        /* JADX WARN: Code duplicated, block: B:116:0x0578 A[Catch: all -> 0x05f0, Exception -> 0x05f2, TryCatch #6 {Exception -> 0x05f2, blocks: (B:113:0x052d, B:117:0x059b, B:116:0x0578), top: B:262:0x052d }] */
        /* JADX WARN: Code duplicated, block: B:290:0x03f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:307:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 7, insn: 0x029e: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:59:0x029e */
        /* JADX WARN: Type inference failed for: r25v4 */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v16 */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r2v26, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v27 */
        /* JADX WARN: Type inference failed for: r2v40 */
        /* JADX WARN: Type inference failed for: r2v41 */
        /* JADX WARN: Type inference failed for: r2v44 */
        /* JADX WARN: Type inference failed for: r2v47 */
        /* JADX WARN: Type inference failed for: r2v48 */
        /* JADX WARN: Type inference failed for: r2v51, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v73 */
        /* JADX WARN: Type inference failed for: r2v74 */
        /* JADX WARN: Type inference failed for: r2v75 */
        /* JADX WARN: Type inference failed for: r2v76 */
        /* JADX WARN: Type inference failed for: r2v77 */
        /* JADX WARN: Type inference failed for: r2v78 */
        /* JADX WARN: Type inference failed for: r2v79 */
        /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v22 */
        /* JADX WARN: Type inference failed for: r8v25 */
        /* JADX WARN: Type inference failed for: r8v50 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0517 -> B:262:0x052d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:174:0x0855 -> B:258:0x0863). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:183:0x08bc -> B:252:0x06e1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r51) {
            /*
                Method dump skipped, instruction units count: 2844
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.C20362.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final Unit invokeSuspend$lambda$3$lambda$2(CoroutineContext coroutineContext, FontWorkspace fontWorkspace, int i, int i2) {
            JobKt.ensureActive(coroutineContext);
            fontWorkspace.setGenerationProgress(i2 == 0 ? 0 : (i * 30) / i2);
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$9$lambda$7$lambda$6(CoroutineContext coroutineContext, FontWorkspace fontWorkspace, int i, int i2, int i3, int i4) {
            JobKt.ensureActive(coroutineContext);
            fontWorkspace.setGenerationProgress(((i * 90) / i2) + (((i3 * 90) / i2) / Math.max(1, i4)));
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$9$lambda$8(File file, String str, GlyphProject glyphProject, ComponentComposer.Result result) {
            FilesKt.writeBytes(file, GfontWriter.encode$default(GfontWriter.INSTANCE, str, glyphProject.getAuthor(), result.getGlyphs(), null, 8, null));
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$10(File file, String str, GlyphProject glyphProject, Map map) {
            FilesKt.writeBytes(file, GfontWriter.encode$default(GfontWriter.INSTANCE, str, glyphProject.getAuthor(), map, null, 8, null));
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$12$lambda$11(CoroutineContext coroutineContext, FontWorkspace fontWorkspace, int i, int i2, int i3, int i4) {
            JobKt.ensureActive(coroutineContext);
            fontWorkspace.setGenerationProgress(((i * 60) / i2) + 30 + (i4 == 0 ? 0 : ((i3 * 60) / i2) / i4));
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$14(File file, String str, GlyphProject glyphProject, HandwritingStyle.Result result) {
            FilesKt.writeBytes(file, GfontWriter.encode$default(GfontWriter.INSTANCE, str, glyphProject.getAuthor(), result.getGlyphs(), null, 8, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2$7", m455f = "FontWorkspace.kt", m456i = {}, m457l = {936}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AiCaptureMethod $method;

            /* JADX INFO: renamed from: $p */
            final /* synthetic */ GlyphProject f271$p;
            final /* synthetic */ List<GeneratedStyle> $records;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(FontWorkspace fontWorkspace, List<GeneratedStyle> list, GlyphProject glyphProject, AiCaptureMethod aiCaptureMethod, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.this$0 = fontWorkspace;
                this.$records = list;
                this.f271$p = glyphProject;
                this.$method = aiCaptureMethod;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.this$0, this.$records, this.f271$p, this.$method, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$generateStyles$2$7$next$1(this.this$0, this.$records, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.closeStylePreview();
                this.this$0.setGeneratedStyles((List) obj);
                this.this$0.setSelectedStyles(CollectionsKt.toSet(CollectionsKt.getIndices(this.$records)));
                FontWorkspace fontWorkspace = this.this$0;
                String id = this.f271$p.getId();
                AiCaptureMethod aiCaptureMethod = this.$method;
                List<GeneratedStyle> list = this.$records;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GeneratedStyle) it.next()).getId());
                }
                fontWorkspace.setResultsView(new ResultsView(id, aiCaptureMethod, CollectionsKt.toSet(arrayList)));
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$retryCommit$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$retryCommit$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {948}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20531 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20531(Function1<? super Continuation<? super Unit>, ? extends Object> function1, FontWorkspace fontWorkspace, Continuation<? super C20531> continuation) {
            super(1, continuation);
            this.$action = function1;
            this.this$0 = fontWorkspace;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C20531(this.$action, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20531) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.$action;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.setStatus("额度已确认");
            return Unit.INSTANCE;
        }
    }

    public final void retryCommit() {
        Function1<? super Continuation<? super Unit>, ? extends Object> function1 = this.pendingCommit;
        if (function1 == null || getBusy()) {
            return;
        }
        run$default(this, "重试额度确认…", null, new C20531(function1, this, null), 2, null);
    }

    public final void cancelGeneration() {
        if (!getGenerating() || getGenerationCancelling()) {
            return;
        }
        setGenerationCancelling(true);
        setStatus("正在取消生成...");
        Job job = this.generationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static /* synthetic */ void openGenerationResults$default(FontWorkspace fontWorkspace, AiCaptureMethod aiCaptureMethod, int i, Object obj) {
        if ((i & 1) != 0) {
            aiCaptureMethod = null;
        }
        fontWorkspace.openGenerationResults(aiCaptureMethod);
    }

    public final void openGenerationResults(AiCaptureMethod method) {
        String selectedProject;
        if (getBusy() || getGenerating() || (selectedProject = getSelectedProject()) == null) {
            return;
        }
        List<AiCaptureMethod> projectGenerationMethods$app = getProjectGenerationMethods$app();
        if (method == null && (method = (AiCaptureMethod) CollectionsKt.firstOrNull((List) projectGenerationMethods$app)) == null) {
            return;
        }
        AiCaptureMethod aiCaptureMethod = method;
        if (projectGenerationMethods$app.contains(aiCaptureMethod)) {
            closeStylePreview();
            setResultsView(new ResultsView(selectedProject, aiCaptureMethod, null, 4, null));
        }
    }

    public final void closeGenerationResults() {
        if (getBusy() || getGenerating()) {
            return;
        }
        setResultsView(null);
        closeStylePreview();
    }

    public final void previewStyle(int index) {
        GeneratedStyle generatedStyle = (GeneratedStyle) CollectionsKt.getOrNull(getGeneratedStyles(), index);
        if (generatedStyle == null) {
            return;
        }
        closeStylePreview();
        int i = this.stylePreviewRequest + 1;
        this.stylePreviewRequest = i;
        setStylePreviewIndex(Integer.valueOf(index));
        setStylePreviewLoading(true);
        this.stylePreviewJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20451(i, this, index, generatedStyle, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$previewStyle$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$previewStyle$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {970}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $index;
        final /* synthetic */ int $request;
        final /* synthetic */ GeneratedStyle $style;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20451(int i, FontWorkspace fontWorkspace, int i2, GeneratedStyle generatedStyle, Continuation<? super C20451> continuation) {
            super(2, continuation);
            this.$request = i;
            this.this$0 = fontWorkspace;
            this.$index = i2;
            this.$style = generatedStyle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20451(this.$request, this.this$0, this.$index, this.$style, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineDispatcher io = Dispatchers.getIO();
                        final GeneratedStyle generatedStyle = this.$style;
                        this.label = 1;
                        obj = InterruptibleKt.runInterruptible(io, new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$previewStyle$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GfontReader.read$default(GfontReader.INSTANCE, FilesKt.readBytes(generatedStyle.getFile()), null, null, 6, null);
                            }
                        }, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    GfontData gfontData = (GfontData) obj;
                    if (this.$request == this.this$0.stylePreviewRequest) {
                        GeneratedStyle generatedStyle2 = (GeneratedStyle) CollectionsKt.getOrNull(this.this$0.getGeneratedStyles(), this.$index);
                        if (Intrinsics.areEqual(generatedStyle2 != null ? generatedStyle2.getFile() : null, this.$style.getFile())) {
                            this.this$0.setStylePreview(gfontData);
                        }
                    }
                    if (this.$request == this.this$0.stylePreviewRequest) {
                        this.this$0.setStylePreviewLoading(false);
                    }
                } catch (Exception e) {
                    if (!(e instanceof CancellationException)) {
                        if (this.$request == this.this$0.stylePreviewRequest) {
                            FontWorkspace fontWorkspace = this.this$0;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "字体加载失败";
                            }
                            fontWorkspace.setStylePreviewError(message);
                        }
                        if (this.$request == this.this$0.stylePreviewRequest) {
                        }
                    } else {
                        throw e;
                    }
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                if (this.$request == this.this$0.stylePreviewRequest) {
                    this.this$0.setStylePreviewLoading(false);
                }
                throw th;
            }
        }
    }

    public final void closeStylePreview() {
        this.stylePreviewRequest++;
        Job job = this.stylePreviewJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.stylePreviewJob = null;
        setStylePreviewIndex(null);
        setStylePreview(null);
        setStylePreviewLoading(false);
        setStylePreviewError(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveSelectedStyles$default(FontWorkspace fontWorkspace, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        fontWorkspace.saveSelectedStyles(function0);
    }

    public final void saveSelectedStyles(Function0<Unit> onSaved) {
        Intrinsics.checkNotNullParameter(onSaved, "onSaved");
        if (!this.editable.invoke().booleanValue() || getBusy() || getSelectedStyles().isEmpty() || getHasPendingCommit()) {
            return;
        }
        List<IndexedValue<GeneratedStyle>> visibleGenerationResults$app = getVisibleGenerationResults$app();
        ArrayList arrayList = new ArrayList();
        for (Object obj : visibleGenerationResults$app) {
            IndexedValue indexedValue = (IndexedValue) obj;
            int index = indexedValue.getIndex();
            GeneratedStyle generatedStyle = (GeneratedStyle) indexedValue.component2();
            if (getSelectedStyles().contains(Integer.valueOf(index)) && !generatedStyle.getSaved()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((GeneratedStyle) ((IndexedValue) it.next()).getValue());
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList4.iterator();
        while (true) {
            Object obj2 = null;
            if (!it2.hasNext()) {
                run$default(this, "保存所选字体…", null, new C20563(arrayList4, onSaved, null), 2, null);
                return;
            }
            GeneratedStyle generatedStyle2 = (GeneratedStyle) it2.next();
            for (Object obj3 : getProjects()) {
                if (Intrinsics.areEqual(((GlyphProject) obj3).getId(), generatedStyle2.getProjectId())) {
                    obj2 = obj3;
                    break;
                }
            }
            GlyphProject glyphProject = (GlyphProject) obj2;
            if (glyphProject == null) {
                fail("原字体已删除，结果仍可预览");
                return;
            }
            if (!Intrinsics.areEqual(glyphProject.getName(), generatedStyle2.getProjectName()) || !Intrinsics.areEqual(glyphProject.getAuthor(), generatedStyle2.getAuthor()) || !Intrinsics.areEqual(glyphProject.getEntryType(), generatedStyle2.getEntryType())) {
                fail("原字体信息已变化，请恢复生成时的信息后保存");
                return;
            }
            List<GlyphProject> projects = getProjects();
            if (!(projects instanceof Collection) || !projects.isEmpty()) {
                for (GlyphProject glyphProject2 : projects) {
                    if (!glyphProject2.getFormula() && StringsKt.equals(glyphProject2.getName(), generatedStyle2.getName(), true) && (generatedStyle2.getBatchSize() != 1 || !Intrinsics.areEqual(glyphProject2.getId(), glyphProject.getId()))) {
                        fail(FontWorkspaceKt.FONT_NAME_EXISTS_MESSAGE);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, m457l = {996, 1000, PointerIconCompat.TYPE_HELP, PointerIconCompat.TYPE_ALL_SCROLL, PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW}, m458m = "invokeSuspend", m459n = {"task", "api", "style", "owner", "completed", "task", "api", "style", "owner", "reservation", "registered", "completed", "task", "api", "style", "owner", "reservation", "registered", "data", "glyphs", "completed", "task", "api", "style", "owner", "reservation", "registered", "data", "glyphs", "completed", "task", "api", "style", "owner", "reservation", "registered", "e", "completed"}, m460s = {"L$0", "L$1", "L$3", "L$4", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class C20563 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onSaved;
        final /* synthetic */ List<GeneratedStyle> $styles;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20563(List<GeneratedStyle> list, Function0<Unit> function0, Continuation<? super C20563> continuation) {
            super(1, continuation);
            this.$styles = list;
            this.$onSaved = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FontWorkspace.this.new C20563(this.$styles, this.$onSaved, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20563) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00e6 A[PHI: r0 r3 r9 r10 r11 r12 r13 r14 r15 r16
          0x00e6: PHI (r0v5 java.util.Iterator<com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle>) = 
          (r0v10 java.util.Iterator<com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle>)
          (r0v29 java.util.Iterator<com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle>)
         binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r3v13 java.lang.Object) = (r3v26 java.lang.Object), (r3v36 java.lang.Object) binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r9v4 int) = (r9v5 int), (r9v12 int) binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r10v3 kotlin.jvm.internal.Ref$BooleanRef) = (r10v9 kotlin.jvm.internal.Ref$BooleanRef), (r10v16 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r11v3 org.json.JSONObject) = (r11v12 org.json.JSONObject), (r11v24 org.json.JSONObject) binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r12v4 com.example.xie.workbench.fonts.GlyphProject) = (r12v10 com.example.xie.workbench.fonts.GlyphProject), (r12v17 com.example.xie.workbench.fonts.GlyphProject) binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r13v3 com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle) = 
          (r13v11 com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle)
          (r13v19 com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle)
         binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r14v3 com.example.xie.workbench.auth.FontCloudClient) = (r14v4 com.example.xie.workbench.auth.FontCloudClient), (r14v11 com.example.xie.workbench.auth.FontCloudClient) binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r15v3 kotlin.coroutines.CoroutineContext) = (r15v8 kotlin.coroutines.CoroutineContext), (r15v13 kotlin.coroutines.CoroutineContext) binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]
          0x00e6: PHI (r16v1 int) = (r16v2 int), (r16v5 int) binds: [B:46:0x01d8, B:23:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x0139  */
        /* JADX WARN: Code duplicated, block: B:34:0x0151  */
        /* JADX WARN: Code duplicated, block: B:39:0x0193  */
        /* JADX WARN: Code duplicated, block: B:42:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:44:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:60:0x0291  */
        /* JADX WARN: Code duplicated, block: B:64:0x02d1  */
        /* JADX WARN: Code duplicated, block: B:92:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:98:0x0338 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x02d1 -> B:15:0x0075). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r37) {
            /*
                Method dump skipped, instruction units count: 935
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.C20563.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$1", m455f = "FontWorkspace.kt", m456i = {0, 1, 1}, m457l = {1005, PointerIconCompat.TYPE_CELL}, m458m = "invokeSuspend", m459n = {"single", "font", "single"}, m460s = {"I$0", "L$0", "I$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Map<Character, List<PenStroke>> $glyphs;
            final /* synthetic */ GlyphProject $owner;
            final /* synthetic */ Ref.BooleanRef $registered;
            final /* synthetic */ JSONObject $reservation;
            final /* synthetic */ GeneratedStyle $style;
            final /* synthetic */ CoroutineContext $task;
            int I$0;
            Object L$0;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(GeneratedStyle generatedStyle, Ref.BooleanRef booleanRef, FontWorkspace fontWorkspace, JSONObject jSONObject, Map<Character, ? extends List<PenStroke>> map, GlyphProject glyphProject, CoroutineContext coroutineContext, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$style = generatedStyle;
                this.$registered = booleanRef;
                this.this$0 = fontWorkspace;
                this.$reservation = jSONObject;
                this.$glyphs = map;
                this.$owner = glyphProject;
                this.$task = coroutineContext;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$style, this.$registered, this.this$0, this.$reservation, this.$glyphs, this.$owner, this.$task, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x009c  */
            /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
            /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
            /* JADX WARN: Code duplicated, block: B:29:0x010e  */
            /* JADX WARN: Code duplicated, block: B:32:0x011e  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                int i;
                Object objWithContext;
                int i2;
                FontManager.ImportedFont importedFont;
                Set<Character> set;
                FontWorkspace fontWorkspace;
                ArrayList arrayListPlus;
                GlyphProject glyphProject;
                Map<Character, List<PenStroke>> map;
                ArrayList arrayList;
                Map<Character, List<PenStroke>> map2;
                ArrayList arrayList2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i3 = this.label;
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    i = this.$style.getBatchSize() == 1 ? 1 : 0;
                    this.I$0 = i;
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$saveSelectedStyles$3$1$font$1(this.$style, this.$glyphs, this.$task, null), this);
                    if (objWithContext != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    i = this.I$0;
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = this.I$0;
                    importedFont = (FontManager.ImportedFont) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                set = StringsKt.toSet(this.$style.getOriginals());
                fontWorkspace = this.this$0;
                if (i2 != 0) {
                    List<GlyphProject> projects = fontWorkspace.getProjects();
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String name = this.$style.getName();
                    String author = this.$style.getAuthor();
                    String entryType = this.$style.getEntryType();
                    String name2 = importedFont.getName();
                    Map<Character, List<PenStroke>> map3 = this.$glyphs;
                    arrayListPlus = CollectionsKt.plus((Collection<? extends GlyphProject>) projects, new GlyphProject(string, name, false, author, entryType, name2, null, map3, null, SetsKt.minus((Set) map3.keySet(), (Iterable) set), this.$owner.getMatchingOnly(), null, this.$owner.getDownloadPassword(), null, this.$owner.getAiInputs(), this.$owner.getAi(), 10564, null));
                } else {
                    List<GlyphProject> projects2 = fontWorkspace.getProjects();
                    glyphProject = this.$owner;
                    map = this.$glyphs;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects2, 10));
                    for (GlyphProject glyphProjectCopy$default : projects2) {
                        if (Intrinsics.areEqual(glyphProjectCopy$default.getId(), glyphProject.getId())) {
                            map2 = map;
                            arrayList2 = arrayList;
                            glyphProjectCopy$default = GlyphProject.copy$default(glyphProjectCopy$default, null, null, false, null, null, importedFont.getName(), null, map2, null, SetsKt.minus((Set) map.keySet(), (Iterable) set), null, SetsKt.emptySet(), null, null, null, false, 62815, null);
                        } else {
                            map2 = map;
                            arrayList2 = arrayList;
                        }
                        arrayList2.add(glyphProjectCopy$default);
                        arrayList = arrayList2;
                        map = map2;
                    }
                    arrayListPlus = arrayList;
                }
                FontWorkspace.change$default(fontWorkspace, arrayListPlus, null, 2, null);
                return Unit.INSTANCE;
                FontManager.ImportedFont importedFont2 = (FontManager.ImportedFont) objWithContext;
                this.$registered.element = true;
                this.this$0.stageCommit(importedFont2, this.$reservation, this.$style.getId());
                this.L$0 = importedFont2;
                this.I$0 = i;
                this.label = 2;
                if (this.this$0.markStyleSaved(this.$style.getId(), importedFont2.getId(), this) != coroutine_suspended) {
                    i2 = i;
                    importedFont = importedFont2;
                    set = StringsKt.toSet(this.$style.getOriginals());
                    fontWorkspace = this.this$0;
                    if (i2 != 0) {
                        List<GlyphProject> projects3 = fontWorkspace.getProjects();
                        String string2 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        String name3 = this.$style.getName();
                        String author2 = this.$style.getAuthor();
                        String entryType2 = this.$style.getEntryType();
                        String name4 = importedFont.getName();
                        Map<Character, List<PenStroke>> map4 = this.$glyphs;
                        arrayListPlus = CollectionsKt.plus((Collection<? extends GlyphProject>) projects3, new GlyphProject(string2, name3, false, author2, entryType2, name4, null, map4, null, SetsKt.minus((Set) map4.keySet(), (Iterable) set), this.$owner.getMatchingOnly(), null, this.$owner.getDownloadPassword(), null, this.$owner.getAiInputs(), this.$owner.getAi(), 10564, null));
                    } else {
                        List<GlyphProject> projects4 = fontWorkspace.getProjects();
                        glyphProject = this.$owner;
                        map = this.$glyphs;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects4, 10));
                        while (r1.hasNext()) {
                            if (Intrinsics.areEqual(glyphProjectCopy$default.getId(), glyphProject.getId())) {
                                map2 = map;
                                arrayList2 = arrayList;
                                glyphProjectCopy$default = GlyphProject.copy$default(glyphProjectCopy$default, null, null, false, null, null, importedFont.getName(), null, map2, null, SetsKt.minus((Set) map.keySet(), (Iterable) set), null, SetsKt.emptySet(), null, null, null, false, 62815, null);
                            } else {
                                map2 = map;
                                arrayList2 = arrayList;
                            }
                            arrayList2.add(glyphProjectCopy$default);
                            arrayList = arrayList2;
                            map = map2;
                        }
                        arrayListPlus = arrayList;
                    }
                    FontWorkspace.change$default(fontWorkspace, arrayListPlus, null, 2, null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$2", m455f = "FontWorkspace.kt", m456i = {}, m457l = {PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FontCloudClient $api;
            final /* synthetic */ JSONObject $reservation;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(FontCloudClient fontCloudClient, JSONObject jSONObject, FontWorkspace fontWorkspace, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$api = fontCloudClient;
                this.$reservation = jSONObject;
                this.this$0 = fontWorkspace;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$api, this.$reservation, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$saveSelectedStyles$3$2$released$1(this.$api, this.$reservation, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                JSONObject jSONObjectOptJSONObject = ((JSONObject) obj).optJSONObject("entitlement");
                if (jSONObjectOptJSONObject == null) {
                    return null;
                }
                this.this$0.updateEntitlement(jSONObjectOptJSONObject);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object markStyleSaved(String str, String str2, Continuation<? super Unit> continuation) {
        C20391 c20391;
        List<GeneratedStyle> list;
        if (continuation instanceof C20391) {
            c20391 = (C20391) continuation;
            if ((c20391.label & Integer.MIN_VALUE) != 0) {
                c20391.label -= Integer.MIN_VALUE;
            } else {
                c20391 = new C20391(continuation);
            }
        } else {
            c20391 = new C20391(continuation);
        }
        Object obj = c20391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c20391.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<GeneratedStyle> generatedStyles = getGeneratedStyles();
            if (!(generatedStyles instanceof Collection) || !generatedStyles.isEmpty()) {
                for (GeneratedStyle generatedStyle : generatedStyles) {
                    if (Intrinsics.areEqual(generatedStyle.getId(), str) && !generatedStyle.getSaved()) {
                        List<GeneratedStyle> generatedStyles2 = getGeneratedStyles();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(generatedStyles2, 10));
                        for (GeneratedStyle generatedStyleCopy$default : generatedStyles2) {
                            if (Intrinsics.areEqual(generatedStyleCopy$default.getId(), str)) {
                                generatedStyleCopy$default = GeneratedStyle.copy$default(generatedStyleCopy$default, null, null, null, 0, null, null, true, null, null, null, null, null, null, 0L, 0, null, str2, 65471, null);
                            }
                            arrayList.add(generatedStyleCopy$default);
                        }
                        ArrayList arrayList2 = arrayList;
                        CoroutineDispatcher io = Dispatchers.getIO();
                        C20403 c20403 = new C20403(arrayList2, null);
                        c20391.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        c20391.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        c20391.L$2 = arrayList2;
                        c20391.label = 1;
                        if (BuildersKt.withContext(io, c20403, c20391) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list = arrayList2;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list = (List) c20391.L$2;
        ResultKt.throwOnFailure(obj);
        setGeneratedStyles(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$markStyleSaved$3 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$markStyleSaved$3", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20403 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<GeneratedStyle> $next;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20403(List<GeneratedStyle> list, Continuation<? super C20403> continuation) {
            super(2, continuation);
            this.$next = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FontWorkspace.this.new C20403(this.$next, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20403) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FontWorkspace.this.resultStore.save(this.$next);
            return Unit.INSTANCE;
        }
    }

    public final boolean styleSaved(int index) {
        GeneratedStyle generatedStyle = (GeneratedStyle) CollectionsKt.getOrNull(getGeneratedStyles(), index);
        if (generatedStyle != null) {
            return generatedStyle.getSaved();
        }
        return false;
    }

    public final void deleteGenerationResult(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!this.editable.invoke().booleanValue() || getBusy() || getGenerating() || getHasPendingCommit()) {
            return;
        }
        List<GeneratedStyle> generatedStyles = getGeneratedStyles();
        ArrayList arrayList = new ArrayList();
        for (Object obj : generatedStyles) {
            if (Intrinsics.areEqual(((GeneratedStyle) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        removeGenerationResults(arrayList2);
    }

    private final void removeGenerationResults(List<GeneratedStyle> removed) {
        List<GeneratedStyle> list = removed;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((GeneratedStyle) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        Set<Integer> selectedStyles = getSelectedStyles();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = selectedStyles.iterator();
        while (it2.hasNext()) {
            GeneratedStyle generatedStyle = (GeneratedStyle) CollectionsKt.getOrNull(getGeneratedStyles(), ((Number) it2.next()).intValue());
            String id = generatedStyle != null ? generatedStyle.getId() : null;
            if (id != null) {
                arrayList2.add(id);
            }
        }
        Set setMinus = SetsKt.minus(CollectionsKt.toSet(arrayList2), (Iterable) set);
        List<GeneratedStyle> generatedStyles = getGeneratedStyles();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : generatedStyles) {
            if (!set.contains(((GeneratedStyle) obj).getId())) {
                arrayList3.add(obj);
            }
        }
        run$default(this, "删除生成记录…", null, new C20521(arrayList3, removed, setMinus, null), 2, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$removeGenerationResults$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$removeGenerationResults$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {1042}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20521 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<GeneratedStyle> $next;
        final /* synthetic */ List<GeneratedStyle> $removed;
        final /* synthetic */ Set<String> $selected;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20521(List<GeneratedStyle> list, List<GeneratedStyle> list2, Set<String> set, Continuation<? super C20521> continuation) {
            super(1, continuation);
            this.$next = list;
            this.$removed = list2;
            this.$selected = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FontWorkspace.this.new C20521(this.$next, this.$removed, this.$selected, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20521) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$removeGenerationResults$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: FontWorkspace.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$removeGenerationResults$1$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<GeneratedStyle> $next;
            final /* synthetic */ List<GeneratedStyle> $removed;
            int label;
            final /* synthetic */ FontWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(FontWorkspace fontWorkspace, List<GeneratedStyle> list, List<GeneratedStyle> list2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = fontWorkspace;
                this.$next = list;
                this.$removed = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$next, this.$removed, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.resultStore.save(this.$next);
                this.this$0.resultStore.removeFiles(this.$removed);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(FontWorkspace.this, this.$next, this.$removed, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FontWorkspace.this.closeStylePreview();
            FontWorkspace.this.setGeneratedStyles(this.$next);
            FontWorkspace fontWorkspace = FontWorkspace.this;
            IntRange indices = CollectionsKt.getIndices(this.$next);
            Set<String> set = this.$selected;
            List<GeneratedStyle> list = this.$next;
            ArrayList arrayList = new ArrayList();
            for (Integer num : indices) {
                if (set.contains(list.get(num.intValue()).getId())) {
                    arrayList.add(num);
                }
            }
            fontWorkspace.setSelectedStyles(CollectionsKt.toSet(arrayList));
            if (FontWorkspace.this.getVisibleGenerationResults$app().isEmpty()) {
                FontWorkspace.this.setResultsView(null);
            }
            FontWorkspace.this.setStatus("已删除生成记录");
            return Unit.INSTANCE;
        }
    }

    public final void discardStyles$app() {
        if (getBusy() || getGenerating() || getHasPendingCommit() || getGeneratedStyles().isEmpty()) {
            return;
        }
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.discardStyles$lambda$181(this.f$0);
            }
        });
    }

    static final Unit discardStyles$lambda$181(FontWorkspace fontWorkspace) {
        List<GeneratedStyle> generatedStyles = fontWorkspace.getGeneratedStyles();
        fontWorkspace.resultStore.save(CollectionsKt.emptyList());
        fontWorkspace.closeStylePreview();
        fontWorkspace.setGeneratedStyles(CollectionsKt.emptyList());
        fontWorkspace.setSelectedStyles(SetsKt.emptySet());
        fontWorkspace.setResultsView(null);
        fontWorkspace.resultStore.removeFiles(generatedStyles);
        return Unit.INSTANCE;
    }

    private final String validName(String name) {
        String string = StringsKt.trim((CharSequence) name).toString();
        int length = string.length();
        if (1 <= length && length < 33) {
            String str = string;
            for (int i = 0; i < str.length(); i++) {
                if (!Character.isISOControl(str.charAt(i))) {
                }
            }
            return string;
        }
        throw new IllegalArgumentException("名称需1–32字".toString());
    }

    public final void dismissError() {
        setError(null);
    }

    public final void fail(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        setError(message);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontWorkspace$run$1 */
    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$run$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {1061}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
        final /* synthetic */ Function1<Boolean, Unit> $onFinished;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20541(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Function1<? super Boolean, Unit> function2, FontWorkspace fontWorkspace, Continuation<? super C20541> continuation) {
            super(2, continuation);
            this.$action = function1;
            this.$onFinished = function2;
            this.this$0 = fontWorkspace;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20541(this.$action, this.$onFinished, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function1<Continuation<? super Unit>, Object> function1 = this.$action;
                        this.label = 1;
                        if (function1.invoke(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Function1<Boolean, Unit> function2 = this.$onFinished;
                    if (function2 != null) {
                        function2.invoke(Boxing.boxBoolean(true));
                    }
                } catch (Exception e) {
                    if (!(e instanceof CancellationException)) {
                        FontWorkspace fontWorkspace = this.this$0;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "操作失败";
                        }
                        fontWorkspace.setError(message);
                        this.this$0.setStatus(null);
                        Function1<Boolean, Unit> function3 = this.$onFinished;
                        if (function3 != null) {
                            function3.invoke(Boxing.boxBoolean(false));
                        }
                    } else {
                        throw e;
                    }
                }
                this.this$0.setBusy(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                this.this$0.setBusy(false);
                throw th;
            }
        }
    }

    private final void attempt(Function0<Unit> action) {
        try {
            setError(null);
            action.invoke();
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "操作失败";
            }
            setError(message);
        }
    }

    private final void run(String label, Function1<? super Boolean, Unit> onFinished, Function1<? super Continuation<? super Unit>, ? extends Object> action) {
        setBusy(true);
        setError(null);
        setStatus(label);
        this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20541(action, onFinished, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void run$default(FontWorkspace fontWorkspace, String str, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        fontWorkspace.run(str, function1, function2);
    }

    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000e¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontWorkspace$Companion;", "", "<init>", "()V", "forDemo", "Lcom/example/xie/workbench/fonts/FontWorkspace;", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "page", "Lcom/example/xie/workbench/fonts/FontManagerPage;", "stepId", "", "forDemo$app", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        static final boolean forDemo$lambda$0() {
            return false;
        }

        private Companion() {
        }

        public final FontWorkspace forDemo$app(Context context, CoroutineScope scope, FontManagerPage page, String stepId) throws JSONException {
            ArrayList arrayListReversed;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(page, "page");
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            boolean z = false;
            List listListOf = CollectionsKt.listOf((Object[]) new PenStroke[]{new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(0.53f, 0.19f), new PenPoint(0.46f, 0.5f), new PenPoint(0.22f, 0.79f)}), null, null, 0, 14, null), new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(0.5f, 0.39f), new PenPoint(0.6f, 0.6f), new PenPoint(0.81f, 0.79f)}), null, null, 0, 14, null)});
            GlyphProject glyphProject = new GlyphProject("demo-formula", "公式字形示例", true, null, null, null, null, MapsKt.mapOf(TuplesKt.m451to('+', CollectionsKt.listOf((Object[]) new PenStroke[]{new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(0.25f, 0.49f), new PenPoint(0.75f, 0.49f)}), null, null, 0, 14, null), new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(0.5f, 0.25f), new PenPoint(0.5f, 0.75f)}), null, null, 0, 14, null)}))), null, null, null, null, null, null, null, false, 65400, null);
            FontWorkspace fontWorkspace = new FontWorkspace(context, scope, new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(FontWorkspace.Companion.forDemo$lambda$0());
                }
            }, new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FontWorkspace.Companion.forDemo$lambda$1();
                }
            }, new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FontWorkspace.Companion.forDemo$lambda$2();
                }
            }, new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new FontProjectStore.Saved(CollectionsKt.listOf((Object[]) new GlyphProject[]{glyphProject, new GlyphProject("demo-recording", "我的手写体", false, "小金", null, null, null, MapsKt.mapOf(TuplesKt.m451to((char) 20154, listListOf)), null, null, null, null, null, null, null, false, 65396, null), new GlyphProject("demo-ai", "手写字体示例", false, "小金", null, null, null, null, null, null, null, null, null, null, null, true, 32756, null)}), glyphProject.getId()));
            fontWorkspace.setPage(page);
            if (page == FontManagerPage.Recording) {
                fontWorkspace.setSelectedCharacter((char) 20154);
                if (CollectionsKt.listOf((Object[]) new String[]{"font_record_tab", "font_record_setup", "font_record_confirm"}).contains(stepId)) {
                    fontWorkspace.setSelectedProject(null);
                }
            }
            if (page == FontManagerPage.Download) {
                List listListOf2 = CollectionsKt.listOf((Object[]) new JSONObject[]{new JSONObject().put("id", "demo-ink").put("fontName", "手写楷体示例").put("author", "小金").put("glyphCount", 6900).put("downloadCount", 128), new JSONObject().put("id", "demo-pen").put("fontName", "钢笔行书示例").put("author", "小金").put("glyphCount", 3500).put("downloadCount", 42).put("isPasswordProtected", true)});
                fontWorkspace.setDownloadQuery(Intrinsics.areEqual(stepId, "font_download_search") ? "楷体" : "");
                fontWorkspace.setDownloadSort(Intrinsics.areEqual(stepId, "font_download_sort") ? "latest" : "popular");
                if (Intrinsics.areEqual(fontWorkspace.getDownloadSort(), "latest")) {
                    arrayListReversed = CollectionsKt.reversed(listListOf2);
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listListOf2) {
                        String string = ((JSONObject) obj).getString("fontName");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        boolean z2 = z;
                        if (StringsKt.contains$default(string, fontWorkspace.getDownloadQuery(), z2, 2, (Object) null)) {
                            arrayList.add(obj);
                        }
                        z = z2;
                    }
                    arrayListReversed = arrayList;
                }
                fontWorkspace.setCatalog(arrayListReversed);
            }
            return fontWorkspace;
        }

        static final FontCloudClient forDemo$lambda$1() {
            throw new IllegalStateException("演示没有云端连接".toString());
        }

        static final String forDemo$lambda$2() {
            return "";
        }
    }
}
