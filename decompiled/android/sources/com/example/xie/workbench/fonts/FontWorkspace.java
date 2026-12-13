package com.example.xie.workbench.fonts;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.AtomicFile;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.BundledFontCatalog;
import com.example.xie.workbench.DefaultFontPack;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.SessionLog;
import com.example.xie.workbench.auth.AuthorizationFailure;
import com.example.xie.workbench.auth.FontCloudClient;
import com.example.xie.workbench.fonts.ComponentComposer;
import com.example.xie.workbench.fonts.FontProjectStore;
import com.example.xie.workbench.fonts.FontWorkspace;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000Î\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bG\b\u0007\u0018\u0000 Ï\u00042\u00020\u0001:\u0006Í\u0004Î\u0004Ï\u0004B]\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0084\u0002\u001a\u0004\u0018\u00010\f2\t\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u001eH\u0002J\u000f\u0010\u0086\u0002\u001a\u00020\u000eH\u0000¢\u0006\u0003\b\u0087\u0002J\u001f\u0010\u0088\u0002\u001a\u00020\u000e2\u000e\u0010\u0089\u0002\u001a\t\u0012\u0005\u0012\u00030\u008a\u00020\u001dH\u0000¢\u0006\u0003\b\u008b\u0002J\u0010\u0010\u008c\u0002\u001a\u00020\u000e2\u0007\u0010\u008d\u0002\u001a\u00020\fJ\u0011\u0010\u008e\u0002\u001a\u00020\u000e2\b\u0010\u008f\u0002\u001a\u00030\u0081\u0001J\u0011\u0010\u0090\u0002\u001a\u00020\u000e2\b\u0010\u0091\u0002\u001a\u00030\u0081\u0001J\u0007\u0010\u0092\u0002\u001a\u00020\u000eJ\u0007\u0010\u0093\u0002\u001a\u00020\u000eJ \u0010\u0094\u0002\u001a\u00020\u000e2\u000f\b\u0002\u0010\u0095\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0000¢\u0006\u0003\b\u0096\u0002J\u0017\u0010\u0097\u0002\u001a\u00020\u000e2\u000e\u0010\u0089\u0002\u001a\t\u0012\u0005\u0012\u00030\u008a\u00020\u001dJ1\u0010\u0098\u0002\u001a\u00020\u000e2\b\u0010\u0099\u0002\u001a\u00030\u0081\u00012\u0007\u0010\u009a\u0002\u001a\u00020\b2\r\u0010\u009b\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0000¢\u0006\u0003\b\u009c\u0002J\u001a\u0010\u009d\u0002\u001a\u00030\u0081\u00012\b\u0010\u009e\u0002\u001a\u00030®\u0001H\u0000¢\u0006\u0003\b\u009f\u0002J\u0019\u0010 \u0002\u001a\u00020\b2\b\u0010\u009e\u0002\u001a\u00030®\u0001H\u0000¢\u0006\u0003\b¡\u0002J9\u0010¢\u0002\u001a\u00020\u000e2\t\b\u0002\u0010£\u0002\u001a\u00020\b2\u0012\b\u0002\u0010¤\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u00010\u001d2\u000f\b\u0002\u0010\u0095\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0002J?\u0010¥\u0002\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00012\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\u000e\u0010¦\u0002\u001a\t\u0012\u0005\u0012\u00030×\u00010\u001d2\u0007\u0010\u009a\u0002\u001a\u00020\bH\u0002J#\u0010§\u0002\u001a\u00020\u000e2\b\u0010\u008f\u0002\u001a\u00030\u0081\u00012\b\u0010¨\u0002\u001a\u00030×\u0001H\u0000¢\u0006\u0003\b©\u0002J\u0007\u0010ª\u0002\u001a\u00020\u000eJ\u0007\u0010«\u0002\u001a\u00020\u000eJ\u0013\u0010¼\u0003\u001a\u00020\u000e2\b\u0010½\u0003\u001a\u00030¹\u0001H\u0002J(\u0010¾\u0003\u001a\u00020\u000e2\b\u0010¿\u0003\u001a\u00030À\u00032\b\u0010Á\u0003\u001a\u00030¹\u00012\t\b\u0002\u0010Â\u0003\u001a\u00020\fH\u0002J\u001f\u0010Õ\u0003\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0ã\u00012\u0007\u0010Ö\u0003\u001a\u00020\fH\u0002J\u0012\u0010×\u0003\u001a\u0004\u0018\u00010\u001e2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u000b\u0010Û\u0003\u001a\u0004\u0018\u00010\u001eH\u0002J\u0014\u0010Ü\u0003\u001a\u0004\u0018\u00010\f2\u0007\u0010Ø\u0003\u001a\u00020\bH\u0002J\u0010\u0010Ý\u0003\u001a\u00020P2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u0017\u0010Þ\u0003\u001a\t\u0012\u0005\u0012\u00030ä\u00010\u001d2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u0010\u0010ß\u0003\u001a\u00020\b2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u001f\u0010à\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\r\u0010D\u001a\t\u0012\u0005\u0012\u00030ä\u00010\u001dJ\u001f\u0010á\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\r\u0010D\u001a\t\u0012\u0005\u0012\u00030â\u00030\u001dJ\u0010\u0010ã\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u001a\u0010ä\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\b\u0010å\u0003\u001a\u00030â\u0003J\u0019\u0010æ\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\u0007\u0010ç\u0003\u001a\u00020PJ\u0010\u0010è\u0003\u001a\u00020\f2\u0007\u0010Ø\u0003\u001a\u00020\bJ#\u0010é\u0003\u001a\u00020\u000e2\r\u0010ê\u0003\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\t\b\u0002\u0010ë\u0003\u001a\u00020\fH\u0002J\u0007\u0010ì\u0003\u001a\u00020\u000eJ\u0010\u0010í\u0003\u001a\u00020\u000e2\u0007\u0010î\u0003\u001a\u00020\fJ\u0010\u0010ï\u0003\u001a\u00020\u000e2\u0007\u0010Ö\u0003\u001a\u00020\fJ\u0010\u0010ð\u0003\u001a\u00020\u000e2\u0007\u0010Ö\u0003\u001a\u00020\fJ\u0010\u0010ñ\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\bJ\u0019\u0010ò\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\u0007\u0010\u008d\u0002\u001a\u00020\fJ\u0010\u0010ó\u0003\u001a\u00020\u000e2\u0007\u0010Ö\u0003\u001a\u00020\fJ\u0007\u0010ô\u0003\u001a\u00020\u000eJ%\u0010õ\u0003\u001a\u00020\u001e2\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\u000b\b\u0002\u0010ö\u0003\u001a\u0004\u0018\u00010PH\u0002¢\u0006\u0003\u0010÷\u0003J\u0010\u0010ø\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\bJ5\u0010ù\u0003\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\t\b\u0002\u0010ú\u0003\u001a\u00020\b2\u0018\b\u0002\u0010û\u0003\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0018\u00010µ\u0003J\u0007\u0010ü\u0003\u001a\u00020\u000eJ\u0007\u0010ý\u0003\u001a\u00020\u000eJ\u0011\u0010þ\u0003\u001a\u00020\u000e2\b\u0010ÿ\u0003\u001a\u00030¹\u0001J\u0012\u0010\u0080\u0004\u001a\u00020\u000e2\t\b\u0002\u0010\u0081\u0004\u001a\u00020\bJ\u001b\u0010\u0082\u0004\u001a\u00020\u000e2\u0007\u0010Ø\u0003\u001a\u00020\b2\t\b\u0002\u0010\u0083\u0004\u001a\u00020\bJ\u001f\u0010\u0084\u0004\u001a\u00020\f2\t\b\u0002\u0010Ø\u0003\u001a\u00020\b2\t\b\u0002\u0010\u0083\u0004\u001a\u00020\bH\u0002J,\u0010\u0085\u0004\u001a\u00020\u000e2\u0007\u0010\u0086\u0004\u001a\u00020\f2\r\u0010\u0087\u0004\u001a\b0\u0088\u0004j\u0003`\u0089\u00042\t\b\u0002\u0010\u008a\u0004\u001a\u00020\fH\u0002J\u001b\u0010\u008b\u0004\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\u0007\u0010\u0083\u0004\u001a\u00020\bH\u0002J5\u0010\u008c\u0004\u001a\u00020\b2\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\b\u0010\u008d\u0004\u001a\u00030¹\u00012\u0007\u0010\u008e\u0004\u001a\u00020\n2\u0007\u0010î\u0003\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010\u008f\u0004J\u0007\u0010\u0090\u0004\u001a\u00020\u000eJ\u0007\u0010\u0091\u0004\u001a\u00020\u000eJ\u0007\u0010\u0092\u0004\u001a\u00020\u000eJ\u0012\u0010\u0093\u0004\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u001eH\u0002J\u0014\u0010\u0094\u0004\u001a\u00030¹\u00012\b\u0010\u0095\u0004\u001a\u00030¹\u0001H\u0002J\u001c\u0010\u0096\u0004\u001a\u00020\u000e2\u0007\u0010\u0097\u0004\u001a\u00020\f2\b\u0010\u0098\u0004\u001a\u00030¹\u0001H\u0002J\u0007\u0010\u0099\u0004\u001a\u00020\u000eJ'\u0010\u009a\u0004\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00012\b\u0010\u0098\u0004\u001a\u00030¹\u0001H\u0002J\u0012\u0010\u009b\u0004\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u001eH\u0002J+\u0010\u009c\u0004\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u001e2\u0007\u0010î\u0003\u001a\u00020\f2\u0007\u0010\u008e\u0004\u001a\u00020\nH\u0082@¢\u0006\u0003\u0010\u009d\u0004J:\u0010\u009e\u0004\u001a\u00020\u000e2\f\b\u0002\u0010\u009f\u0004\u001a\u0005\u0018\u00010\u0081\u00012\t\b\u0002\u0010 \u0004\u001a\u00020\b2\r\u0010¡\u0004\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0000¢\u0006\u0006\b¢\u0004\u0010£\u0004J\u0007\u0010¤\u0004\u001a\u00020\u000eJ\u0010\u0010¥\u0004\u001a\u00020\u000eH\u0086@¢\u0006\u0003\u0010¦\u0004J\u0012\u0010§\u0004\u001a\u00020\u000e2\u0007\u0010D\u001a\u00030¹\u0001H\u0002J\u001a\u0010¨\u0004\u001a\u00020\u000e2\u0007\u0010©\u0004\u001a\u00020\f2\b\u0010ª\u0004\u001a\u00030\u0081\u0001J\u0007\u0010«\u0004\u001a\u00020\u000eJ\u0007\u0010¬\u0004\u001a\u00020\u000eJ \u0010\u00ad\u0004\u001a\u00020\u000e2\u000b\b\u0002\u0010®\u0004\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010ª\u0004\u001a\u00030\u0081\u0001J\u0007\u0010¯\u0004\u001a\u00020\u000eJ\u001d\u0010°\u0004\u001a\u00020\b2\b\u0010Á\u0003\u001a\u00030¹\u00012\b\u0010±\u0004\u001a\u00030\u0081\u0001H\u0002J>\u0010²\u0004\u001a\u00020\u000e2\u0007\u0010³\u0004\u001a\u00020\f2\u001b\u0010´\u0004\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00012\u0007\u0010Ø\u0003\u001a\u00020\bH\u0000¢\u0006\u0003\bµ\u0004J\u001d\u0010¶\u0004\u001a\u00020\u000e2\b\u0010\u0099\u0002\u001a\u00030\u0081\u00012\n\b\u0002\u0010\u009e\u0002\u001a\u00030®\u0001J\u0007\u0010·\u0004\u001a\u00020\u000eJ\u0007\u0010¸\u0004\u001a\u00020\u000eJ\u0015\u0010¹\u0004\u001a\u00020\u000e2\f\b\u0002\u0010\u009e\u0002\u001a\u0005\u0018\u00010®\u0001J\u0007\u0010º\u0004\u001a\u00020\u000eJ\u0011\u0010»\u0004\u001a\u00020\u000e2\b\u0010\u008f\u0002\u001a\u00030\u0081\u0001J\u0007\u0010¼\u0004\u001a\u00020\u000eJ\u0018\u0010½\u0004\u001a\u00020\u000e2\u000f\b\u0002\u0010û\u0003\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007J\"\u0010¾\u0004\u001a\u00020\u000e2\u0007\u0010î\u0003\u001a\u00020\f2\u0007\u0010\u0097\u0004\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010¿\u0004J\u0011\u0010À\u0004\u001a\u00020\b2\b\u0010\u008f\u0002\u001a\u00030\u0081\u0001J\u0010\u0010Á\u0004\u001a\u00020\u000e2\u0007\u0010î\u0003\u001a\u00020\fJ\u0019\u0010Â\u0004\u001a\u00020\u000e2\u000e\u0010Ã\u0004\u001a\t\u0012\u0005\u0012\u00030°\u00020\u001dH\u0002J\u000f\u0010Ä\u0004\u001a\u00020\u000eH\u0000¢\u0006\u0003\bÅ\u0004J\u0012\u0010Æ\u0004\u001a\u00020\f2\u0007\u0010Ö\u0003\u001a\u00020\fH\u0002J\u0007\u0010Ç\u0004\u001a\u00020\u000eJ\u0010\u0010È\u0004\u001a\u00020\u000e2\u0007\u0010®\u0004\u001a\u00020\fJ\u0018\u0010É\u0004\u001a\u00020\u000e2\r\u0010Ê\u0004\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0002JS\u0010Ë\u0004\u001a\u00020\u000e2\u0007\u0010\u008a\u0004\u001a\u00020\f2\u0018\b\u0002\u0010¡\u0004\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0018\u00010µ\u00032\u001f\u0010Ê\u0004\u001a\u001a\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000e0¶\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010µ\u0003H\u0002¢\u0006\u0003\u0010Ì\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R+\u0010&\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010-\u001a\u00020,2\u0006\u0010\u001c\u001a\u00020,8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010%\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00103\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010%\u001a\u0004\b4\u00105\"\u0004\b6\u00107R+\u0010:\u001a\u0002092\u0006\u0010\u001c\u001a\u0002098B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010%\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R+\u0010@\u001a\u0002092\u0006\u0010\u001c\u001a\u0002098B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010%\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R$\u0010E\u001a\u0002092\u0006\u0010D\u001a\u0002098B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bF\u0010<\"\u0004\bG\u0010>R$\u0010H\u001a\u00020,2\u0006\u0010D\u001a\u00020,8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010/\"\u0004\bJ\u00101R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F¢\u0006\u0006\u001a\u0004\bL\u0010!R(\u0010M\u001a\u0004\u0018\u00010\f2\b\u0010D\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010(\"\u0004\bO\u0010*R$\u0010Q\u001a\u00020P2\u0006\u0010D\u001a\u00020P8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR+\u0010V\u001a\u00020P2\u0006\u0010\u001c\u001a\u00020P8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010%\u001a\u0004\bW\u0010S\"\u0004\bX\u0010UR+\u0010[\u001a\u00020Z2\u0006\u0010\u001c\u001a\u00020Z8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010%\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010a\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010(\"\u0004\bc\u0010*R$\u0010d\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010(\"\u0004\bf\u0010*R$\u0010g\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010(\"\u0004\bi\u0010*R$\u0010j\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u0010(\"\u0004\bl\u0010*R+\u0010m\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bp\u0010%\u001a\u0004\bn\u0010(\"\u0004\bo\u0010*R/\u0010q\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u0010%\u001a\u0004\br\u0010(\"\u0004\bs\u0010*R/\u0010u\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010%\u001a\u0004\bv\u0010(\"\u0004\bw\u0010*R+\u0010y\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u0010%\u001a\u0004\bz\u00105\"\u0004\b{\u00107R0\u0010}\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0013\n\u0005\b\u0080\u0001\u0010%\u001a\u0004\b~\u0010(\"\u0004\b\u007f\u0010*R4\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R4\u0010\u0089\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u0088\u0001\u001a\u0006\b\u008a\u0001\u0010\u0084\u0001\"\u0006\b\u008b\u0001\u0010\u0086\u0001R/\u0010\u008d\u0001\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010%\u001a\u0005\b\u008e\u0001\u00105\"\u0005\b\u008f\u0001\u00107R\u0012\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0093\u0001\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R3\u0010\u0094\u0001\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010%\u001a\u0005\b\u0095\u0001\u0010(\"\u0005\b\u0096\u0001\u0010*R\u000f\u0010\u0098\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u009a\u0001\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020P0\u009c\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u0001\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0005\n\u0003\u0010¡\u0001R\u000f\u0010¢\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010£\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b¦\u0001\u0010\u0088\u0001\u001a\u0006\b¤\u0001\u0010\u0084\u0001\"\u0006\b¥\u0001\u0010\u0086\u0001R\u0015\u0010§\u0001\u001a\u00030\u0081\u00018F¢\u0006\b\u001a\u0006\b¨\u0001\u0010\u0084\u0001R\u0013\u0010©\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\bª\u0001\u0010(R\u0013\u0010«\u0001\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\b¬\u0001\u00105R\u001a\u0010\u00ad\u0001\u001a\u0005\u0018\u00010®\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001R/\u0010±\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b´\u0001\u0010%\u001a\u0005\b²\u0001\u0010(\"\u0005\b³\u0001\u0010*R/\u0010µ\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¸\u0001\u0010%\u001a\u0005\b¶\u0001\u0010(\"\u0005\b·\u0001\u0010*R=\u0010º\u0001\u001a\t\u0012\u0005\u0012\u00030¹\u00010\u001d2\r\u0010\u001c\u001a\t\u0012\u0005\u0012\u00030¹\u00010\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b½\u0001\u0010%\u001a\u0005\b»\u0001\u0010!\"\u0005\b¼\u0001\u0010#R\u000f\u0010¾\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010¿\u0001\u001a\u0005\u0018\u00010¹\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010¹\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÄ\u0001\u0010%\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R7\u0010Æ\u0001\u001a\u0005\u0018\u00010Å\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010Å\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bË\u0001\u0010%\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R/\u0010Ì\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÏ\u0001\u0010%\u001a\u0005\bÍ\u0001\u0010(\"\u0005\bÎ\u0001\u0010*R4\u0010Ð\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÓ\u0001\u0010\u0088\u0001\u001a\u0006\bÑ\u0001\u0010\u0084\u0001\"\u0006\bÒ\u0001\u0010\u0086\u0001R\u0012\u0010Ô\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Õ\u0001\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Ö\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R=\u0010Ø\u0001\u001a\t\u0012\u0005\u0012\u00030×\u00010\u001d2\r\u0010\u001c\u001a\t\u0012\u0005\u0012\u00030×\u00010\u001d8@@BX\u0080\u008e\u0002¢\u0006\u0015\n\u0005\bÛ\u0001\u0010%\u001a\u0005\bÙ\u0001\u0010!\"\u0005\bÚ\u0001\u0010#R/\u0010Ü\u0001\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bß\u0001\u0010%\u001a\u0005\bÝ\u0001\u00105\"\u0005\bÞ\u0001\u00107R\u0011\u0010à\u0001\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010á\u0001\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010â\u0001\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R=\u0010æ\u0001\u001a\t\u0012\u0005\u0012\u00030å\u00010\u001d2\r\u0010\u001c\u001a\t\u0012\u0005\u0012\u00030å\u00010\u001d8@@BX\u0080\u008e\u0002¢\u0006\u0015\n\u0005\bé\u0001\u0010%\u001a\u0005\bç\u0001\u0010!\"\u0005\bè\u0001\u0010#R/\u0010ê\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bí\u0001\u0010%\u001a\u0005\bë\u0001\u0010(\"\u0005\bì\u0001\u0010*R4\u0010î\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bñ\u0001\u0010\u0088\u0001\u001a\u0006\bï\u0001\u0010\u0084\u0001\"\u0006\bð\u0001\u0010\u0086\u0001R/\u0010ò\u0001\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bõ\u0001\u0010%\u001a\u0005\bó\u0001\u00105\"\u0005\bô\u0001\u00107R/\u0010ö\u0001\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bù\u0001\u0010%\u001a\u0005\b÷\u0001\u00105\"\u0005\bø\u0001\u00107R4\u0010ú\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bý\u0001\u0010\u0088\u0001\u001a\u0006\bû\u0001\u0010\u0084\u0001\"\u0006\bü\u0001\u0010\u0086\u0001R\u0012\u0010þ\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010ÿ\u0001\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0080\u0002\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0082\u0002\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0083\u0002\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010¬\u0002\u001a\u00030\u00ad\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010®\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030°\u00020\u001d0¯\u0002X\u0082\u0004¢\u0006\u0005\n\u0003\u0010±\u0002R=\u0010²\u0002\u001a\t\u0012\u0005\u0012\u00030°\u00020\u001d2\r\u0010\u001c\u001a\t\u0012\u0005\u0012\u00030°\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bµ\u0002\u0010%\u001a\u0005\b³\u0002\u0010!\"\u0005\b´\u0002\u0010#R7\u0010·\u0002\u001a\u0005\u0018\u00010¶\u00022\t\u0010\u001c\u001a\u0005\u0018\u00010¶\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\b¼\u0002\u0010%\u001a\u0006\b¸\u0002\u0010¹\u0002\"\u0006\bº\u0002\u0010»\u0002R\u001a\u0010½\u0002\u001a\u0005\u0018\u00010¶\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b¾\u0002\u0010¹\u0002R\u0013\u0010¿\u0002\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\bÀ\u0002\u00105R&\u0010Á\u0002\u001a\t\u0012\u0005\u0012\u00030®\u00010\u001d8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bÃ\u0002\u0010Ä\u0002\u001a\u0005\bÂ\u0002\u0010!R\u001a\u0010Å\u0002\u001a\u0005\u0018\u00010®\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÆ\u0002\u0010°\u0001R-\u0010Ç\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030°\u00020È\u00020\u001d8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bÊ\u0002\u0010Ä\u0002\u001a\u0005\bÉ\u0002\u0010!R4\u0010Ë\u0002\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÎ\u0002\u0010\u0088\u0001\u001a\u0006\bÌ\u0002\u0010\u0084\u0001\"\u0006\bÍ\u0002\u0010\u0086\u0001R4\u0010Ï\u0002\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÒ\u0002\u0010\u0088\u0001\u001a\u0006\bÐ\u0002\u0010\u0084\u0001\"\u0006\bÑ\u0002\u0010\u0086\u0001R\u0018\u0010Ó\u0002\u001a\u00030Ô\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÕ\u0002\u0010Ö\u0002R/\u0010×\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÚ\u0002\u0010%\u001a\u0005\bØ\u0002\u00105\"\u0005\bÙ\u0002\u00107R/\u0010Û\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÞ\u0002\u0010%\u001a\u0005\bÜ\u0002\u00105\"\u0005\bÝ\u0002\u00107RA\u0010ß\u0002\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u009c\u00012\u000e\u0010\u001c\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u009c\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bä\u0002\u0010%\u001a\u0006\bà\u0002\u0010á\u0002\"\u0006\bâ\u0002\u0010ã\u0002R7\u0010å\u0002\u001a\u0005\u0018\u00010Å\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010Å\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bè\u0002\u0010%\u001a\u0006\bæ\u0002\u0010È\u0001\"\u0006\bç\u0002\u0010Ê\u0001R7\u0010é\u0002\u001a\u0005\u0018\u00010\u0081\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bî\u0002\u0010%\u001a\u0006\bê\u0002\u0010ë\u0002\"\u0006\bì\u0002\u0010í\u0002R/\u0010ï\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bò\u0002\u0010%\u001a\u0005\bð\u0002\u00105\"\u0005\bñ\u0002\u00107R3\u0010ó\u0002\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bö\u0002\u0010%\u001a\u0005\bô\u0002\u0010(\"\u0005\bõ\u0002\u0010*R\u0012\u0010÷\u0002\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010ø\u0002\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010ù\u0002\u001a\u0005\u0018\u00010¹\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010¹\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bü\u0002\u0010%\u001a\u0006\bú\u0002\u0010Á\u0001\"\u0006\bû\u0002\u0010Ã\u0001R/\u0010ý\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0080\u0003\u0010%\u001a\u0005\bþ\u0002\u00105\"\u0005\bÿ\u0002\u00107R/\u0010\u0081\u0003\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0084\u0003\u0010%\u001a\u0005\b\u0082\u0003\u00105\"\u0005\b\u0083\u0003\u00107R\u0010\u0010\u0085\u0003\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\u0086\u0003\u001a\u0005\u0018\u00010¹\u00012\t\u0010\u001c\u001a\u0005\u0018\u00010¹\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0089\u0003\u0010%\u001a\u0006\b\u0087\u0003\u0010Á\u0001\"\u0006\b\u0088\u0003\u0010Ã\u0001R/\u0010\u008a\u0003\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008d\u0003\u0010%\u001a\u0005\b\u008b\u0003\u00105\"\u0005\b\u008c\u0003\u00107R3\u0010\u008e\u0003\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0091\u0003\u0010%\u001a\u0005\b\u008f\u0003\u0010(\"\u0005\b\u0090\u0003\u0010*R4\u0010\u0092\u0003\u001a\u00030\u0081\u00012\u0007\u0010\u001c\u001a\u00030\u0081\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0095\u0003\u0010\u0088\u0001\u001a\u0006\b\u0093\u0003\u0010\u0084\u0001\"\u0006\b\u0094\u0003\u0010\u0086\u0001R\u0010\u0010\u0096\u0003\u001a\u00030\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0097\u0003\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0098\u0003\u001a\u00030\u0099\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0003\u0010\u009d\u0003\u001a\u0006\b\u009a\u0003\u0010\u009b\u0003R/\u0010\u009e\u0003\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¡\u0003\u0010%\u001a\u0005\b\u009f\u0003\u00105\"\u0005\b \u0003\u00107RY\u0010¢\u0003\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00012\u001a\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0ã\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b§\u0003\u0010%\u001a\u0006\b£\u0003\u0010¤\u0003\"\u0006\b¥\u0003\u0010¦\u0003R\u0012\u0010¨\u0003\u001a\u0005\u0018\u00010¹\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010©\u0003\u001a\u00030ª\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010«\u0003\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010¬\u0003\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00030\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b®\u0003\u0010!R%\u0010¯\u0003\u001a\u0011\u0012\r\u0012\u000b °\u0003*\u0004\u0018\u00010\f0\f0\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b±\u0003\u0010!R\u0019\u0010²\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8F¢\u0006\u0007\u001a\u0005\b³\u0003\u0010!R,\u0010´\u0003\u001a\u001c\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000e0¶\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010µ\u0003X\u0082\u000e¢\u0006\u0005\n\u0003\u0010·\u0003R\u0013\u0010¸\u0003\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\b¹\u0003\u00105R\u0010\u0010º\u0003\u001a\u00030»\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010Ã\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8F¢\u0006\u0007\u001a\u0005\bÄ\u0003\u0010!RC\u0010Å\u0003\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u009c\u00012\u000f\u0010\u001c\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u009c\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÈ\u0003\u0010%\u001a\u0006\bÆ\u0003\u0010á\u0002\"\u0006\bÇ\u0003\u0010ã\u0002R#\u0010É\u0003\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0Ê\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010Ë\u0003\u001a\u001c\u0012\u0004\u0012\u00020\f\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ä\u00010\u001d0\u001d0Ì\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010Í\u0003\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0ã\u0001¢\u0006\n\n\u0000\u001a\u0006\bÎ\u0003\u0010¤\u0003R!\u0010Ï\u0003\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0ã\u0001¢\u0006\n\n\u0000\u001a\u0006\bÐ\u0003\u0010¤\u0003R\u0015\u0010Ñ\u0003\u001a\u00030Ò\u00038F¢\u0006\b\u001a\u0006\bÓ\u0003\u0010Ô\u0003R\u0013\u0010Ù\u0003\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\bÚ\u0003\u00105¨\u0006Ð\u0004"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontWorkspace;", "", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "editable", "Lkotlin/Function0;", "", "cloud", "Lcom/example/xie/workbench/auth/FontCloudClient;", "serverUrl", "", "onChanged", "", "demo", "Lcom/example/xie/workbench/fonts/FontProjectStore$Saved;", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/fonts/FontProjectStore$Saved;)V", "sessionLog", "Lcom/example/xie/workbench/SessionLog;", "getSessionLog$app", "()Lcom/example/xie/workbench/SessionLog;", "setSessionLog$app", "(Lcom/example/xie/workbench/SessionLog;)V", "store", "Lcom/example/xie/workbench/fonts/FontProjectStore;", "saved", "<set-?>", "", "Lcom/example/xie/workbench/fonts/GlyphProject;", "projects", "getProjects", "()Ljava/util/List;", "setProjects", "(Ljava/util/List;)V", "projects$delegate", "Landroidx/compose/runtime/MutableState;", "activeFormula", "getActiveFormula", "()Ljava/lang/String;", "setActiveFormula", "(Ljava/lang/String;)V", "activeFormula$delegate", "Lcom/example/xie/workbench/fonts/FontManagerPage;", "currentPage", "getCurrentPage", "()Lcom/example/xie/workbench/fonts/FontManagerPage;", "setCurrentPage", "(Lcom/example/xie/workbench/fonts/FontManagerPage;)V", "currentPage$delegate", "editingAi", "getEditingAi", "()Z", "setEditingAi", "(Z)V", "editingAi$delegate", "Lcom/example/xie/workbench/fonts/FontEntryState;", "aiEntry", "getAiEntry", "()Lcom/example/xie/workbench/fonts/FontEntryState;", "setAiEntry", "(Lcom/example/xie/workbench/fonts/FontEntryState;)V", "aiEntry$delegate", "recordingEntry", "getRecordingEntry", "setRecordingEntry", "recordingEntry$delegate", "value", "entry", "getEntry", "setEntry", "page", "getPage", "setPage", "entryProjects", "getEntryProjects", "selectedProject", "getSelectedProject", "setSelectedProject", "", "selectedCharacter", "getSelectedCharacter", "()C", "setSelectedCharacter", "(C)V", "formulaCharacter", "getFormulaCharacter", "setFormulaCharacter", "formulaCharacter$delegate", "Lcom/example/xie/workbench/fonts/GlyphTool;", "tool", "getTool", "()Lcom/example/xie/workbench/fonts/GlyphTool;", "setTool", "(Lcom/example/xie/workbench/fonts/GlyphTool;)V", "tool$delegate", "nameInput", "getNameInput", "setNameInput", "authorInput", "getAuthorInput", "setAuthorInput", "passwordInput", "getPasswordInput", "setPasswordInput", "entryType", "getEntryType", "setEntryType", "formulaType", "getFormulaType", "setFormulaType", "formulaType$delegate", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "status$delegate", "error", "getError", "setError", "error$delegate", "busy", "getBusy", "setBusy", "busy$delegate", "captureUrl", "getCaptureUrl", "setCaptureUrl", "captureUrl$delegate", "", "captureCount", "getCaptureCount", "()I", "setCaptureCount", "(I)V", "captureCount$delegate", "Landroidx/compose/runtime/MutableIntState;", "captureTotal", "getCaptureTotal", "setCaptureTotal", "captureTotal$delegate", "capturePaused", "getCapturePaused", "setCapturePaused", "capturePaused$delegate", "captureJob", "Lkotlinx/coroutines/Job;", "captureClient", "captureId", "getCaptureId", "setCaptureId", "captureId$delegate", "captureFormula", "captureFormulaType", "captureFormulaRevision", "captureFormulaReceived", "", "captureCursive", "captureComponent", "captureProject", "captureCharacter", "Ljava/lang/Character;", "captureAi", "aiCaptureTarget", "getAiCaptureTarget", "setAiCaptureTarget", "aiCaptureTarget$delegate", "aiCaptureRecorded", "getAiCaptureRecorded", "aiCaptureStatus", "getAiCaptureStatus", "capturing", "getCapturing", "aiCaptureMethod", "Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "getAiCaptureMethod$app", "()Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "downloadQuery", "getDownloadQuery", "setDownloadQuery", "downloadQuery$delegate", "downloadSort", "getDownloadSort", "setDownloadSort", "downloadSort$delegate", "Lorg/json/JSONObject;", "catalog", "getCatalog", "setCatalog", "catalog$delegate", "downloadCatalogRequested", "selectedDownload", "getSelectedDownload", "()Lorg/json/JSONObject;", "setSelectedDownload", "(Lorg/json/JSONObject;)V", "selectedDownload$delegate", "Lcom/example/xie/workbench/writing/GfontData;", "downloadedPreview", "getDownloadedPreview", "()Lcom/example/xie/workbench/writing/GfontData;", "setDownloadedPreview", "(Lcom/example/xie/workbench/writing/GfontData;)V", "downloadedPreview$delegate", "downloadPassword", "getDownloadPassword", "setDownloadPassword", "downloadPassword$delegate", "previewRevision", "getPreviewRevision", "setPreviewRevision", "previewRevision$delegate", "previewJob", "downloadPreviewRequest", "operation", "Lcom/example/xie/workbench/fonts/PhotoSample;", "photoSamples", "getPhotoSamples$app", "setPhotoSamples", "photoSamples$delegate", "photoSamplesSaved", "getPhotoSamplesSaved", "setPhotoSamplesSaved", "photoSamplesSaved$delegate", "photoProject", "automaticPhotoBase", "automaticPhotoInk", "", "Lcom/example/xie/workbench/writing/PenStroke;", "Lcom/example/xie/workbench/fonts/PhotoSource;", "articlePhotos", "getArticlePhotos$app", "setArticlePhotos", "articlePhotos$delegate", "articleTranscript", "getArticleTranscript", "setArticleTranscript", "articleTranscript$delegate", "articlePhotoIndex", "getArticlePhotoIndex", "setArticlePhotoIndex", "articlePhotoIndex$delegate", "photoWorking", "getPhotoWorking", "setPhotoWorking", "photoWorking$delegate", "templatePending", "getTemplatePending", "setTemplatePending", "templatePending$delegate", "templateProgress", "getTemplateProgress", "setTemplateProgress", "templateProgress$delegate", "photoOperation", "articleOwner", "templateOwner", "articleAnalyzed", "articleSaved", "articlePrevious", "photoIdentity", "p", "preparePhotoDialog", "preparePhotoDialog$app", "selectArticlePhotos", "uris", "Landroid/net/Uri;", "selectArticlePhotos$app", "updateArticleTranscript", TextBundle.TEXT_ENTRY, "showArticlePhoto", "index", "rotateArticlePhoto", "degrees", "cancelPhotoOperation", "recognizeArticle", "analyzeArticleContent", "onReady", "analyzeArticleContent$app", "uploadTemplatePhotos", "generateFromPhotos", "count", "template", "onStarted", "generateFromPhotos$app", "aiSampleCount", "method", "aiSampleCount$app", "aiInputReady", "aiInputReady$app", "processPhotos", "recognize", "templateUris", "saveAutomaticPhotos", "samples", "updatePhoto", "sample", "updatePhoto$app", "acceptPhotos", "discardPhotos", "resultStore", "Lcom/example/xie/workbench/fonts/AiGenerationHistory;", "restoredResults", "Lkotlin/Result;", "Lcom/example/xie/workbench/fonts/FontWorkspace$GeneratedStyle;", "Ljava/lang/Object;", "generatedStyles", "getGeneratedStyles", "setGeneratedStyles", "generatedStyles$delegate", "Lcom/example/xie/workbench/fonts/FontWorkspace$ResultsView;", "resultsView", "getResultsView", "()Lcom/example/xie/workbench/fonts/FontWorkspace$ResultsView;", "setResultsView", "(Lcom/example/xie/workbench/fonts/FontWorkspace$ResultsView;)V", "resultsView$delegate", "activeResultsView", "getActiveResultsView", "generationResultsOpen", "getGenerationResultsOpen", "projectGenerationMethods", "getProjectGenerationMethods$app", "projectGenerationMethods$delegate", "Landroidx/compose/runtime/State;", "resultHistoryMethod", "getResultHistoryMethod$app", "visibleGenerationResults", "Lkotlin/collections/IndexedValue;", "getVisibleGenerationResults$app", "visibleGenerationResults$delegate", "generationProgress", "getGenerationProgress", "setGenerationProgress", "generationProgress$delegate", "generationStyleCount", "getGenerationStyleCount", "setGenerationStyleCount", "generationStyleCount$delegate", "generationVisual", "Lcom/example/xie/workbench/fonts/AiGenerationVisualState;", "getGenerationVisual$app", "()Lcom/example/xie/workbench/fonts/AiGenerationVisualState;", "generating", "getGenerating", "setGenerating", "generating$delegate", "generationCancelling", "getGenerationCancelling", "setGenerationCancelling", "generationCancelling$delegate", "selectedStyles", "getSelectedStyles", "()Ljava/util/Set;", "setSelectedStyles", "(Ljava/util/Set;)V", "selectedStyles$delegate", "stylePreview", "getStylePreview", "setStylePreview", "stylePreview$delegate", "stylePreviewIndex", "getStylePreviewIndex", "()Ljava/lang/Integer;", "setStylePreviewIndex", "(Ljava/lang/Integer;)V", "stylePreviewIndex$delegate", "stylePreviewLoading", "getStylePreviewLoading", "setStylePreviewLoading", "stylePreviewLoading$delegate", "stylePreviewError", "getStylePreviewError", "setStylePreviewError", "stylePreviewError$delegate", "stylePreviewJob", "stylePreviewRequest", "entitlement", "getEntitlement", "setEntitlement", "entitlement$delegate", "entitlementLoading", "getEntitlementLoading", "setEntitlementLoading", "entitlementLoading$delegate", "entitlementError", "getEntitlementError", "setEntitlementError", "entitlementError$delegate", "entitlementRevision", "paymentOrder", "getPaymentOrder", "setPaymentOrder", "paymentOrder$delegate", "fontPurchaseOpen", "getFontPurchaseOpen", "setFontPurchaseOpen", "fontPurchaseOpen$delegate", "fontPurchaseMessage", "getFontPurchaseMessage", "setFontPurchaseMessage", "fontPurchaseMessage$delegate", "fontPurchaseQuantity", "getFontPurchaseQuantity", "setFontPurchaseQuantity", "fontPurchaseQuantity$delegate", "fontPurchaseRevision", "generationJob", "composer", "Lcom/example/xie/workbench/fonts/ComponentComposer;", "getComposer", "()Lcom/example/xie/workbench/fonts/ComponentComposer;", "composer$delegate", "Lkotlin/Lazy;", "componentMode", "getComponentMode", "setComponentMode", "componentMode$delegate", "componentSamples", "getComponentSamples", "()Ljava/util/Map;", "setComponentSamples", "(Ljava/util/Map;)V", "componentSamples$delegate", "componentSnapshot", "componentSync", "Lkotlinx/coroutines/sync/Mutex;", "componentServer", "componentItems", "Lcom/example/xie/workbench/fonts/ComponentComposer$Item;", "getComponentItems$app", "componentStyles", "kotlin.jvm.PlatformType", "getComponentStyles$app", "missingComponents", "getMissingComponents", "pendingCommit", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/jvm/functions/Function1;", "hasPendingCommit", "getHasPendingCommit", "commitRecord", "Landroid/util/AtomicFile;", "installCommit", "record", "stageCommit", "font", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "reservation", "resultId", "candidateNames", "getCandidateNames", "candidateSelection", "getCandidateSelection", "setCandidateSelection", "candidateSelection$delegate", "drafts", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "history", "", "handwritingSets", "getHandwritingSets", "formulaSets", "getFormulaSets", "formulaSettings", "Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "getFormulaSettings", "()Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "readSets", "name", "project", "formula", "identityConfirmed", "getIdentityConfirmed", "confirmed", "key", "character", "strokes", "dirty", "setStrokes", "addStroke", "Lcom/example/xie/workbench/writing/PenPoint;", "undo", "erase", "point", "selectCharacter", OperatorName.CURVE_TO, "characters", "change", "next", "active", "confirmEntry", "openProject", "id", "createFormula", "renameFormula", "deleteProject", "addRoots", "chooseFormulaFont", "restoreFormula", "applyDrafts", "only", "(Lcom/example/xie/workbench/fonts/GlyphProject;Ljava/lang/Character;)Lcom/example/xie/workbench/fonts/GlyphProject;", "complete", "save", "publish", "onSaved", "ensureDownloadCatalog", "loadCatalog", "selectDownload", "item", "download", "preview", "startCapture", "ai", "captureLabel", "captureProblem", "stage", "failure", "Ljava/lang/Exception;", "Lkotlin/Exception;", AnnotatedPrivateKey.LABEL, "pollCapture", "receiveFormulaCapture", "result", "api", "(Lcom/example/xie/workbench/fonts/GlyphProject;Lorg/json/JSONObject;Lcom/example/xie/workbench/auth/FontCloudClient;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelCapture", "retryCapture", "startCursive", "pollCursive", "uppercaseKeys", "o", "saveComponents", "fontId", "snapshot", "openComponents", "componentInk", "pollComponents", "syncComponents", "(Lcom/example/xie/workbench/fonts/GlyphProject;Ljava/lang/String;Lcom/example/xie/workbench/auth/FontCloudClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishComponents", "styleCount", "closeMode", "onFinished", "finishComponents$app", "(Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;)V", "leaveComponents", "refreshEntitlement", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEntitlement", "createOrder", "provider", "quantity", "refreshOrder", "dismissOrder", "openFontPurchase", "message", "closeFontPurchase", "generationQuotaGranted", "remaining", "saveCapturedGlyphs", "projectId", "additions", "saveCapturedGlyphs$app", "generateStyles", "retryCommit", "cancelGeneration", "openGenerationResults", "closeGenerationResults", "previewStyle", "closeStylePreview", "saveSelectedStyles", "markStyleSaved", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "styleSaved", "deleteGenerationResult", "removeGenerationResults", "removed", "discardStyles", "discardStyles$app", "validName", "dismissError", "fail", "attempt", "action", "run", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "GeneratedStyle", "ResultsView", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FontWorkspace {

    /* renamed from: activeFormula$delegate, reason: from kotlin metadata */
    private final MutableState activeFormula;

    /* renamed from: aiCaptureTarget$delegate, reason: from kotlin metadata */
    private final MutableIntState aiCaptureTarget;

    /* renamed from: aiEntry$delegate, reason: from kotlin metadata */
    private final MutableState aiEntry;
    private boolean articleAnalyzed;
    private String articleOwner;

    /* renamed from: articlePhotoIndex$delegate, reason: from kotlin metadata */
    private final MutableIntState articlePhotoIndex;

    /* renamed from: articlePhotos$delegate, reason: from kotlin metadata */
    private final MutableState articlePhotos;
    private Map<Character, ? extends List<PenStroke>> articlePrevious;
    private Map<Character, ? extends List<PenStroke>> articleSaved;

    /* renamed from: articleTranscript$delegate, reason: from kotlin metadata */
    private final MutableState articleTranscript;
    private GlyphProject automaticPhotoBase;
    private Map<Character, ? extends List<PenStroke>> automaticPhotoInk;

    /* renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;

    /* renamed from: candidateSelection$delegate, reason: from kotlin metadata */
    private final MutableState candidateSelection;
    private boolean captureAi;
    private Character captureCharacter;
    private FontCloudClient captureClient;
    private boolean captureComponent;

    /* renamed from: captureCount$delegate, reason: from kotlin metadata */
    private final MutableIntState captureCount;
    private boolean captureCursive;
    private boolean captureFormula;
    private Set<Character> captureFormulaReceived;
    private int captureFormulaRevision;
    private String captureFormulaType;

    /* renamed from: captureId$delegate, reason: from kotlin metadata */
    private final MutableState captureId;
    private Job captureJob;

    /* renamed from: capturePaused$delegate, reason: from kotlin metadata */
    private final MutableState capturePaused;
    private GlyphProject captureProject;

    /* renamed from: captureTotal$delegate, reason: from kotlin metadata */
    private final MutableIntState captureTotal;

    /* renamed from: captureUrl$delegate, reason: from kotlin metadata */
    private final MutableState captureUrl;

    /* renamed from: catalog$delegate, reason: from kotlin metadata */
    private final MutableState catalog;
    private final Function0<FontCloudClient> cloud;
    private final AtomicFile commitRecord;

    /* renamed from: componentMode$delegate, reason: from kotlin metadata */
    private final MutableState componentMode;

    /* renamed from: componentSamples$delegate, reason: from kotlin metadata */
    private final MutableState componentSamples;
    private String componentServer;
    private JSONObject componentSnapshot;
    private final Mutex componentSync;

    /* renamed from: composer$delegate, reason: from kotlin metadata */
    private final Lazy composer;
    private final Context context;

    /* renamed from: currentPage$delegate, reason: from kotlin metadata */
    private final MutableState currentPage;
    private final FontProjectStore.Saved demo;
    private boolean downloadCatalogRequested;

    /* renamed from: downloadPassword$delegate, reason: from kotlin metadata */
    private final MutableState downloadPassword;
    private int downloadPreviewRequest;

    /* renamed from: downloadQuery$delegate, reason: from kotlin metadata */
    private final MutableState downloadQuery;

    /* renamed from: downloadSort$delegate, reason: from kotlin metadata */
    private final MutableState downloadSort;

    /* renamed from: downloadedPreview$delegate, reason: from kotlin metadata */
    private final MutableState downloadedPreview;
    private final SnapshotStateMap<String, List<PenStroke>> drafts;
    private final Function0<Boolean> editable;

    /* renamed from: editingAi$delegate, reason: from kotlin metadata */
    private final MutableState editingAi;

    /* renamed from: entitlement$delegate, reason: from kotlin metadata */
    private final MutableState entitlement;

    /* renamed from: entitlementError$delegate, reason: from kotlin metadata */
    private final MutableState entitlementError;

    /* renamed from: entitlementLoading$delegate, reason: from kotlin metadata */
    private final MutableState entitlementLoading;
    private int entitlementRevision;

    /* renamed from: error$delegate, reason: from kotlin metadata */
    private final MutableState error;

    /* renamed from: fontPurchaseMessage$delegate, reason: from kotlin metadata */
    private final MutableState fontPurchaseMessage;

    /* renamed from: fontPurchaseOpen$delegate, reason: from kotlin metadata */
    private final MutableState fontPurchaseOpen;

    /* renamed from: fontPurchaseQuantity$delegate, reason: from kotlin metadata */
    private final MutableIntState fontPurchaseQuantity;
    private int fontPurchaseRevision;

    /* renamed from: formulaCharacter$delegate, reason: from kotlin metadata */
    private final MutableState formulaCharacter;
    private final Map<String, String> formulaSets;

    /* renamed from: formulaType$delegate, reason: from kotlin metadata */
    private final MutableState formulaType;

    /* renamed from: generatedStyles$delegate, reason: from kotlin metadata */
    private final MutableState generatedStyles;

    /* renamed from: generating$delegate, reason: from kotlin metadata */
    private final MutableState generating;

    /* renamed from: generationCancelling$delegate, reason: from kotlin metadata */
    private final MutableState generationCancelling;
    private Job generationJob;

    /* renamed from: generationProgress$delegate, reason: from kotlin metadata */
    private final MutableIntState generationProgress;

    /* renamed from: generationStyleCount$delegate, reason: from kotlin metadata */
    private final MutableIntState generationStyleCount;
    private final AiGenerationVisualState generationVisual;
    private final Map<String, String> handwritingSets;
    private final Map<String, List<List<PenStroke>>> history;
    private final Function0<Unit> onChanged;
    private Job operation;

    /* renamed from: paymentOrder$delegate, reason: from kotlin metadata */
    private final MutableState paymentOrder;
    private Function1<? super Continuation<? super Unit>, ? extends Object> pendingCommit;
    private Job photoOperation;
    private String photoProject;

    /* renamed from: photoSamples$delegate, reason: from kotlin metadata */
    private final MutableState photoSamples;

    /* renamed from: photoSamplesSaved$delegate, reason: from kotlin metadata */
    private final MutableState photoSamplesSaved;

    /* renamed from: photoWorking$delegate, reason: from kotlin metadata */
    private final MutableState photoWorking;
    private Job previewJob;

    /* renamed from: previewRevision$delegate, reason: from kotlin metadata */
    private final MutableIntState previewRevision;

    /* renamed from: projectGenerationMethods$delegate, reason: from kotlin metadata */
    private final State projectGenerationMethods;

    /* renamed from: projects$delegate, reason: from kotlin metadata */
    private final MutableState projects;

    /* renamed from: recordingEntry$delegate, reason: from kotlin metadata */
    private final MutableState recordingEntry;
    private final Object restoredResults;
    private final AiGenerationHistory resultStore;

    /* renamed from: resultsView$delegate, reason: from kotlin metadata */
    private final MutableState resultsView;
    private final FontProjectStore.Saved saved;
    private final CoroutineScope scope;

    /* renamed from: selectedDownload$delegate, reason: from kotlin metadata */
    private final MutableState selectedDownload;

    /* renamed from: selectedStyles$delegate, reason: from kotlin metadata */
    private final MutableState selectedStyles;
    private final Function0<String> serverUrl;
    private SessionLog sessionLog;

    /* renamed from: status$delegate, reason: from kotlin metadata */
    private final MutableState status;
    private final FontProjectStore store;

    /* renamed from: stylePreview$delegate, reason: from kotlin metadata */
    private final MutableState stylePreview;

    /* renamed from: stylePreviewError$delegate, reason: from kotlin metadata */
    private final MutableState stylePreviewError;

    /* renamed from: stylePreviewIndex$delegate, reason: from kotlin metadata */
    private final MutableState stylePreviewIndex;
    private Job stylePreviewJob;

    /* renamed from: stylePreviewLoading$delegate, reason: from kotlin metadata */
    private final MutableState stylePreviewLoading;
    private int stylePreviewRequest;
    private String templateOwner;

    /* renamed from: templatePending$delegate, reason: from kotlin metadata */
    private final MutableState templatePending;

    /* renamed from: templateProgress$delegate, reason: from kotlin metadata */
    private final MutableIntState templateProgress;

    /* renamed from: tool$delegate, reason: from kotlin metadata */
    private final MutableState tool;

    /* renamed from: visibleGenerationResults$delegate, reason: from kotlin metadata */
    private final State visibleGenerationResults;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: FontWorkspace.kt */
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

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0327, code lost:
    
        if (new java.io.File(r2.getBaseFile().getPath() + ".bak").exists() != false) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FontWorkspace(android.content.Context r2, kotlinx.coroutines.CoroutineScope r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4, kotlin.jvm.functions.Function0<com.example.xie.workbench.auth.FontCloudClient> r5, kotlin.jvm.functions.Function0<java.lang.String> r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7, com.example.xie.workbench.fonts.FontProjectStore.Saved r8) {
        /*
            Method dump skipped, instructions count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.<init>(android.content.Context, kotlinx.coroutines.CoroutineScope, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.example.xie.workbench.fonts.FontProjectStore$Saved):void");
    }

    public /* synthetic */ FontWorkspace(Context context, CoroutineScope coroutineScope, Function0 function0, Function0 function02, Function0 function03, Function0 function04, FontProjectStore.Saved saved, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, coroutineScope, function0, function02, function03, function04, (i & 64) != 0 ? null : saved);
    }

    /* renamed from: getSessionLog$app, reason: from getter */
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
        if (value == FontManagerPage.f251Ai || value == FontManagerPage.Recording) {
            boolean z = value == FontManagerPage.f251Ai;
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
        GlyphProject project = project(false);
        if (project == null || (aiInputs = project.getAiInputs()) == null || (scan = aiInputs.getScan()) == null) {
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
        GlyphProject project = project(false);
        String photoIdentity = photoIdentity(project);
        if (!Intrinsics.areEqual(this.articleOwner, photoIdentity)) {
            setArticlePhotos(CollectionsKt.emptyList());
            setArticleTranscript("");
            setArticlePhotoIndex(0);
            this.articleAnalyzed = false;
            this.articleSaved = MapsKt.emptyMap();
            this.articlePrevious = MapsKt.emptyMap();
            this.articleOwner = photoIdentity;
            discardPhotos();
        }
        if (!Intrinsics.areEqual(this.templateOwner, photoIdentity)) {
            setTemplatePending(false);
            setTemplateProgress(0);
            this.templateOwner = photoIdentity;
        }
        if (Intrinsics.areEqual(this.photoProject, project != null ? project.getId() : null)) {
            return;
        }
        discardPhotos();
    }

    public final void selectArticlePhotos$app(List<? extends Uri> uris) {
        GlyphProject confirmed;
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (confirmed = confirmed()) == null) {
            return;
        }
        int size = uris.size();
        if (1 > size || size >= 11) {
            fail("每次请选择1至10张照片");
            return;
        }
        preparePhotoDialog$app();
        this.articleOwner = photoIdentity(confirmed);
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
            PhotoSource photoSource = (PhotoSource) obj;
            if (i == getArticlePhotoIndex()) {
                photoSource = PhotoSource.copy$default(photoSource, null, (photoSource.getRotation() + degrees) % 360, 1, null);
            }
            arrayList.add(photoSource);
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
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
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
        GlyphProject confirmed;
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (confirmed = confirmed()) == null) {
            return;
        }
        if (uris.size() != 5) {
            fail("请一次选择5张图片，顺序为第1页到第5页");
            return;
        }
        this.templateOwner = photoIdentity(confirmed);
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
                        return FontWorkspace.generateFromPhotos$lambda$7(FontWorkspace.this, count, aiCaptureMethod, onStarted);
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
            GlyphProject project = project(false);
            if (project == null || (aiInputs = project.getAiInputs()) == null || (template = aiInputs.getTemplate()) == null) {
                return 0;
            }
            return template.size();
        }
        if (i == 3) {
            GlyphProject project2 = project(false);
            if (project2 == null || (matchingOnly = project2.getMatchingOnly()) == null) {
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
        if (i == 3) {
            return (getArticlePhotos$app().isEmpty() || this.articleAnalyzed) ? aiSampleCount$app(method) >= 50 : !StringsKt.isBlank(getArticleTranscript());
        }
        if (i == 4) {
            return getComponentMode() && getMissingComponents().isEmpty();
        }
        throw new NoWhenBranchMatchedException();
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
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        fontWorkspace.processPhotos(z, list, function0);
    }

    private final void processPhotos(boolean recognize, List<? extends Uri> templateUris, Function0<Unit> onReady) {
        GlyphProject confirmed;
        Job launch$default;
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (confirmed = confirmed()) == null) {
            return;
        }
        List list = CollectionsKt.toList(getArticlePhotos$app());
        if (templateUris == null && (list.isEmpty() || !Intrinsics.areEqual(this.articleOwner, photoIdentity(confirmed)))) {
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
        setStatus(z ? "正在提取5页模板…" : recognize ? "正在识别内容…" : "正在按内容更新字形…");
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$processPhotos$2(recognize, this, confirmed, z, onReady, list, templateUris, null), 3, null);
        this.photoOperation = launch$default;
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
            Character valueOf = Character.valueOf(((PhotoSample) obj2).getCharacter());
            Object obj3 = linkedHashMap.get(valueOf);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(valueOf, obj3);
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
            Set keySet = linkedHashMap4.keySet();
            List<GlyphProject> projects = getProjects();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
            for (GlyphProject glyphProject : projects) {
                if (Intrinsics.areEqual(glyphProject.getId(), p.getId())) {
                    glyphProject = GlyphProject.copy$default(glyphProject, null, null, false, null, null, null, null, MapsKt.plus(glyphProject.getGlyphs(), linkedHashMap3), null, SetsKt.minus((Set) glyphProject.getGenerated(), (Iterable) linkedHashMap3.keySet()), null, SetsKt.plus((Set) glyphProject.getUnsavedGlyphs(), (Iterable) linkedHashMap3.keySet()), null, SetsKt.plus(SetsKt.minus((Set) glyphProject.getPhotoReview(), (Iterable) linkedHashMap3.keySet()), (Iterable) keySet), AiInputSamples.copy$default(glyphProject.getAiInputs(), null, linkedHashMap3, keySet, null, 9, null), false, 38271, null);
                }
                arrayList2.add(glyphProject);
            }
            change$default(this, arrayList2, null, 2, null);
            setStatus("已自动保存 " + linkedHashMap3.size() + " 字" + (keySet.isEmpty() ? "" : " · " + keySet.size() + "字需复核"));
            return linkedHashMap3;
        }
        GlyphProject project = project(false);
        Intrinsics.checkNotNull(project);
        Map mutableMap = MapsKt.toMutableMap(project.getMatchingOnly());
        for (Map.Entry<Character, ? extends List<PenStroke>> entry4 : this.articleSaved.entrySet()) {
            char charValue = entry4.getKey().charValue();
            if (Intrinsics.areEqual(mutableMap.get(Character.valueOf(charValue)), entry4.getValue())) {
                mutableMap.remove(Character.valueOf(charValue));
                List<PenStroke> list = this.articlePrevious.get(Character.valueOf(charValue));
                if (list != null) {
                    mutableMap.put(Character.valueOf(charValue), list);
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
        for (GlyphProject glyphProject2 : projects2) {
            if (Intrinsics.areEqual(glyphProject2.getId(), p.getId())) {
                glyphProject2 = GlyphProject.copy$default(glyphProject2, null, null, false, null, null, null, null, null, null, null, MapsKt.toMap(mutableMap), null, null, null, null, false, 64511, null);
            }
            arrayList3.add(glyphProject2);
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
        final GlyphProject confirmed;
        if (!this.editable.invoke().booleanValue() || getBusy() || (confirmed = confirmed()) == null) {
            return;
        }
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.acceptPhotos$lambda$42(FontWorkspace.this, confirmed);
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
                for (PhotoSample photoSample3 : photoSamples$app2) {
                    if (photoSample3.getCharacter() != originalCharacter || photoSample3.getStrokes().isEmpty()) {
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
                Set minus = SetsKt.minus(generated, Character.valueOf(originalCharacter));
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
                generated = SetsKt.plus(minus, (Iterable) arrayList5);
                Set minus2 = SetsKt.minus(unsavedGlyphs, Character.valueOf(originalCharacter));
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
                unsavedGlyphs = SetsKt.plus(minus2, (Iterable) arrayList6);
                Set minus3 = SetsKt.minus(photoReview, Character.valueOf(originalCharacter));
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
                photoReview = SetsKt.plus(minus3, (Iterable) arrayList7);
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
        Iterator it2 = arrayList9.iterator();
        while (it2.hasNext()) {
            arrayList10.add(Character.valueOf(((PhotoSample) it2.next()).getCharacter()));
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
                    Iterator<T> it3 = photoSamples$app3.iterator();
                    while (it3.hasNext()) {
                        if (((PhotoSample) it3.next()).getCharacter() == photoSample5.getOriginalCharacter()) {
                            break;
                        }
                    }
                }
                mutableMap.remove(Character.valueOf(photoSample5.getOriginalCharacter()));
            }
            mutableMap.put(Character.valueOf(photoSample5.getCharacter()), photoSample5.getStrokes());
        }
        List<GlyphProject> projects = fontWorkspace.getProjects();
        ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProject3 : projects) {
            if (Intrinsics.areEqual(glyphProject3.getId(), glyphProject.getId())) {
                Set set2 = set;
                map = glyphs2;
                map2 = matchingOnly;
                glyphProject3 = GlyphProject.copy$default(glyphProject3, null, null, false, null, null, null, null, map, null, SetsKt.minus((Set) generated, (Iterable) set2), map2, SetsKt.plus((Set) unsavedGlyphs, (Iterable) set2), null, SetsKt.minus((Set) photoReview, (Iterable) set2), AiInputSamples.copy$default(glyphProject3.getAiInputs(), null, MapsKt.toMap(mutableMap), SetsKt.minus((Set) glyphProject3.getAiInputs().getTemplateReview(), (Iterable) set2), null, 9, null), false, 37247, null);
            } else {
                map = glyphs2;
                map2 = matchingOnly;
            }
            arrayList12.add(glyphProject3);
            glyphs2 = map;
            matchingOnly = map2;
        }
        change$default(fontWorkspace, arrayList12, null, 2, null);
        int size = arrayList2.size();
        if (!z || !arrayList3.isEmpty()) {
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                if (((PhotoSample) it4.next()).getMatchingOnly()) {
                    str = " · 文章样本仅用于匹配";
                    break;
                }
            }
        }
        str = "";
        fontWorkspace.setStatus("已导入 " + size + " 字" + str);
        fontWorkspace.discardPhotos();
        return Unit.INSTANCE;
    }

    /* compiled from: FontWorkspace.kt */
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
            File file2;
            long j2;
            String str14;
            int i4;
            String str15;
            String str16;
            boolean z2;
            String str17;
            String str18;
            String str19;
            String str20;
            String str21;
            AiCaptureMethod aiCaptureMethod2;
            int i5;
            String str22 = (i3 & 1) != 0 ? generatedStyle.name : str;
            File file3 = (i3 & 2) != 0 ? generatedStyle.file : file;
            String str23 = (i3 & 4) != 0 ? generatedStyle.source : str2;
            int i6 = (i3 & 8) != 0 ? generatedStyle.count : i;
            String str24 = (i3 & 16) != 0 ? generatedStyle.missing : str3;
            String str25 = (i3 & 32) != 0 ? generatedStyle.review : str4;
            boolean z3 = (i3 & 64) != 0 ? generatedStyle.saved : z;
            String str26 = (i3 & 128) != 0 ? generatedStyle.id : str5;
            String str27 = (i3 & 256) != 0 ? generatedStyle.projectId : str6;
            String str28 = (i3 & 512) != 0 ? generatedStyle.projectName : str7;
            String str29 = (i3 & 1024) != 0 ? generatedStyle.author : str8;
            String str30 = (i3 & 2048) != 0 ? generatedStyle.entryType : str9;
            AiCaptureMethod aiCaptureMethod3 = (i3 & 4096) != 0 ? generatedStyle.method : aiCaptureMethod;
            String str31 = str22;
            File file4 = file3;
            long j3 = (i3 & 8192) != 0 ? generatedStyle.createdAt : j;
            int i7 = (i3 & 16384) != 0 ? generatedStyle.batchSize : i2;
            String str32 = (i3 & 32768) != 0 ? generatedStyle.originals : str10;
            if ((i3 & 65536) != 0) {
                str13 = str32;
                str12 = generatedStyle.savedFontId;
                j2 = j3;
                str14 = str23;
                i4 = i6;
                str15 = str24;
                str16 = str25;
                z2 = z3;
                str17 = str26;
                str18 = str27;
                str19 = str28;
                str20 = str29;
                str21 = str30;
                aiCaptureMethod2 = aiCaptureMethod3;
                i5 = i7;
                file2 = file4;
            } else {
                str12 = str11;
                str13 = str32;
                file2 = file4;
                j2 = j3;
                str14 = str23;
                i4 = i6;
                str15 = str24;
                str16 = str25;
                z2 = z3;
                str17 = str26;
                str18 = str27;
                str19 = str28;
                str20 = str29;
                str21 = str30;
                aiCaptureMethod2 = aiCaptureMethod3;
                i5 = i7;
            }
            return generatedStyle.copy(str31, file2, str14, i4, str15, str16, z2, str17, str18, str19, str20, str21, aiCaptureMethod2, j2, i5, str13, str12);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component10, reason: from getter */
        public final String getProjectName() {
            return this.projectName;
        }

        /* renamed from: component11, reason: from getter */
        public final String getAuthor() {
            return this.author;
        }

        /* renamed from: component12, reason: from getter */
        public final String getEntryType() {
            return this.entryType;
        }

        /* renamed from: component13, reason: from getter */
        public final AiCaptureMethod getMethod() {
            return this.method;
        }

        /* renamed from: component14, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        /* renamed from: component15, reason: from getter */
        public final int getBatchSize() {
            return this.batchSize;
        }

        /* renamed from: component16, reason: from getter */
        public final String getOriginals() {
            return this.originals;
        }

        /* renamed from: component17, reason: from getter */
        public final String getSavedFontId() {
            return this.savedFontId;
        }

        /* renamed from: component2, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* renamed from: component4, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* renamed from: component5, reason: from getter */
        public final String getMissing() {
            return this.missing;
        }

        /* renamed from: component6, reason: from getter */
        public final String getReview() {
            return this.review;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getSaved() {
            return this.saved;
        }

        /* renamed from: component8, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component9, reason: from getter */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ GeneratedStyle(java.lang.String r23, java.io.File r24, java.lang.String r25, int r26, java.lang.String r27, java.lang.String r28, boolean r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, com.example.xie.workbench.fonts.AiCaptureMethod r35, long r36, int r38, java.lang.String r39, java.lang.String r40, int r41, kotlin.jvm.internal.DefaultConstructorMarker r42) {
            /*
                r22 = this;
                r0 = r41
                r1 = r0 & 32
                java.lang.String r2 = ""
                if (r1 == 0) goto La
                r9 = r2
                goto Lc
            La:
                r9 = r28
            Lc:
                r1 = r0 & 64
                if (r1 == 0) goto L13
                r1 = 0
                r10 = r1
                goto L15
            L13:
                r10 = r29
            L15:
                r1 = r0 & 128(0x80, float:1.8E-43)
                if (r1 == 0) goto L29
                java.util.UUID r1 = java.util.UUID.randomUUID()
                java.lang.String r1 = r1.toString()
                java.lang.String r3 = "toString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
                r11 = r1
                goto L2b
            L29:
                r11 = r30
            L2b:
                r1 = r0 & 256(0x100, float:3.59E-43)
                if (r1 == 0) goto L31
                r12 = r2
                goto L33
            L31:
                r12 = r31
            L33:
                r1 = r0 & 512(0x200, float:7.17E-43)
                if (r1 == 0) goto L39
                r13 = r2
                goto L3b
            L39:
                r13 = r32
            L3b:
                r1 = r0 & 1024(0x400, float:1.435E-42)
                if (r1 == 0) goto L41
                r14 = r2
                goto L43
            L41:
                r14 = r33
            L43:
                r1 = r0 & 2048(0x800, float:2.87E-42)
                if (r1 == 0) goto L49
                r15 = r2
                goto L4b
            L49:
                r15 = r34
            L4b:
                r1 = r0 & 4096(0x1000, float:5.74E-42)
                if (r1 == 0) goto L54
                com.example.xie.workbench.fonts.AiCaptureMethod r1 = com.example.xie.workbench.fonts.AiCaptureMethod.Scan
                r16 = r1
                goto L56
            L54:
                r16 = r35
            L56:
                r1 = r0 & 8192(0x2000, float:1.148E-41)
                if (r1 == 0) goto L5f
                r3 = 0
                r17 = r3
                goto L61
            L5f:
                r17 = r36
            L61:
                r1 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r1 == 0) goto L69
                r1 = 1
                r19 = r1
                goto L6b
            L69:
                r19 = r38
            L6b:
                r1 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L74
                r20 = r2
                goto L76
            L74:
                r20 = r39
            L76:
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 & r1
                if (r0 == 0) goto L7e
                r21 = r2
                goto L80
            L7e:
                r21 = r40
            L80:
                r3 = r22
                r4 = r23
                r5 = r24
                r6 = r25
                r7 = r26
                r8 = r27
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r20, r21)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.GeneratedStyle.<init>(java.lang.String, java.io.File, java.lang.String, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.example.xie.workbench.fonts.AiCaptureMethod, long, int, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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
    /* compiled from: FontWorkspace.kt */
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

        /* renamed from: component1, reason: from getter */
        public final String getProjectId() {
            return this.projectId;
        }

        /* renamed from: component2, reason: from getter */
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
            int hashCode = ((this.projectId.hashCode() * 31) + this.method.hashCode()) * 31;
            Set<String> set = this.batchIds;
            return hashCode + (set == null ? 0 : set.hashCode());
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
        Iterable withIndex = CollectionsKt.withIndex(fontWorkspace.getGeneratedStyles());
        ArrayList arrayList = new ArrayList();
        for (Object obj : withIndex) {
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

    /* renamed from: getGenerationVisual$app, reason: from getter */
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

    private final void installCommit(JSONObject record) {
        this.pendingCommit = new FontWorkspace$installCommit$1(record, this, record.getString("fontId"), record.getString("token"), record.getString("generationId"), null);
    }

    static /* synthetic */ void stageCommit$default(FontWorkspace fontWorkspace, FontManager.ImportedFont importedFont, JSONObject jSONObject, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        fontWorkspace.stageCommit(importedFont, jSONObject, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stageCommit(FontManager.ImportedFont font, JSONObject reservation, String resultId) {
        JSONObject put = new JSONObject().put("token", reservation.getString("reservationToken")).put("generationId", reservation.getString("generationId")).put("fontId", font.getId()).put("resultId", resultId);
        File parentFile = this.commitRecord.getBaseFile().getParentFile();
        Intrinsics.checkNotNull(parentFile);
        parentFile.mkdirs();
        FileOutputStream startWrite = this.commitRecord.startWrite();
        try {
            String jSONObject = put.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            byte[] bytes = jSONObject.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            startWrite.write(bytes);
            this.commitRecord.finishWrite(startWrite);
            Intrinsics.checkNotNull(put);
            installCommit(put);
        } catch (Exception e) {
            this.commitRecord.failWrite(startWrite);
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
        List<FontManager.ImportedFont> entries2 = FontManager.INSTANCE.entries();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : entries2) {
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
        GlyphProject project = project(true);
        return project != null ? new FormulaGlyphSettings(BundledFontCatalog.INSTANCE.migrateName(project.getFormulaFont()), project.getGlyphs()) : new FormulaGlyphSettings(null, null, 3, null);
    }

    private final Map<String, String> readSets(String name) {
        InputStream open = this.context.getAssets().open("fonts/" + name + ".json");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JSONArray jSONArray = new JSONArray(readText);
            IntRange until = RangesKt.until(0, jSONArray.length());
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(until, 10)), 16));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                Pair m451to = TuplesKt.m451to(jSONObject.getString("name"), jSONObject.getString("characters"));
                linkedHashMap.put(m451to.getFirst(), m451to.getSecond());
            }
            return linkedHashMap;
        } finally {
        }
    }

    public final GlyphProject project(boolean formula) {
        Object obj = null;
        if (!formula) {
            Iterator<T> it = getEntryProjects().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((GlyphProject) next).getId(), getSelectedProject())) {
                    obj = next;
                    break;
                }
            }
            return (GlyphProject) obj;
        }
        Iterator<T> it2 = getProjects().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            GlyphProject glyphProject = (GlyphProject) next2;
            if (Intrinsics.areEqual(glyphProject.getId(), getActiveFormula()) && glyphProject.getFormula()) {
                obj = next2;
                break;
            }
        }
        return (GlyphProject) obj;
    }

    public final boolean getIdentityConfirmed() {
        GlyphProject project = project(false);
        return project != null && Intrinsics.areEqual(project.getName(), StringsKt.trim((CharSequence) getNameInput()).toString()) && Intrinsics.areEqual(project.getAuthor(), StringsKt.trim((CharSequence) getAuthorInput()).toString()) && Intrinsics.areEqual(project.getEntryType(), getEntryType());
    }

    private final GlyphProject confirmed() {
        if (getIdentityConfirmed()) {
            return project(false);
        }
        fail("字体信息已变化，请先点确认");
        return null;
    }

    private final String key(boolean formula) {
        GlyphProject project = project(formula);
        if (project == null) {
            return null;
        }
        return project.getId() + ":" + character(formula);
    }

    public final char character(boolean formula) {
        return formula ? getFormulaCharacter() : getSelectedCharacter();
    }

    public final List<PenStroke> strokes(boolean formula) {
        Map<Character, List<PenStroke>> glyphs;
        List<PenStroke> list;
        String key = key(formula);
        if (key != null && (list = this.drafts.get(key)) != null) {
            return list;
        }
        GlyphProject project = project(formula);
        List<PenStroke> list2 = (project == null || (glyphs = project.getGlyphs()) == null) ? null : glyphs.get(Character.valueOf(character(formula)));
        return list2 == null ? CollectionsKt.emptyList() : list2;
    }

    public final boolean dirty(boolean formula) {
        GlyphProject project = project(formula);
        if (project != null) {
            SnapshotStateMap<String, List<PenStroke>> snapshotStateMap = this.drafts;
            if (!snapshotStateMap.isEmpty()) {
                for (Map.Entry<String, List<PenStroke>> entry : snapshotStateMap.entrySet()) {
                    String key = entry.getKey();
                    List<PenStroke> value = entry.getValue();
                    if (StringsKt.startsWith$default(key, project.getId() + ":", false, 2, (Object) null)) {
                        List<PenStroke> list = project.getGlyphs().get(Character.valueOf(StringsKt.last(key)));
                        if (list == null) {
                            list = CollectionsKt.emptyList();
                        }
                        if (!Intrinsics.areEqual(value, list)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void setStrokes(boolean formula, List<PenStroke> value) {
        String key;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing()) {
            return;
        }
        if ((formula || confirmed() != null) && (key = key(formula)) != null) {
            Map<String, List<List<PenStroke>>> map = this.history;
            List<List<PenStroke>> list = map.get(key);
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            map.put(key, CollectionsKt.takeLast(CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.listOf(strokes(formula))), 50));
            this.drafts.put(key, value);
        }
    }

    public final void addStroke(boolean formula, List<PenPoint> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.size() > 1) {
            setStrokes(formula, CollectionsKt.plus((Collection<? extends PenStroke>) strokes(formula), new PenStroke(value, null, null, 0, 14, null)));
        }
    }

    public final void undo(boolean formula) {
        String key = key(formula);
        if (key == null) {
            return;
        }
        List<List<PenStroke>> list = this.history.get(key);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        if (list.isEmpty()) {
            return;
        }
        this.drafts.put(key, CollectionsKt.last((List) list));
        this.history.put(key, CollectionsKt.dropLast(list, 1));
    }

    public final void erase(boolean formula, PenPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        List<PenStroke> strokes = strokes(formula);
        Integer num = null;
        float f = 0.04f;
        int i = 0;
        for (Object obj : strokes) {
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
                float hypot = (float) Math.hypot((point.getX() - penPoint.getX()) - (x * RangesKt.coerceIn(x2, 0.0f, 1.0f)), (point.getY() - penPoint.getY()) - (y * RangesKt.coerceIn(x2, 0.0f, 1.0f)));
                if (hypot < f) {
                    num = Integer.valueOf(i);
                    f = hypot;
                }
            }
            i = i2;
        }
        if (num != null) {
            int intValue = num.intValue();
            setStrokes(formula, CollectionsKt.plus((Collection) CollectionsKt.take(strokes, intValue), (Iterable) CollectionsKt.drop(strokes, intValue + 1)));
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
        GlyphProject project = project(formula);
        if (formula) {
            entryType = getFormulaType();
        } else if (project == null || (entryType = project.getEntryType()) == null) {
            entryType = getEntryType();
        }
        String str = (formula ? this.formulaSets : this.handwritingSets).get(entryType);
        if (str == null) {
            str = "";
        }
        String str2 = (project == null || (roots = project.getRoots()) == null) ? null : roots.get(entryType);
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
                return FontWorkspace.confirmEntry$lambda$84(FontWorkspace.this);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d6  */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit confirmEntry$lambda$84(com.example.xie.workbench.fonts.FontWorkspace r24) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.confirmEntry$lambda$84(com.example.xie.workbench.fonts.FontWorkspace):kotlin.Unit");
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
                return FontWorkspace.openProject$lambda$87(FontWorkspace.this, id);
            }
        });
    }

    static final Unit createFormula$lambda$90(FontWorkspace fontWorkspace, String str) {
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy()) {
            throw new IllegalStateException("Check failed.");
        }
        String validName = fontWorkspace.validName(str);
        List<GlyphProject> projects = fontWorkspace.getProjects();
        if (!(projects instanceof Collection) || !projects.isEmpty()) {
            for (GlyphProject glyphProject : projects) {
                if (glyphProject.getFormula() && StringsKt.equals(glyphProject.getName(), validName, true)) {
                    throw new IllegalArgumentException("方案名称已存在".toString());
                }
            }
        }
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        GlyphProject glyphProject2 = new GlyphProject(uuid, validName, true, null, null, null, null, null, null, null, null, null, null, null, null, false, 65528, null);
        fontWorkspace.change(CollectionsKt.plus((Collection<? extends GlyphProject>) fontWorkspace.getProjects(), glyphProject2), glyphProject2.getId());
        return Unit.INSTANCE;
    }

    public final void createFormula(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.createFormula$lambda$90(FontWorkspace.this, name);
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
        String validName = fontWorkspace.validName(str);
        List<GlyphProject> projects = fontWorkspace.getProjects();
        if (!(projects instanceof Collection) || !projects.isEmpty()) {
            for (GlyphProject glyphProject : projects) {
                if (glyphProject.getFormula() && !Intrinsics.areEqual(glyphProject.getId(), fontWorkspace.getActiveFormula()) && StringsKt.equals(glyphProject.getName(), validName, true)) {
                    throw new IllegalArgumentException("方案名称已存在".toString());
                }
            }
        }
        List<GlyphProject> projects2 = fontWorkspace.getProjects();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects2, 10));
        for (GlyphProject glyphProject2 : projects2) {
            if (Intrinsics.areEqual(glyphProject2.getId(), fontWorkspace.getActiveFormula())) {
                glyphProject2 = GlyphProject.copy$default(glyphProject2, null, validName, false, null, null, null, null, null, null, null, null, null, null, null, null, false, 65533, null);
            }
            arrayList.add(glyphProject2);
        }
        change$default(fontWorkspace, arrayList, null, 2, null);
        return Unit.INSTANCE;
    }

    public final void renameFormula(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.renameFormula$lambda$95(FontWorkspace.this, name);
            }
        });
    }

    static final Unit deleteProject$lambda$103(FontWorkspace fontWorkspace, boolean z) {
        String activeFormula;
        String libraryName;
        Object obj;
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy() || fontWorkspace.getCapturing()) {
            throw new IllegalStateException("Check failed.");
        }
        if (fontWorkspace.getHasPendingCommit()) {
            throw new IllegalStateException("请先重试额度确认".toString());
        }
        GlyphProject project = fontWorkspace.project(z);
        if (project == null) {
            throw new IllegalStateException("请选择字体".toString());
        }
        List<GlyphProject> projects = fontWorkspace.getProjects();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : projects) {
            if (!Intrinsics.areEqual(((GlyphProject) obj2).getId(), project.getId())) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (z) {
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((GlyphProject) obj).getFormula()) {
                    break;
                }
            }
            GlyphProject glyphProject = (GlyphProject) obj;
            activeFormula = glyphProject != null ? glyphProject.getId() : null;
            if (activeFormula == null) {
                activeFormula = "";
            }
        } else {
            activeFormula = fontWorkspace.getActiveFormula();
        }
        if (!z && (libraryName = project.getLibraryName()) != null) {
            FontManager.INSTANCE.remove(libraryName);
        }
        fontWorkspace.change(arrayList2, activeFormula);
        Set<String> keySet = fontWorkspace.drafts.keySet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : keySet) {
            if (StringsKt.startsWith$default((String) obj3, project.getId() + ":", false, 2, (Object) null)) {
                arrayList3.add(obj3);
            }
        }
        for (String str : CollectionsKt.toList(arrayList3)) {
            fontWorkspace.drafts.remove(str);
            fontWorkspace.history.remove(str);
        }
        if (!z) {
            Set<Integer> selectedStyles = fontWorkspace.getSelectedStyles();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : selectedStyles) {
                GeneratedStyle generatedStyle = (GeneratedStyle) CollectionsKt.getOrNull(fontWorkspace.getGeneratedStyles(), ((Number) obj4).intValue());
                if (!Intrinsics.areEqual(generatedStyle != null ? generatedStyle.getProjectId() : null, project.getId())) {
                    arrayList4.add(obj4);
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
                return FontWorkspace.deleteProject$lambda$103(FontWorkspace.this, formula);
            }
        });
    }

    static final Unit addRoots$lambda$109(FontWorkspace fontWorkspace, String str, boolean z) {
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy()) {
            throw new IllegalStateException("Check failed.");
        }
        if (str.length() > 4096) {
            throw new IllegalArgumentException("每次最多4096字".toString());
        }
        String str2 = str;
        for (int i = 0; i < str2.length(); i++) {
            char charAt = str2.charAt(i);
            if (CharsKt.isSurrogate(charAt) || (Character.isISOControl(charAt) && !CharsKt.isWhitespace(charAt))) {
                throw new IllegalArgumentException("含有不支持的字符".toString());
            }
        }
        GlyphProject project = fontWorkspace.project(z);
        if (project == null) {
            throw new IllegalStateException("请先确认字体信息".toString());
        }
        String formulaType = z ? fontWorkspace.getFormulaType() : project.getEntryType();
        String str3 = project.getRoots().get(formulaType);
        if (str3 == null) {
            str3 = "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str2.length(); i2++) {
            char charAt2 = str2.charAt(i2);
            if (!CharsKt.isWhitespace(charAt2)) {
                sb.append(charAt2);
            }
        }
        String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(str3 + sb.toString())), "", null, null, 0, null, null, 62, null);
        List<GlyphProject> projects = fontWorkspace.getProjects();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProject : projects) {
            if (Intrinsics.areEqual(glyphProject.getId(), project.getId())) {
                glyphProject = GlyphProject.copy$default(glyphProject, null, null, false, null, null, null, null, null, MapsKt.plus(glyphProject.getRoots(), TuplesKt.m451to(formulaType, joinToString$default)), null, null, null, null, null, null, false, 65279, null);
            }
            arrayList.add(glyphProject);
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
                return FontWorkspace.addRoots$lambda$109(FontWorkspace.this, text, formula);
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
        for (GlyphProject glyphProject : projects) {
            if (Intrinsics.areEqual(glyphProject.getId(), fontWorkspace2.getActiveFormula())) {
                arrayList = arrayList2;
                glyphProject = GlyphProject.copy$default(glyphProject, null, null, false, null, null, null, str2, null, null, null, null, null, null, null, null, false, 65471, null);
            } else {
                arrayList = arrayList2;
            }
            arrayList.add(glyphProject);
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
                return FontWorkspace.chooseFormulaFont$lambda$112(FontWorkspace.this, name);
            }
        });
    }

    static final Unit restoreFormula$lambda$115(FontWorkspace fontWorkspace) {
        if (!fontWorkspace.editable.invoke().booleanValue() || fontWorkspace.getBusy()) {
            throw new IllegalStateException("Check failed.");
        }
        GlyphProject project = fontWorkspace.project(true);
        Intrinsics.checkNotNull(project);
        char formulaCharacter = fontWorkspace.getFormulaCharacter();
        List<GlyphProject> projects = fontWorkspace.getProjects();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProject : projects) {
            if (Intrinsics.areEqual(glyphProject.getId(), project.getId())) {
                glyphProject = GlyphProject.copy$default(glyphProject, null, null, false, null, null, null, null, MapsKt.minus(glyphProject.getGlyphs(), Character.valueOf(formulaCharacter)), null, null, null, null, null, null, null, false, 65407, null);
            }
            arrayList.add(glyphProject);
        }
        change$default(fontWorkspace, arrayList, null, 2, null);
        String key = fontWorkspace.key(true);
        if (key != null) {
            fontWorkspace.drafts.remove(key);
            fontWorkspace.history.remove(key);
        }
        fontWorkspace.setStatus("已恢复内置字形");
        return Unit.INSTANCE;
    }

    public final void restoreFormula() {
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.restoreFormula$lambda$115(FontWorkspace.this);
            }
        });
    }

    private final GlyphProject applyDrafts(GlyphProject p, Character only) {
        AiInputSamples copy$default;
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
        Set keySet = linkedHashMap2.keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(StringsKt.last((String) it.next())));
        }
        Set set = CollectionsKt.toSet(arrayList);
        Set set2 = set;
        Set minus = SetsKt.minus((Set) p.getGenerated(), (Iterable) set2);
        Set plus = SetsKt.plus((Set) p.getUnsavedGlyphs(), (Iterable) set2);
        Set minus2 = SetsKt.minus((Set) p.getPhotoReview(), (Iterable) set2);
        if (p.getFormula()) {
            copy$default = p.getAiInputs();
        } else {
            AiInputSamples aiInputs = p.getAiInputs();
            Map<Character, List<PenStroke>> legacy = p.getAiInputs().getLegacy();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<Character, List<PenStroke>> entry4 : glyphs.entrySet()) {
                if (set.contains(Character.valueOf(entry4.getKey().charValue()))) {
                    linkedHashMap3.put(entry4.getKey(), entry4.getValue());
                }
            }
            copy$default = AiInputSamples.copy$default(aiInputs, null, null, null, MapsKt.plus(legacy, linkedHashMap3), 7, null);
        }
        return GlyphProject.copy$default(p, null, null, false, null, null, null, null, glyphs, null, minus, null, plus, null, minus2, copy$default, false, 38271, null);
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
                return FontWorkspace.complete$lambda$123(FontWorkspace.this, formula);
            }
        });
    }

    static final Unit complete$lambda$123(FontWorkspace fontWorkspace, boolean z) {
        GlyphProject project = fontWorkspace.project(z);
        if (project == null) {
            throw new IllegalStateException("请先确认字体信息".toString());
        }
        char character = fontWorkspace.character(z);
        if (!z && !fontWorkspace.getIdentityConfirmed()) {
            throw new IllegalStateException("字体信息已变化，请先点确认".toString());
        }
        if (fontWorkspace.strokes(z).isEmpty()) {
            throw new IllegalArgumentException("请先书写当前字符".toString());
        }
        GlyphProject applyDrafts = fontWorkspace.applyDrafts(project, Character.valueOf(character));
        run$default(fontWorkspace, "保存中…", null, new FontWorkspace$complete$1$3(fontWorkspace, fontWorkspace.getProjects(), fontWorkspace.key(z), fontWorkspace.characters(z), character, z, project, applyDrafts, fontWorkspace.getActiveFormula(), null), 2, null);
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
        GlyphProject project = formula ? project(true) : confirmed();
        if (project == null) {
            if (onSaved != null) {
                onSaved.invoke(false);
            }
        } else {
            if (formula || !publish || getPasswordInput().length() <= 0 || getPasswordInput().length() == 6) {
                run("保存中…", onSaved, new FontWorkspace$save$1(this, project, formula, publish, onSaved, null));
                return;
            }
            fail("下载密码需6位");
            if (onSaved != null) {
                onSaved.invoke(false);
            }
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
        run$default(this, "加载字体…", null, new FontWorkspace$loadCatalog$1(this, null), 2, null);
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

    public static /* synthetic */ void download$default(FontWorkspace fontWorkspace, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        fontWorkspace.download(z);
    }

    public final void download(boolean preview) {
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
        run$default(this, preview ? "加载预览…" : "下载字体…", null, new FontWorkspace$download$1(this, preview, selectedDownload, i, string, null), 2, null);
    }

    public static /* synthetic */ void startCapture$default(FontWorkspace fontWorkspace, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        fontWorkspace.startCapture(z, z2);
    }

    public final void startCapture(boolean formula, boolean ai) {
        Job launch$default;
        if (!this.editable.invoke().booleanValue() || getBusy()) {
            return;
        }
        GlyphProject project = formula ? project(true) : confirmed();
        if (project == null) {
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
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$startCapture$1(this, ai, project, formula, formulaType, formulaCharacter, passwordInput, null), 3, null);
        this.operation = launch$default;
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
        Job launch$default;
        FontCloudClient fontCloudClient = this.captureClient;
        if (fontCloudClient == null || (captureId = getCaptureId()) == null || (ch = this.captureCharacter) == null) {
            return;
        }
        char charValue = ch.charValue();
        setCapturePaused(false);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$pollCapture$1(this, captureId, ai, p, fontCloudClient, charValue, null), 3, null);
        this.captureJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x03ce A[LOOP:0: B:20:0x03c8->B:22:0x03ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object receiveFormulaCapture(com.example.xie.workbench.fonts.GlyphProject r39, org.json.JSONObject r40, com.example.xie.workbench.auth.FontCloudClient r41, java.lang.String r42, kotlin.coroutines.Continuation<? super java.lang.Boolean> r43) {
        /*
            Method dump skipped, instructions count: 1274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.receiveFormulaCapture(com.example.xie.workbench.fonts.GlyphProject, org.json.JSONObject, com.example.xie.workbench.auth.FontCloudClient, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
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
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$cancelCapture$1(z2, fontCloudClient, captureId, z, null), 3, null);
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
        GlyphProject confirmed;
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (confirmed = confirmed()) == null) {
            return;
        }
        if (confirmed.getLibraryName() == null) {
            fail("请先保存当前个人字体");
        } else {
            run$default(this, "准备连笔录入…", null, new FontWorkspace$startCursive$1(this, confirmed, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pollCursive(GlyphProject p) {
        String captureId;
        String libraryName;
        Job launch$default;
        FontCloudClient fontCloudClient = this.captureClient;
        if (fontCloudClient == null || (captureId = getCaptureId()) == null || (libraryName = p.getLibraryName()) == null) {
            return;
        }
        setCapturePaused(false);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$pollCursive$1(this, captureId, p, fontCloudClient, libraryName, null), 3, null);
        this.captureJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject uppercaseKeys(JSONObject o) {
        String str;
        JSONObject jSONObject = new JSONObject();
        Iterator<String> keys = o.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            Intrinsics.checkNotNull(next);
            if (next.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String valueOf = String.valueOf(next.charAt(0));
                Intrinsics.checkNotNull(valueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = valueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                StringBuilder append = sb.append((Object) upperCase);
                String substring = next.substring(1);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                str = append.append(substring).toString();
            } else {
                str = next;
            }
            jSONObject.put(str, uppercaseKeys$lambda$143$lambda$142$convert(this, o.get(next)));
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
    public final void saveComponents(String fontId, JSONObject snapshot) {
        JSONObject jSONObject;
        AtomicFile atomicFile = new AtomicFile(new File(this.context.getFilesDir(), "font-manager/components.json"));
        if (atomicFile.getBaseFile().exists()) {
            FileInputStream openRead = atomicFile.openRead();
            Intrinsics.checkNotNullExpressionValue(openRead, "openRead(...)");
            Reader inputStreamReader = new InputStreamReader(openRead, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String readText = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                jSONObject = new JSONObject(readText);
            } finally {
            }
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put(fontId, snapshot);
        FileOutputStream startWrite = atomicFile.startWrite();
        try {
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            byte[] bytes = jSONObject2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            startWrite.write(bytes);
            atomicFile.finishWrite(startWrite);
        } catch (Exception e) {
            atomicFile.failWrite(startWrite);
            throw e;
        }
    }

    public final void openComponents() {
        GlyphProject confirmed;
        if (!this.editable.invoke().booleanValue() || getBusy() || getCapturing() || (confirmed = confirmed()) == null) {
            return;
        }
        setComponentMode(true);
        run$default(this, "准备笔划部件录入…", null, new FontWorkspace$openComponents$1(this, confirmed, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, List<PenStroke>> componentInk(JSONObject snapshot) {
        JSONArray optJSONArray = snapshot.optJSONArray("samples");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        IntRange until = RangesKt.until(0, optJSONArray.length());
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(until, 10)), 16));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = optJSONArray.getJSONObject(((IntIterator) it).nextInt());
            String string = jSONObject.getString("itemId");
            GlyphJson glyphJson = GlyphJson.INSTANCE;
            JSONArray jSONArray = jSONObject.getJSONArray("strokes");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
            Pair m451to = TuplesKt.m451to(string, glyphJson.decode(jSONArray));
            linkedHashMap.put(m451to.getFirst(), m451to.getSecond());
        }
        if (linkedHashMap.size() != optJSONArray.length()) {
            throw new IllegalArgumentException("字根项目有重复记录".toString());
        }
        getComposer().validate(linkedHashMap);
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pollComponents(GlyphProject p) {
        FontCloudClient fontCloudClient;
        Job launch$default;
        String captureId = getCaptureId();
        if (captureId == null || (fontCloudClient = this.captureClient) == null) {
            return;
        }
        setCapturePaused(false);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$pollComponents$1(this, captureId, p, fontCloudClient, null), 3, null);
        this.captureJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|(1:(4:(1:(1:(6:12|13|14|15|16|17)(2:24|25))(6:26|27|28|29|30|(1:33)(4:32|15|16|17)))(8:37|38|39|40|41|(2:47|(2:49|(15:51|(1:53)|54|(2:57|55)|58|59|(3:63|60|61)|64|65|(1:67)|68|(2:70|(2:88|89)(2:74|(3:76|(2:82|83)(1:80)|81)(3:84|85|86)))|91|92|(2:94|95)(3:96|30|(0)(0)))(2:97|98)))|99|100)|21|22|23)(1:103))(4:116|(1:118)|110|111)|104|105|(4:107|(5:109|41|(4:43|45|47|(0))|99|100)|110|111)(2:112|113)))|119|6|(0)(0)|104|105|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0479, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x047a, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015a A[Catch: all -> 0x0479, TRY_LEAVE, TryCatch #1 {all -> 0x0479, blocks: (B:105:0x0153, B:107:0x015a, B:112:0x046c, B:113:0x0478), top: B:104:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x046c A[Catch: all -> 0x0479, TRY_ENTER, TryCatch #1 {all -> 0x0479, blocks: (B:105:0x0153, B:107:0x015a, B:112:0x046c, B:113:0x0478), top: B:104:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ef A[Catch: all -> 0x010a, TryCatch #3 {all -> 0x010a, blocks: (B:30:0x0389, B:39:0x00f9, B:41:0x019b, B:43:0x01ac, B:45:0x01be, B:47:0x01ce, B:49:0x01ef, B:51:0x01f9, B:53:0x01ff, B:54:0x0204, B:55:0x0225, B:57:0x022b, B:59:0x023a, B:60:0x0257, B:63:0x025f, B:65:0x0272, B:67:0x027e, B:68:0x0283, B:70:0x0293, B:74:0x02a7, B:76:0x02c0, B:78:0x02cc, B:81:0x02d7, B:82:0x02d4, B:85:0x02de, B:86:0x02ea, B:88:0x02eb, B:89:0x02f6, B:92:0x02f7, B:97:0x0452, B:98:0x045e, B:99:0x045f, B:100:0x046b), top: B:38:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object syncComponents(com.example.xie.workbench.fonts.GlyphProject r37, java.lang.String r38, com.example.xie.workbench.auth.FontCloudClient r39, kotlin.coroutines.Continuation<? super kotlin.Unit> r40) {
        /*
            Method dump skipped, instructions count: 1153
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.syncComponents(com.example.xie.workbench.fonts.GlyphProject, java.lang.String, com.example.xie.workbench.auth.FontCloudClient, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void syncComponents$lambda$155$checkIdentity(FontWorkspace fontWorkspace, String str, GlyphProject glyphProject) {
        GlyphProject project;
        if (!Intrinsics.areEqual(fontWorkspace.getCaptureId(), str) || !fontWorkspace.captureComponent || !fontWorkspace.editable.invoke().booleanValue() || !Intrinsics.areEqual(fontWorkspace.serverUrl.invoke(), fontWorkspace.componentServer) || !fontWorkspace.getIdentityConfirmed() || (project = fontWorkspace.project(false)) == null || !Intrinsics.areEqual(project.getId(), glyphProject.getId()) || !Intrinsics.areEqual(project.getName(), glyphProject.getName()) || !Intrinsics.areEqual(project.getAuthor(), glyphProject.getAuthor())) {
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
        Job launch$default;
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
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$finishComponents$1(this, glyphProject, captureId, fontCloudClient, styleCount, closeMode, onFinished, null), 3, null);
            this.operation = launch$default;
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

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
    
        if (r1 != r8.entitlementRevision) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a4, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009f, code lost:
    
        setEntitlementLoading(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (r1 == r8.entitlementRevision) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081 A[Catch: all -> 0x0031, Exception -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:13:0x0078, B:15:0x0081, B:24:0x0090, B:26:0x0094, B:28:0x0098, B:31:0x00a5), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:13:0x0078, B:15:0x0081, B:24:0x0090, B:26:0x0094, B:28:0x0098, B:31:0x00a5), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5 A[Catch: all -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:13:0x0078, B:15:0x0081, B:24:0x0090, B:26:0x0094, B:28:0x0098, B:31:0x00a5), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshEntitlement(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.example.xie.workbench.fonts.FontWorkspace$refreshEntitlement$1
            if (r0 == 0) goto L14
            r0 = r9
            com.example.xie.workbench.fonts.FontWorkspace$refreshEntitlement$1 r0 = (com.example.xie.workbench.fonts.FontWorkspace$refreshEntitlement$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.example.xie.workbench.fonts.FontWorkspace$refreshEntitlement$1 r0 = new com.example.xie.workbench.fonts.FontWorkspace$refreshEntitlement$1
            r0.<init>(r8, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            int r1 = r0.I$0
            java.lang.Object r0 = r0.L$0
            com.example.xie.workbench.auth.FontCloudClient r0 = (com.example.xie.workbench.auth.FontCloudClient) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            goto L78
        L31:
            r9 = move-exception
            goto La6
        L34:
            r9 = move-exception
            goto L90
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = r8.entitlementRevision
            int r9 = r9 + r4
            r8.entitlementRevision = r9
            r2 = 0
            r8.setEntitlement(r2)
            r8.setEntitlementLoading(r4)
            r8.setEntitlementError(r3)
            kotlin.jvm.functions.Function0<com.example.xie.workbench.auth.FontCloudClient> r5 = r8.cloud     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            java.lang.Object r5 = r5.invoke()     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            com.example.xie.workbench.auth.FontCloudClient r5 = (com.example.xie.workbench.auth.FontCloudClient) r5     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            com.example.xie.workbench.fonts.FontWorkspace$refreshEntitlement$result$1 r7 = new com.example.xie.workbench.fonts.FontWorkspace$refreshEntitlement$result$1     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            r7.<init>(r5, r2)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            r0.I$0 = r9     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            r0.label = r4     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8d
            if (r0 != r1) goto L76
            return r1
        L76:
            r1 = r9
            r9 = r0
        L78:
            org.json.JSONObject r9 = (org.json.JSONObject) r9     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            com.example.xie.workbench.auth.FontCloudClientKt.aiFontGenerationsRemaining(r9)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            int r0 = r8.entitlementRevision     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            if (r1 != r0) goto L84
            r8.setEntitlement(r9)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
        L84:
            int r9 = r8.entitlementRevision
            if (r1 != r9) goto La2
            goto L9f
        L89:
            r0 = move-exception
            r1 = r9
            r9 = r0
            goto La6
        L8d:
            r0 = move-exception
            r1 = r9
            r9 = r0
        L90:
            boolean r0 = r9 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto La5
            int r9 = r8.entitlementRevision     // Catch: java.lang.Throwable -> L31
            if (r1 != r9) goto L9b
            r8.setEntitlementError(r4)     // Catch: java.lang.Throwable -> L31
        L9b:
            int r9 = r8.entitlementRevision
            if (r1 != r9) goto La2
        L9f:
            r8.setEntitlementLoading(r3)
        La2:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        La5:
            throw r9     // Catch: java.lang.Throwable -> L31
        La6:
            int r0 = r8.entitlementRevision
            if (r1 != r0) goto Lad
            r8.setEntitlementLoading(r3)
        Lad:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.refreshEntitlement(kotlin.coroutines.Continuation):java.lang.Object");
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
        run$default(this, "创建额度订单…", null, new FontWorkspace$createOrder$1(i, this, provider, quantity, null), 2, null);
    }

    public final void refreshOrder() {
        JSONObject paymentOrder = getPaymentOrder();
        if (paymentOrder == null || getBusy()) {
            return;
        }
        run$default(this, "查询订单…", null, new FontWorkspace$refreshOrder$1(this, this.fontPurchaseRevision, paymentOrder, null), 2, null);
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
        JSONObject optJSONObject = reservation.optJSONObject("entitlement");
        if (optJSONObject != null) {
            updateEntitlement(optJSONObject);
        }
        if (reservation.optBoolean("granted")) {
            return true;
        }
        String optString = reservation.optString("message");
        if (StringsKt.isBlank(optString)) {
            optString = "造字额度不足，请先购买额度";
        }
        String str = optString;
        setError(str);
        setStatus(null);
        if (!reservation.optBoolean("requiresPayment", true)) {
            return false;
        }
        openFontPurchase(str, remaining);
        return false;
    }

    public final void saveCapturedGlyphs$app(String projectId, Map<Character, ? extends List<PenStroke>> additions, boolean formula) {
        Object obj;
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        Intrinsics.checkNotNullParameter(additions, "additions");
        Collection<? extends List<PenStroke>> values = additions.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            Iterator<T> it = values.iterator();
            while (it.hasNext()) {
                if (((List) it.next()).isEmpty()) {
                    throw new IllegalArgumentException("手机返回了空字形，请重新录入".toString());
                }
            }
        }
        Iterator<T> it2 = getProjects().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (Intrinsics.areEqual(((GlyphProject) obj).getId(), projectId)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        GlyphProject glyphProject = (GlyphProject) obj;
        if (glyphProject == null) {
            throw new IllegalStateException("录入字体已删除".toString());
        }
        GlyphProject copy$default = GlyphProject.copy$default(glyphProject, null, null, false, null, null, null, null, MapsKt.plus(glyphProject.getGlyphs(), additions), null, SetsKt.minus((Set) glyphProject.getGenerated(), (Iterable) additions.keySet()), null, SetsKt.plus((Set) glyphProject.getUnsavedGlyphs(), (Iterable) additions.keySet()), null, null, formula ? glyphProject.getAiInputs() : AiInputSamples.copy$default(glyphProject.getAiInputs(), MapsKt.plus(glyphProject.getAiInputs().getScan(), additions), null, null, null, 14, null), false, 46463, null);
        List<GlyphProject> projects = getProjects();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projects, 10));
        for (GlyphProject glyphProject2 : projects) {
            if (Intrinsics.areEqual(glyphProject2.getId(), projectId)) {
                glyphProject2 = copy$default;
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
        Job launch$default;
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
        GlyphProject confirmed = confirmed();
        if (confirmed == null) {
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
            scan = confirmed.getAiInputs().getScan();
        } else if (i == 2) {
            scan = confirmed.getAiInputs().getTemplate();
        } else if (i == 3) {
            scan = MapsKt.emptyMap();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            scan = getComposer().whole(map2);
        }
        Map<Character, List<PenStroke>> map3 = scan;
        Map<Character, List<PenStroke>> matchingOnly = method == AiCaptureMethod.Photo ? confirmed.getMatchingOnly() : map3;
        if (method == AiCaptureMethod.Template) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Character, List<PenStroke>> entry : map3.entrySet()) {
                if (!confirmed.getAiInputs().getTemplateReview().contains(Character.valueOf(entry.getKey().charValue()))) {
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
        String str = this.handwritingSets.get(confirmed.getEntryType());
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
            for (int i2 = 0; i2 < str3.length(); i2++) {
                if (map3.containsKey(Character.valueOf(str3.charAt(i2)))) {
                }
            }
            fail("当前字库已全部录入，请选择更大的字库");
            return;
        }
        Set<String> candidateSelection = getCandidateSelection();
        if (candidateSelection == null) {
            candidateSelection = CollectionsKt.toSet(getCandidateNames());
        }
        List sortedWith = CollectionsKt.sortedWith(CollectionsKt.toList(candidateSelection), StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        if (!z && sortedWith.isEmpty()) {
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
        List plus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList5);
        List<FontManager.ImportedFont> entries = FontManager.INSTANCE.entries();
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<T> it3 = entries.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((FontManager.ImportedFont) it3.next()).getFontName());
        }
        List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.plus((Collection) plus, (Iterable) arrayList6));
        IntRange until = RangesKt.until(0, count);
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it4 = until.iterator();
        while (it4.hasNext()) {
            int nextInt = ((IntIterator) it4).nextInt();
            ArrayList arrayList8 = arrayList7;
            String resultName$app$default = AiCaptureMethod.resultName$app$default(method, confirmed.getName(), nextInt, 0, 4, null);
            int i3 = 2;
            while (true) {
                List list = mutableList;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        if (StringsKt.equals((String) it5.next(), resultName$app$default, true)) {
                            break;
                        }
                    }
                }
                resultName$app$default = method.resultName$app(confirmed.getName(), nextInt, i3);
                i3++;
            }
            mutableList.add(resultName$app$default);
            arrayList8.add(resultName$app$default);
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
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$generateStyles$2(this, str2, z, count, arrayList7, map3, map, sortedWith, map2, confirmed, method, null), 3, null);
        this.generationJob = launch$default;
    }

    public final void retryCommit() {
        Function1<? super Continuation<? super Unit>, ? extends Object> function1 = this.pendingCommit;
        if (function1 == null || getBusy()) {
            return;
        }
        run$default(this, "重试额度确认…", null, new FontWorkspace$retryCommit$1(function1, this, null), 2, null);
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
        Job launch$default;
        GeneratedStyle generatedStyle = (GeneratedStyle) CollectionsKt.getOrNull(getGeneratedStyles(), index);
        if (generatedStyle == null) {
            return;
        }
        closeStylePreview();
        int i = this.stylePreviewRequest + 1;
        this.stylePreviewRequest = i;
        setStylePreviewIndex(Integer.valueOf(index));
        setStylePreviewLoading(true);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$previewStyle$1(i, this, index, generatedStyle, null), 3, null);
        this.stylePreviewJob = launch$default;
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
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        fontWorkspace.saveSelectedStyles(function0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x015a, code lost:
    
        fail(com.example.xie.workbench.fonts.FontWorkspaceKt.FONT_NAME_EXISTS_MESSAGE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0160, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void saveSelectedStyles(kotlin.jvm.functions.Function0<kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.saveSelectedStyles(kotlin.jvm.functions.Function0):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object markStyleSaved(java.lang.String r30, java.lang.String r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace.markStyleSaved(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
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
        Set minus = SetsKt.minus(CollectionsKt.toSet(arrayList2), (Iterable) set);
        List<GeneratedStyle> generatedStyles = getGeneratedStyles();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : generatedStyles) {
            if (!set.contains(((GeneratedStyle) obj).getId())) {
                arrayList3.add(obj);
            }
        }
        run$default(this, "删除生成记录…", null, new FontWorkspace$removeGenerationResults$1(this, arrayList3, removed, minus, null), 2, null);
    }

    public final void discardStyles$app() {
        if (getBusy() || getGenerating() || getHasPendingCommit() || getGeneratedStyles().isEmpty()) {
            return;
        }
        attempt(new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace.discardStyles$lambda$181(FontWorkspace.this);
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
        String obj = StringsKt.trim((CharSequence) name).toString();
        int length = obj.length();
        if (1 <= length && length < 33) {
            String str = obj;
            for (int i = 0; i < str.length(); i++) {
                if (!Character.isISOControl(str.charAt(i))) {
                }
            }
            return obj;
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
        Job launch$default;
        setBusy(true);
        setError(null);
        setStatus(label);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FontWorkspace$run$1(action, onFinished, this, null), 3, null);
        this.operation = launch$default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void run$default(FontWorkspace fontWorkspace, String str, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        fontWorkspace.run(str, function1, function12);
    }

    /* compiled from: FontWorkspace.kt */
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

        public final FontWorkspace forDemo$app(Context context, CoroutineScope scope, FontManagerPage page, String stepId) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(page, "page");
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            boolean z = false;
            List listOf = CollectionsKt.listOf((Object[]) new PenStroke[]{new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(0.53f, 0.19f), new PenPoint(0.46f, 0.5f), new PenPoint(0.22f, 0.79f)}), null, null, 0, 14, null), new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(0.5f, 0.39f), new PenPoint(0.6f, 0.6f), new PenPoint(0.81f, 0.79f)}), null, null, 0, 14, null)});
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
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            }, new FontProjectStore.Saved(CollectionsKt.listOf((Object[]) new GlyphProject[]{glyphProject, new GlyphProject("demo-recording", "我的手写体", false, "小金", null, null, null, MapsKt.mapOf(TuplesKt.m451to((char) 20154, listOf)), null, null, null, null, null, null, null, false, 65396, null), new GlyphProject("demo-ai", "手写字体示例", false, "小金", null, null, null, null, null, null, null, null, null, null, null, true, 32756, null)}), glyphProject.getId()));
            fontWorkspace.setPage(page);
            if (page == FontManagerPage.Recording) {
                fontWorkspace.setSelectedCharacter((char) 20154);
                if (CollectionsKt.listOf((Object[]) new String[]{"font_record_tab", "font_record_setup", "font_record_confirm"}).contains(stepId)) {
                    fontWorkspace.setSelectedProject(null);
                }
            }
            if (page == FontManagerPage.Download) {
                List listOf2 = CollectionsKt.listOf((Object[]) new JSONObject[]{new JSONObject().put("id", "demo-ink").put("fontName", "手写楷体示例").put("author", "小金").put("glyphCount", 6900).put("downloadCount", 128), new JSONObject().put("id", "demo-pen").put("fontName", "钢笔行书示例").put("author", "小金").put("glyphCount", 3500).put("downloadCount", 42).put("isPasswordProtected", true)});
                fontWorkspace.setDownloadQuery(Intrinsics.areEqual(stepId, "font_download_search") ? "楷体" : "");
                fontWorkspace.setDownloadSort(Intrinsics.areEqual(stepId, "font_download_sort") ? "latest" : "popular");
                if (Intrinsics.areEqual(fontWorkspace.getDownloadSort(), "latest")) {
                    arrayList = CollectionsKt.reversed(listOf2);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listOf2) {
                        String string = ((JSONObject) obj).getString("fontName");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        boolean z2 = z;
                        if (StringsKt.contains$default(string, fontWorkspace.getDownloadQuery(), z2, 2, (Object) null)) {
                            arrayList2.add(obj);
                        }
                        z = z2;
                    }
                    arrayList = arrayList2;
                }
                fontWorkspace.setCatalog(arrayList);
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
