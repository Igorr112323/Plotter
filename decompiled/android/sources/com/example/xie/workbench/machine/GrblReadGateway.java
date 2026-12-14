package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.writing.TrialWritePolicy;
import com.google.android.gms.actions.SearchIntents;
import java.io.Closeable;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010#\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0005\n\u0002\b\u001c\b\u0001\u0018\u0000 \u009a\u00022\u00020\u0001:\f\u0095\u0002\u0096\u0002\u0097\u0002\u0098\u0002\u0099\u0002\u009a\u0002Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012:\b\u0002\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010O\u001a\u00020\u001eH\u0000¢\u0006\u0002\bPJ\u000f\u0010y\u001a\u0004\u0018\u00010NH\u0000¢\u0006\u0002\bzJ\b\u0010{\u001a\u00020\u0011H\u0002J\r\u0010|\u001a\u00020\u0011H\u0000¢\u0006\u0002\b}J\u0019\u0010\u0086\u0001\u001a\u00020\u00112\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0082\bJ\u001b\u0010\u0088\u0001\u001a\u00020\u00112\u0007\u0010\u0089\u0001\u001a\u00020\u000f2\u0007\u0010\u0087\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u008a\u0001\u001a\u00020\u000f2\t\b\u0002\u0010\u008b\u0001\u001a\u00020,J\u000f\u0010\u008f\u0001\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u000bJ0\u0010\u0090\u0001\u001a\u00020\u00112\r\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u000bJ\u000f\u0010\u0096\u0001\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u000bJ\u0016\u0010\u0097\u0001\u001a\u00020\u00112\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"J\u0012\u0010\u0098\u0001\u001a\u0004\u0018\u00010X2\u0007\u0010\u0099\u0001\u001a\u00020\u000fJ\u0007\u0010\u009a\u0001\u001a\u00020\u000bJ\u0012\u0010\u009b\u0001\u001a\u00020\u00112\u0007\u0010\u009c\u0001\u001a\u00020XH\u0002J\u0012\u0010\u009d\u0001\u001a\u00020\u000b2\u0007\u0010\u0099\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u009e\u0001\u001a\u00020\u000b2\u0007\u0010\u0099\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u009f\u0001\u001a\u00020\u0011H\u0002J\u001c\u0010 \u0001\u001a\u00020\u00112\b\u0010¡\u0001\u001a\u00030¢\u00012\u0007\u0010£\u0001\u001a\u00020,H\u0002J\t\u0010¤\u0001\u001a\u00020\u0011H\u0002J\u0019\u0010¥\u0001\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001c\u0010¦\u0001\u001a\u00020,2\b\u0010¡\u0001\u001a\u00030¢\u00012\u0007\u0010§\u0001\u001a\u00020,H\u0002J\u001c\u0010¨\u0001\u001a\u00020\u00112\b\u0010©\u0001\u001a\u00030¢\u00012\u0007\u0010§\u0001\u001a\u00020,H\u0002J+\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\b\u0010ª\u0001\u001a\u00030«\u00012\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0086@¢\u0006\u0003\u0010¬\u0001J.\u0010\u00ad\u0001\u001a\u00030®\u00012\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0080@¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0013\u0010²\u0001\u001a\u00020\u000b2\b\u0010O\u001a\u0004\u0018\u00010\u001eH\u0002JL\u0010³\u0001\u001a\u00020o2\u0007\u0010´\u0001\u001a\u00020\u000b2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u000b\b\u0002\u0010µ\u0001\u001a\u0004\u0018\u00010\u001e2\u0015\b\u0002\u0010¶\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110DH\u0086@¢\u0006\u0003\u0010·\u0001J\u001f\u0010¸\u0001\u001a\u00020X2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010¹\u0001J\u0019\u0010º\u0001\u001a\u00020X2\u0007\u0010»\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0003\u0010¼\u0001J\u008a\u0001\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\n\u0010ª\u0001\u001a\u0005\u0018\u00010«\u00012\t\b\u0002\u0010§\u0001\u001a\u00020\b2\u000b\b\u0002\u0010¾\u0001\u001a\u0004\u0018\u00010\u000f2\u000f\b\u0002\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\t\b\u0002\u0010¿\u0001\u001a\u00020\u000b2\u000b\b\u0002\u0010µ\u0001\u001a\u0004\u0018\u00010\u001e2\u000b\b\u0002\u0010À\u0001\u001a\u0004\u0018\u00010\u000f2\u000b\b\u0002\u0010Á\u0001\u001a\u0004\u0018\u00010\u001e2\u000b\b\u0002\u0010Â\u0001\u001a\u0004\u0018\u00010\u001eH\u0082@¢\u0006\u0003\u0010Ã\u0001J*\u0010Ä\u0001\u001a\u00020\u000b2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0086@¢\u0006\u0003\u0010±\u0001J(\u0010Å\u0001\u001a\u00020\u00112\u0007\u0010Æ\u0001\u001a\u00020\u000b2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010Ç\u0001J&\u0010È\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\"2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010¹\u0001JL\u0010Ê\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\"2\u000e\u0010Ë\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\"2\u0014\u0010Ì\u0001\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000f0Í\u00012\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010Î\u0001JN\u0010Ï\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\"2\u0010\u0010Ë\u0001\u001a\u000b\u0012\u0005\u0012\u00030É\u0001\u0018\u00010\"2\u0014\u0010Ì\u0001\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000f0Í\u00012\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0082@¢\u0006\u0003\u0010Î\u0001J(\u0010Ð\u0001\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\u0007\u0010Ò\u0001\u001a\u0002052\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u001f\u0010Ô\u0001\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u001f\u0010Õ\u0001\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u0019\u0010Ö\u0001\u001a\u00020\u00112\u0007\u0010»\u0001\u001a\u00020\u001e2\u0007\u0010Ò\u0001\u001a\u000205J\t\u0010×\u0001\u001a\u00020\u0011H\u0002J\t\u0010Ü\u0001\u001a\u00020\u0011H\u0002J\u0013\u0010Ý\u0001\u001a\u00020\u00112\b\u0010©\u0001\u001a\u00030¢\u0001H\u0002J\u0013\u0010Þ\u0001\u001a\u00030¢\u00012\u0007\u0010ß\u0001\u001a\u00020\u000fH\u0002Jj\u0010à\u0001\u001a\u00020\u000b2\t\b\u0002\u0010§\u0001\u001a\u00020\b2\u000b\b\u0002\u0010á\u0001\u001a\u0004\u0018\u00010,2+\b\u0002\u0010â\u0001\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010ã\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\n2\u0013\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00110DH\u0086@¢\u0006\u0003\u0010æ\u0001J0\u0010ç\u0001\u001a\u00020\u000b2\t\b\u0002\u0010§\u0001\u001a\u00020\b2\u0013\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00110DH\u0086@¢\u0006\u0003\u0010è\u0001J4\u0010é\u0001\u001a\u00020\u00112\u0007\u0010ê\u0001\u001a\u00020\u001e2\u0007\u0010ë\u0001\u001a\u00020\b2\u0007\u0010ì\u0001\u001a\u00020,2\u0007\u0010§\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010í\u0001Jo\u0010î\u0001\u001a\u00020\u000b2\u0007\u0010§\u0001\u001a\u00020\b2\t\u0010á\u0001\u001a\u0004\u0018\u00010,2\u0007\u0010ï\u0001\u001a\u00020\u000b2\u0013\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00110D2+\b\u0002\u0010â\u0001\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010ã\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\nH\u0082@¢\u0006\u0003\u0010ð\u0001J$\u0010ñ\u0001\u001a\u00020\u00112\u0007\u0010ò\u0001\u001a\u00020,2\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0086@¢\u0006\u0003\u0010ó\u0001J\u0007\u0010ô\u0001\u001a\u00020\u0011J\u0007\u0010õ\u0001\u001a\u00020\u0011J\u0010\u0010ö\u0001\u001a\u00020\u0011H\u0086@¢\u0006\u0003\u0010÷\u0001J_\u0010ø\u0001\u001a\u00020\u000b2\t\b\u0002\u0010ù\u0001\u001a\u00020,2\u0015\b\u0002\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00110D2+\b\u0002\u0010â\u0001\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010ã\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\nH\u0082@¢\u0006\u0003\u0010ú\u0001J\u0007\u0010û\u0001\u001a\u00020\u0011J\u0007\u0010ü\u0001\u001a\u00020\u0017J\t\u0010ý\u0001\u001a\u00020\u000bH\u0002J\u001b\u0010þ\u0001\u001a\u00020\u00112\u0007\u00100\u001a\u00030ÿ\u00012\u0007\u0010\u0080\u0002\u001a\u00020\u000fH\u0002J\u0007\u0010\u0081\u0002\u001a\u00020\u000bJ\u0019\u0010\u0082\u0002\u001a\u00020X2\u0007\u0010§\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010\u0083\u0002J\"\u0010\u0084\u0002\u001a\u00020\u00112\u0007\u0010§\u0001\u001a\u00020\b2\u0007\u0010ë\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010\u0085\u0002J\u001b\u0010\u0086\u0002\u001a\u00020\u000b2\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0086@¢\u0006\u0003\u0010\u0083\u0002J\u0013\u0010\u0087\u0002\u001a\u00020\u000b2\b\u0010O\u001a\u0004\u0018\u00010\u001eH\u0002J'\u0010\u0088\u0002\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u001e2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010\u0089\u0002J\u0018\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u00112\u0007\u0010\u008b\u0002\u001a\u00020N¢\u0006\u0003\u0010\u008c\u0002J \u0010\u008d\u0002\u001a\u0004\u0018\u00010\u00112\r\u0010\u008e\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0003\u0010\u008f\u0002J'\u0010\u0090\u0002\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u001e2\u0007\u0010\u008b\u0002\u001a\u00020N2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J%\u0010\u0091\u0002\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\u0006\u0010O\u001a\u00020\u001e2\t\u0010Ò\u0001\u001a\u0004\u0018\u000105H\u0002J2\u0010\u0092\u0002\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\u0006\u0010O\u001a\u00020\u001e2\t\u0010Ò\u0001\u001a\u0004\u0018\u0001052\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u0007\u0010\u0093\u0002\u001a\u00020\u0011J\t\u0010\u0094\u0002\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00060\u0019j\u0002`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u0016\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010(\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u00103R\u000e\u0010;\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010<\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u00103R\u000e\u0010>\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010DX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010T\u001a\u00020S2\u0006\u00100\u001a\u00020S@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR(\u0010W\u001a\u0010\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u0011\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010F\"\u0004\bZ\u0010HR\u000e\u0010[\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010]\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b^\u00103R\u0011\u0010_\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b`\u00103R\u0011\u0010a\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bb\u00103R\u000e\u0010c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010d\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010eR\u0016\u0010f\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010g\u001a\u00020\b2\u0006\u00100\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u001c\u0010j\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0016\u0010m\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010n\u001a\u0004\u0018\u00010oX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010q\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010r\u001a\u00020\b2\u0006\u00100\u001a\u00020\b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bs\u0010iR\u001c\u0010t\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bu\u0010lR\u0016\u0010v\u001a\u0004\u0018\u00010o8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u000e\u0010~\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0080\u0001\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u008d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u008d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0094\u0001\u001a\u00020\u000f8F¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010*R\u0013\u0010Ø\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\bÙ\u0001\u00103R\u0016\u0010Ú\u0001\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0001\u00103¨\u0006\u009b\u0002"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway;", "Ljava/io/Closeable;", "serial", "Lcom/example/xie/workbench/machine/SerialBytes;", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/machine/DeviceTransport;", "diagnosticSession", "Lkotlin/Function0;", "", "wireLog", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "outgoing", "", "message", "", "<init>", "(Lcom/example/xie/workbench/machine/SerialBytes;Lcom/example/xie/workbench/machine/DeviceTransport;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "gate", "Lkotlinx/coroutines/sync/Mutex;", "writeLock", "", "pending", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "lines", "Lkotlin/collections/ArrayDeque;", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "maintenanceActive", "stoppedPlan", "stoppedMachinePosition", "", "", "stoppedResetGeneration", "Ljava/lang/Long;", "stoppedResetFirmware", "stopRecoveryFault", "stopRecoveryBlockReason", "getStopRecoveryBlockReason", "()Ljava/lang/String;", "pendingMotionAcks", "", "motionWriteFailed", "armedStopRecoveryId", "boundaryStopping", "value", "stoppedAtCommandBoundary", "getStoppedAtCommandBoundary", "()Z", "permit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "valid", "nextLine", "pageStarted", "hasDispatchedWriting", "getHasDispatchedWriting$app", "stopped", "paused", "getPaused", "holdRequested", "queuedPause", "queuedResume", "pauseSequence", "pauseRequestedAt", "onPauseDiagnostic", "Lkotlin/Function1;", "getOnPauseDiagnostic$app", "()Lkotlin/jvm/functions/Function1;", "setOnPauseDiagnostic$app", "(Lkotlin/jvm/functions/Function1;)V", "pausedPosition", "Lcom/example/xie/workbench/machine/GrblReadGateway$PausedPosition;", "plannedPauseEndpoint", "Lcom/example/xie/workbench/machine/GrblReadGateway$PlannedPauseEndpoint;", "plannedStopReturnFrame", "Lcom/example/xie/workbench/machine/MachineFrame;", "parent", "plannedStopReturnFrame$app", "resumeDeadline", "realtimeStatusVersion", "Lcom/example/xie/workbench/machine/ControllerDialect;", "dialect", "getDialect", "()Lcom/example/xie/workbench/machine/ControllerDialect;", "onStatus", "Lcom/example/xie/workbench/machine/GrblStatus;", "getOnStatus", "setOnStatus", "reportInches", "fixedMillimetreReports", "requiresCommandBoundaryStop", "getRequiresCommandBoundaryStop", "supportsReliablePause", "getSupportsReliablePause", "supportsQueuedPause", "getSupportsQueuedPause", "assumeMachineIsWork", "hardLimitsEnabled", "Ljava/lang/Boolean;", "firmwareInformation", "controllerGeneration", "getControllerGeneration", "()J", "cachedFirmwareInformation", "getCachedFirmwareInformation$app", "()Ljava/util/List;", "settingsSnapshot", "modalSnapshot", "Lcom/example/xie/workbench/machine/GrblMotionModal;", "statusReceivedAt", "lastCompleteIdleRaw", "lastStatusQueryStartedAt", "getLastStatusQueryStartedAt$app", "cachedManualSettings", "getCachedManualSettings$app", "cachedManualModal", "getCachedManualModal$app", "()Lcom/example/xie/workbench/machine/GrblMotionModal;", "recentManualFrame", "recentManualFrame$app", "invalidateInspection", "invalidateIdleObservation", "invalidateIdleObservation$app", "diagnosticLock", "recentCommunication", "traceSession", "tracedStatus", "lastMotionSent", "lastMotionAck", "latestRawStatus", "nextWritingStatus", "trace", "detail", "recordPauseDiagnostic", "stage", "diagnosticSnapshot", "recentLines", "usedPermits", "", "usedLocalJobs", "setReportInches", "configureStatusReporting", "firmware", "settings", "requireUnits", "statusUnitDescription", "getStatusUnitDescription", "setAssumeMachineIsWork", "readLimitConfiguration", "parseStatus", "line", "isReportingInches", "checkMotionStatus", NotificationCompat.CATEGORY_STATUS, "acceptStatus", "matchesRequestedRealtimeState", "clearMotionBoundary", "appendBytes", "buffer", "", "count", "enqueuePending", "observeWire", "readSerial", "timeoutMs", "writeSerial", "bytes", SearchIntents.EXTRA_QUERY, "Lcom/example/xie/workbench/machine/GrblReadGateway$Query;", "(Lcom/example/xie/workbench/machine/GrblReadGateway$Query;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readMotionConfiguration", "Lcom/example/xie/workbench/machine/GrblReadGateway$MotionConfiguration;", "stillCurrent", "readMotionConfiguration$app", "(Lkotlin/jvm/functions/Function0;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allowsStoppedSetup", "prepareMotionModal", "synchronize", "stoppedParent", "observed", "(ZLkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmStationary", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCompletionStatus", "expected", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchange", "maintenanceCommand", "allowUnsupportedScale", "requiredReplyPrefix", "pausedInputBoundary", "completionInputBoundary", "(Lcom/example/xie/workbench/machine/GrblReadGateway$Query;JLjava/lang/String;Lkotlin/jvm/functions/Function0;ZLcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unlockAlarm", "synchronizeMode", "laser", "(ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readBoardSettings", "Lcom/example/xie/workbench/machine/BoardParameter;", "saveBoardSettings", "original", "edited", "", "(Ljava/util/List;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "boardSettingsTransaction", "arm", "candidate", "verified", "stillValid", "armTrial", "armLocalControl", "renewPermit", "checkAuthority", "supportsBufferedWriting", "getSupportsBufferedWriting", "supportsQueuedStopReturn", "getSupportsQueuedStopReturn$app", "resetMotionAckTracking", "writeMotionBytes", "checkedMotionBytes", "command", "sendWritingBuffered", "endExclusive", "stopReturn", "Lkotlin/coroutines/Continuation;", "Lcom/example/xie/workbench/machine/GrblReadGateway$QueuedStopReturn;", "onAcknowledged", "(JLjava/lang/Integer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendStopRecoveryBuffered", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reconcileBufferedCompletion", "active", "generation", "missing", "(Lcom/example/xie/workbench/machine/MotionPlan;JIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBuffered", "stopRecovery", "(JLjava/lang/Integer;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendNext", "index", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestHold", "requestQueuedPause", "awaitQueuedResume", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serveQueuedPause", "acceptedThrough", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hold", "resumeVerified", "latchStop", "writeStopByte", "", AnnotatedPrivateKey.LABEL, "abort", "freshStopStatus", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmStoppedInputBoundary", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopAfterHold", "allowsStoppedResetUnlock", "recoverStoppedResetAlarm", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyStoppedPosition", "frame", "(Lcom/example/xie/workbench/machine/MachineFrame;)Lkotlin/Unit;", "verifyStoppedMachinePosition", "current", "(Ljava/util/List;)Lkotlin/Unit;", "finishStopInPlace", "validateStopRecovery", "armStopRecovery", "finish", "close", "PausedPosition", "PlannedPauseEndpoint", "Query", "MotionConfiguration", "QueuedStopReturn", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class GrblReadGateway implements Closeable {
    private String armedStopRecoveryId;
    private volatile boolean assumeMachineIsWork;
    private volatile boolean boundaryStopping;
    private volatile long controllerGeneration;
    private final Object diagnosticLock;
    private final Function0<Long> diagnosticSession;
    private volatile ControllerDialect dialect;
    private volatile List<String> firmwareInformation;
    private volatile boolean fixedMillimetreReports;
    private final Mutex gate;
    private volatile Boolean hardLimitsEnabled;
    private volatile boolean holdRequested;
    private volatile String lastCompleteIdleRaw;
    private volatile int lastMotionAck;
    private volatile String lastMotionSent;
    private volatile long lastStatusQueryStartedAt;
    private volatile String latestRawStatus;
    private final ArrayDeque<String> lines;
    private boolean maintenanceActive;
    private volatile GrblMotionModal modalSnapshot;
    private boolean motionWriteFailed;
    private int nextLine;
    private long nextWritingStatus;
    private volatile Function1<? super String, Unit> onPauseDiagnostic;
    private volatile Function1<? super GrblStatus, Unit> onStatus;
    private volatile boolean pageStarted;
    private long pauseRequestedAt;
    private int pauseSequence;
    private volatile boolean paused;
    private volatile PausedPosition pausedPosition;
    private final StringBuilder pending;
    private volatile int pendingMotionAcks;
    private WritePermitVerifier.VerifiedPlan permit;
    private MotionPlan plan;
    private volatile PlannedPauseEndpoint plannedPauseEndpoint;
    private volatile boolean queuedPause;
    private volatile boolean queuedResume;
    private volatile long realtimeStatusVersion;
    private final ArrayDeque<String> recentCommunication;
    private volatile boolean reportInches;
    private volatile long resumeDeadline;
    private final SerialBytes serial;
    private volatile List<String> settingsSnapshot;
    private volatile long statusReceivedAt;
    private volatile String stopRecoveryFault;
    private volatile boolean stopped;
    private volatile boolean stoppedAtCommandBoundary;
    private List<Double> stoppedMachinePosition;
    private MotionPlan stoppedPlan;
    private List<String> stoppedResetFirmware;
    private Long stoppedResetGeneration;
    private Long traceSession;
    private String tracedStatus;
    private final DeviceTransport transport;
    private final Set<String> usedLocalJobs;
    private final Set<String> usedPermits;
    private Function0<Boolean> valid;
    private final Function2<Boolean, String, Unit> wireLog;
    private final Object writeLock;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex motionCoordinateWords = new Regex(" ([XYZ])(-?[0-9.]+)");
    private static final Set<String> readOnlyCommands = SetsKt.setOf((Object[]) new String[]{"$$", "$I", "$G", "$#"});
    private static final Set<String> modalCommands = SetsKt.setOf((Object[]) new String[]{"G21", "G54", "G90", "G94"});

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 1, 1, 1}, m457l = {1468, 1072}, m458m = "awaitQueuedResume", m459n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$awaitQueuedResume$2"}, m460s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class C21041 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C21041(Continuation<? super C21041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.awaitQueuedResume(this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$boardSettingsTransaction$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6}, m457l = {1468, 740, 741, 752, 753, 755, 759}, m458m = "boardSettingsTransaction", m459n = {"original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "fresh", "before", "now", "changes", "id", "value", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "fresh", "before", "now", "changes", "id", "value", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "fresh", "before", "now", "changes", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "fresh", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2"}, m460s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
    static final class C21051 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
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

        C21051(Continuation<? super C21051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.boardSettingsTransaction(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$confirmStationary$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, m457l = {1468, Videoio.CAP_PROP_XI_HDR_T1, Videoio.CAP_PROP_XI_HDR_T2, Videoio.CAP_PROP_XI_KNEEPOINT1, 568, 569}, m458m = "confirmStationary", m459n = {"stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "stillCurrent", "$this$withLock_u24default$iv", "firmware", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "stillCurrent", "$this$withLock_u24default$iv", "firmware", "settings", "reference", "latest", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "index", "$i$a$-repeat-GrblReadGateway$confirmStationary$2$2", "stillCurrent", "$this$withLock_u24default$iv", "firmware", "settings", "reference", "latest", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "index", "$i$a$-repeat-GrblReadGateway$confirmStationary$2$2"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "J$0", "L$0", "L$1", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$4", "I$5"})
    static final class C21061 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C21061(Continuation<? super C21061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.confirmStationary(null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$confirmStoppedInputBoundary$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, m457l = {1468, 1293}, m458m = "confirmStoppedInputBoundary", m459n = {"$this$withLock_u24default$iv", "timeoutMs", "generation", "$i$f$withLock", "$this$withLock_u24default$iv", "parent", "timeoutMs", "generation", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStoppedInputBoundary$2"}, m460s = {"L$0", "J$0", "J$1", "I$0", "L$0", "L$1", "J$0", "J$1", "I$0", "I$1"})
    static final class C21071 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C21071(Continuation<? super C21071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.confirmStoppedInputBoundary(0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 1, 1, 1, 1}, m457l = {1468, 1262}, m458m = "freshStopStatus", m459n = {"$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$freshStopStatus$2"}, m460s = {"L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "I$1"})
    static final class C21091 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C21091(Continuation<? super C21091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.freshStopStatus(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$prepareMotionModal$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, m457l = {1468, 500, 514, Videoio.CAP_PROP_XI_LENS_FOCUS_DISTANCE, Videoio.CAP_PROP_XI_LENS_FEATURE_SELECTOR, 519}, m458m = "prepareMotionModal", m459n = {"stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "synchronize", "$i$f$withLock", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "initial", "commands", "command", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "initial", "commands", "command", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "initial", "commands", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "initial", "commands", "verified", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation"}, m460s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "J$0"})
    static final class C21101 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C21101(Continuation<? super C21101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.prepareMotionModal(false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$query$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {1468, Videoio.CAP_PROP_XI_IMAGE_DATA_FORMAT}, m458m = SearchIntents.EXTRA_QUERY, m459n = {SearchIntents.EXTRA_QUERY, "$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", SearchIntents.EXTRA_QUERY, "$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$query$2"}, m460s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "J$0", "I$0", "I$1"})
    static final class C21111 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C21111(Continuation<? super C21111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.query(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$queryCompletionStatus$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 1, 1, 1, 1}, m457l = {1468, Videoio.CAP_PROP_XI_ROW_FPN_CORRECTION}, m458m = "queryCompletionStatus", m459n = {"expected", "$this$withLock_u24default$iv", "$i$f$withLock", "expected", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$queryCompletionStatus$2"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1"})
    static final class C21121 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C21121(Continuation<? super C21121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.queryCompletionStatus(null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$reconcileBufferedCompletion$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, m457l = {855, 861, 863}, m458m = "reconcileBufferedCompletion", m459n = {"active", "generation", "missing", "timeoutMs", "timeout", "active", "replies", "completion", "generation", "missing", "timeoutMs", "timeout", "index", "$i$a$-repeat-GrblReadGateway$reconcileBufferedCompletion$6", "active", "replies", "completion", "generation", "missing", "timeoutMs", "timeout", "index", "$i$a$-repeat-GrblReadGateway$reconcileBufferedCompletion$6"}, m460s = {"L$0", "J$0", "I$0", "J$1", "J$2", "L$0", "L$1", "L$2", "J$0", "I$0", "J$1", "J$2", "I$3", "I$4", "L$0", "L$1", "L$2", "J$0", "I$0", "J$1", "J$2", "I$3", "I$4"})
    static final class C21131 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C21131(Continuation<? super C21131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.reconcileBufferedCompletion(null, 0L, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$recoverStoppedResetAlarm$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8}, m457l = {1468, 1383, 1385, 1401, 1401, 1402, 1403, 1406, 1406}, m458m = "recoverStoppedResetAlarm", m459n = {"parent", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "it", "$i$a$-repeat-GrblReadGateway$recoverStoppedResetAlarm$2$8", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "it", "$i$a$-repeat-GrblReadGateway$recoverStoppedResetAlarm$2$8"}, m460s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$4", "I$5"})
    static final class C21141 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C21141(Continuation<? super C21141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.recoverStoppedResetAlarm(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$sendBuffered$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {1468, 873}, m458m = "sendBuffered", m459n = {"endExclusive", "onAcknowledged", "stopReturn", "$this$withLock_u24default$iv", "timeoutMs", "stopRecovery", "$i$f$withLock", "endExclusive", "onAcknowledged", "stopReturn", "$this$withLock_u24default$iv", "timeoutMs", "stopRecovery", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$sendBuffered$2"}, m460s = {"L$0", "L$1", "L$2", "L$3", "J$0", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0", "Z$0", "I$0", "I$1"})
    static final class C21151 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C21151(Continuation<? super C21151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.sendBuffered(0L, null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$sendNext$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {1468, PointerIconCompat.TYPE_HELP}, m458m = "sendNext", m459n = {"$this$withLock_u24default$iv", "index", "timeoutMs", "$i$f$withLock", "$this$withLock_u24default$iv", "index", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$sendNext$2"}, m460s = {"L$0", "I$0", "J$0", "I$1", "L$0", "I$0", "J$0", "I$1", "I$2"})
    static final class C21161 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C21161(Continuation<? super C21161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.sendNext(0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$serveQueuedPause$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, m457l = {1107, 1197, 1199, 1207, 1211, 1213, 1220}, m458m = "serveQueuedPause", m459n = {"onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "acceptedThrough", "needsInputBoundary", "generation", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", NotificationCompat.CATEGORY_STATUS, "pausedFrame", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", NotificationCompat.CATEGORY_STATUS, "pausedFrame", "frame", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", NotificationCompat.CATEGORY_STATUS, "pausedFrame", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", NotificationCompat.CATEGORY_STATUS, "pausedFrame", "next", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "restoredPen", "needsRestore"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "J$0", "D$0", "I$2", "I$3"})
    static final class C21171 extends ContinuationImpl {
        double D$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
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
        /* synthetic */ Object result;

        C21171(Continuation<? super C21171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.serveQueuedPause(0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7}, m457l = {1468, 700, 701, 704, 705, 705, 707, 711}, m458m = "synchronizeMode", m459n = {"stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback", "stillCurrent", "$this$withLock_u24default$iv", "settings", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback"}, m460s = {"L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "Z$0", "I$0", "I$1", "Z$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "Z$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2"})
    static final class C21191 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C21191(Continuation<? super C21191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.synchronizeMode(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$unlockAlarm$1 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, m457l = {1468, 673, 676, 677, 682, 683}, m458m = "unlockAlarm", m459n = {"stillCurrent", "$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "stillCurrent", "$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2", "stillCurrent", "$this$withLock_u24default$iv", "initial", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2", "stillCurrent", "$this$withLock_u24default$iv", "initial", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2", "stillCurrent", "$this$withLock_u24default$iv", "initial", "before", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2", "stillCurrent", "$this$withLock_u24default$iv", "initial", "before", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2"}, m460s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "I$1"})
    static final class C21201 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C21201(Continuation<? super C21201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrblReadGateway.this.unlockAlarm(null, 0L, this);
        }
    }

    static final boolean exchange$lambda$80() {
        return true;
    }

    static final boolean finish$lambda$267$lambda$266() {
        return false;
    }

    static final boolean latchStop$lambda$216() {
        return false;
    }

    static final boolean serveQueuedPause$stationary$196$lambda$191$lambda$189() {
        return false;
    }

    static final boolean valid$lambda$0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GrblReadGateway(SerialBytes serial, DeviceTransport transport, Function0<Long> diagnosticSession, Function2<? super Boolean, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(serial, "serial");
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(diagnosticSession, "diagnosticSession");
        this.serial = serial;
        this.transport = transport;
        this.diagnosticSession = diagnosticSession;
        this.wireLog = function2;
        this.gate = MutexKt.Mutex$default(false, 1, null);
        this.writeLock = new Object();
        this.pending = new StringBuilder();
        this.lines = new ArrayDeque<>();
        this.valid = new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GrblReadGateway.valid$lambda$0());
            }
        };
        this.dialect = ControllerDialect.GRBL;
        this.diagnosticLock = new Object();
        this.recentCommunication = new ArrayDeque<>();
        this.lastMotionSent = "未发送";
        this.lastMotionAck = -1;
        this.latestRawStatus = "未收到";
        this.usedPermits = new LinkedHashSet();
        this.usedLocalJobs = new LinkedHashSet();
    }

    public /* synthetic */ GrblReadGateway(SerialBytes serialBytes, DeviceTransport deviceTransport, C21031 c21031, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(serialBytes, (i & 2) != 0 ? DeviceTransport.USB : deviceTransport, (i & 4) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway.1
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : c21031, (i & 8) != 0 ? null : function2);
    }

    /* JADX INFO: renamed from: getStopRecoveryBlockReason, reason: from getter */
    public final String getStopRecoveryFault() {
        return this.stopRecoveryFault;
    }

    public final boolean getStoppedAtCommandBoundary() {
        return this.stoppedAtCommandBoundary;
    }

    /* JADX INFO: renamed from: getHasDispatchedWriting$app, reason: from getter */
    public final boolean getPageStarted() {
        return this.pageStarted;
    }

    public final boolean getPaused() {
        return this.paused;
    }

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$PausedPosition;", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "generation", "", "machine", "", "", "observedAt", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;JLjava/util/List;J)V", "getPlan", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getGeneration", "()J", "getMachine", "()Ljava/util/List;", "getObservedAt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class PausedPosition {
        private final long generation;
        private final List<Double> machine;
        private final long observedAt;
        private final MotionPlan plan;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PausedPosition copy$default(PausedPosition pausedPosition, MotionPlan motionPlan, long j, List list, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = pausedPosition.plan;
            }
            if ((i & 2) != 0) {
                j = pausedPosition.generation;
            }
            if ((i & 4) != 0) {
                list = pausedPosition.machine;
            }
            if ((i & 8) != 0) {
                j2 = pausedPosition.observedAt;
            }
            List list2 = list;
            return pausedPosition.copy(motionPlan, j, list2, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        public final List<Double> component3() {
            return this.machine;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getObservedAt() {
            return this.observedAt;
        }

        public final PausedPosition copy(MotionPlan plan, long generation, List<Double> machine, long observedAt) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(machine, "machine");
            return new PausedPosition(plan, generation, machine, observedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PausedPosition)) {
                return false;
            }
            PausedPosition pausedPosition = (PausedPosition) other;
            return Intrinsics.areEqual(this.plan, pausedPosition.plan) && this.generation == pausedPosition.generation && Intrinsics.areEqual(this.machine, pausedPosition.machine) && this.observedAt == pausedPosition.observedAt;
        }

        public int hashCode() {
            return (((((this.plan.hashCode() * 31) + Long.hashCode(this.generation)) * 31) + this.machine.hashCode()) * 31) + Long.hashCode(this.observedAt);
        }

        public String toString() {
            return "PausedPosition(plan=" + this.plan + ", generation=" + this.generation + ", machine=" + this.machine + ", observedAt=" + this.observedAt + ")";
        }

        public PausedPosition(MotionPlan plan, long j, List<Double> machine, long j2) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(machine, "machine");
            this.plan = plan;
            this.generation = j;
            this.machine = machine;
            this.observedAt = j2;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final List<Double> getMachine() {
            return this.machine;
        }

        public final long getObservedAt() {
            return this.observedAt;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }
    }

    public final Function1<String, Unit> getOnPauseDiagnostic$app() {
        return this.onPauseDiagnostic;
    }

    public final void setOnPauseDiagnostic$app(Function1<? super String, Unit> function1) {
        this.onPauseDiagnostic = function1;
    }

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$PlannedPauseEndpoint;", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "generation", "", "frame", "Lcom/example/xie/workbench/machine/MachineFrame;", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;JLcom/example/xie/workbench/machine/MachineFrame;)V", "getPlan", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getGeneration", "()J", "getFrame", "()Lcom/example/xie/workbench/machine/MachineFrame;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class PlannedPauseEndpoint {
        private final MachineFrame frame;
        private final long generation;
        private final MotionPlan plan;

        public static /* synthetic */ PlannedPauseEndpoint copy$default(PlannedPauseEndpoint plannedPauseEndpoint, MotionPlan motionPlan, long j, MachineFrame machineFrame, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = plannedPauseEndpoint.plan;
            }
            if ((i & 2) != 0) {
                j = plannedPauseEndpoint.generation;
            }
            if ((i & 4) != 0) {
                machineFrame = plannedPauseEndpoint.frame;
            }
            return plannedPauseEndpoint.copy(motionPlan, j, machineFrame);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MachineFrame getFrame() {
            return this.frame;
        }

        public final PlannedPauseEndpoint copy(MotionPlan plan, long generation, MachineFrame frame) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(frame, "frame");
            return new PlannedPauseEndpoint(plan, generation, frame);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlannedPauseEndpoint)) {
                return false;
            }
            PlannedPauseEndpoint plannedPauseEndpoint = (PlannedPauseEndpoint) other;
            return Intrinsics.areEqual(this.plan, plannedPauseEndpoint.plan) && this.generation == plannedPauseEndpoint.generation && Intrinsics.areEqual(this.frame, plannedPauseEndpoint.frame);
        }

        public int hashCode() {
            return (((this.plan.hashCode() * 31) + Long.hashCode(this.generation)) * 31) + this.frame.hashCode();
        }

        public String toString() {
            return "PlannedPauseEndpoint(plan=" + this.plan + ", generation=" + this.generation + ", frame=" + this.frame + ")";
        }

        public PlannedPauseEndpoint(MotionPlan plan, long j, MachineFrame frame) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(frame, "frame");
            this.plan = plan;
            this.generation = j;
            this.frame = frame;
        }

        public final MachineFrame getFrame() {
            return this.frame;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }
    }

    public final MachineFrame plannedStopReturnFrame$app(MotionPlan parent) {
        MachineFrame frame;
        Intrinsics.checkNotNullParameter(parent, "parent");
        synchronized (this.writeLock) {
            PlannedPauseEndpoint plannedPauseEndpoint = this.plannedPauseEndpoint;
            frame = null;
            if (plannedPauseEndpoint != null) {
                if (!getRequiresCommandBoundaryStop() || this.plan != parent || !this.queuedPause || this.queuedResume || this.stopped || plannedPauseEndpoint.getPlan() != parent || plannedPauseEndpoint.getGeneration() != this.controllerGeneration) {
                    plannedPauseEndpoint = null;
                }
                if (plannedPauseEndpoint != null) {
                    frame = plannedPauseEndpoint.getFrame();
                }
            }
        }
        return frame;
    }

    public final ControllerDialect getDialect() {
        return this.dialect;
    }

    public final Function1<GrblStatus, Unit> getOnStatus() {
        return this.onStatus;
    }

    public final void setOnStatus(Function1<? super GrblStatus, Unit> function1) {
        this.onStatus = function1;
    }

    public final boolean getRequiresCommandBoundaryStop() {
        return this.fixedMillimetreReports && this.dialect == ControllerDialect.GRBL;
    }

    public final boolean getSupportsReliablePause() {
        return this.dialect.getSupportsRealtimeControl() && !getRequiresCommandBoundaryStop();
    }

    public final boolean getSupportsQueuedPause() {
        boolean z;
        synchronized (this.writeLock) {
            MotionPlan motionPlan = this.plan;
            z = false;
            if (motionPlan != null && !StringsKt.isBlank(motionPlan.getPathHash()) && motionPlan.getRecoveryFor() == null && !motionPlan.getSafety().getMode().getLaser()) {
                z = true;
            }
        }
        return z;
    }

    public final long getControllerGeneration() {
        return this.controllerGeneration;
    }

    public final List<String> getCachedFirmwareInformation$app() {
        return this.firmwareInformation;
    }

    /* JADX INFO: renamed from: getLastStatusQueryStartedAt$app, reason: from getter */
    public final long getLastStatusQueryStartedAt() {
        return this.lastStatusQueryStartedAt;
    }

    public final List<String> getCachedManualSettings$app() {
        return this.settingsSnapshot;
    }

    public final GrblMotionModal getCachedManualModal$app() {
        GrblMotionModal grblMotionModal = this.modalSnapshot;
        if (grblMotionModal == null || !grblMotionModal.setupCommands().isEmpty()) {
            return null;
        }
        return grblMotionModal;
    }

    public final MachineFrame recentManualFrame$app() {
        GrblStatus status;
        String str;
        GrblStatus status2;
        MachineFrame machineFrameFromCompleteOrNull;
        long j = this.statusReceivedAt;
        if (j == 0 || System.nanoTime() - j > 500000000 || (status = parseStatus(this.latestRawStatus)) == null || status.getIdleBlockReason() != null) {
            return null;
        }
        MachineFrame machineFrameFromCompleteOrNull2 = MachineFrame.INSTANCE.fromCompleteOrNull(status, isReportingInches());
        if (machineFrameFromCompleteOrNull2 != null) {
            return machineFrameFromCompleteOrNull2;
        }
        if (status.getMachinePosition() == null || status.getWorkPosition() != null || status.getWorkOffset() != null || StringsKt.contains$default((CharSequence) this.latestRawStatus, (CharSequence) "|WCO:", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) this.latestRawStatus, (CharSequence) "|WPos:", false, 2, (Object) null) || (str = this.lastCompleteIdleRaw) == null || (status2 = parseStatus(str)) == null || (machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(status2, isReportingInches())) == null) {
            return null;
        }
        return MachineFrame.INSTANCE.fromCompleteOrNull(GrblStatus.copy$default(status, null, null, null, machineFrameFromCompleteOrNull.getOffset(), null, null, null, null, 247, null), isReportingInches());
    }

    private final void invalidateInspection() {
        this.settingsSnapshot = null;
        this.modalSnapshot = null;
        this.statusReceivedAt = 0L;
        this.lastCompleteIdleRaw = null;
    }

    public final void invalidateIdleObservation$app() {
        synchronized (this.writeLock) {
            if (this.plan != null || this.maintenanceActive) {
                throw new IllegalStateException("请先结束当前操作".toString());
            }
            invalidateInspection();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void trace(Function0<String> detail) {
        Long l = (Long) this.diagnosticSession.invoke();
        if (l != null) {
            long jLongValue = l.longValue();
            synchronized (this.diagnosticLock) {
                Long l2 = (Long) this.diagnosticSession.invoke();
                if (l2 != null && l2.longValue() == jLongValue) {
                    Long l3 = this.traceSession;
                    if (l3 == null || l3.longValue() != jLongValue) {
                        this.traceSession = Long.valueOf(jLongValue);
                        this.recentCommunication.clear();
                        this.lastMotionSent = "未发送";
                        this.tracedStatus = null;
                    }
                    if (this.recentCommunication.size() == 64) {
                        this.recentCommunication.removeFirst();
                    }
                    this.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) detail.invoke()));
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    private final void recordPauseDiagnostic(String stage, String detail) {
        if (this.diagnosticSession.invoke() == null) {
            return;
        }
        long jNanoTime = this.pauseRequestedAt != 0 ? (System.nanoTime() - this.pauseRequestedAt) / AnimationKt.MillisToNanos : 0L;
        MotionPlan motionPlan = this.plan;
        Unit unit = null;
        String id = motionPlan != null ? motionPlan.getId() : null;
        if (id == null) {
            id = "";
        }
        String str = "任务=" + id + "；第" + this.pauseSequence + "次；请求后" + jNanoTime + "ms；" + stage + "；" + detail;
        Long l = (Long) this.diagnosticSession.invoke();
        if (l != null) {
            long jLongValue = l.longValue();
            synchronized (this.diagnosticLock) {
                Long l2 = (Long) this.diagnosticSession.invoke();
                if (l2 != null && l2.longValue() == jLongValue) {
                    Long l3 = this.traceSession;
                    if (l3 == null || l3.longValue() != jLongValue) {
                        this.traceSession = Long.valueOf(jLongValue);
                        this.recentCommunication.clear();
                        this.lastMotionSent = "未发送";
                        this.tracedStatus = null;
                    }
                    if (this.recentCommunication.size() == 64) {
                        this.recentCommunication.removeFirst();
                    }
                    this.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停核对 " + str)));
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            GrblReadGateway grblReadGateway = this;
            Function1<? super String, Unit> function1 = this.onPauseDiagnostic;
            if (function1 != null) {
                function1.invoke(str);
                unit = Unit.INSTANCE;
            }
            Result.m8696constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static /* synthetic */ String diagnosticSnapshot$default(GrblReadGateway grblReadGateway, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 64;
        }
        return grblReadGateway.diagnosticSnapshot(i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0097  */
    public final String diagnosticSnapshot(int recentLines) {
        String str;
        synchronized (this.diagnosticLock) {
            Long lInvoke = this.diagnosticSession.invoke();
            if (lInvoke != null) {
                long jLongValue = lInvoke.longValue();
                Long l = this.traceSession;
                if (l == null || jLongValue != l.longValue()) {
                    str = "";
                } else {
                    String str2 = this.lastMotionSent;
                    int i = this.lastMotionAck + 1;
                    int i2 = this.pendingMotionAcks;
                    String str3 = this.tracedStatus;
                    if (str3 == null) {
                        str3 = "未记录";
                    }
                    str = "最后发送=" + str2 + "；最后确认第" + i + "行；尚缺运动应答=" + i2 + "；最新原始状态=" + str3 + "；最近通信=" + CollectionsKt.joinToString$default(CollectionsKt.takeLast(CollectionsKt.toList(this.recentCommunication), RangesKt.coerceIn(recentLines, 0, 64)), " | ", null, null, 0, null, null, 62, null);
                }
            } else {
                str = "";
            }
        }
        return str;
    }

    public final void setReportInches(boolean value) {
        synchronized (this.writeLock) {
            if (this.plan != null) {
                throw new IllegalStateException("运动期间不能改变坐标回报单位".toString());
            }
            this.reportInches = value;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void configureStatusReporting$default(GrblReadGateway grblReadGateway, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        grblReadGateway.configureStatusReporting(list, list2, z);
    }

    public final void configureStatusReporting(List<String> firmware, List<String> settings, boolean requireUnits) {
        String strSubstringAfter$default;
        String string;
        String strSubstringBefore$default;
        Intrinsics.checkNotNullParameter(firmware, "firmware");
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (this.writeLock) {
            if (this.plan != null) {
                throw new IllegalStateException("运动期间不能改变坐标回报单位".toString());
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = firmware.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                if (StringsKt.startsWith$default(str, "[VER:", false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) str, ']', false, 2, (Object) null)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(StringsKt.removeSuffix(StringsKt.substringBefore$default(StringsKt.removePrefix((String) it2.next(), (CharSequence) "[VER:"), ':', (String) null, 2, (Object) null), (CharSequence) "]"));
            }
            boolean zAreEqual = Intrinsics.areEqual(CollectionsKt.singleOrNull((List) arrayList3), "1.1f.20240527");
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : settings) {
                if (StringsKt.startsWith$default((String) obj, "$13=", false, 2, (Object) null)) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = arrayList4;
            String str2 = (String) CollectionsKt.singleOrNull((List) arrayList5);
            Double doubleOrNull = (str2 == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str2, '=', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringAfter$default).toString()) == null || (strSubstringBefore$default = StringsKt.substringBefore$default(string, ' ', (String) null, 2, (Object) null)) == null) ? null : StringsKt.toDoubleOrNull(strSubstringBefore$default);
            if ((requireUnits || !arrayList5.isEmpty()) && !Intrinsics.areEqual(doubleOrNull, 0.0d) && !Intrinsics.areEqual(doubleOrNull, 1.0d)) {
                throw new IllegalArgumentException("控制器$13返回异常，无法确认坐标单位".toString());
            }
            this.fixedMillimetreReports = zAreEqual;
            this.reportInches = Intrinsics.areEqual(doubleOrNull, 1.0d);
            if (!Boolean.valueOf(!firmware.isEmpty()).booleanValue()) {
                firmware = null;
            }
            this.firmwareInformation = firmware != null ? CollectionsKt.toList(firmware) : null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String getStatusUnitDescription() {
        boolean z = this.fixedMillimetreReports;
        boolean z2 = this.reportInches;
        if (z) {
            return "坐标回报=毫米（1.1f.20240527兼容，$13=" + (z2 ? 1 : 0) + "不换算）";
        }
        if (z2) {
            return "坐标回报=英寸（$13=1，×25.4转毫米）";
        }
        return "坐标回报=毫米";
    }

    public final void setAssumeMachineIsWork(boolean value) {
        this.assumeMachineIsWork = value;
    }

    public final void readLimitConfiguration(List<String> settings) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (this.writeLock) {
            if (this.plan != null) {
                throw new IllegalStateException("运动期间不能改变限位判断依据".toString());
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = settings.iterator();
            while (true) {
                bool = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt.startsWith$default((String) next, "$21=", false, 2, (Object) null)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() == 1) {
                Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.substringBefore$default(StringsKt.trim((CharSequence) StringsKt.substringAfter$default((String) CollectionsKt.single((List) arrayList2), '=', (String) null, 2, (Object) null)).toString(), ' ', (String) null, 2, (Object) null));
                if (Intrinsics.areEqual(doubleOrNull, 0.0d)) {
                    bool = false;
                } else if (Intrinsics.areEqual(doubleOrNull, 1.0d)) {
                    bool = true;
                }
            }
            this.hardLimitsEnabled = bool;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final GrblStatus parseStatus(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return GrblStatus.INSTANCE.parse(line, isReportingInches() ? 25.4d : 1.0d, this.assumeMachineIsWork, this.hardLimitsEnabled);
    }

    public final boolean isReportingInches() {
        return this.reportInches && !this.fixedMillimetreReports;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkMotionStatus(GrblStatus status) throws IOException {
        MotionPlan motionPlan = this.plan;
        if (motionPlan == null) {
            return;
        }
        String inputBlockReason = status.getInputBlockReason();
        if (inputBlockReason != null) {
            throw new IOException(inputBlockReason);
        }
        ArrayList arrayList = null;
        String strSubstringBefore$default = StringsKt.substringBefore$default(status.getState(), ':', (String) null, 2, (Object) null);
        if (this.resumeDeadline != 0) {
            if (System.nanoTime() > this.resumeDeadline) {
                throw new IOException("控制器未确认继续运行");
            }
            if (CollectionsKt.listOf((Object[]) new String[]{"Idle", "Run"}).contains(strSubstringBefore$default)) {
                this.paused = false;
                this.resumeDeadline = 0L;
            }
        }
        if (!CollectionsKt.listOf((Object[]) new String[]{"Idle", "Run", "Hold"}).contains(strSubstringBefore$default) || (Intrinsics.areEqual(strSubstringBefore$default, "Hold") && !this.paused)) {
            String idleBlockReason = status.getIdleBlockReason();
            if (idleBlockReason == null) {
                idleBlockReason = "控制器出现外部暂停/异常状态：" + status.getState();
            }
            throw new IOException(idleBlockReason);
        }
        List<Double> machinePosition = status.getMachinePosition();
        if (machinePosition != null && !motionPlan.getSafety().contains(machinePosition)) {
            throw new IOException("实时机器坐标超出确认范围：XYZ=" + CollectionsKt.joinToString$default(machinePosition, null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MotionPlan.INSTANCE.format(((Double) obj).doubleValue());
                }
            }, 31, null) + " mm；" + getStatusUnitDescription());
        }
        List<Double> workOffset = status.getWorkOffset();
        if (workOffset != null) {
            arrayList = workOffset;
        } else if (status.getMachinePosition() != null && status.getWorkPosition() != null && status.getMachinePosition().size() == status.getWorkPosition().size()) {
            List<Double> machinePosition2 = status.getMachinePosition();
            List<Double> workPosition = status.getWorkPosition();
            Iterator<T> it = machinePosition2.iterator();
            Iterator<T> it2 = workPosition.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(machinePosition2, 10), CollectionsKt.collectionSizeOrDefault(workPosition, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList2.add(Double.valueOf(((Number) it.next()).doubleValue() - ((Number) it2.next()).doubleValue()));
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            if (arrayList.size() == 3) {
                List<Pair> listZip = CollectionsKt.zip(arrayList, motionPlan.getFrame().getOffset());
                if ((listZip instanceof Collection) && listZip.isEmpty()) {
                    return;
                }
                for (Pair pair : listZip) {
                    if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) <= 0.01d) {
                    }
                }
                return;
            }
            throw new IOException("运动期间工作坐标偏移改变");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean acceptStatus(String line) throws IOException {
        GrblStatus status = parseStatus(line);
        if (status == null) {
            return false;
        }
        checkMotionStatus(status);
        Function1<? super GrblStatus, Unit> function1 = this.onStatus;
        if (function1 == null) {
            return true;
        }
        function1.invoke(status);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean matchesRequestedRealtimeState(String line) {
        if (this.resumeDeadline != 0) {
            return false;
        }
        return (this.paused ? CollectionsKt.listOf((Object[]) new String[]{"Hold:0", "Idle"}) : CollectionsKt.listOf((Object[]) new String[]{"Run", "Idle"})).contains(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(line, Typography.less, (String) null, 2, (Object) null), '|', (String) null, 2, (Object) null), Typography.greater, (String) null, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearMotionBoundary() throws IOException {
        long jNanoTime = System.nanoTime() + 500000000;
        byte[] bArr = new byte[2048];
        while (true) {
            if (this.lines.isEmpty()) {
                if (this.pending.length() == 0) {
                    return;
                }
                if (System.nanoTime() > jNanoTime) {
                    throw new IOException("指令边界存在不完整回复，停止发送");
                }
                appendBytes(bArr, readSerial(bArr, 100));
            } else if (!acceptStatus(this.lines.removeFirst())) {
                throw new IOException("指令边界出现多余应答，停止发送");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void appendBytes(byte[] buffer, int count) throws IOException {
        for (int i = 0; i < count; i++) {
            char c = (char) (buffer[i] & UByte.MAX_VALUE);
            if (c == '\n') {
                enqueuePending();
            } else if (c != '\r') {
                this.pending.append(c);
            }
            if (this.pending.length() > 4096 || this.lines.size() > 128) {
                throw new IOException("控制器回复异常");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enqueuePending() {
        String string = this.pending.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = StringsKt.trim((CharSequence) string).toString();
        String inputBlockReason = null;
        if (string2.length() <= 0) {
            string2 = null;
        }
        if (string2 != null) {
            observeWire(false, string2);
            Long l = (Long) this.diagnosticSession.invoke();
            if (l != null) {
                long jLongValue = l.longValue();
                synchronized (this.diagnosticLock) {
                    Long l2 = (Long) this.diagnosticSession.invoke();
                    if (l2 != null && l2.longValue() == jLongValue) {
                        Long l3 = this.traceSession;
                        if (l3 == null || l3.longValue() != jLongValue) {
                            this.traceSession = Long.valueOf(jLongValue);
                            this.recentCommunication.clear();
                            this.lastMotionSent = "未发送";
                            this.tracedStatus = null;
                        }
                        if (this.recentCommunication.size() == 64) {
                            this.recentCommunication.removeFirst();
                        }
                        ArrayDeque arrayDeque = this.recentCommunication;
                        long jNanoTime = System.nanoTime() / AnimationKt.MillisToNanos;
                        if (StringsKt.startsWith$default((CharSequence) string2, Typography.less, false, 2, (Object) null)) {
                            this.tracedStatus = string2;
                        }
                        arrayDeque.addLast(jNanoTime + "ms " + ((Object) ("接收 " + string2)));
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (StringsKt.startsWith(string2, "Grbl", true)) {
                this.controllerGeneration++;
                this.firmwareInformation = null;
                invalidateInspection();
            }
            String str = string2;
            if (StringsKt.startsWith$default((CharSequence) str, Typography.less, false, 2, (Object) null)) {
                this.latestRawStatus = string2;
                this.statusReceivedAt = System.nanoTime();
                if (StringsKt.startsWith$default(string2, "<Idle|", false, 2, (Object) null) && (StringsKt.contains$default((CharSequence) str, (CharSequence) "|WCO:", false, 2, (Object) null) || (StringsKt.contains$default((CharSequence) str, (CharSequence) "|MPos:", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str, (CharSequence) "|WPos:", false, 2, (Object) null)))) {
                    this.lastCompleteIdleRaw = string2;
                }
            }
            if (StringsKt.contains((CharSequence) str, (CharSequence) "BTWR_WRITER_READY", true)) {
                this.dialect = ControllerDialect.BTWRITER;
            }
            if (this.stopped) {
                if (StringsKt.startsWith(string2, "ALARM:", true) || StringsKt.startsWith(string2, "error:", true)) {
                    inputBlockReason = string2;
                } else {
                    if (StringsKt.startsWith$default(string2, "[MSG:", false, 2, (Object) null)) {
                        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"position untrusted", "no resume", "re-origin", "RX fault"});
                        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                            Iterator it = listListOf.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (StringsKt.contains((CharSequence) str, (CharSequence) it.next(), true)) {
                                        inputBlockReason = string2;
                                    }
                                }
                            }
                        }
                    }
                    GrblStatus status = parseStatus(string2);
                    if (status != null) {
                        inputBlockReason = status.getInputBlockReason();
                    }
                }
                if (inputBlockReason != null) {
                    this.stopRecoveryFault = inputBlockReason;
                }
            }
            if (Intrinsics.areEqual(string2, "ok")) {
                synchronized (this.writeLock) {
                    if (this.pendingMotionAcks > 0) {
                        this.pendingMotionAcks--;
                    } else if (this.boundaryStopping) {
                        this.stopRecoveryFault = "停止边界出现多余应答，请重新连接核对笔位";
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            this.lines.addLast(string2);
        }
        StringsKt.clear(this.pending);
    }

    private final void observeWire(boolean outgoing, String message) {
        Unit unit;
        if (this.diagnosticSession.invoke() == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            GrblReadGateway grblReadGateway = this;
            Function2<Boolean, String, Unit> function2 = this.wireLog;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(outgoing), message);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m8696constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int readSerial(byte[] buffer, int timeoutMs) throws IOException {
        try {
            int i = this.serial.read(buffer, timeoutMs);
            if (i >= 0) {
                return i;
            }
            observeWire(false, "SERIAL_ERROR 串口断线");
            throw new IOException("串口断线");
        } catch (IOException e) {
            observeWire(false, "SERIAL_EXCEPTION " + e.getMessage());
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeSerial(byte[] bytes, int timeoutMs) throws IOException {
        GrblMotionModal grblMotionModal;
        Set<String> words;
        String strTrimEnd = StringsKt.trimEnd(new String(bytes, Charsets.US_ASCII), '\r', '\n');
        String str = strTrimEnd;
        if ((StringsKt.startsWith$default((CharSequence) str, Typography.dollar, false, 2, (Object) null) && !readOnlyCommands.contains(strTrimEnd)) || Intrinsics.areEqual(strTrimEnd, "\u0018")) {
            invalidateInspection();
        }
        if (StringsKt.startsWith$default((CharSequence) str, 'G', false, 2, (Object) null) || Intrinsics.areEqual(strTrimEnd, "~")) {
            this.statusReceivedAt = 0L;
        }
        if (modalCommands.contains(strTrimEnd) && ((grblMotionModal = this.modalSnapshot) == null || (words = grblMotionModal.getWords()) == null || !words.contains(strTrimEnd))) {
            this.modalSnapshot = null;
            this.lastCompleteIdleRaw = null;
        }
        try {
            this.serial.write(bytes, timeoutMs);
            if (this.wireLog == null || this.diagnosticSession.invoke() == null) {
                return;
            }
            StringBuilder sb = new StringBuilder(strTrimEnd.length());
            int length = strTrimEnd.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = strTrimEnd.charAt(i);
                if (cCharAt < 0 || cCharAt >= ' ') {
                    sb.append(cCharAt);
                } else {
                    String string = Integer.toString(cCharAt, CharsKt.checkRadix(16));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb.append("<0x" + StringsKt.padStart(string, 2, '0') + ">");
                }
            }
            observeWire(true, sb.toString());
        } catch (IOException e) {
            observeWire(false, "SERIAL_EXCEPTION " + e.getMessage());
            throw e;
        }
    }

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0012\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$Query;", "", "command", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "STATUS", "INFORMATION", "SETTINGS", "MODAL", "PARAMETERS", "bytes", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public enum Query {
        STATUS("?"),
        INFORMATION("$I\n"),
        SETTINGS("$$\n"),
        MODAL("$G\n"),
        PARAMETERS("$#\n");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String command;

        public static EnumEntries<Query> getEntries() {
            return $ENTRIES;
        }

        Query(String str) {
            this.command = str;
        }

        public final byte[] bytes() {
            byte[] bytes = this.command.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }
    }

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$MotionConfiguration;", "", "settings", "", "", "firmware", "modal", "Lcom/example/xie/workbench/machine/GrblMotionModal;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/example/xie/workbench/machine/GrblMotionModal;)V", "getSettings", "()Ljava/util/List;", "getFirmware", "getModal", "()Lcom/example/xie/workbench/machine/GrblMotionModal;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class MotionConfiguration {
        public static final int $stable = 8;
        private final List<String> firmware;
        private final GrblMotionModal modal;
        private final List<String> settings;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MotionConfiguration copy$default(MotionConfiguration motionConfiguration, List list, List list2, GrblMotionModal grblMotionModal, int i, Object obj) {
            if ((i & 1) != 0) {
                list = motionConfiguration.settings;
            }
            if ((i & 2) != 0) {
                list2 = motionConfiguration.firmware;
            }
            if ((i & 4) != 0) {
                grblMotionModal = motionConfiguration.modal;
            }
            return motionConfiguration.copy(list, list2, grblMotionModal);
        }

        public final List<String> component1() {
            return this.settings;
        }

        public final List<String> component2() {
            return this.firmware;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final GrblMotionModal getModal() {
            return this.modal;
        }

        public final MotionConfiguration copy(List<String> settings, List<String> firmware, GrblMotionModal modal) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(firmware, "firmware");
            Intrinsics.checkNotNullParameter(modal, "modal");
            return new MotionConfiguration(settings, firmware, modal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MotionConfiguration)) {
                return false;
            }
            MotionConfiguration motionConfiguration = (MotionConfiguration) other;
            return Intrinsics.areEqual(this.settings, motionConfiguration.settings) && Intrinsics.areEqual(this.firmware, motionConfiguration.firmware) && Intrinsics.areEqual(this.modal, motionConfiguration.modal);
        }

        public int hashCode() {
            return (((this.settings.hashCode() * 31) + this.firmware.hashCode()) * 31) + this.modal.hashCode();
        }

        public String toString() {
            return "MotionConfiguration(settings=" + this.settings + ", firmware=" + this.firmware + ", modal=" + this.modal + ")";
        }

        public MotionConfiguration(List<String> settings, List<String> firmware, GrblMotionModal modal) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(firmware, "firmware");
            Intrinsics.checkNotNullParameter(modal, "modal");
            this.settings = settings;
            this.firmware = firmware;
            this.modal = modal;
        }

        public final List<String> getFirmware() {
            return this.firmware;
        }

        public final GrblMotionModal getModal() {
            return this.modal;
        }

        public final List<String> getSettings() {
            return this.settings;
        }
    }

    public static /* synthetic */ Object query$default(GrblReadGateway grblReadGateway, Query query, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2500;
        }
        return grblReadGateway.query(query, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object query(Query query, long j, Continuation<? super List<String>> continuation) throws Throwable {
        C21111 c21111;
        Mutex mutex;
        Query query2;
        long j2;
        int i;
        Mutex mutex2;
        if (continuation instanceof C21111) {
            c21111 = (C21111) continuation;
            if ((c21111.label & Integer.MIN_VALUE) != 0) {
                c21111.label -= Integer.MIN_VALUE;
            } else {
                c21111 = new C21111(continuation);
            }
        } else {
            c21111 = new C21111(continuation);
        }
        C21111 c21112 = c21111;
        Object objExchange$default = c21112.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c21112.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objExchange$default);
                    Mutex mutex3 = this.gate;
                    c21112.L$0 = query;
                    c21112.L$1 = mutex3;
                    c21112.J$0 = j;
                    c21112.I$0 = 0;
                    c21112.label = 1;
                    if (mutex3.lock(null, c21112) != coroutine_suspended) {
                        mutex = mutex3;
                        query2 = query;
                        j2 = j;
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = c21112.I$1;
                    int i4 = c21112.I$0;
                    long j3 = c21112.J$0;
                    mutex = (Mutex) c21112.L$1;
                    try {
                        ResultKt.throwOnFailure(objExchange$default);
                        List list = (List) objExchange$default;
                        mutex.unlock(null);
                        return list;
                    } catch (Throwable th) {
                        th = th;
                        mutex.unlock(null);
                        throw th;
                    }
                }
                int i5 = c21112.I$0;
                j2 = c21112.J$0;
                Mutex mutex4 = (Mutex) c21112.L$1;
                Query query3 = (Query) c21112.L$0;
                ResultKt.throwOnFailure(objExchange$default);
                i = i5;
                mutex = mutex4;
                query2 = query3;
                objExchange$default = exchange$default(this, query2, j2, null, null, false, null, null, null, null, c21112, Videoio.CAP_PROP_XI_DEBOUNCE_T0, null);
                if (objExchange$default != coroutine_suspended) {
                    mutex = mutex2;
                    List list2 = (List) objExchange$default;
                    mutex.unlock(null);
                    return list2;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                mutex = mutex2;
                mutex.unlock(null);
                throw th;
            }
            c21112.L$0 = SpillingKt.nullOutSpilledVariable(query2);
            c21112.L$1 = mutex;
            c21112.J$0 = j2;
            c21112.I$0 = i;
            c21112.I$1 = 0;
            c21112.label = 2;
            mutex2 = mutex;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static /* synthetic */ Object readMotionConfiguration$app$default(GrblReadGateway grblReadGateway, Function0 function0, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2500;
        }
        return grblReadGateway.readMotionConfiguration$app(function0, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object readMotionConfiguration$app(Function0<Boolean> function0, long j, Continuation<? super MotionConfiguration> continuation) throws Throwable {
        GrblReadGateway$readMotionConfiguration$1 grblReadGateway$readMotionConfiguration$1;
        long j2;
        Function0<Boolean> function1;
        Mutex mutex;
        int i;
        long j3;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof GrblReadGateway$readMotionConfiguration$1) {
            grblReadGateway$readMotionConfiguration$1 = (GrblReadGateway$readMotionConfiguration$1) continuation;
            if ((grblReadGateway$readMotionConfiguration$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$readMotionConfiguration$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$readMotionConfiguration$1 = new GrblReadGateway$readMotionConfiguration$1(this, continuation);
            }
        } else {
            grblReadGateway$readMotionConfiguration$1 = new GrblReadGateway$readMotionConfiguration$1(this, continuation);
        }
        Object objWithContext = grblReadGateway$readMotionConfiguration$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = grblReadGateway$readMotionConfiguration$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                Mutex mutex3 = this.gate;
                grblReadGateway$readMotionConfiguration$1.L$0 = function0;
                grblReadGateway$readMotionConfiguration$1.L$1 = mutex3;
                j2 = j;
                grblReadGateway$readMotionConfiguration$1.J$0 = j2;
                grblReadGateway$readMotionConfiguration$1.I$0 = 0;
                grblReadGateway$readMotionConfiguration$1.label = 1;
                if (mutex3.lock(null, grblReadGateway$readMotionConfiguration$1) != coroutine_suspended) {
                    function1 = function0;
                    mutex = mutex3;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = grblReadGateway$readMotionConfiguration$1.I$1;
                int i4 = grblReadGateway$readMotionConfiguration$1.I$0;
                long j4 = grblReadGateway$readMotionConfiguration$1.J$0;
                mutex2 = (Mutex) grblReadGateway$readMotionConfiguration$1.L$1;
                try {
                    ResultKt.throwOnFailure(objWithContext);
                    MotionConfiguration motionConfiguration = (MotionConfiguration) objWithContext;
                    mutex2.unlock(null);
                    return motionConfiguration;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = grblReadGateway$readMotionConfiguration$1.I$0;
            j2 = grblReadGateway$readMotionConfiguration$1.J$0;
            mutex = (Mutex) grblReadGateway$readMotionConfiguration$1.L$1;
            Function0<Boolean> function2 = (Function0) grblReadGateway$readMotionConfiguration$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            function1 = function2;
            CoroutineDispatcher io = Dispatchers.getIO();
            GrblReadGateway$readMotionConfiguration$2$1 grblReadGateway$readMotionConfiguration$2$1 = new GrblReadGateway$readMotionConfiguration$2$1(this, j3, function1, null);
            grblReadGateway$readMotionConfiguration$1.L$0 = SpillingKt.nullOutSpilledVariable(function1);
            grblReadGateway$readMotionConfiguration$1.L$1 = mutex;
            grblReadGateway$readMotionConfiguration$1.J$0 = j3;
            grblReadGateway$readMotionConfiguration$1.I$0 = i;
            grblReadGateway$readMotionConfiguration$1.I$1 = 0;
            grblReadGateway$readMotionConfiguration$1.label = 2;
            objWithContext = BuildersKt.withContext(io, grblReadGateway$readMotionConfiguration$2$1, grblReadGateway$readMotionConfiguration$1);
            if (objWithContext != coroutine_suspended) {
                mutex2 = mutex;
                MotionConfiguration motionConfiguration2 = (MotionConfiguration) objWithContext;
                mutex2.unlock(null);
                return motionConfiguration2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
        j3 = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean allowsStoppedSetup(MotionPlan parent) {
        return parent != null && this.stopped && this.stoppedPlan == parent && this.stoppedMachinePosition != null && this.stopRecoveryFault == null && parent.getSafety().getReturnHome() && !StringsKt.isBlank(parent.getPathHash()) && parent.getRecoveryFor() == null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0279  */
    /* JADX WARN: Code duplicated, block: B:106:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:220:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0103: MOVE (r3 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:27:0x0102 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r7v27, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x02dc -> B:107:0x02f3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object prepareMotionModal(boolean r28, kotlin.jvm.functions.Function0<java.lang.Boolean> r29, com.example.xie.workbench.machine.MotionPlan r30, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblMotionModal> r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.prepareMotionModal(boolean, kotlin.jvm.functions.Function0, com.example.xie.workbench.machine.MotionPlan, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object prepareMotionModal$default(GrblReadGateway grblReadGateway, boolean z, Function0 function0, MotionPlan motionPlan, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            motionPlan = null;
        }
        MotionPlan motionPlan2 = motionPlan;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return GrblReadGateway.prepareMotionModal$lambda$41((String) obj2);
                }
            };
        }
        return grblReadGateway.prepareMotionModal(z, function0, motionPlan2, function1, continuation);
    }

    static final Unit prepareMotionModal$lambda$41(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepareMotionModal$lambda$55$current(Function0<Boolean> function0, GrblReadGateway grblReadGateway, long j) {
        return function0.invoke().booleanValue() && grblReadGateway.controllerGeneration == j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object prepareMotionModal$lambda$55$modal(GrblReadGateway grblReadGateway, Function0<Boolean> function0, long j, Function1<? super String, Unit> function1, Continuation<? super GrblMotionModal> continuation) {
        GrblReadGateway$prepareMotionModal$3$modal$1 grblReadGateway$prepareMotionModal$3$modal$1;
        Function1<? super String, Unit> function2;
        GrblMotionModal.Companion companion;
        if (continuation instanceof GrblReadGateway$prepareMotionModal$3$modal$1) {
            grblReadGateway$prepareMotionModal$3$modal$1 = (GrblReadGateway$prepareMotionModal$3$modal$1) continuation;
            if ((grblReadGateway$prepareMotionModal$3$modal$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$prepareMotionModal$3$modal$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$prepareMotionModal$3$modal$1 = new GrblReadGateway$prepareMotionModal$3$modal$1(continuation);
            }
        } else {
            grblReadGateway$prepareMotionModal$3$modal$1 = new GrblReadGateway$prepareMotionModal$3$modal$1(continuation);
        }
        GrblReadGateway$prepareMotionModal$3$modal$1 grblReadGateway$prepareMotionModal$3$modal$2 = grblReadGateway$prepareMotionModal$3$modal$1;
        Object objExchange$default = grblReadGateway$prepareMotionModal$3$modal$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = grblReadGateway$prepareMotionModal$3$modal$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExchange$default);
            if (!prepareMotionModal$lambda$55$current(function0, grblReadGateway, j)) {
                throw new IllegalStateException("设备连接或主板状态已改变，请重新连接".toString());
            }
            GrblMotionModal.Companion companion2 = GrblMotionModal.INSTANCE;
            Query query = Query.MODAL;
            GrblReadGateway$prepareMotionModal$3$modal$3 grblReadGateway$prepareMotionModal$3$modal$3 = new GrblReadGateway$prepareMotionModal$3$modal$3(function0, grblReadGateway, j);
            grblReadGateway$prepareMotionModal$3$modal$2.L$0 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
            grblReadGateway$prepareMotionModal$3$modal$2.L$1 = SpillingKt.nullOutSpilledVariable(function0);
            grblReadGateway$prepareMotionModal$3$modal$2.L$2 = function1;
            grblReadGateway$prepareMotionModal$3$modal$2.L$3 = companion2;
            grblReadGateway$prepareMotionModal$3$modal$2.J$0 = j;
            grblReadGateway$prepareMotionModal$3$modal$2.label = 1;
            objExchange$default = exchange$default(grblReadGateway, query, 0L, null, grblReadGateway$prepareMotionModal$3$modal$3, false, null, null, null, null, grblReadGateway$prepareMotionModal$3$modal$2, 502, null);
            if (objExchange$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            function2 = function1;
            companion = companion2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = grblReadGateway$prepareMotionModal$3$modal$2.J$0;
            companion = (GrblMotionModal.Companion) grblReadGateway$prepareMotionModal$3$modal$2.L$3;
            function2 = (Function1) grblReadGateway$prepareMotionModal$3$modal$2.L$2;
            ResultKt.throwOnFailure(objExchange$default);
        }
        GrblMotionModal grblMotionModal = companion.parse((List) objExchange$default);
        function2.invoke(grblMotionModal.getRaw());
        return grblMotionModal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object prepareMotionModal$lambda$55$stationary(GrblReadGateway grblReadGateway, Function0<Boolean> function0, long j, Continuation<? super Unit> continuation) {
        GrblReadGateway$prepareMotionModal$3$stationary$1 grblReadGateway$prepareMotionModal$3$stationary$1;
        int i;
        GrblReadGateway grblReadGateway2;
        GrblReadGateway grblReadGateway3;
        Function0<Boolean> function1;
        long j2;
        Object next;
        String str;
        if (continuation instanceof GrblReadGateway$prepareMotionModal$3$stationary$1) {
            grblReadGateway$prepareMotionModal$3$stationary$1 = (GrblReadGateway$prepareMotionModal$3$stationary$1) continuation;
            if ((grblReadGateway$prepareMotionModal$3$stationary$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$prepareMotionModal$3$stationary$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$prepareMotionModal$3$stationary$1 = new GrblReadGateway$prepareMotionModal$3$stationary$1(continuation);
            }
        } else {
            grblReadGateway$prepareMotionModal$3$stationary$1 = new GrblReadGateway$prepareMotionModal$3$stationary$1(continuation);
        }
        GrblReadGateway$prepareMotionModal$3$stationary$1 grblReadGateway$prepareMotionModal$3$stationary$2 = grblReadGateway$prepareMotionModal$3$stationary$1;
        Object objExchange$default = grblReadGateway$prepareMotionModal$3$stationary$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = grblReadGateway$prepareMotionModal$3$stationary$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExchange$default);
            Query query = Query.STATUS;
            GrblReadGateway$prepareMotionModal$3$stationary$status$1 grblReadGateway$prepareMotionModal$3$stationary$status$1 = new GrblReadGateway$prepareMotionModal$3$stationary$status$1(function0, grblReadGateway, j);
            grblReadGateway$prepareMotionModal$3$stationary$2.L$0 = grblReadGateway;
            grblReadGateway$prepareMotionModal$3$stationary$2.L$1 = function0;
            grblReadGateway$prepareMotionModal$3$stationary$2.L$2 = grblReadGateway;
            grblReadGateway$prepareMotionModal$3$stationary$2.J$0 = j;
            grblReadGateway$prepareMotionModal$3$stationary$2.label = 1;
            i = 1;
            objExchange$default = exchange$default(grblReadGateway, query, 0L, null, grblReadGateway$prepareMotionModal$3$stationary$status$1, false, null, null, null, null, grblReadGateway$prepareMotionModal$3$stationary$2, 502, null);
            if (objExchange$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            grblReadGateway2 = grblReadGateway;
            grblReadGateway3 = grblReadGateway2;
            function1 = function0;
            j2 = j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = grblReadGateway$prepareMotionModal$3$stationary$2.J$0;
            grblReadGateway2 = (GrblReadGateway) grblReadGateway$prepareMotionModal$3$stationary$2.L$2;
            function1 = (Function0) grblReadGateway$prepareMotionModal$3$stationary$2.L$1;
            grblReadGateway3 = (GrblReadGateway) grblReadGateway$prepareMotionModal$3$stationary$2.L$0;
            ResultKt.throwOnFailure(objExchange$default);
            i = 1;
        }
        GrblStatus status = grblReadGateway2.parseStatus((String) CollectionsKt.single((List) objExchange$default));
        if (status == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (!prepareMotionModal$lambda$55$current(function1, grblReadGateway3, j2)) {
            throw new IllegalStateException("设备连接或主板状态已改变，请重新连接".toString());
        }
        if (status.getIdleBlockReason() != null) {
            String idleBlockReason = status.getIdleBlockReason();
            Intrinsics.checkNotNull(idleBlockReason);
            throw new IllegalArgumentException(idleBlockReason.toString());
        }
        String strRemoveSuffix = StringsKt.removeSuffix(status.getRaw(), (CharSequence) ">");
        char[] cArr = new char[i];
        cArr[0] = '|';
        Iterator it = StringsKt.split$default((CharSequence) strRemoveSuffix, cArr, false, 0, 6, (Object) null).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str = (String) next;
            if (StringsKt.startsWith$default(str, "FS:", false, 2, (Object) null)) {
                break;
            }
        } while (!StringsKt.startsWith$default(str, "F:", false, 2, (Object) null));
        String str2 = (String) next;
        if (str2 == null || Intrinsics.areEqual(StringsKt.toDoubleOrNull(StringsKt.substringBefore$default(StringsKt.substringAfter$default(str2, ':', (String) null, 2, (Object) null), ',', (String) null, 2, (Object) null)), 0.0d)) {
            return Unit.INSTANCE;
        }
        throw new IllegalArgumentException("设备尚未停稳，请稍后重试".toString());
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0358  */
    /* JADX WARN: Code duplicated, block: B:107:0x0361  */
    /* JADX WARN: Code duplicated, block: B:109:0x036a A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0378 A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x038c A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x03a3 A[LOOP:2: B:117:0x0386->B:121:0x03a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x03aa A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x03b9 A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x03c3 A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x03cd A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x03f6 A[LOOP:1: B:130:0x03c7->B:134:0x03f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x040a A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0432 A[Catch: all -> 0x044c, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x044c, blocks: (B:75:0x023b, B:150:0x0432), top: B:212:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:153:0x043f  */
    /* JADX WARN: Code duplicated, block: B:212:0x023b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0419 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x026f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:86:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e1 A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02e7 A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:87:0x02d9, B:89:0x02e1, B:91:0x02e7, B:93:0x02ed, B:95:0x02f8, B:97:0x02fe, B:98:0x0323, B:100:0x0329, B:102:0x032f, B:103:0x034d, B:109:0x036a, B:111:0x0371, B:113:0x0378, B:122:0x03a4, B:124:0x03aa, B:126:0x03b9, B:137:0x0404, B:129:0x03c3, B:130:0x03c7, B:132:0x03cd, B:135:0x03f7, B:136:0x0403, B:138:0x0406, B:140:0x040a, B:141:0x040c, B:116:0x0382, B:117:0x0386, B:119:0x038c, B:142:0x0419, B:143:0x0425, B:104:0x0350, B:105:0x0357), top: B:203:0x02d9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x011d: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:34:0x011d */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, com.example.xie.workbench.machine.GrblStatus] */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x02cd -> B:203:0x02d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object confirmStationary(kotlin.jvm.functions.Function0<java.lang.Boolean> r31, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r32) {
        /*
            Method dump skipped, instruction units count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.confirmStationary(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmStationary$lambda$75$current$60(Function0<Boolean> function0, GrblReadGateway grblReadGateway, long j) {
        if (!function0.invoke().booleanValue()) {
            throw new IllegalStateException("账号或连接已改变，请重新确认停稳".toString());
        }
        if (grblReadGateway.controllerGeneration != j) {
            throw new IllegalStateException("核对停稳期间主板已重启，请重新连接".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:31:0x0104  */
    /* JADX WARN: Code duplicated, block: B:33:0x0114  */
    /* JADX WARN: Code duplicated, block: B:45:0x014a  */
    /* JADX WARN: Code duplicated, block: B:47:0x016f  */
    /* JADX WARN: Code duplicated, block: B:49:0x011f A[EDGE_INSN: B:49:0x011f->B:37:0x011f BREAK  A[LOOP:0: B:29:0x00fd->B:52:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object confirmStationary$lambda$75$fresh(GrblReadGateway grblReadGateway, Function0<Boolean> function0, long j, Continuation<? super GrblStatus> continuation) {
        GrblReadGateway$confirmStationary$2$fresh$1 grblReadGateway$confirmStationary$2$fresh$1;
        final GrblReadGateway grblReadGateway2;
        final Function0<Boolean> function1;
        final long j2;
        int i;
        Object objExchange$default;
        GrblReadGateway grblReadGateway3;
        GrblReadGateway grblReadGateway4;
        Function0<Boolean> function2;
        long j3;
        GrblStatus status;
        Iterator it;
        int i2;
        Object next;
        String str;
        String str2;
        if (continuation instanceof GrblReadGateway$confirmStationary$2$fresh$1) {
            grblReadGateway$confirmStationary$2$fresh$1 = (GrblReadGateway$confirmStationary$2$fresh$1) continuation;
            if ((grblReadGateway$confirmStationary$2$fresh$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$confirmStationary$2$fresh$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$confirmStationary$2$fresh$1 = new GrblReadGateway$confirmStationary$2$fresh$1(continuation);
            }
        } else {
            grblReadGateway$confirmStationary$2$fresh$1 = new GrblReadGateway$confirmStationary$2$fresh$1(continuation);
        }
        GrblReadGateway$confirmStationary$2$fresh$1 grblReadGateway$confirmStationary$2$fresh$2 = grblReadGateway$confirmStationary$2$fresh$1;
        Object obj = grblReadGateway$confirmStationary$2$fresh$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = grblReadGateway$confirmStationary$2$fresh$2.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io = Dispatchers.getIO();
            GrblReadGateway$confirmStationary$2$fresh$2 grblReadGateway$confirmStationary$2$fresh$3 = new GrblReadGateway$confirmStationary$2$fresh$2(grblReadGateway, function0, j, null);
            grblReadGateway$confirmStationary$2$fresh$2.L$0 = grblReadGateway;
            grblReadGateway$confirmStationary$2$fresh$2.L$1 = function0;
            grblReadGateway$confirmStationary$2$fresh$2.J$0 = j;
            grblReadGateway$confirmStationary$2$fresh$2.label = 1;
            if (BuildersKt.withContext(io, grblReadGateway$confirmStationary$2$fresh$3, grblReadGateway$confirmStationary$2$fresh$2) != coroutine_suspended) {
                grblReadGateway2 = grblReadGateway;
                function1 = function0;
                j2 = j;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            j2 = grblReadGateway$confirmStationary$2$fresh$2.J$0;
            Function0<Boolean> function3 = (Function0) grblReadGateway$confirmStationary$2$fresh$2.L$1;
            GrblReadGateway grblReadGateway5 = (GrblReadGateway) grblReadGateway$confirmStationary$2$fresh$2.L$0;
            ResultKt.throwOnFailure(obj);
            function1 = function3;
            grblReadGateway2 = grblReadGateway5;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = grblReadGateway$confirmStationary$2$fresh$2.J$0;
            grblReadGateway3 = (GrblReadGateway) grblReadGateway$confirmStationary$2$fresh$2.L$2;
            function2 = (Function0) grblReadGateway$confirmStationary$2$fresh$2.L$1;
            grblReadGateway4 = (GrblReadGateway) grblReadGateway$confirmStationary$2$fresh$2.L$0;
            ResultKt.throwOnFailure(obj);
            objExchange$default = obj;
            i = 1;
        }
        status = grblReadGateway3.parseStatus((String) CollectionsKt.single((List) objExchange$default));
        if (status != null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        confirmStationary$lambda$75$current$60(function2, grblReadGateway4, j3);
        if (status.getIdleBlockReason() == null) {
            throw new IllegalStateException(("尚未确认停稳：" + status.getIdleBlockReason() + "；请现场停止后重连").toString());
        }
        String strRemoveSuffix = StringsKt.removeSuffix(status.getRaw(), (CharSequence) ">");
        char[] cArr = new char[i];
        cArr[0] = '|';
        it = StringsKt.split$default((CharSequence) strRemoveSuffix, cArr, false, 0, 6, (Object) null).iterator();
        do {
            if (it.hasNext()) {
                i2 = 2;
                next = null;
                break;
            }
            next = it.next();
            str2 = (String) next;
            i2 = 2;
            if (!StringsKt.startsWith$default(str2, "FS:", false, 2, (Object) null)) {
                break;
            }
        } while (!StringsKt.startsWith$default(str2, "F:", false, 2, (Object) null));
        str = (String) next;
        if (str != null || Intrinsics.areEqual(StringsKt.toDoubleOrNull(StringsKt.substringBefore$default(StringsKt.substringAfter$default(str, ':', (String) null, i2, (Object) null), ',', (String) null, i2, (Object) null)), 0.0d)) {
            return status;
        }
        throw new IllegalStateException("机器仍有速度，不能结束旧任务".toString());
        confirmStationary$lambda$75$current$60(function1, grblReadGateway2, j2);
        Query query = Query.STATUS;
        Function0 function4 = new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GrblReadGateway.confirmStationary$lambda$75$fresh$lambda$61(function1, grblReadGateway2, j2));
            }
        };
        grblReadGateway$confirmStationary$2$fresh$2.L$0 = grblReadGateway2;
        grblReadGateway$confirmStationary$2$fresh$2.L$1 = function1;
        grblReadGateway$confirmStationary$2$fresh$2.L$2 = grblReadGateway2;
        grblReadGateway$confirmStationary$2$fresh$2.J$0 = j2;
        grblReadGateway$confirmStationary$2$fresh$2.label = 2;
        long j4 = j2;
        Function0<Boolean> function5 = function1;
        i = 1;
        objExchange$default = exchange$default(grblReadGateway2, query, 0L, null, function4, false, null, null, null, null, grblReadGateway$confirmStationary$2$fresh$2, 502, null);
        if (objExchange$default != coroutine_suspended) {
            grblReadGateway3 = grblReadGateway2;
            grblReadGateway4 = grblReadGateway3;
            function2 = function5;
            j3 = j4;
            status = grblReadGateway3.parseStatus((String) CollectionsKt.single((List) objExchange$default));
            if (status != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            confirmStationary$lambda$75$current$60(function2, grblReadGateway4, j3);
            if (status.getIdleBlockReason() == null) {
                throw new IllegalStateException(("尚未确认停稳：" + status.getIdleBlockReason() + "；请现场停止后重连").toString());
            }
            String strRemoveSuffix2 = StringsKt.removeSuffix(status.getRaw(), (CharSequence) ">");
            char[] cArr2 = new char[i];
            cArr2[0] = '|';
            it = StringsKt.split$default((CharSequence) strRemoveSuffix2, cArr2, false, 0, 6, (Object) null).iterator();
            do {
                if (it.hasNext()) {
                    i2 = 2;
                    next = null;
                    break;
                }
                next = it.next();
                str2 = (String) next;
                i2 = 2;
                if (!StringsKt.startsWith$default(str2, "FS:", false, 2, (Object) null)) {
                    break;
                    break;
                }
            } while (!StringsKt.startsWith$default(str2, "F:", false, 2, (Object) null));
            str = (String) next;
            if (str != null) {
            }
            return status;
        }
        return coroutine_suspended;
    }

    static final boolean confirmStationary$lambda$75$fresh$lambda$61(Function0 function0, GrblReadGateway grblReadGateway, long j) {
        confirmStationary$lambda$75$current$60(function0, grblReadGateway, j);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object queryCompletionStatus(MotionPlan motionPlan, Continuation<? super GrblStatus> continuation) throws Throwable {
        C21121 c21121;
        Mutex mutex;
        MotionPlan motionPlan2;
        int i;
        Mutex mutex2;
        Mutex mutex3;
        Query query;
        MotionPlan motionPlan3;
        GrblReadGateway grblReadGateway;
        MotionPlan motionPlan4;
        if (continuation instanceof C21121) {
            c21121 = (C21121) continuation;
            if ((c21121.label & Integer.MIN_VALUE) != 0) {
                c21121.label -= Integer.MIN_VALUE;
            } else {
                c21121 = new C21121(continuation);
            }
        } else {
            c21121 = new C21121(continuation);
        }
        C21121 c21122 = c21121;
        Object objExchange$default = c21122.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c21122.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objExchange$default);
                    Mutex mutex4 = this.gate;
                    c21122.L$0 = motionPlan;
                    c21122.L$1 = mutex4;
                    c21122.I$0 = 0;
                    c21122.label = 1;
                    if (mutex4.lock(null, c21122) != coroutine_suspended) {
                        mutex = mutex4;
                        motionPlan2 = motionPlan;
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = c21122.I$1;
                    int i4 = c21122.I$0;
                    grblReadGateway = (GrblReadGateway) c21122.L$2;
                    mutex3 = (Mutex) c21122.L$1;
                    motionPlan4 = (MotionPlan) c21122.L$0;
                    try {
                        ResultKt.throwOnFailure(objExchange$default);
                        GrblStatus status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                        Intrinsics.checkNotNull(status);
                        queryCompletionStatus$lambda$79$checkAccepted(this, motionPlan4);
                        mutex3.unlock(null);
                        return status;
                    } catch (Throwable th) {
                        th = th;
                        mutex3.unlock(null);
                        throw th;
                    }
                }
                i = c21122.I$0;
                mutex = (Mutex) c21122.L$1;
                MotionPlan motionPlan5 = (MotionPlan) c21122.L$0;
                ResultKt.throwOnFailure(objExchange$default);
                motionPlan2 = motionPlan5;
                objExchange$default = exchange$default(this, query, 0L, null, null, false, null, null, null, null, c21122, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                if (objExchange$default != coroutine_suspended) {
                    grblReadGateway = this;
                    mutex3 = mutex2;
                    motionPlan4 = motionPlan3;
                    GrblStatus status2 = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                    Intrinsics.checkNotNull(status2);
                    queryCompletionStatus$lambda$79$checkAccepted(this, motionPlan4);
                    mutex3.unlock(null);
                    return status2;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                mutex3 = mutex2;
                mutex3.unlock(null);
                throw th;
            }
            queryCompletionStatus$lambda$79$checkAccepted(this, motionPlan2);
            query = Query.STATUS;
            c21122.L$0 = motionPlan2;
            c21122.L$1 = mutex;
            c21122.L$2 = this;
            c21122.I$0 = i;
            c21122.I$1 = 0;
            c21122.label = 2;
            motionPlan3 = motionPlan2;
            mutex2 = mutex;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
        }
    }

    private static final void queryCompletionStatus$lambda$79$checkAccepted(GrblReadGateway grblReadGateway, MotionPlan motionPlan) {
        synchronized (grblReadGateway.writeLock) {
            if (grblReadGateway.stopped || grblReadGateway.plan != motionPlan || grblReadGateway.nextLine != motionPlan.getLines().size()) {
                throw new IllegalStateException("任务尚未全部确认或已失效，不能确认完成".toString());
            }
            if (!motionPlan.getIsTrialWrite() && !motionPlan.isLocalControl() && grblReadGateway.permit == null) {
                throw new IllegalStateException("任务未取得已验证许可".toString());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$exchange$3 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$exchange$3", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21083 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ boolean $allowUnsupportedScale;
        final /* synthetic */ MotionPlan $completionInputBoundary;
        final /* synthetic */ String $maintenanceCommand;
        final /* synthetic */ MotionPlan $pausedInputBoundary;
        final /* synthetic */ Query $query;
        final /* synthetic */ String $requiredReplyPrefix;
        final /* synthetic */ Function0<Boolean> $stillCurrent;
        final /* synthetic */ MotionPlan $stoppedParent;
        final /* synthetic */ long $timeoutMs;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ GrblReadGateway this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21083(MotionPlan motionPlan, GrblReadGateway grblReadGateway, Query query, String str, MotionPlan motionPlan2, long j, Function0<Boolean> function0, boolean z, String str2, MotionPlan motionPlan3, Continuation<? super C21083> continuation) {
            super(2, continuation);
            this.$pausedInputBoundary = motionPlan;
            this.this$0 = grblReadGateway;
            this.$query = query;
            this.$requiredReplyPrefix = str;
            this.$completionInputBoundary = motionPlan2;
            this.$timeoutMs = j;
            this.$stillCurrent = function0;
            this.$allowUnsupportedScale = z;
            this.$maintenanceCommand = str2;
            this.$stoppedParent = motionPlan3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21083 c21083 = new C21083(this.$pausedInputBoundary, this.this$0, this.$query, this.$requiredReplyPrefix, this.$completionInputBoundary, this.$timeoutMs, this.$stillCurrent, this.$allowUnsupportedScale, this.$maintenanceCommand, this.$stoppedParent, continuation);
            c21083.L$0 = obj;
            return c21083;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((C21083) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            byte[] bytes;
            GrblReadGateway grblReadGateway;
            boolean z;
            Object objM8696constructorimpl;
            StringBuilder sbAppend;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionPlan motionPlan = this.$pausedInputBoundary;
            boolean z2 = motionPlan != null && motionPlan == this.this$0.plan && this.$query == Query.MODAL && this.this$0.getRequiresCommandBoundaryStop() && this.this$0.queuedPause && this.this$0.holdRequested && Intrinsics.areEqual(this.$requiredReplyPrefix, "[GC:");
            MotionPlan motionPlan2 = this.$completionInputBoundary;
            boolean z3 = (motionPlan2 == null || motionPlan2 != this.this$0.plan || this.$query != Query.MODAL || !this.this$0.getRequiresCommandBoundaryStop() || this.this$0.stopped || this.this$0.getPaused() || this.this$0.holdRequested || this.$completionInputBoundary.getSafety().getMode().getLaser() || !Intrinsics.areEqual(this.$requiredReplyPrefix, "[GC:")) ? false : true;
            if (this.this$0.plan != null && this.$query != Query.STATUS && !z2 && !z3) {
                throw new IllegalStateException("发送期间不能插入普通查询".toString());
            }
            long jNanoTime = System.nanoTime() + (this.$timeoutMs * AnimationKt.MillisToNanos);
            if (!z2 && !z3) {
                MotionPlan motionPlan3 = this.this$0.plan;
                GrblReadGateway grblReadGateway2 = this.this$0;
                if (motionPlan3 != null) {
                    grblReadGateway2.clearMotionBoundary();
                } else {
                    grblReadGateway2.lines.clear();
                    StringsKt.clear(this.this$0.pending);
                }
            }
            Object obj2 = this.this$0.writeLock;
            Function0<Boolean> function0 = this.$stillCurrent;
            String str = this.$maintenanceCommand;
            GrblReadGateway grblReadGateway3 = this.this$0;
            MotionPlan motionPlan4 = this.$stoppedParent;
            Query query = this.$query;
            synchronized (obj2) {
                if (function0.invoke().booleanValue()) {
                    if (str != null && (!grblReadGateway3.maintenanceActive || grblReadGateway3.plan != null || (grblReadGateway3.stopped && !grblReadGateway3.allowsStoppedSetup(motionPlan4) && (!Intrinsics.areEqual(str, "$X") || !grblReadGateway3.allowsStoppedResetUnlock(motionPlan4))))) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (query == Query.STATUS) {
                        grblReadGateway3.lastStatusQueryStartedAt = System.nanoTime();
                    }
                    Long l = (Long) grblReadGateway3.diagnosticSession.invoke();
                    if (l != null) {
                        long jLongValue = l.longValue();
                        synchronized (grblReadGateway3.diagnosticLock) {
                            Long l2 = (Long) grblReadGateway3.diagnosticSession.invoke();
                            if (l2 != null && l2.longValue() == jLongValue) {
                                Long l3 = grblReadGateway3.traceSession;
                                if (l3 == null || l3.longValue() != jLongValue) {
                                    grblReadGateway3.traceSession = Boxing.boxLong(jLongValue);
                                    grblReadGateway3.recentCommunication.clear();
                                    grblReadGateway3.lastMotionSent = "未发送";
                                    grblReadGateway3.tracedStatus = null;
                                }
                                if (grblReadGateway3.recentCommunication.size() == 64) {
                                    grblReadGateway3.recentCommunication.removeFirst();
                                }
                                ArrayDeque arrayDeque = grblReadGateway3.recentCommunication;
                                long jNanoTime2 = System.nanoTime() / AnimationKt.MillisToNanos;
                                if (str == null) {
                                    Intrinsics.checkNotNull(query);
                                    sbAppend = new StringBuilder("查询 ").append(query.name());
                                } else {
                                    sbAppend = new StringBuilder("主板写入 ").append(str);
                                }
                                arrayDeque.addLast(jNanoTime2 + "ms " + ((Object) sbAppend.toString()));
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                    }
                    if (query == null || (bytes = query.bytes()) == null) {
                        if (str == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        bytes = (((Object) str) + "\n").getBytes(Charsets.US_ASCII);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    }
                    grblReadGateway3.writeSerial(bytes, 1000);
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("设备连接已改变，请重新连接".toString());
                }
            }
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[2048];
            loop0: while (true) {
                if (System.nanoTime() < jNanoTime) {
                    JobKt.ensureActive(coroutineScope.getCoroutineContext());
                    if (this.$stillCurrent.invoke().booleanValue()) {
                        while (true) {
                            boolean zIsEmpty = this.this$0.lines.isEmpty();
                            grblReadGateway = this.this$0;
                            if (!zIsEmpty) {
                                String str2 = (String) grblReadGateway.lines.removeFirst();
                                if (this.$allowUnsupportedScale && Intrinsics.areEqual(this.$maintenanceCommand, "$Laser/FullPower=1000")) {
                                    z = true;
                                    if (StringsKt.equals(str2, "error:3", true)) {
                                        return CollectionsKt.listOf("error:3");
                                    }
                                } else {
                                    z = true;
                                }
                                if (StringsKt.startsWith(str2, "error:", z) || StringsKt.startsWith(str2, "ALARM:", z)) {
                                    String str3 = this.$maintenanceCommand;
                                    if (str3 == null) {
                                        Query query2 = this.$query;
                                        Intrinsics.checkNotNull(query2);
                                        str3 = new String(query2.bytes(), Charsets.US_ASCII);
                                    }
                                    GrblReadGateway grblReadGateway4 = this.this$0;
                                    throw new ControllerReplyException(str2, str3, grblReadGateway4.parseStatus(grblReadGateway4.latestRawStatus));
                                }
                                GrblStatus status = this.this$0.parseStatus(str2);
                                if (status != null) {
                                    GrblReadGateway grblReadGateway5 = this.this$0;
                                    grblReadGateway5.checkMotionStatus(status);
                                    Function1<GrblStatus, Unit> onStatus = grblReadGateway5.getOnStatus();
                                    if (onStatus != null) {
                                        onStatus.invoke(status);
                                    }
                                }
                                if (this.$query == Query.STATUS && status != null) {
                                    return CollectionsKt.listOf(str2);
                                }
                                if (this.$query != Query.STATUS) {
                                    if (Intrinsics.areEqual(str2, "ok")) {
                                        String str4 = this.$requiredReplyPrefix;
                                        if (str4 == null) {
                                            break loop0;
                                        }
                                        ArrayList arrayList2 = arrayList;
                                        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                            Iterator it = arrayList2.iterator();
                                            while (it.hasNext()) {
                                                if (StringsKt.startsWith$default((String) it.next(), str4, false, 2, (Object) null)) {
                                                    break loop0;
                                                }
                                            }
                                        }
                                        if (z2 || z3) {
                                            arrayList.add("ok");
                                        }
                                    } else {
                                        if (StringsKt.startsWith$default(str2, "[", false, 2, (Object) null) || StringsKt.startsWith$default(str2, "$", false, 2, (Object) null) || StringsKt.startsWith$default(str2, "Grbl", false, 2, (Object) null)) {
                                            arrayList.add(StringsKt.take(str2, 256));
                                        }
                                        if (arrayList.size() > 128) {
                                            throw new IOException("控制器回复超出限制");
                                        }
                                    }
                                }
                            }
                        }
                        int serial = grblReadGateway.readSerial(bArr, Imgproc.COLOR_BGR2YUV_YVYU);
                        if (serial < 0) {
                            throw new IOException("设备读取已中断");
                        }
                        for (int i = 0; i < serial; i++) {
                            char c = (char) (bArr[i] & UByte.MAX_VALUE);
                            if (c == '\n') {
                                this.this$0.enqueuePending();
                            } else if (c != '\r') {
                                this.this$0.pending.append(c);
                            }
                            if (this.this$0.pending.length() > 4096 || this.this$0.lines.size() > 128) {
                                throw new IOException("串口数据不是有效的受限GRBL回复");
                            }
                        }
                    } else {
                        throw new IllegalStateException("设备连接或任务状态已改变".toString());
                    }
                } else {
                    throw new IOException(this.this$0.transport == DeviceTransport.BLUETOOTH ? "写字机响应超时，请拔插电源后，再进行蓝牙连接" : "GRBL响应超时；请检查供电、数据线及115200波特率");
                }
            }
            List<String> list = CollectionsKt.toList(arrayList);
            if (this.$query == Query.SETTINGS) {
                this.this$0.settingsSnapshot = list;
            }
            if (this.$query == Query.MODAL) {
                GrblReadGateway grblReadGateway6 = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(GrblMotionModal.INSTANCE.parse(list));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                grblReadGateway6.modalSnapshot = (GrblMotionModal) (Result.m8702isFailureimpl(objM8696constructorimpl) ? null : objM8696constructorimpl);
            }
            return list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object exchange$default(GrblReadGateway grblReadGateway, Query query, long j, String str, Function0 function0, boolean z, MotionPlan motionPlan, String str2, MotionPlan motionPlan2, MotionPlan motionPlan3, Continuation continuation, int i, Object obj) {
        return grblReadGateway.exchange(query, (i & 2) != 0 ? 2500L : j, (i & 4) != 0 ? null : str, (i & 8) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GrblReadGateway.exchange$lambda$80());
            }
        } : function0, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : motionPlan, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : motionPlan2, (i & 256) != 0 ? null : motionPlan3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object exchange(Query query, long j, String str, Function0<Boolean> function0, boolean z, MotionPlan motionPlan, String str2, MotionPlan motionPlan2, MotionPlan motionPlan3, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C21083(motionPlan2, this, query, str2, motionPlan3, j, function0, z, str, motionPlan, null), continuation);
    }

    public static /* synthetic */ Object unlockAlarm$default(GrblReadGateway grblReadGateway, Function0 function0, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2500;
        }
        return grblReadGateway.unlockAlarm(function0, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02bb A[Catch: all -> 0x039b, TRY_ENTER, TryCatch #17 {all -> 0x039b, blocks: (B:101:0x02bb, B:102:0x02bd, B:104:0x02c2, B:110:0x02d0, B:111:0x02d1, B:150:0x038f, B:151:0x0391, B:153:0x0396, B:154:0x0397, B:156:0x0399, B:157:0x039a, B:103:0x02be, B:152:0x0392), top: B:184:0x0031, inners: #8, #15 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02d2 A[Catch: all -> 0x02f5, TRY_ENTER, TryCatch #13 {all -> 0x02f5, blocks: (B:99:0x02b3, B:112:0x02d2, B:114:0x02d8, B:115:0x02eb, B:116:0x02f4, B:95:0x028e), top: B:191:0x028e }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02d8 A[Catch: all -> 0x02f5, TryCatch #13 {all -> 0x02f5, blocks: (B:99:0x02b3, B:112:0x02d2, B:114:0x02d8, B:115:0x02eb, B:116:0x02f4, B:95:0x028e), top: B:191:0x028e }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:122:0x0308 A[Catch: all -> 0x0343, TryCatch #1 {all -> 0x0343, blocks: (B:91:0x027b, B:120:0x02fb, B:121:0x0307, B:122:0x0308, B:123:0x031b, B:124:0x031c, B:125:0x0342), top: B:171:0x0216 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x031c A[Catch: all -> 0x0343, TryCatch #1 {all -> 0x0343, blocks: (B:91:0x027b, B:120:0x02fb, B:121:0x0307, B:122:0x0308, B:123:0x031b, B:124:0x031c, B:125:0x0342), top: B:171:0x0216 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0357  */
    /* JADX WARN: Code duplicated, block: B:178:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x022d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0392 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x022a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0189 A[Catch: all -> 0x0380, TRY_LEAVE, TryCatch #0 {all -> 0x0380, blocks: (B:57:0x017f, B:59:0x0189), top: B:169:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0218 A[Catch: all -> 0x0345, TryCatch #3 {all -> 0x0345, blocks: (B:71:0x0204, B:73:0x0218, B:75:0x021e, B:87:0x023d, B:89:0x0243), top: B:174:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x021e A[Catch: all -> 0x0345, TRY_LEAVE, TryCatch #3 {all -> 0x0345, blocks: (B:71:0x0204, B:73:0x0218, B:75:0x021e, B:87:0x023d, B:89:0x0243), top: B:174:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code duplicated, block: B:87:0x023d A[Catch: all -> 0x0345, TRY_ENTER, TryCatch #3 {all -> 0x0345, blocks: (B:71:0x0204, B:73:0x0218, B:75:0x021e, B:87:0x023d, B:89:0x0243), top: B:174:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0243 A[Catch: all -> 0x0345, TRY_LEAVE, TryCatch #3 {all -> 0x0345, blocks: (B:71:0x0204, B:73:0x0218, B:75:0x021e, B:87:0x023d, B:89:0x0243), top: B:174:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0282  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v51, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v24, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final Object unlockAlarm(Function0<Boolean> function0, long j, Continuation<? super Boolean> continuation) throws Throwable {
        C21201 c21201;
        ?? r5;
        ?? r15;
        ?? r16;
        ?? r6;
        long j2;
        Object obj;
        Function0<Boolean> function1;
        int i;
        int i2;
        Object obj2;
        Function0<Boolean> function2;
        int i3;
        int i4;
        long j3;
        ?? r7;
        ?? r18;
        GrblStatus grblStatus;
        String[] strArr;
        int i5;
        int i6;
        ?? r22;
        Object obj3;
        Object obj4;
        char c;
        Object objExchange$default;
        GrblStatus grblStatus2;
        long j4;
        Function0<Boolean> function3;
        ?? r14;
        int i7;
        int i8;
        GrblReadGateway grblReadGateway;
        Object objUnlockAlarm$lambda$91$readStatus;
        int i9;
        Function0<Boolean> function4;
        ?? r17;
        GrblStatus grblStatus3;
        ?? r3;
        GrblStatus grblStatus4;
        String[] strArr2;
        ?? r8;
        ?? r9;
        int i10;
        long j5;
        int i11;
        long j6;
        Function0<Boolean> function5;
        GrblStatus grblStatus5;
        GrblStatus grblStatus6;
        int i12;
        int i13;
        Object objUnlockAlarm$lambda$91$readStatus2;
        GrblStatus grblStatus7;
        String inputBlockReason;
        String str = "设备";
        ?? r2 = "设备";
        String str2 = "警报未解除：";
        if (continuation instanceof C21201) {
            c21201 = (C21201) continuation;
            if ((c21201.label & Integer.MIN_VALUE) != 0) {
                c21201.label -= Integer.MIN_VALUE;
            } else {
                c21201 = new C21201(continuation);
            }
        } else {
            c21201 = new C21201(continuation);
        }
        C21201 c21202 = c21201;
        Object obj5 = c21202.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c21202.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj5);
                        Mutex mutex = this.gate;
                        c21202.L$0 = function0;
                        c21202.L$1 = mutex;
                        j2 = j;
                        c21202.J$0 = j2;
                        c21202.I$0 = 0;
                        c21202.label = 1;
                        obj = null;
                        if (mutex.lock(null, c21202) != coroutine_suspended) {
                            function1 = function0;
                            r5 = mutex;
                            i = 0;
                            try {
                                synchronized (this.writeLock) {
                                    if (this.plan == null || this.stopped || this.maintenanceActive || !function1.invoke().booleanValue()) {
                                        throw new IllegalStateException("请先结束当前操作并重新连接".toString());
                                    }
                                    this.maintenanceActive = true;
                                    Unit unit = Unit.INSTANCE;
                                }
                                try {
                                    c21202.L$0 = function1;
                                    c21202.L$1 = r5;
                                    c21202.J$0 = j2;
                                    c21202.I$0 = i;
                                    c21202.I$1 = 0;
                                    i2 = 2;
                                    c21202.label = 2;
                                    Object objUnlockAlarm$lambda$91$readStatus3 = unlockAlarm$lambda$91$readStatus(this, j2, function1, c21202);
                                    if (objUnlockAlarm$lambda$91$readStatus3 != coroutine_suspended) {
                                        obj2 = obj;
                                        function2 = function1;
                                        long j7 = j2;
                                        i3 = i;
                                        i4 = 0;
                                        obj5 = objUnlockAlarm$lambda$91$readStatus3;
                                        j3 = j7;
                                        r7 = r5;
                                        try {
                                            grblStatus = (GrblStatus) obj5;
                                            strArr = new String[i2];
                                            strArr[0] = "Idle";
                                            strArr[1] = "Alarm";
                                            try {
                                                if (!CollectionsKt.listOf((Object[]) strArr).contains(grblStatus.getState())) {
                                                    Query query = Query.SETTINGS;
                                                    c21202.L$0 = function2;
                                                    c21202.L$1 = r7;
                                                    c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus);
                                                    c21202.L$3 = this;
                                                    c21202.J$0 = j3;
                                                    c21202.I$0 = i3;
                                                    c21202.I$1 = i4;
                                                    c21202.label = 3;
                                                    r18 = r7;
                                                    i5 = i4;
                                                    i6 = i3;
                                                    r22 = i2;
                                                    obj3 = obj2;
                                                    obj4 = coroutine_suspended;
                                                    c = 1;
                                                    try {
                                                        objExchange$default = exchange$default(this, query, j3, null, function2, false, null, null, null, null, c21202, 500, null);
                                                        if (objExchange$default == obj4) {
                                                            return obj4;
                                                        }
                                                        grblStatus2 = grblStatus;
                                                        j4 = j3;
                                                        function3 = function2;
                                                        r14 = r18;
                                                        i7 = i5;
                                                        i8 = i6;
                                                        grblReadGateway = this;
                                                        try {
                                                            grblReadGateway.readLimitConfiguration((List) objExchange$default);
                                                            c21202.L$0 = function3;
                                                            c21202.L$1 = r14;
                                                            c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                                                            c21202.L$3 = obj3;
                                                            c21202.J$0 = j4;
                                                            c21202.I$0 = i8;
                                                            c21202.I$1 = i7;
                                                            c21202.label = 4;
                                                            objUnlockAlarm$lambda$91$readStatus = unlockAlarm$lambda$91$readStatus(this, j4, function3, c21202);
                                                            if (objUnlockAlarm$lambda$91$readStatus == obj4) {
                                                                return obj4;
                                                            }
                                                            i9 = i7;
                                                            function4 = function3;
                                                            r17 = r14;
                                                            r15 = obj3;
                                                            grblStatus3 = grblStatus2;
                                                            r3 = r17;
                                                            try {
                                                                grblStatus4 = (GrblStatus) objUnlockAlarm$lambda$91$readStatus;
                                                                strArr2 = new String[2];
                                                                try {
                                                                    strArr2[0] = "Idle";
                                                                    strArr2[c] = "Alarm";
                                                                    try {
                                                                        if (CollectionsKt.listOf((Object[]) strArr2).contains(grblStatus4.getState())) {
                                                                            throw new IllegalStateException((str + grblStatus4.getLabel() + "，暂不能解除警报").toString());
                                                                        }
                                                                        if (grblStatus4.getInputBlockReason() == null) {
                                                                            String inputBlockReason2 = grblStatus4.getInputBlockReason();
                                                                            Intrinsics.checkNotNull(inputBlockReason2);
                                                                            throw new IllegalStateException(inputBlockReason2.toString());
                                                                        }
                                                                        if (Intrinsics.areEqual(grblStatus4.getState(), "Idle")) {
                                                                            try {
                                                                                synchronized (this.writeLock) {
                                                                                    this.maintenanceActive = false;
                                                                                    Unit unit2 = Unit.INSTANCE;
                                                                                }
                                                                                r8 = r3;
                                                                                r9 = 0;
                                                                            } catch (Throwable th) {
                                                                                th = th;
                                                                                r6 = r3;
                                                                                r16 = r15;
                                                                                r6.unlock(r16);
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            if (this.dialect == ControllerDialect.GRBL) {
                                                                                throw new IllegalStateException("当前固件不支持解除警报".toString());
                                                                            }
                                                                            c21202.L$0 = function4;
                                                                            c21202.L$1 = r3;
                                                                            c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus3);
                                                                            c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus4);
                                                                            c21202.J$0 = j4;
                                                                            c21202.I$0 = i8;
                                                                            c21202.I$1 = i9;
                                                                            c21202.label = 5;
                                                                            i10 = i8;
                                                                            j5 = j4;
                                                                            i11 = i9;
                                                                            r15 = 0;
                                                                            if (exchange$default(this, null, j5, "$X", function4, false, null, null, null, null, c21202, 496, null) == obj4) {
                                                                                return obj4;
                                                                            }
                                                                            j6 = j5;
                                                                            function5 = function4;
                                                                            grblStatus5 = grblStatus3;
                                                                            grblStatus6 = grblStatus4;
                                                                            i12 = i11;
                                                                            i13 = i10;
                                                                            r2 = r3;
                                                                            try {
                                                                                c21202.L$0 = SpillingKt.nullOutSpilledVariable(function5);
                                                                                c21202.L$1 = r2;
                                                                                c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus5);
                                                                                c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus6);
                                                                                c21202.J$0 = j6;
                                                                                c21202.I$0 = i13;
                                                                                c21202.I$1 = i12;
                                                                                c21202.label = 6;
                                                                                objUnlockAlarm$lambda$91$readStatus2 = unlockAlarm$lambda$91$readStatus(this, j6, function5, c21202);
                                                                                if (objUnlockAlarm$lambda$91$readStatus2 == obj4) {
                                                                                    return obj4;
                                                                                }
                                                                                obj5 = objUnlockAlarm$lambda$91$readStatus2;
                                                                                r2 = r2;
                                                                                r15 = r15;
                                                                                grblStatus7 = (GrblStatus) obj5;
                                                                                if (grblStatus7.getIdleBlockReason() == null) {
                                                                                    inputBlockReason = grblStatus7.getInputBlockReason();
                                                                                    if (inputBlockReason == null) {
                                                                                        inputBlockReason = str2 + grblStatus7.getLabel();
                                                                                    }
                                                                                    throw new IllegalStateException(inputBlockReason.toString());
                                                                                }
                                                                                synchronized (this.writeLock) {
                                                                                    this.maintenanceActive = r15;
                                                                                    Unit unit3 = Unit.INSTANCE;
                                                                                }
                                                                                r8 = r2;
                                                                                r9 = c;
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                synchronized (this.writeLock) {
                                                                                    this.maintenanceActive = r15;
                                                                                    Unit unit4 = Unit.INSTANCE;
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        }
                                                                        Boolean boolBoxBoolean = Boxing.boxBoolean(r9);
                                                                        r8.unlock(null);
                                                                        return boolBoxBoolean;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        r2 = r22;
                                                                        synchronized (this.writeLock) {
                                                                            this.maintenanceActive = r15;
                                                                            Unit unit5 = Unit.INSTANCE;
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    r22 = r3;
                                                                    r15 = 0;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                r22 = r3;
                                                                r15 = 0;
                                                            }
                                                            r2 = r22;
                                                            synchronized (this.writeLock) {
                                                                this.maintenanceActive = r15;
                                                                Unit unit6 = Unit.INSTANCE;
                                                            }
                                                            throw th;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            r15 = 0;
                                                            r2 = r14;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        r15 = 0;
                                                        r2 = r18;
                                                    }
                                                } else {
                                                    r18 = r7;
                                                    r15 = 0;
                                                    try {
                                                        throw new IllegalStateException(("设备" + grblStatus.getLabel() + "，暂不能解除警报").toString());
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                    }
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                r18 = r7;
                                            }
                                            r15 = 0;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            r18 = r7;
                                            r15 = 0;
                                        }
                                        r2 = r18;
                                        synchronized (this.writeLock) {
                                            this.maintenanceActive = r15;
                                            Unit unit7 = Unit.INSTANCE;
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    r15 = 0;
                                    r2 = r5;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                r16 = 0;
                                r6 = r5;
                                r6.unlock(r16);
                                throw th;
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        int i14 = c21202.I$0;
                        j2 = c21202.J$0;
                        Mutex mutex2 = (Mutex) c21202.L$1;
                        function1 = (Function0) c21202.L$0;
                        ResultKt.throwOnFailure(obj5);
                        i = i14;
                        r5 = mutex2;
                        obj = null;
                        synchronized (this.writeLock) {
                            if (this.plan == null) {
                                break;
                            }
                            throw new IllegalStateException("请先结束当前操作并重新连接".toString());
                        }
                    case 2:
                        int i15 = c21202.I$1;
                        int i16 = c21202.I$0;
                        long j8 = c21202.J$0;
                        Mutex mutex3 = (Mutex) c21202.L$1;
                        Function0<Boolean> function6 = (Function0) c21202.L$0;
                        try {
                            ResultKt.throwOnFailure(obj5);
                            obj2 = null;
                            j3 = j8;
                            i4 = i15;
                            i3 = i16;
                            r7 = mutex3;
                            function2 = function6;
                            i2 = 2;
                            grblStatus = (GrblStatus) obj5;
                            strArr = new String[i2];
                            strArr[0] = "Idle";
                            strArr[1] = "Alarm";
                            if (!CollectionsKt.listOf((Object[]) strArr).contains(grblStatus.getState())) {
                                r18 = r7;
                                r15 = 0;
                                throw new IllegalStateException(("设备" + grblStatus.getLabel() + "，暂不能解除警报").toString());
                            }
                            Query query2 = Query.SETTINGS;
                            c21202.L$0 = function2;
                            c21202.L$1 = r7;
                            c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus);
                            c21202.L$3 = this;
                            c21202.J$0 = j3;
                            c21202.I$0 = i3;
                            c21202.I$1 = i4;
                            c21202.label = 3;
                            r18 = r7;
                            i5 = i4;
                            i6 = i3;
                            r22 = i2;
                            obj3 = obj2;
                            obj4 = coroutine_suspended;
                            c = 1;
                            objExchange$default = exchange$default(this, query2, j3, null, function2, false, null, null, null, null, c21202, 500, null);
                            if (objExchange$default == obj4) {
                                return obj4;
                            }
                            grblStatus2 = grblStatus;
                            j4 = j3;
                            function3 = function2;
                            r14 = r18;
                            i7 = i5;
                            i8 = i6;
                            grblReadGateway = this;
                            grblReadGateway.readLimitConfiguration((List) objExchange$default);
                            c21202.L$0 = function3;
                            c21202.L$1 = r14;
                            c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                            c21202.L$3 = obj3;
                            c21202.J$0 = j4;
                            c21202.I$0 = i8;
                            c21202.I$1 = i7;
                            c21202.label = 4;
                            objUnlockAlarm$lambda$91$readStatus = unlockAlarm$lambda$91$readStatus(this, j4, function3, c21202);
                            if (objUnlockAlarm$lambda$91$readStatus == obj4) {
                                return obj4;
                            }
                            i9 = i7;
                            function4 = function3;
                            r17 = r14;
                            r15 = obj3;
                            grblStatus3 = grblStatus2;
                            r3 = r17;
                            grblStatus4 = (GrblStatus) objUnlockAlarm$lambda$91$readStatus;
                            strArr2 = new String[2];
                            strArr2[0] = "Idle";
                            strArr2[c] = "Alarm";
                            if (CollectionsKt.listOf((Object[]) strArr2).contains(grblStatus4.getState())) {
                                throw new IllegalStateException((str + grblStatus4.getLabel() + "，暂不能解除警报").toString());
                            }
                            if (grblStatus4.getInputBlockReason() == null) {
                                String inputBlockReason3 = grblStatus4.getInputBlockReason();
                                Intrinsics.checkNotNull(inputBlockReason3);
                                throw new IllegalStateException(inputBlockReason3.toString());
                            }
                            if (Intrinsics.areEqual(grblStatus4.getState(), "Idle")) {
                                synchronized (this.writeLock) {
                                    this.maintenanceActive = false;
                                    Unit unit8 = Unit.INSTANCE;
                                    r8 = r3;
                                    r9 = 0;
                                }
                            } else {
                                if (this.dialect == ControllerDialect.GRBL) {
                                    throw new IllegalStateException("当前固件不支持解除警报".toString());
                                }
                                c21202.L$0 = function4;
                                c21202.L$1 = r3;
                                c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus3);
                                c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus4);
                                c21202.J$0 = j4;
                                c21202.I$0 = i8;
                                c21202.I$1 = i9;
                                c21202.label = 5;
                                i10 = i8;
                                j5 = j4;
                                i11 = i9;
                                r15 = 0;
                                if (exchange$default(this, null, j5, "$X", function4, false, null, null, null, null, c21202, 496, null) == obj4) {
                                    return obj4;
                                }
                                j6 = j5;
                                function5 = function4;
                                grblStatus5 = grblStatus3;
                                grblStatus6 = grblStatus4;
                                i12 = i11;
                                i13 = i10;
                                r2 = r3;
                                c21202.L$0 = SpillingKt.nullOutSpilledVariable(function5);
                                c21202.L$1 = r2;
                                c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus5);
                                c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus6);
                                c21202.J$0 = j6;
                                c21202.I$0 = i13;
                                c21202.I$1 = i12;
                                c21202.label = 6;
                                objUnlockAlarm$lambda$91$readStatus2 = unlockAlarm$lambda$91$readStatus(this, j6, function5, c21202);
                                if (objUnlockAlarm$lambda$91$readStatus2 == obj4) {
                                    return obj4;
                                }
                                obj5 = objUnlockAlarm$lambda$91$readStatus2;
                                r2 = r2;
                                r15 = r15;
                                grblStatus7 = (GrblStatus) obj5;
                                if (grblStatus7.getIdleBlockReason() == null) {
                                    inputBlockReason = grblStatus7.getInputBlockReason();
                                    if (inputBlockReason == null) {
                                        inputBlockReason = str2 + grblStatus7.getLabel();
                                    }
                                    throw new IllegalStateException(inputBlockReason.toString());
                                }
                                synchronized (this.writeLock) {
                                    this.maintenanceActive = r15;
                                    Unit unit9 = Unit.INSTANCE;
                                    r8 = r2;
                                    r9 = c;
                                }
                            }
                            Boolean boolBoxBoolean2 = Boxing.boxBoolean(r9);
                            r8.unlock(null);
                            return boolBoxBoolean2;
                            r2 = r22;
                            synchronized (this.writeLock) {
                                this.maintenanceActive = r15;
                                Unit unit10 = Unit.INSTANCE;
                                throw th;
                            }
                            r15 = 0;
                            r2 = r18;
                        } catch (Throwable th13) {
                            th = th13;
                            r15 = 0;
                            r2 = mutex3;
                        }
                        synchronized (this.writeLock) {
                            this.maintenanceActive = r15;
                            Unit unit11 = Unit.INSTANCE;
                            throw th;
                        }
                    case 3:
                        int i17 = c21202.I$1;
                        i8 = c21202.I$0;
                        j4 = c21202.J$0;
                        grblReadGateway = (GrblReadGateway) c21202.L$3;
                        grblStatus2 = (GrblStatus) c21202.L$2;
                        Mutex mutex4 = (Mutex) c21202.L$1;
                        function3 = (Function0) c21202.L$0;
                        ResultKt.throwOnFailure(obj5);
                        c = 1;
                        obj3 = null;
                        i7 = i17;
                        objExchange$default = obj5;
                        obj4 = coroutine_suspended;
                        r14 = mutex4;
                        grblReadGateway.readLimitConfiguration((List) objExchange$default);
                        c21202.L$0 = function3;
                        c21202.L$1 = r14;
                        c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                        c21202.L$3 = obj3;
                        c21202.J$0 = j4;
                        c21202.I$0 = i8;
                        c21202.I$1 = i7;
                        c21202.label = 4;
                        objUnlockAlarm$lambda$91$readStatus = unlockAlarm$lambda$91$readStatus(this, j4, function3, c21202);
                        if (objUnlockAlarm$lambda$91$readStatus == obj4) {
                            return obj4;
                        }
                        i9 = i7;
                        function4 = function3;
                        r17 = r14;
                        r15 = obj3;
                        grblStatus3 = grblStatus2;
                        r3 = r17;
                        grblStatus4 = (GrblStatus) objUnlockAlarm$lambda$91$readStatus;
                        strArr2 = new String[2];
                        strArr2[0] = "Idle";
                        strArr2[c] = "Alarm";
                        if (CollectionsKt.listOf((Object[]) strArr2).contains(grblStatus4.getState())) {
                            throw new IllegalStateException((str + grblStatus4.getLabel() + "，暂不能解除警报").toString());
                        }
                        if (grblStatus4.getInputBlockReason() == null) {
                            String inputBlockReason4 = grblStatus4.getInputBlockReason();
                            Intrinsics.checkNotNull(inputBlockReason4);
                            throw new IllegalStateException(inputBlockReason4.toString());
                        }
                        if (Intrinsics.areEqual(grblStatus4.getState(), "Idle")) {
                            synchronized (this.writeLock) {
                                this.maintenanceActive = false;
                                Unit unit12 = Unit.INSTANCE;
                                r8 = r3;
                                r9 = 0;
                            }
                        } else {
                            if (this.dialect == ControllerDialect.GRBL) {
                                throw new IllegalStateException("当前固件不支持解除警报".toString());
                            }
                            c21202.L$0 = function4;
                            c21202.L$1 = r3;
                            c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus3);
                            c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus4);
                            c21202.J$0 = j4;
                            c21202.I$0 = i8;
                            c21202.I$1 = i9;
                            c21202.label = 5;
                            i10 = i8;
                            j5 = j4;
                            i11 = i9;
                            r15 = 0;
                            if (exchange$default(this, null, j5, "$X", function4, false, null, null, null, null, c21202, 496, null) == obj4) {
                                return obj4;
                            }
                            j6 = j5;
                            function5 = function4;
                            grblStatus5 = grblStatus3;
                            grblStatus6 = grblStatus4;
                            i12 = i11;
                            i13 = i10;
                            r2 = r3;
                            c21202.L$0 = SpillingKt.nullOutSpilledVariable(function5);
                            c21202.L$1 = r2;
                            c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus5);
                            c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus6);
                            c21202.J$0 = j6;
                            c21202.I$0 = i13;
                            c21202.I$1 = i12;
                            c21202.label = 6;
                            objUnlockAlarm$lambda$91$readStatus2 = unlockAlarm$lambda$91$readStatus(this, j6, function5, c21202);
                            if (objUnlockAlarm$lambda$91$readStatus2 == obj4) {
                                return obj4;
                            }
                            obj5 = objUnlockAlarm$lambda$91$readStatus2;
                            r2 = r2;
                            r15 = r15;
                            grblStatus7 = (GrblStatus) obj5;
                            if (grblStatus7.getIdleBlockReason() == null) {
                                inputBlockReason = grblStatus7.getInputBlockReason();
                                if (inputBlockReason == null) {
                                    inputBlockReason = str2 + grblStatus7.getLabel();
                                }
                                throw new IllegalStateException(inputBlockReason.toString());
                            }
                            synchronized (this.writeLock) {
                                this.maintenanceActive = r15;
                                Unit unit13 = Unit.INSTANCE;
                                r8 = r2;
                                r9 = c;
                            }
                        }
                        Boolean boolBoxBoolean3 = Boxing.boxBoolean(r9);
                        r8.unlock(null);
                        return boolBoxBoolean3;
                        r2 = r22;
                        synchronized (this.writeLock) {
                            this.maintenanceActive = r15;
                            Unit unit14 = Unit.INSTANCE;
                            throw th;
                        }
                    case 4:
                        int i18 = c21202.I$1;
                        i8 = c21202.I$0;
                        j4 = c21202.J$0;
                        grblStatus2 = (GrblStatus) c21202.L$2;
                        Mutex mutex5 = (Mutex) c21202.L$1;
                        function4 = (Function0) c21202.L$0;
                        ResultKt.throwOnFailure(obj5);
                        objUnlockAlarm$lambda$91$readStatus = obj5;
                        obj4 = coroutine_suspended;
                        i9 = i18;
                        str2 = "警报未解除：";
                        c = 1;
                        str = "设备";
                        r15 = 0;
                        r17 = mutex5;
                        grblStatus3 = grblStatus2;
                        r3 = r17;
                        grblStatus4 = (GrblStatus) objUnlockAlarm$lambda$91$readStatus;
                        strArr2 = new String[2];
                        strArr2[0] = "Idle";
                        strArr2[c] = "Alarm";
                        if (CollectionsKt.listOf((Object[]) strArr2).contains(grblStatus4.getState())) {
                            throw new IllegalStateException((str + grblStatus4.getLabel() + "，暂不能解除警报").toString());
                        }
                        if (grblStatus4.getInputBlockReason() == null) {
                            String inputBlockReason5 = grblStatus4.getInputBlockReason();
                            Intrinsics.checkNotNull(inputBlockReason5);
                            throw new IllegalStateException(inputBlockReason5.toString());
                        }
                        if (Intrinsics.areEqual(grblStatus4.getState(), "Idle")) {
                            synchronized (this.writeLock) {
                                this.maintenanceActive = false;
                                Unit unit15 = Unit.INSTANCE;
                                r8 = r3;
                                r9 = 0;
                            }
                        } else {
                            if (this.dialect == ControllerDialect.GRBL) {
                                throw new IllegalStateException("当前固件不支持解除警报".toString());
                            }
                            c21202.L$0 = function4;
                            c21202.L$1 = r3;
                            c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus3);
                            c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus4);
                            c21202.J$0 = j4;
                            c21202.I$0 = i8;
                            c21202.I$1 = i9;
                            c21202.label = 5;
                            i10 = i8;
                            j5 = j4;
                            i11 = i9;
                            r15 = 0;
                            if (exchange$default(this, null, j5, "$X", function4, false, null, null, null, null, c21202, 496, null) == obj4) {
                                return obj4;
                            }
                            j6 = j5;
                            function5 = function4;
                            grblStatus5 = grblStatus3;
                            grblStatus6 = grblStatus4;
                            i12 = i11;
                            i13 = i10;
                            r2 = r3;
                            c21202.L$0 = SpillingKt.nullOutSpilledVariable(function5);
                            c21202.L$1 = r2;
                            c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus5);
                            c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus6);
                            c21202.J$0 = j6;
                            c21202.I$0 = i13;
                            c21202.I$1 = i12;
                            c21202.label = 6;
                            objUnlockAlarm$lambda$91$readStatus2 = unlockAlarm$lambda$91$readStatus(this, j6, function5, c21202);
                            if (objUnlockAlarm$lambda$91$readStatus2 == obj4) {
                                return obj4;
                            }
                            obj5 = objUnlockAlarm$lambda$91$readStatus2;
                            r2 = r2;
                            r15 = r15;
                            grblStatus7 = (GrblStatus) obj5;
                            if (grblStatus7.getIdleBlockReason() == null) {
                                inputBlockReason = grblStatus7.getInputBlockReason();
                                if (inputBlockReason == null) {
                                    inputBlockReason = str2 + grblStatus7.getLabel();
                                }
                                throw new IllegalStateException(inputBlockReason.toString());
                            }
                            synchronized (this.writeLock) {
                                this.maintenanceActive = r15;
                                Unit unit16 = Unit.INSTANCE;
                                r8 = r2;
                                r9 = c;
                            }
                        }
                        Boolean boolBoxBoolean4 = Boxing.boxBoolean(r9);
                        r8.unlock(null);
                        return boolBoxBoolean4;
                        r2 = r22;
                        synchronized (this.writeLock) {
                            this.maintenanceActive = r15;
                            Unit unit17 = Unit.INSTANCE;
                            throw th;
                        }
                    case 5:
                        int i19 = c21202.I$1;
                        i13 = c21202.I$0;
                        j6 = c21202.J$0;
                        grblStatus6 = (GrblStatus) c21202.L$3;
                        grblStatus5 = (GrblStatus) c21202.L$2;
                        Mutex mutex6 = (Mutex) c21202.L$1;
                        Function0<Boolean> function7 = (Function0) c21202.L$0;
                        ResultKt.throwOnFailure(obj5);
                        str2 = "警报未解除：";
                        obj4 = coroutine_suspended;
                        c = 1;
                        function5 = function7;
                        i12 = i19;
                        r15 = 0;
                        r2 = mutex6;
                        c21202.L$0 = SpillingKt.nullOutSpilledVariable(function5);
                        c21202.L$1 = r2;
                        c21202.L$2 = SpillingKt.nullOutSpilledVariable(grblStatus5);
                        c21202.L$3 = SpillingKt.nullOutSpilledVariable(grblStatus6);
                        c21202.J$0 = j6;
                        c21202.I$0 = i13;
                        c21202.I$1 = i12;
                        c21202.label = 6;
                        objUnlockAlarm$lambda$91$readStatus2 = unlockAlarm$lambda$91$readStatus(this, j6, function5, c21202);
                        if (objUnlockAlarm$lambda$91$readStatus2 == obj4) {
                            return obj4;
                        }
                        obj5 = objUnlockAlarm$lambda$91$readStatus2;
                        r2 = r2;
                        r15 = r15;
                        grblStatus7 = (GrblStatus) obj5;
                        if (grblStatus7.getIdleBlockReason() == null) {
                            inputBlockReason = grblStatus7.getInputBlockReason();
                            if (inputBlockReason == null) {
                                inputBlockReason = str2 + grblStatus7.getLabel();
                            }
                            throw new IllegalStateException(inputBlockReason.toString());
                        }
                        synchronized (this.writeLock) {
                            this.maintenanceActive = r15;
                            Unit unit18 = Unit.INSTANCE;
                            r8 = r2;
                            r9 = c;
                            Boolean boolBoxBoolean5 = Boxing.boxBoolean(r9);
                            r8.unlock(null);
                            return boolBoxBoolean5;
                        }
                    case 6:
                        int i20 = c21202.I$1;
                        int i21 = c21202.I$0;
                        long j9 = c21202.J$0;
                        r2 = (Mutex) c21202.L$1;
                        try {
                            ResultKt.throwOnFailure(obj5);
                            str2 = "警报未解除：";
                            c = 1;
                            r15 = 0;
                            r2 = r2;
                            grblStatus7 = (GrblStatus) obj5;
                            if (grblStatus7.getIdleBlockReason() == null) {
                                inputBlockReason = grblStatus7.getInputBlockReason();
                                if (inputBlockReason == null) {
                                    inputBlockReason = str2 + grblStatus7.getLabel();
                                }
                                throw new IllegalStateException(inputBlockReason.toString());
                            }
                            synchronized (this.writeLock) {
                                this.maintenanceActive = r15;
                                Unit unit19 = Unit.INSTANCE;
                                r8 = r2;
                                r9 = c;
                                Boolean boolBoxBoolean6 = Boxing.boxBoolean(r9);
                                r8.unlock(null);
                                return boolBoxBoolean6;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            r15 = 0;
                            synchronized (this.writeLock) {
                                this.maintenanceActive = r15;
                                Unit unit110 = Unit.INSTANCE;
                                throw th;
                            }
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th15) {
                th = th15;
                r15 = 0;
            }
        } catch (Throwable th16) {
            th = th16;
            r5 = r2;
            r16 = 0;
            r6 = r5;
            r6.unlock(r16);
            throw th;
        }
    }

    private static final void unlockAlarm$lambda$91$current$84(Function0<Boolean> function0) {
        if (!function0.invoke().booleanValue()) {
            throw new IllegalStateException("设备连接已改变，请重新连接".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object unlockAlarm$lambda$91$readStatus(GrblReadGateway grblReadGateway, long j, Function0<Boolean> function0, Continuation<? super GrblStatus> continuation) {
        GrblReadGateway$unlockAlarm$2$readStatus$1 grblReadGateway$unlockAlarm$2$readStatus$1;
        GrblReadGateway grblReadGateway2;
        Function0<Boolean> function1;
        if (continuation instanceof GrblReadGateway$unlockAlarm$2$readStatus$1) {
            grblReadGateway$unlockAlarm$2$readStatus$1 = (GrblReadGateway$unlockAlarm$2$readStatus$1) continuation;
            if ((grblReadGateway$unlockAlarm$2$readStatus$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$unlockAlarm$2$readStatus$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$unlockAlarm$2$readStatus$1 = new GrblReadGateway$unlockAlarm$2$readStatus$1(continuation);
            }
        } else {
            grblReadGateway$unlockAlarm$2$readStatus$1 = new GrblReadGateway$unlockAlarm$2$readStatus$1(continuation);
        }
        GrblReadGateway$unlockAlarm$2$readStatus$1 grblReadGateway$unlockAlarm$2$readStatus$2 = grblReadGateway$unlockAlarm$2$readStatus$1;
        Object objExchange$default = grblReadGateway$unlockAlarm$2$readStatus$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = grblReadGateway$unlockAlarm$2$readStatus$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExchange$default);
            unlockAlarm$lambda$91$current$84(function0);
            Query query = Query.STATUS;
            grblReadGateway$unlockAlarm$2$readStatus$2.L$0 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
            grblReadGateway$unlockAlarm$2$readStatus$2.L$1 = function0;
            grblReadGateway$unlockAlarm$2$readStatus$2.L$2 = grblReadGateway;
            grblReadGateway$unlockAlarm$2$readStatus$2.J$0 = j;
            grblReadGateway$unlockAlarm$2$readStatus$2.label = 1;
            objExchange$default = exchange$default(grblReadGateway, query, j, null, function0, false, null, null, null, null, grblReadGateway$unlockAlarm$2$readStatus$2, 500, null);
            if (objExchange$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            grblReadGateway2 = grblReadGateway;
            function1 = function0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = grblReadGateway$unlockAlarm$2$readStatus$2.J$0;
            grblReadGateway2 = (GrblReadGateway) grblReadGateway$unlockAlarm$2$readStatus$2.L$2;
            function1 = (Function0) grblReadGateway$unlockAlarm$2$readStatus$2.L$1;
            ResultKt.throwOnFailure(objExchange$default);
        }
        GrblStatus status = grblReadGateway2.parseStatus((String) CollectionsKt.single((List) objExchange$default));
        if (status == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        unlockAlarm$lambda$91$current$84(function1);
        return status;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0226  */
    /* JADX WARN: Code duplicated, block: B:107:0x0267  */
    /* JADX WARN: Code duplicated, block: B:110:0x027f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0282  */
    /* JADX WARN: Code duplicated, block: B:114:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x029c A[Catch: all -> 0x02b6, TryCatch #12 {all -> 0x02b6, blocks: (B:115:0x028b, B:117:0x029c, B:120:0x02a9, B:121:0x02b5), top: B:211:0x028b }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:144:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:151:0x030a  */
    /* JADX WARN: Code duplicated, block: B:200:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x028b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0330 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0184  */
    /* JADX WARN: Code duplicated, block: B:75:0x0187  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a5 A[DONT_INVERT, PHI: r0 r2 r3 r11 r12
      0x01a5: PHI (r0v26 int) = (r0v24 int), (r0v29 int) binds: [B:79:0x01a1, B:33:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r2v20 kotlin.jvm.functions.Function0<java.lang.Boolean>) = (r2v16 kotlin.jvm.functions.Function0<java.lang.Boolean>), (r2v22 kotlin.jvm.functions.Function0<java.lang.Boolean>) binds: [B:79:0x01a1, B:33:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r3v10 boolean) = (r3v7 boolean), (r3v13 boolean) binds: [B:79:0x01a1, B:33:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r11v7 ??) = (r11v17 ??), (r11v8 ??) binds: [B:79:0x01a1, B:33:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r12v3 int) = (r12v1 int), (r12v4 int) binds: [B:79:0x01a1, B:33:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a7 A[Catch: all -> 0x021e, TRY_ENTER, TryCatch #19 {all -> 0x021e, blocks: (B:91:0x01f0, B:86:0x01c5, B:88:0x01d1, B:82:0x01a7, B:76:0x0189, B:66:0x0155), top: B:221:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d1 A[Catch: all -> 0x021e, TryCatch #19 {all -> 0x021e, blocks: (B:91:0x01f0, B:86:0x01c5, B:88:0x01d1, B:82:0x01a7, B:76:0x0189, B:66:0x0155), top: B:221:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f0 A[Catch: all -> 0x021e, PHI: r0 r2 r3 r11 r12 r13
      0x01f0: PHI (r0v34 boolean) = (r0v71 boolean), (r0v35 boolean) binds: [B:89:0x01ec, B:25:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01f0: PHI (r2v28 kotlin.jvm.functions.Function0<java.lang.Boolean>) = (r2v23 kotlin.jvm.functions.Function0<java.lang.Boolean>), (r2v31 kotlin.jvm.functions.Function0<java.lang.Boolean>) binds: [B:89:0x01ec, B:25:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01f0: PHI (r3v18 boolean) = (r3v14 boolean), (r3v21 boolean) binds: [B:89:0x01ec, B:25:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01f0: PHI (r11v13 ??) = (r11v15 ??), (r11v14 ??) binds: [B:89:0x01ec, B:25:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01f0: PHI (r12v7 int) = (r12v5 int), (r12v8 int) binds: [B:89:0x01ec, B:25:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01f0: PHI (r13v3 int) = (r13v1 int), (r13v4 int) binds: [B:89:0x01ec, B:25:0x0094] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #19 {all -> 0x021e, blocks: (B:91:0x01f0, B:86:0x01c5, B:88:0x01d1, B:82:0x01a7, B:76:0x0189, B:66:0x0155), top: B:221:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x020f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0219  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00e5: MOVE (r2 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:38:0x00e5 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x009d: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:27:0x009d */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v36, types: [int] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40, types: [int] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v56, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    public final Object synchronizeMode(boolean z, Function0<Boolean> function0, Continuation<? super Unit> continuation) throws Throwable {
        C21191 c21191;
        Object obj;
        Object obj2;
        boolean z2;
        ?? r11;
        Function0<Boolean> function1;
        boolean z3;
        int i;
        Function0<Boolean> function2;
        int i2;
        ?? r5;
        int i3;
        int i4;
        ?? r12;
        boolean z4;
        String str;
        String str2;
        ?? r13;
        int i5;
        boolean z5;
        ?? r0;
        ?? r1;
        int i6;
        Object objSynchronizeMode$lambda$103$write;
        int i7;
        ?? r14;
        boolean zAreEqual;
        boolean z6;
        Function0<Boolean> function3;
        ?? r7;
        boolean z7;
        ?? r16;
        int i8;
        int i9;
        boolean z8;
        Function0<Boolean> function4;
        ?? r17;
        Object objExchange$default;
        ?? r2;
        Function0<Boolean> function5;
        ?? r8;
        int i10;
        int i11;
        boolean z9;
        List list;
        Double dSynchronizeMode$lambda$103$value;
        double d;
        GrblReadGateway grblReadGateway = this;
        if (continuation instanceof C21191) {
            c21191 = (C21191) continuation;
            if ((c21191.label & Integer.MIN_VALUE) != 0) {
                c21191.label -= Integer.MIN_VALUE;
            } else {
                c21191 = grblReadGateway.new C21191(continuation);
            }
        } else {
            c21191 = grblReadGateway.new C21191(continuation);
        }
        C21191 c21192 = c21191;
        Object obj3 = c21192.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = c21192.label;
        c21192 = null;
        try {
            try {
                try {
                    switch (r3) {
                        case 0:
                            ResultKt.throwOnFailure(obj3);
                            Mutex mutex = grblReadGateway.gate;
                            function1 = function0;
                            c21192.L$0 = function1;
                            c21192.L$1 = mutex;
                            z3 = z;
                            c21192.Z$0 = z3;
                            c21192.I$0 = 0;
                            c21192.label = 1;
                            if (mutex.lock(null, c21192) != coroutine_suspended) {
                                r11 = mutex;
                                i = 0;
                                try {
                                    synchronized (grblReadGateway.writeLock) {
                                        try {
                                            if (grblReadGateway.plan == null || grblReadGateway.stopped || grblReadGateway.maintenanceActive || !function1.invoke().booleanValue()) {
                                                try {
                                                    throw new IllegalStateException("请先结束当前操作".toString());
                                                } catch (Throwable th) {
                                                    th = th;
                                                }
                                            } else {
                                                grblReadGateway.maintenanceActive = true;
                                                Unit unit = Unit.INSTANCE;
                                                if (z3) {
                                                    try {
                                                        if (grblReadGateway.dialect != ControllerDialect.GRBL) {
                                                            throw new IllegalArgumentException("当前固件不支持激光控制".toString());
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        z2 = false;
                                                        c21192 = null;
                                                        r3 = r11;
                                                    }
                                                }
                                                if (z3) {
                                                    try {
                                                        c21192.L$0 = function1;
                                                        c21192.L$1 = r11;
                                                        c21192.Z$0 = z3;
                                                        c21192.I$0 = i;
                                                        c21192.I$1 = 0;
                                                        c21192.label = 2;
                                                        boolean z10 = z3;
                                                        if (synchronizeMode$lambda$103$write$default(grblReadGateway, function1, z10, "M5 S0", false, c21192, 16, null) != coroutine_suspended) {
                                                            function2 = function1;
                                                            z3 = z10;
                                                            i2 = 0;
                                                            r5 = r11;
                                                            i3 = i;
                                                            i4 = i2;
                                                            i = i3;
                                                            r12 = r5;
                                                            function1 = function2;
                                                            z4 = z3;
                                                            if (z4) {
                                                                str = "$32=1";
                                                            } else {
                                                                str = "$32=0";
                                                            }
                                                            str2 = str;
                                                            c21192.L$0 = function1;
                                                            c21192.L$1 = r12;
                                                            c21192.Z$0 = z4;
                                                            c21192.I$0 = i;
                                                            c21192.I$1 = i4;
                                                            c21192.label = 3;
                                                            r13 = r12;
                                                            if (synchronizeMode$lambda$103$write$default(this, function1, z4, str2, false, c21192, 16, null) != coroutine_suspended) {
                                                                if (z4) {
                                                                    c21192.L$0 = function1;
                                                                    c21192.L$1 = r13;
                                                                    c21192.Z$0 = z4;
                                                                    c21192.I$0 = i;
                                                                    c21192.I$1 = i4;
                                                                    c21192.I$2 = 0;
                                                                    c21192.label = 4;
                                                                    objSynchronizeMode$lambda$103$write = synchronizeMode$lambda$103$write(this, function1, z4, "$Laser/FullPower=1000", true, c21192);
                                                                    if (objSynchronizeMode$lambda$103$write == coroutine_suspended) {
                                                                        i7 = i;
                                                                        obj3 = objSynchronizeMode$lambda$103$write;
                                                                        r14 = r13;
                                                                        zAreEqual = Intrinsics.areEqual(obj3, CollectionsKt.listOf("error:3"));
                                                                        if (zAreEqual) {
                                                                            c21192.L$0 = function1;
                                                                            c21192.L$1 = r14;
                                                                            c21192.Z$0 = z4;
                                                                            c21192.I$0 = i7;
                                                                            c21192.I$1 = i4;
                                                                            c21192.Z$1 = zAreEqual;
                                                                            c21192.label = 5;
                                                                            z6 = zAreEqual;
                                                                            r11 = r14;
                                                                            if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$30=1000", false, c21192, 16, null) != coroutine_suspended) {
                                                                                c21192.L$0 = function1;
                                                                                c21192.L$1 = r11;
                                                                                c21192.Z$0 = z4;
                                                                                c21192.I$0 = i7;
                                                                                c21192.I$1 = i4;
                                                                                c21192.Z$1 = z6;
                                                                                c21192.label = 6;
                                                                                if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$31=0", false, c21192, 16, null) != coroutine_suspended) {
                                                                                    function3 = function1;
                                                                                    z5 = z4;
                                                                                    r7 = r11;
                                                                                    i6 = i4;
                                                                                    i5 = i7;
                                                                                    z7 = z6;
                                                                                    r0 = z7;
                                                                                    r1 = r7;
                                                                                    function1 = function3;
                                                                                    try {
                                                                                        Query query = Query.SETTINGS;
                                                                                        c21192.L$0 = function1;
                                                                                        c21192.L$1 = r1;
                                                                                        c21192.Z$0 = z5;
                                                                                        c21192.I$0 = i5;
                                                                                        c21192.I$1 = i6;
                                                                                        c21192.I$2 = r0;
                                                                                        c21192.label = 7;
                                                                                        i8 = i6;
                                                                                        i9 = i5;
                                                                                        z8 = z5;
                                                                                        function4 = function1;
                                                                                        r17 = r1;
                                                                                        grblReadGateway = this;
                                                                                        try {
                                                                                            objExchange$default = exchange$default(grblReadGateway, query, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                                                                            c21192 = c21192;
                                                                                            if (objExchange$default != coroutine_suspended) {
                                                                                                r2 = r0;
                                                                                                obj3 = objExchange$default;
                                                                                                function5 = function4;
                                                                                                r8 = r17;
                                                                                                i10 = i8;
                                                                                                i11 = i9;
                                                                                                z9 = z8;
                                                                                                try {
                                                                                                    list = (List) obj3;
                                                                                                    dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                                                                    if (z9) {
                                                                                                        d = 1.0d;
                                                                                                    } else {
                                                                                                        d = 0.0d;
                                                                                                    }
                                                                                                    if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                                                                        z2 = false;
                                                                                                        c21192 = null;
                                                                                                        try {
                                                                                                            throw new IllegalStateException("主板模式核对不一致".toString());
                                                                                                        } catch (Throwable th3) {
                                                                                                            th = th3;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (r2 != 0) {
                                                                                                            try {
                                                                                                                if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d) || !Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "31"), 0.0d)) {
                                                                                                                    throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                                                                                }
                                                                                                            } catch (Throwable th4) {
                                                                                                                th = th4;
                                                                                                                r3 = r8;
                                                                                                            }
                                                                                                            z2 = false;
                                                                                                            c21192 = null;
                                                                                                            synchronized (grblReadGateway.writeLock) {
                                                                                                                grblReadGateway.maintenanceActive = z2;
                                                                                                                Unit unit2 = Unit.INSTANCE;
                                                                                                            }
                                                                                                            throw th;
                                                                                                        }
                                                                                                        c21192.L$0 = function5;
                                                                                                        c21192.L$1 = r8;
                                                                                                        c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                                                                        c21192.Z$0 = z9;
                                                                                                        c21192.I$0 = i11;
                                                                                                        c21192.I$1 = i10;
                                                                                                        c21192.I$2 = r2;
                                                                                                        c21192.label = 8;
                                                                                                        if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                                                                            r3 = r8;
                                                                                                            try {
                                                                                                                if (function5.invoke().booleanValue()) {
                                                                                                                    z2 = false;
                                                                                                                    c21192 = null;
                                                                                                                    try {
                                                                                                                        throw new IllegalStateException("Check failed.");
                                                                                                                    } catch (Throwable th5) {
                                                                                                                        th = th5;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    try {
                                                                                                                        synchronized (grblReadGateway.writeLock) {
                                                                                                                            try {
                                                                                                                                grblReadGateway.maintenanceActive = false;
                                                                                                                                Unit unit3 = Unit.INSTANCE;
                                                                                                                            } catch (Throwable th6) {
                                                                                                                                throw th6;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        Unit unit4 = Unit.INSTANCE;
                                                                                                                        r3.unlock(null);
                                                                                                                        return unit4;
                                                                                                                    } catch (Throwable th7) {
                                                                                                                        th = th7;
                                                                                                                        c21192 = null;
                                                                                                                        r11 = r3;
                                                                                                                        r11.unlock(c21192);
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                }
                                                                                                            } catch (Throwable th8) {
                                                                                                                th = th8;
                                                                                                                z2 = false;
                                                                                                                c21192 = null;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th9) {
                                                                                                    th = th9;
                                                                                                    z2 = false;
                                                                                                    c21192 = null;
                                                                                                }
                                                                                                r3 = r8;
                                                                                                synchronized (grblReadGateway.writeLock) {
                                                                                                    grblReadGateway.maintenanceActive = z2;
                                                                                                    Unit unit5 = Unit.INSTANCE;
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th10) {
                                                                                            th = th10;
                                                                                            z2 = false;
                                                                                            c21192 = null;
                                                                                            r16 = r17;
                                                                                            r3 = r16;
                                                                                        }
                                                                                    } catch (Throwable th11) {
                                                                                        th = th11;
                                                                                        r16 = r1;
                                                                                        z2 = false;
                                                                                        c21192 = null;
                                                                                        grblReadGateway = this;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            z5 = z4;
                                                                            r1 = r14;
                                                                            i6 = i4;
                                                                            i5 = i7;
                                                                            r0 = zAreEqual;
                                                                            Query query2 = Query.SETTINGS;
                                                                            c21192.L$0 = function1;
                                                                            c21192.L$1 = r1;
                                                                            c21192.Z$0 = z5;
                                                                            c21192.I$0 = i5;
                                                                            c21192.I$1 = i6;
                                                                            c21192.I$2 = r0;
                                                                            c21192.label = 7;
                                                                            i8 = i6;
                                                                            i9 = i5;
                                                                            z8 = z5;
                                                                            function4 = function1;
                                                                            r17 = r1;
                                                                            grblReadGateway = this;
                                                                            objExchange$default = exchange$default(grblReadGateway, query2, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                                                            c21192 = c21192;
                                                                            if (objExchange$default != coroutine_suspended) {
                                                                                r2 = r0;
                                                                                obj3 = objExchange$default;
                                                                                function5 = function4;
                                                                                r8 = r17;
                                                                                i10 = i8;
                                                                                i11 = i9;
                                                                                z9 = z8;
                                                                                list = (List) obj3;
                                                                                dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                                                if (z9) {
                                                                                    d = 1.0d;
                                                                                } else {
                                                                                    d = 0.0d;
                                                                                }
                                                                                if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                                                    z2 = false;
                                                                                    c21192 = null;
                                                                                    throw new IllegalStateException("主板模式核对不一致".toString());
                                                                                }
                                                                                if (r2 != 0) {
                                                                                    if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                                                    }
                                                                                    throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                                                }
                                                                                c21192.L$0 = function5;
                                                                                c21192.L$1 = r8;
                                                                                c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                                                c21192.Z$0 = z9;
                                                                                c21192.I$0 = i11;
                                                                                c21192.I$1 = i10;
                                                                                c21192.I$2 = r2;
                                                                                c21192.label = 8;
                                                                                if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                                                    r3 = r8;
                                                                                    if (function5.invoke().booleanValue()) {
                                                                                        z2 = false;
                                                                                        c21192 = null;
                                                                                        throw new IllegalStateException("Check failed.");
                                                                                    }
                                                                                    synchronized (grblReadGateway.writeLock) {
                                                                                        grblReadGateway.maintenanceActive = false;
                                                                                        Unit unit6 = Unit.INSTANCE;
                                                                                        Unit unit7 = Unit.INSTANCE;
                                                                                        r3.unlock(null);
                                                                                        return unit7;
                                                                                    }
                                                                                }
                                                                                r3 = r8;
                                                                                synchronized (grblReadGateway.writeLock) {
                                                                                    grblReadGateway.maintenanceActive = z2;
                                                                                    Unit unit8 = Unit.INSTANCE;
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    i5 = i;
                                                                    z5 = z4;
                                                                    r0 = 0;
                                                                    r1 = r13;
                                                                    i6 = i4;
                                                                    Query query3 = Query.SETTINGS;
                                                                    c21192.L$0 = function1;
                                                                    c21192.L$1 = r1;
                                                                    c21192.Z$0 = z5;
                                                                    c21192.I$0 = i5;
                                                                    c21192.I$1 = i6;
                                                                    c21192.I$2 = r0;
                                                                    c21192.label = 7;
                                                                    i8 = i6;
                                                                    i9 = i5;
                                                                    z8 = z5;
                                                                    function4 = function1;
                                                                    r17 = r1;
                                                                    grblReadGateway = this;
                                                                    objExchange$default = exchange$default(grblReadGateway, query3, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                                                    c21192 = c21192;
                                                                    if (objExchange$default != coroutine_suspended) {
                                                                        r2 = r0;
                                                                        obj3 = objExchange$default;
                                                                        function5 = function4;
                                                                        r8 = r17;
                                                                        i10 = i8;
                                                                        i11 = i9;
                                                                        z9 = z8;
                                                                        list = (List) obj3;
                                                                        dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                                        if (z9) {
                                                                            d = 1.0d;
                                                                        } else {
                                                                            d = 0.0d;
                                                                        }
                                                                        if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                                            z2 = false;
                                                                            c21192 = null;
                                                                            throw new IllegalStateException("主板模式核对不一致".toString());
                                                                        }
                                                                        if (r2 != 0) {
                                                                            if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                                            }
                                                                            throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                                        }
                                                                        c21192.L$0 = function5;
                                                                        c21192.L$1 = r8;
                                                                        c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                                        c21192.Z$0 = z9;
                                                                        c21192.I$0 = i11;
                                                                        c21192.I$1 = i10;
                                                                        c21192.I$2 = r2;
                                                                        c21192.label = 8;
                                                                        if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                                            r3 = r8;
                                                                            if (function5.invoke().booleanValue()) {
                                                                                z2 = false;
                                                                                c21192 = null;
                                                                                throw new IllegalStateException("Check failed.");
                                                                            }
                                                                            synchronized (grblReadGateway.writeLock) {
                                                                                grblReadGateway.maintenanceActive = false;
                                                                                Unit unit9 = Unit.INSTANCE;
                                                                                Unit unit10 = Unit.INSTANCE;
                                                                                r3.unlock(null);
                                                                                return unit10;
                                                                            }
                                                                        }
                                                                        r3 = r8;
                                                                        synchronized (grblReadGateway.writeLock) {
                                                                            grblReadGateway.maintenanceActive = z2;
                                                                            Unit unit11 = Unit.INSTANCE;
                                                                            throw th;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        grblReadGateway = this;
                                                        z2 = false;
                                                        c21192 = null;
                                                        r3 = r11;
                                                    }
                                                } else {
                                                    i4 = 0;
                                                    r12 = r11;
                                                    z4 = z3;
                                                    if (z4) {
                                                        str = "$32=1";
                                                    } else {
                                                        str = "$32=0";
                                                    }
                                                    str2 = str;
                                                    c21192.L$0 = function1;
                                                    c21192.L$1 = r12;
                                                    c21192.Z$0 = z4;
                                                    c21192.I$0 = i;
                                                    c21192.I$1 = i4;
                                                    c21192.label = 3;
                                                    r13 = r12;
                                                    if (synchronizeMode$lambda$103$write$default(this, function1, z4, str2, false, c21192, 16, null) != coroutine_suspended) {
                                                        if (z4) {
                                                            c21192.L$0 = function1;
                                                            c21192.L$1 = r13;
                                                            c21192.Z$0 = z4;
                                                            c21192.I$0 = i;
                                                            c21192.I$1 = i4;
                                                            c21192.I$2 = 0;
                                                            c21192.label = 4;
                                                            objSynchronizeMode$lambda$103$write = synchronizeMode$lambda$103$write(this, function1, z4, "$Laser/FullPower=1000", true, c21192);
                                                            if (objSynchronizeMode$lambda$103$write == coroutine_suspended) {
                                                                i7 = i;
                                                                obj3 = objSynchronizeMode$lambda$103$write;
                                                                r14 = r13;
                                                                zAreEqual = Intrinsics.areEqual(obj3, CollectionsKt.listOf("error:3"));
                                                                if (zAreEqual) {
                                                                    c21192.L$0 = function1;
                                                                    c21192.L$1 = r14;
                                                                    c21192.Z$0 = z4;
                                                                    c21192.I$0 = i7;
                                                                    c21192.I$1 = i4;
                                                                    c21192.Z$1 = zAreEqual;
                                                                    c21192.label = 5;
                                                                    z6 = zAreEqual;
                                                                    r11 = r14;
                                                                    if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$30=1000", false, c21192, 16, null) != coroutine_suspended) {
                                                                        c21192.L$0 = function1;
                                                                        c21192.L$1 = r11;
                                                                        c21192.Z$0 = z4;
                                                                        c21192.I$0 = i7;
                                                                        c21192.I$1 = i4;
                                                                        c21192.Z$1 = z6;
                                                                        c21192.label = 6;
                                                                        if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$31=0", false, c21192, 16, null) != coroutine_suspended) {
                                                                            function3 = function1;
                                                                            z5 = z4;
                                                                            r7 = r11;
                                                                            i6 = i4;
                                                                            i5 = i7;
                                                                            z7 = z6;
                                                                            r0 = z7;
                                                                            r1 = r7;
                                                                            function1 = function3;
                                                                            Query query4 = Query.SETTINGS;
                                                                            c21192.L$0 = function1;
                                                                            c21192.L$1 = r1;
                                                                            c21192.Z$0 = z5;
                                                                            c21192.I$0 = i5;
                                                                            c21192.I$1 = i6;
                                                                            c21192.I$2 = r0;
                                                                            c21192.label = 7;
                                                                            i8 = i6;
                                                                            i9 = i5;
                                                                            z8 = z5;
                                                                            function4 = function1;
                                                                            r17 = r1;
                                                                            grblReadGateway = this;
                                                                            objExchange$default = exchange$default(grblReadGateway, query4, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                                                            c21192 = c21192;
                                                                            if (objExchange$default != coroutine_suspended) {
                                                                                r2 = r0;
                                                                                obj3 = objExchange$default;
                                                                                function5 = function4;
                                                                                r8 = r17;
                                                                                i10 = i8;
                                                                                i11 = i9;
                                                                                z9 = z8;
                                                                                list = (List) obj3;
                                                                                dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                                                if (z9) {
                                                                                    d = 1.0d;
                                                                                } else {
                                                                                    d = 0.0d;
                                                                                }
                                                                                if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                                                    z2 = false;
                                                                                    c21192 = null;
                                                                                    throw new IllegalStateException("主板模式核对不一致".toString());
                                                                                }
                                                                                if (r2 != 0) {
                                                                                    if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                                                    }
                                                                                    throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                                                }
                                                                                c21192.L$0 = function5;
                                                                                c21192.L$1 = r8;
                                                                                c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                                                c21192.Z$0 = z9;
                                                                                c21192.I$0 = i11;
                                                                                c21192.I$1 = i10;
                                                                                c21192.I$2 = r2;
                                                                                c21192.label = 8;
                                                                                if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                                                    r3 = r8;
                                                                                    if (function5.invoke().booleanValue()) {
                                                                                        z2 = false;
                                                                                        c21192 = null;
                                                                                        throw new IllegalStateException("Check failed.");
                                                                                    }
                                                                                    synchronized (grblReadGateway.writeLock) {
                                                                                        grblReadGateway.maintenanceActive = false;
                                                                                        Unit unit12 = Unit.INSTANCE;
                                                                                        Unit unit13 = Unit.INSTANCE;
                                                                                        r3.unlock(null);
                                                                                        return unit13;
                                                                                    }
                                                                                }
                                                                                r3 = r8;
                                                                                synchronized (grblReadGateway.writeLock) {
                                                                                    grblReadGateway.maintenanceActive = z2;
                                                                                    Unit unit14 = Unit.INSTANCE;
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    z5 = z4;
                                                                    r1 = r14;
                                                                    i6 = i4;
                                                                    i5 = i7;
                                                                    r0 = zAreEqual;
                                                                    Query query5 = Query.SETTINGS;
                                                                    c21192.L$0 = function1;
                                                                    c21192.L$1 = r1;
                                                                    c21192.Z$0 = z5;
                                                                    c21192.I$0 = i5;
                                                                    c21192.I$1 = i6;
                                                                    c21192.I$2 = r0;
                                                                    c21192.label = 7;
                                                                    i8 = i6;
                                                                    i9 = i5;
                                                                    z8 = z5;
                                                                    function4 = function1;
                                                                    r17 = r1;
                                                                    grblReadGateway = this;
                                                                    objExchange$default = exchange$default(grblReadGateway, query5, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                                                    c21192 = c21192;
                                                                    if (objExchange$default != coroutine_suspended) {
                                                                        r2 = r0;
                                                                        obj3 = objExchange$default;
                                                                        function5 = function4;
                                                                        r8 = r17;
                                                                        i10 = i8;
                                                                        i11 = i9;
                                                                        z9 = z8;
                                                                        list = (List) obj3;
                                                                        dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                                        if (z9) {
                                                                            d = 1.0d;
                                                                        } else {
                                                                            d = 0.0d;
                                                                        }
                                                                        if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                                            z2 = false;
                                                                            c21192 = null;
                                                                            throw new IllegalStateException("主板模式核对不一致".toString());
                                                                        }
                                                                        if (r2 != 0) {
                                                                            if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                                            }
                                                                            throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                                        }
                                                                        c21192.L$0 = function5;
                                                                        c21192.L$1 = r8;
                                                                        c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                                        c21192.Z$0 = z9;
                                                                        c21192.I$0 = i11;
                                                                        c21192.I$1 = i10;
                                                                        c21192.I$2 = r2;
                                                                        c21192.label = 8;
                                                                        if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                                            r3 = r8;
                                                                            if (function5.invoke().booleanValue()) {
                                                                                z2 = false;
                                                                                c21192 = null;
                                                                                throw new IllegalStateException("Check failed.");
                                                                            }
                                                                            synchronized (grblReadGateway.writeLock) {
                                                                                grblReadGateway.maintenanceActive = false;
                                                                                Unit unit15 = Unit.INSTANCE;
                                                                                Unit unit16 = Unit.INSTANCE;
                                                                                r3.unlock(null);
                                                                                return unit16;
                                                                            }
                                                                        }
                                                                        r3 = r8;
                                                                        synchronized (grblReadGateway.writeLock) {
                                                                            grblReadGateway.maintenanceActive = z2;
                                                                            Unit unit17 = Unit.INSTANCE;
                                                                            throw th;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            i5 = i;
                                                            z5 = z4;
                                                            r0 = 0;
                                                            r1 = r13;
                                                            i6 = i4;
                                                            Query query6 = Query.SETTINGS;
                                                            c21192.L$0 = function1;
                                                            c21192.L$1 = r1;
                                                            c21192.Z$0 = z5;
                                                            c21192.I$0 = i5;
                                                            c21192.I$1 = i6;
                                                            c21192.I$2 = r0;
                                                            c21192.label = 7;
                                                            i8 = i6;
                                                            i9 = i5;
                                                            z8 = z5;
                                                            function4 = function1;
                                                            r17 = r1;
                                                            grblReadGateway = this;
                                                            objExchange$default = exchange$default(grblReadGateway, query6, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                                            c21192 = c21192;
                                                            if (objExchange$default != coroutine_suspended) {
                                                                r2 = r0;
                                                                obj3 = objExchange$default;
                                                                function5 = function4;
                                                                r8 = r17;
                                                                i10 = i8;
                                                                i11 = i9;
                                                                z9 = z8;
                                                                list = (List) obj3;
                                                                dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                                if (z9) {
                                                                    d = 1.0d;
                                                                } else {
                                                                    d = 0.0d;
                                                                }
                                                                if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                                    z2 = false;
                                                                    c21192 = null;
                                                                    throw new IllegalStateException("主板模式核对不一致".toString());
                                                                }
                                                                if (r2 != 0) {
                                                                    if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                                    }
                                                                    throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                                }
                                                                c21192.L$0 = function5;
                                                                c21192.L$1 = r8;
                                                                c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                                c21192.Z$0 = z9;
                                                                c21192.I$0 = i11;
                                                                c21192.I$1 = i10;
                                                                c21192.I$2 = r2;
                                                                c21192.label = 8;
                                                                if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                                    r3 = r8;
                                                                    if (function5.invoke().booleanValue()) {
                                                                        z2 = false;
                                                                        c21192 = null;
                                                                        throw new IllegalStateException("Check failed.");
                                                                    }
                                                                    synchronized (grblReadGateway.writeLock) {
                                                                        grblReadGateway.maintenanceActive = false;
                                                                        Unit unit18 = Unit.INSTANCE;
                                                                        Unit unit19 = Unit.INSTANCE;
                                                                        r3.unlock(null);
                                                                        return unit19;
                                                                    }
                                                                }
                                                                r3 = r8;
                                                                synchronized (grblReadGateway.writeLock) {
                                                                    grblReadGateway.maintenanceActive = z2;
                                                                    Unit unit110 = Unit.INSTANCE;
                                                                    throw th;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                        }
                                        try {
                                            throw th;
                                        } catch (Throwable th14) {
                                            th = th14;
                                            r11.unlock(c21192);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th15) {
                                    th = th15;
                                    c21192 = null;
                                }
                            }
                            return coroutine_suspended;
                        case 1:
                            int i12 = c21192.I$0;
                            z3 = c21192.Z$0;
                            Mutex mutex2 = (Mutex) c21192.L$1;
                            Function0<Boolean> function6 = (Function0) c21192.L$0;
                            ResultKt.throwOnFailure(obj3);
                            i = i12;
                            r11 = mutex2;
                            function1 = function6;
                            synchronized (grblReadGateway.writeLock) {
                                if (grblReadGateway.plan == null) {
                                    break;
                                }
                                throw new IllegalStateException("请先结束当前操作".toString());
                            }
                        case 2:
                            i2 = c21192.I$1;
                            i3 = c21192.I$0;
                            z3 = c21192.Z$0;
                            Mutex mutex3 = (Mutex) c21192.L$1;
                            function2 = (Function0) c21192.L$0;
                            ResultKt.throwOnFailure(obj3);
                            r5 = mutex3;
                            i4 = i2;
                            i = i3;
                            r12 = r5;
                            function1 = function2;
                            z4 = z3;
                            if (z4) {
                                str = "$32=1";
                            } else {
                                str = "$32=0";
                            }
                            str2 = str;
                            c21192.L$0 = function1;
                            c21192.L$1 = r12;
                            c21192.Z$0 = z4;
                            c21192.I$0 = i;
                            c21192.I$1 = i4;
                            c21192.label = 3;
                            r13 = r12;
                            if (synchronizeMode$lambda$103$write$default(this, function1, z4, str2, false, c21192, 16, null) != coroutine_suspended) {
                                if (z4) {
                                    c21192.L$0 = function1;
                                    c21192.L$1 = r13;
                                    c21192.Z$0 = z4;
                                    c21192.I$0 = i;
                                    c21192.I$1 = i4;
                                    c21192.I$2 = 0;
                                    c21192.label = 4;
                                    objSynchronizeMode$lambda$103$write = synchronizeMode$lambda$103$write(this, function1, z4, "$Laser/FullPower=1000", true, c21192);
                                    if (objSynchronizeMode$lambda$103$write == coroutine_suspended) {
                                        i7 = i;
                                        obj3 = objSynchronizeMode$lambda$103$write;
                                        r14 = r13;
                                        zAreEqual = Intrinsics.areEqual(obj3, CollectionsKt.listOf("error:3"));
                                        if (zAreEqual) {
                                            c21192.L$0 = function1;
                                            c21192.L$1 = r14;
                                            c21192.Z$0 = z4;
                                            c21192.I$0 = i7;
                                            c21192.I$1 = i4;
                                            c21192.Z$1 = zAreEqual;
                                            c21192.label = 5;
                                            z6 = zAreEqual;
                                            r11 = r14;
                                            if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$30=1000", false, c21192, 16, null) != coroutine_suspended) {
                                                c21192.L$0 = function1;
                                                c21192.L$1 = r11;
                                                c21192.Z$0 = z4;
                                                c21192.I$0 = i7;
                                                c21192.I$1 = i4;
                                                c21192.Z$1 = z6;
                                                c21192.label = 6;
                                                if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$31=0", false, c21192, 16, null) != coroutine_suspended) {
                                                    function3 = function1;
                                                    z5 = z4;
                                                    r7 = r11;
                                                    i6 = i4;
                                                    i5 = i7;
                                                    z7 = z6;
                                                    r0 = z7;
                                                    r1 = r7;
                                                    function1 = function3;
                                                    Query query7 = Query.SETTINGS;
                                                    c21192.L$0 = function1;
                                                    c21192.L$1 = r1;
                                                    c21192.Z$0 = z5;
                                                    c21192.I$0 = i5;
                                                    c21192.I$1 = i6;
                                                    c21192.I$2 = r0;
                                                    c21192.label = 7;
                                                    i8 = i6;
                                                    i9 = i5;
                                                    z8 = z5;
                                                    function4 = function1;
                                                    r17 = r1;
                                                    grblReadGateway = this;
                                                    objExchange$default = exchange$default(grblReadGateway, query7, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                                    c21192 = c21192;
                                                    if (objExchange$default != coroutine_suspended) {
                                                        r2 = r0;
                                                        obj3 = objExchange$default;
                                                        function5 = function4;
                                                        r8 = r17;
                                                        i10 = i8;
                                                        i11 = i9;
                                                        z9 = z8;
                                                        list = (List) obj3;
                                                        dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                        if (z9) {
                                                            d = 1.0d;
                                                        } else {
                                                            d = 0.0d;
                                                        }
                                                        if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                            z2 = false;
                                                            c21192 = null;
                                                            throw new IllegalStateException("主板模式核对不一致".toString());
                                                        }
                                                        if (r2 != 0) {
                                                            if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                                break;
                                                            }
                                                            throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                        }
                                                        c21192.L$0 = function5;
                                                        c21192.L$1 = r8;
                                                        c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                        c21192.Z$0 = z9;
                                                        c21192.I$0 = i11;
                                                        c21192.I$1 = i10;
                                                        c21192.I$2 = r2;
                                                        c21192.label = 8;
                                                        if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                            r3 = r8;
                                                            if (function5.invoke().booleanValue()) {
                                                                z2 = false;
                                                                c21192 = null;
                                                                throw new IllegalStateException("Check failed.");
                                                            }
                                                            synchronized (grblReadGateway.writeLock) {
                                                                grblReadGateway.maintenanceActive = false;
                                                                Unit unit111 = Unit.INSTANCE;
                                                                Unit unit112 = Unit.INSTANCE;
                                                                r3.unlock(null);
                                                                return unit112;
                                                            }
                                                        }
                                                        r3 = r8;
                                                        synchronized (grblReadGateway.writeLock) {
                                                            grblReadGateway.maintenanceActive = z2;
                                                            Unit unit113 = Unit.INSTANCE;
                                                            throw th;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            z5 = z4;
                                            r1 = r14;
                                            i6 = i4;
                                            i5 = i7;
                                            r0 = zAreEqual;
                                            Query query8 = Query.SETTINGS;
                                            c21192.L$0 = function1;
                                            c21192.L$1 = r1;
                                            c21192.Z$0 = z5;
                                            c21192.I$0 = i5;
                                            c21192.I$1 = i6;
                                            c21192.I$2 = r0;
                                            c21192.label = 7;
                                            i8 = i6;
                                            i9 = i5;
                                            z8 = z5;
                                            function4 = function1;
                                            r17 = r1;
                                            grblReadGateway = this;
                                            objExchange$default = exchange$default(grblReadGateway, query8, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                            c21192 = c21192;
                                            if (objExchange$default != coroutine_suspended) {
                                                r2 = r0;
                                                obj3 = objExchange$default;
                                                function5 = function4;
                                                r8 = r17;
                                                i10 = i8;
                                                i11 = i9;
                                                z9 = z8;
                                                list = (List) obj3;
                                                dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                if (z9) {
                                                    d = 1.0d;
                                                } else {
                                                    d = 0.0d;
                                                }
                                                if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                    z2 = false;
                                                    c21192 = null;
                                                    throw new IllegalStateException("主板模式核对不一致".toString());
                                                }
                                                if (r2 != 0) {
                                                    if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                        break;
                                                    }
                                                    throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                }
                                                c21192.L$0 = function5;
                                                c21192.L$1 = r8;
                                                c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                c21192.Z$0 = z9;
                                                c21192.I$0 = i11;
                                                c21192.I$1 = i10;
                                                c21192.I$2 = r2;
                                                c21192.label = 8;
                                                if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                    r3 = r8;
                                                    if (function5.invoke().booleanValue()) {
                                                        z2 = false;
                                                        c21192 = null;
                                                        throw new IllegalStateException("Check failed.");
                                                    }
                                                    synchronized (grblReadGateway.writeLock) {
                                                        grblReadGateway.maintenanceActive = false;
                                                        Unit unit114 = Unit.INSTANCE;
                                                        Unit unit115 = Unit.INSTANCE;
                                                        r3.unlock(null);
                                                        return unit115;
                                                    }
                                                }
                                                r3 = r8;
                                                synchronized (grblReadGateway.writeLock) {
                                                    grblReadGateway.maintenanceActive = z2;
                                                    Unit unit116 = Unit.INSTANCE;
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i5 = i;
                                    z5 = z4;
                                    r0 = 0;
                                    r1 = r13;
                                    i6 = i4;
                                    Query query9 = Query.SETTINGS;
                                    c21192.L$0 = function1;
                                    c21192.L$1 = r1;
                                    c21192.Z$0 = z5;
                                    c21192.I$0 = i5;
                                    c21192.I$1 = i6;
                                    c21192.I$2 = r0;
                                    c21192.label = 7;
                                    i8 = i6;
                                    i9 = i5;
                                    z8 = z5;
                                    function4 = function1;
                                    r17 = r1;
                                    grblReadGateway = this;
                                    objExchange$default = exchange$default(grblReadGateway, query9, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                    c21192 = c21192;
                                    if (objExchange$default != coroutine_suspended) {
                                        r2 = r0;
                                        obj3 = objExchange$default;
                                        function5 = function4;
                                        r8 = r17;
                                        i10 = i8;
                                        i11 = i9;
                                        z9 = z8;
                                        list = (List) obj3;
                                        dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                        if (z9) {
                                            d = 1.0d;
                                        } else {
                                            d = 0.0d;
                                        }
                                        if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                            z2 = false;
                                            c21192 = null;
                                            throw new IllegalStateException("主板模式核对不一致".toString());
                                        }
                                        if (r2 != 0) {
                                            if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                break;
                                            }
                                            throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                        }
                                        c21192.L$0 = function5;
                                        c21192.L$1 = r8;
                                        c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                        c21192.Z$0 = z9;
                                        c21192.I$0 = i11;
                                        c21192.I$1 = i10;
                                        c21192.I$2 = r2;
                                        c21192.label = 8;
                                        if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                            r3 = r8;
                                            if (function5.invoke().booleanValue()) {
                                                z2 = false;
                                                c21192 = null;
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            synchronized (grblReadGateway.writeLock) {
                                                grblReadGateway.maintenanceActive = false;
                                                Unit unit117 = Unit.INSTANCE;
                                                Unit unit118 = Unit.INSTANCE;
                                                r3.unlock(null);
                                                return unit118;
                                            }
                                        }
                                        r3 = r8;
                                        synchronized (grblReadGateway.writeLock) {
                                            grblReadGateway.maintenanceActive = z2;
                                            Unit unit119 = Unit.INSTANCE;
                                            throw th;
                                        }
                                    }
                                }
                            }
                            return coroutine_suspended;
                        case 3:
                            int i13 = c21192.I$1;
                            int i14 = c21192.I$0;
                            boolean z11 = c21192.Z$0;
                            Mutex mutex4 = (Mutex) c21192.L$1;
                            Function0<Boolean> function7 = (Function0) c21192.L$0;
                            ResultKt.throwOnFailure(obj3);
                            i4 = i13;
                            i = i14;
                            z4 = z11;
                            r13 = mutex4;
                            function1 = function7;
                            if (z4) {
                                c21192.L$0 = function1;
                                c21192.L$1 = r13;
                                c21192.Z$0 = z4;
                                c21192.I$0 = i;
                                c21192.I$1 = i4;
                                c21192.I$2 = 0;
                                c21192.label = 4;
                                objSynchronizeMode$lambda$103$write = synchronizeMode$lambda$103$write(this, function1, z4, "$Laser/FullPower=1000", true, c21192);
                                if (objSynchronizeMode$lambda$103$write == coroutine_suspended) {
                                    i7 = i;
                                    obj3 = objSynchronizeMode$lambda$103$write;
                                    r14 = r13;
                                    zAreEqual = Intrinsics.areEqual(obj3, CollectionsKt.listOf("error:3"));
                                    if (zAreEqual) {
                                        c21192.L$0 = function1;
                                        c21192.L$1 = r14;
                                        c21192.Z$0 = z4;
                                        c21192.I$0 = i7;
                                        c21192.I$1 = i4;
                                        c21192.Z$1 = zAreEqual;
                                        c21192.label = 5;
                                        z6 = zAreEqual;
                                        r11 = r14;
                                        if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$30=1000", false, c21192, 16, null) != coroutine_suspended) {
                                            c21192.L$0 = function1;
                                            c21192.L$1 = r11;
                                            c21192.Z$0 = z4;
                                            c21192.I$0 = i7;
                                            c21192.I$1 = i4;
                                            c21192.Z$1 = z6;
                                            c21192.label = 6;
                                            if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$31=0", false, c21192, 16, null) != coroutine_suspended) {
                                                function3 = function1;
                                                z5 = z4;
                                                r7 = r11;
                                                i6 = i4;
                                                i5 = i7;
                                                z7 = z6;
                                                r0 = z7;
                                                r1 = r7;
                                                function1 = function3;
                                                Query query10 = Query.SETTINGS;
                                                c21192.L$0 = function1;
                                                c21192.L$1 = r1;
                                                c21192.Z$0 = z5;
                                                c21192.I$0 = i5;
                                                c21192.I$1 = i6;
                                                c21192.I$2 = r0;
                                                c21192.label = 7;
                                                i8 = i6;
                                                i9 = i5;
                                                z8 = z5;
                                                function4 = function1;
                                                r17 = r1;
                                                grblReadGateway = this;
                                                objExchange$default = exchange$default(grblReadGateway, query10, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                                c21192 = c21192;
                                                if (objExchange$default != coroutine_suspended) {
                                                    r2 = r0;
                                                    obj3 = objExchange$default;
                                                    function5 = function4;
                                                    r8 = r17;
                                                    i10 = i8;
                                                    i11 = i9;
                                                    z9 = z8;
                                                    list = (List) obj3;
                                                    dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                                    if (z9) {
                                                        d = 1.0d;
                                                    } else {
                                                        d = 0.0d;
                                                    }
                                                    if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                        z2 = false;
                                                        c21192 = null;
                                                        throw new IllegalStateException("主板模式核对不一致".toString());
                                                    }
                                                    if (r2 != 0) {
                                                        if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                            break;
                                                        }
                                                        throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                                    }
                                                    c21192.L$0 = function5;
                                                    c21192.L$1 = r8;
                                                    c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                    c21192.Z$0 = z9;
                                                    c21192.I$0 = i11;
                                                    c21192.I$1 = i10;
                                                    c21192.I$2 = r2;
                                                    c21192.label = 8;
                                                    if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                        r3 = r8;
                                                        if (function5.invoke().booleanValue()) {
                                                            z2 = false;
                                                            c21192 = null;
                                                            throw new IllegalStateException("Check failed.");
                                                        }
                                                        synchronized (grblReadGateway.writeLock) {
                                                            grblReadGateway.maintenanceActive = false;
                                                            Unit unit1110 = Unit.INSTANCE;
                                                            Unit unit1111 = Unit.INSTANCE;
                                                            r3.unlock(null);
                                                            return unit1111;
                                                        }
                                                    }
                                                    r3 = r8;
                                                    synchronized (grblReadGateway.writeLock) {
                                                        grblReadGateway.maintenanceActive = z2;
                                                        Unit unit1112 = Unit.INSTANCE;
                                                        throw th;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        z5 = z4;
                                        r1 = r14;
                                        i6 = i4;
                                        i5 = i7;
                                        r0 = zAreEqual;
                                        Query query11 = Query.SETTINGS;
                                        c21192.L$0 = function1;
                                        c21192.L$1 = r1;
                                        c21192.Z$0 = z5;
                                        c21192.I$0 = i5;
                                        c21192.I$1 = i6;
                                        c21192.I$2 = r0;
                                        c21192.label = 7;
                                        i8 = i6;
                                        i9 = i5;
                                        z8 = z5;
                                        function4 = function1;
                                        r17 = r1;
                                        grblReadGateway = this;
                                        objExchange$default = exchange$default(grblReadGateway, query11, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                        c21192 = c21192;
                                        if (objExchange$default != coroutine_suspended) {
                                            r2 = r0;
                                            obj3 = objExchange$default;
                                            function5 = function4;
                                            r8 = r17;
                                            i10 = i8;
                                            i11 = i9;
                                            z9 = z8;
                                            list = (List) obj3;
                                            dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                            if (z9) {
                                                d = 1.0d;
                                            } else {
                                                d = 0.0d;
                                            }
                                            if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                z2 = false;
                                                c21192 = null;
                                                throw new IllegalStateException("主板模式核对不一致".toString());
                                            }
                                            if (r2 != 0) {
                                                if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                    break;
                                                }
                                                throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                            }
                                            c21192.L$0 = function5;
                                            c21192.L$1 = r8;
                                            c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                            c21192.Z$0 = z9;
                                            c21192.I$0 = i11;
                                            c21192.I$1 = i10;
                                            c21192.I$2 = r2;
                                            c21192.label = 8;
                                            if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                r3 = r8;
                                                if (function5.invoke().booleanValue()) {
                                                    z2 = false;
                                                    c21192 = null;
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                synchronized (grblReadGateway.writeLock) {
                                                    grblReadGateway.maintenanceActive = false;
                                                    Unit unit1113 = Unit.INSTANCE;
                                                    Unit unit1114 = Unit.INSTANCE;
                                                    r3.unlock(null);
                                                    return unit1114;
                                                }
                                            }
                                            r3 = r8;
                                            synchronized (grblReadGateway.writeLock) {
                                                grblReadGateway.maintenanceActive = z2;
                                                Unit unit1115 = Unit.INSTANCE;
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            } else {
                                i5 = i;
                                z5 = z4;
                                r0 = 0;
                                r1 = r13;
                                i6 = i4;
                                Query query12 = Query.SETTINGS;
                                c21192.L$0 = function1;
                                c21192.L$1 = r1;
                                c21192.Z$0 = z5;
                                c21192.I$0 = i5;
                                c21192.I$1 = i6;
                                c21192.I$2 = r0;
                                c21192.label = 7;
                                i8 = i6;
                                i9 = i5;
                                z8 = z5;
                                function4 = function1;
                                r17 = r1;
                                grblReadGateway = this;
                                objExchange$default = exchange$default(grblReadGateway, query12, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                c21192 = c21192;
                                if (objExchange$default != coroutine_suspended) {
                                    r2 = r0;
                                    obj3 = objExchange$default;
                                    function5 = function4;
                                    r8 = r17;
                                    i10 = i8;
                                    i11 = i9;
                                    z9 = z8;
                                    list = (List) obj3;
                                    dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                    if (z9) {
                                        d = 1.0d;
                                    } else {
                                        d = 0.0d;
                                    }
                                    if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                        z2 = false;
                                        c21192 = null;
                                        throw new IllegalStateException("主板模式核对不一致".toString());
                                    }
                                    if (r2 != 0) {
                                        if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                            break;
                                        }
                                        throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                    }
                                    c21192.L$0 = function5;
                                    c21192.L$1 = r8;
                                    c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                    c21192.Z$0 = z9;
                                    c21192.I$0 = i11;
                                    c21192.I$1 = i10;
                                    c21192.I$2 = r2;
                                    c21192.label = 8;
                                    if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                        r3 = r8;
                                        if (function5.invoke().booleanValue()) {
                                            z2 = false;
                                            c21192 = null;
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        synchronized (grblReadGateway.writeLock) {
                                            grblReadGateway.maintenanceActive = false;
                                            Unit unit1116 = Unit.INSTANCE;
                                            Unit unit1117 = Unit.INSTANCE;
                                            r3.unlock(null);
                                            return unit1117;
                                        }
                                    }
                                    r3 = r8;
                                    synchronized (grblReadGateway.writeLock) {
                                        grblReadGateway.maintenanceActive = z2;
                                        Unit unit1118 = Unit.INSTANCE;
                                        throw th;
                                    }
                                }
                            }
                            return coroutine_suspended;
                        case 4:
                            int i15 = c21192.I$2;
                            int i16 = c21192.I$1;
                            int i17 = c21192.I$0;
                            boolean z12 = c21192.Z$0;
                            Mutex mutex5 = (Mutex) c21192.L$1;
                            Function0<Boolean> function8 = (Function0) c21192.L$0;
                            ResultKt.throwOnFailure(obj3);
                            i4 = i16;
                            i7 = i17;
                            z4 = z12;
                            r14 = mutex5;
                            function1 = function8;
                            zAreEqual = Intrinsics.areEqual(obj3, CollectionsKt.listOf("error:3"));
                            if (zAreEqual) {
                                c21192.L$0 = function1;
                                c21192.L$1 = r14;
                                c21192.Z$0 = z4;
                                c21192.I$0 = i7;
                                c21192.I$1 = i4;
                                c21192.Z$1 = zAreEqual;
                                c21192.label = 5;
                                z6 = zAreEqual;
                                r11 = r14;
                                if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$30=1000", false, c21192, 16, null) != coroutine_suspended) {
                                    c21192.L$0 = function1;
                                    c21192.L$1 = r11;
                                    c21192.Z$0 = z4;
                                    c21192.I$0 = i7;
                                    c21192.I$1 = i4;
                                    c21192.Z$1 = z6;
                                    c21192.label = 6;
                                    if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$31=0", false, c21192, 16, null) != coroutine_suspended) {
                                        function3 = function1;
                                        z5 = z4;
                                        r7 = r11;
                                        i6 = i4;
                                        i5 = i7;
                                        z7 = z6;
                                        r0 = z7;
                                        r1 = r7;
                                        function1 = function3;
                                        Query query13 = Query.SETTINGS;
                                        c21192.L$0 = function1;
                                        c21192.L$1 = r1;
                                        c21192.Z$0 = z5;
                                        c21192.I$0 = i5;
                                        c21192.I$1 = i6;
                                        c21192.I$2 = r0;
                                        c21192.label = 7;
                                        i8 = i6;
                                        i9 = i5;
                                        z8 = z5;
                                        function4 = function1;
                                        r17 = r1;
                                        grblReadGateway = this;
                                        objExchange$default = exchange$default(grblReadGateway, query13, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                        c21192 = c21192;
                                        if (objExchange$default != coroutine_suspended) {
                                            r2 = r0;
                                            obj3 = objExchange$default;
                                            function5 = function4;
                                            r8 = r17;
                                            i10 = i8;
                                            i11 = i9;
                                            z9 = z8;
                                            list = (List) obj3;
                                            dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                            if (z9) {
                                                d = 1.0d;
                                            } else {
                                                d = 0.0d;
                                            }
                                            if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                                z2 = false;
                                                c21192 = null;
                                                throw new IllegalStateException("主板模式核对不一致".toString());
                                            }
                                            if (r2 != 0) {
                                                if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                                    break;
                                                }
                                                throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                            }
                                            c21192.L$0 = function5;
                                            c21192.L$1 = r8;
                                            c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                            c21192.Z$0 = z9;
                                            c21192.I$0 = i11;
                                            c21192.I$1 = i10;
                                            c21192.I$2 = r2;
                                            c21192.label = 8;
                                            if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                                r3 = r8;
                                                if (function5.invoke().booleanValue()) {
                                                    z2 = false;
                                                    c21192 = null;
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                synchronized (grblReadGateway.writeLock) {
                                                    grblReadGateway.maintenanceActive = false;
                                                    Unit unit1119 = Unit.INSTANCE;
                                                    Unit unit11110 = Unit.INSTANCE;
                                                    r3.unlock(null);
                                                    return unit11110;
                                                }
                                            }
                                            r3 = r8;
                                            synchronized (grblReadGateway.writeLock) {
                                                grblReadGateway.maintenanceActive = z2;
                                                Unit unit11111 = Unit.INSTANCE;
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            } else {
                                z5 = z4;
                                r1 = r14;
                                i6 = i4;
                                i5 = i7;
                                r0 = zAreEqual;
                                Query query14 = Query.SETTINGS;
                                c21192.L$0 = function1;
                                c21192.L$1 = r1;
                                c21192.Z$0 = z5;
                                c21192.I$0 = i5;
                                c21192.I$1 = i6;
                                c21192.I$2 = r0;
                                c21192.label = 7;
                                i8 = i6;
                                i9 = i5;
                                z8 = z5;
                                function4 = function1;
                                r17 = r1;
                                grblReadGateway = this;
                                objExchange$default = exchange$default(grblReadGateway, query14, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                c21192 = c21192;
                                if (objExchange$default != coroutine_suspended) {
                                    r2 = r0;
                                    obj3 = objExchange$default;
                                    function5 = function4;
                                    r8 = r17;
                                    i10 = i8;
                                    i11 = i9;
                                    z9 = z8;
                                    list = (List) obj3;
                                    dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                    if (z9) {
                                        d = 1.0d;
                                    } else {
                                        d = 0.0d;
                                    }
                                    if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                        z2 = false;
                                        c21192 = null;
                                        throw new IllegalStateException("主板模式核对不一致".toString());
                                    }
                                    if (r2 != 0) {
                                        if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                            break;
                                        }
                                        throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                    }
                                    c21192.L$0 = function5;
                                    c21192.L$1 = r8;
                                    c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                    c21192.Z$0 = z9;
                                    c21192.I$0 = i11;
                                    c21192.I$1 = i10;
                                    c21192.I$2 = r2;
                                    c21192.label = 8;
                                    if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                        r3 = r8;
                                        if (function5.invoke().booleanValue()) {
                                            z2 = false;
                                            c21192 = null;
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        synchronized (grblReadGateway.writeLock) {
                                            grblReadGateway.maintenanceActive = false;
                                            Unit unit11112 = Unit.INSTANCE;
                                            Unit unit11113 = Unit.INSTANCE;
                                            r3.unlock(null);
                                            return unit11113;
                                        }
                                    }
                                    r3 = r8;
                                    synchronized (grblReadGateway.writeLock) {
                                        grblReadGateway.maintenanceActive = z2;
                                        Unit unit11114 = Unit.INSTANCE;
                                        throw th;
                                    }
                                }
                            }
                            return coroutine_suspended;
                        case 5:
                            boolean z13 = c21192.Z$1;
                            int i18 = c21192.I$1;
                            int i19 = c21192.I$0;
                            boolean z14 = c21192.Z$0;
                            Mutex mutex6 = (Mutex) c21192.L$1;
                            Function0<Boolean> function9 = (Function0) c21192.L$0;
                            ResultKt.throwOnFailure(obj3);
                            z6 = z13;
                            i4 = i18;
                            i7 = i19;
                            z4 = z14;
                            r11 = mutex6;
                            function1 = function9;
                            c21192.L$0 = function1;
                            c21192.L$1 = r11;
                            c21192.Z$0 = z4;
                            c21192.I$0 = i7;
                            c21192.I$1 = i4;
                            c21192.Z$1 = z6;
                            c21192.label = 6;
                            if (synchronizeMode$lambda$103$write$default(this, function1, z4, "$31=0", false, c21192, 16, null) != coroutine_suspended) {
                                function3 = function1;
                                z5 = z4;
                                r7 = r11;
                                i6 = i4;
                                i5 = i7;
                                z7 = z6;
                                r0 = z7;
                                r1 = r7;
                                function1 = function3;
                                Query query15 = Query.SETTINGS;
                                c21192.L$0 = function1;
                                c21192.L$1 = r1;
                                c21192.Z$0 = z5;
                                c21192.I$0 = i5;
                                c21192.I$1 = i6;
                                c21192.I$2 = r0;
                                c21192.label = 7;
                                i8 = i6;
                                i9 = i5;
                                z8 = z5;
                                function4 = function1;
                                r17 = r1;
                                grblReadGateway = this;
                                objExchange$default = exchange$default(grblReadGateway, query15, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                                c21192 = c21192;
                                if (objExchange$default != coroutine_suspended) {
                                    r2 = r0;
                                    obj3 = objExchange$default;
                                    function5 = function4;
                                    r8 = r17;
                                    i10 = i8;
                                    i11 = i9;
                                    z9 = z8;
                                    list = (List) obj3;
                                    dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                    if (z9) {
                                        d = 1.0d;
                                    } else {
                                        d = 0.0d;
                                    }
                                    if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                        z2 = false;
                                        c21192 = null;
                                        throw new IllegalStateException("主板模式核对不一致".toString());
                                    }
                                    if (r2 != 0) {
                                        if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                            break;
                                        }
                                        throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                    }
                                    c21192.L$0 = function5;
                                    c21192.L$1 = r8;
                                    c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                    c21192.Z$0 = z9;
                                    c21192.I$0 = i11;
                                    c21192.I$1 = i10;
                                    c21192.I$2 = r2;
                                    c21192.label = 8;
                                    if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                        r3 = r8;
                                        if (function5.invoke().booleanValue()) {
                                            z2 = false;
                                            c21192 = null;
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        synchronized (grblReadGateway.writeLock) {
                                            grblReadGateway.maintenanceActive = false;
                                            Unit unit11115 = Unit.INSTANCE;
                                            Unit unit11116 = Unit.INSTANCE;
                                            r3.unlock(null);
                                            return unit11116;
                                        }
                                    }
                                    r3 = r8;
                                    synchronized (grblReadGateway.writeLock) {
                                        grblReadGateway.maintenanceActive = z2;
                                        Unit unit11117 = Unit.INSTANCE;
                                        throw th;
                                    }
                                }
                            }
                            return coroutine_suspended;
                        case 6:
                            boolean z15 = c21192.Z$1;
                            i6 = c21192.I$1;
                            i5 = c21192.I$0;
                            z5 = c21192.Z$0;
                            Mutex mutex7 = (Mutex) c21192.L$1;
                            function3 = (Function0) c21192.L$0;
                            ResultKt.throwOnFailure(obj3);
                            z7 = z15;
                            r7 = mutex7;
                            r0 = z7;
                            r1 = r7;
                            function1 = function3;
                            Query query16 = Query.SETTINGS;
                            c21192.L$0 = function1;
                            c21192.L$1 = r1;
                            c21192.Z$0 = z5;
                            c21192.I$0 = i5;
                            c21192.I$1 = i6;
                            c21192.I$2 = r0;
                            c21192.label = 7;
                            i8 = i6;
                            i9 = i5;
                            z8 = z5;
                            function4 = function1;
                            r17 = r1;
                            grblReadGateway = this;
                            objExchange$default = exchange$default(grblReadGateway, query16, 0L, null, function4, false, null, null, null, null, c21192, 502, null);
                            c21192 = c21192;
                            if (objExchange$default != coroutine_suspended) {
                                r2 = r0;
                                obj3 = objExchange$default;
                                function5 = function4;
                                r8 = r17;
                                i10 = i8;
                                i11 = i9;
                                z9 = z8;
                                list = (List) obj3;
                                dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                                if (z9) {
                                    d = 1.0d;
                                } else {
                                    d = 0.0d;
                                }
                                if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                    z2 = false;
                                    c21192 = null;
                                    throw new IllegalStateException("主板模式核对不一致".toString());
                                }
                                if (r2 != 0) {
                                    if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                        break;
                                    }
                                    throw new IllegalStateException("主板功率刻度核对不一致".toString());
                                }
                                c21192.L$0 = function5;
                                c21192.L$1 = r8;
                                c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                c21192.Z$0 = z9;
                                c21192.I$0 = i11;
                                c21192.I$1 = i10;
                                c21192.I$2 = r2;
                                c21192.label = 8;
                                if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                    r3 = r8;
                                    if (function5.invoke().booleanValue()) {
                                        z2 = false;
                                        c21192 = null;
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    synchronized (grblReadGateway.writeLock) {
                                        grblReadGateway.maintenanceActive = false;
                                        Unit unit11118 = Unit.INSTANCE;
                                        Unit unit11119 = Unit.INSTANCE;
                                        r3.unlock(null);
                                        return unit11119;
                                    }
                                }
                                r3 = r8;
                                synchronized (grblReadGateway.writeLock) {
                                    grblReadGateway.maintenanceActive = z2;
                                    Unit unit111110 = Unit.INSTANCE;
                                    throw th;
                                }
                            }
                            return coroutine_suspended;
                        case 7:
                            int i20 = c21192.I$2;
                            int i21 = c21192.I$1;
                            int i22 = c21192.I$0;
                            boolean z16 = c21192.Z$0;
                            Mutex mutex8 = (Mutex) c21192.L$1;
                            Function0<Boolean> function10 = (Function0) c21192.L$0;
                            ResultKt.throwOnFailure(obj3);
                            i10 = i21;
                            function5 = function10;
                            z9 = z16;
                            i11 = i22;
                            r2 = i20;
                            r8 = mutex8;
                            list = (List) obj3;
                            dSynchronizeMode$lambda$103$value = synchronizeMode$lambda$103$value(list, "32");
                            if (z9) {
                                d = 1.0d;
                            } else {
                                d = 0.0d;
                            }
                            if (!Intrinsics.areEqual(dSynchronizeMode$lambda$103$value, d)) {
                                z2 = false;
                                c21192 = null;
                                throw new IllegalStateException("主板模式核对不一致".toString());
                            }
                            if (r2 != 0) {
                                if (Intrinsics.areEqual(synchronizeMode$lambda$103$value(list, "30"), 1000.0d)) {
                                    break;
                                }
                                throw new IllegalStateException("主板功率刻度核对不一致".toString());
                            }
                            c21192.L$0 = function5;
                            c21192.L$1 = r8;
                            c21192.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            c21192.Z$0 = z9;
                            c21192.I$0 = i11;
                            c21192.I$1 = i10;
                            c21192.I$2 = r2;
                            c21192.label = 8;
                            if (synchronizeMode$lambda$103$stationary$98(function5, grblReadGateway, z9, c21192) != coroutine_suspended) {
                                r3 = r8;
                                if (function5.invoke().booleanValue()) {
                                    z2 = false;
                                    c21192 = null;
                                    throw new IllegalStateException("Check failed.");
                                }
                                synchronized (grblReadGateway.writeLock) {
                                    grblReadGateway.maintenanceActive = false;
                                    Unit unit111111 = Unit.INSTANCE;
                                    Unit unit111112 = Unit.INSTANCE;
                                    r3.unlock(null);
                                    return unit111112;
                                }
                            }
                            return coroutine_suspended;
                            r3 = r8;
                            synchronized (grblReadGateway.writeLock) {
                                grblReadGateway.maintenanceActive = z2;
                                Unit unit111113 = Unit.INSTANCE;
                                throw th;
                            }
                        case 8:
                            int i23 = c21192.I$2;
                            int i24 = c21192.I$1;
                            int i25 = c21192.I$0;
                            boolean z17 = c21192.Z$0;
                            r3 = (Mutex) c21192.L$1;
                            function5 = (Function0) c21192.L$0;
                            try {
                                ResultKt.throwOnFailure(obj3);
                                r3 = r3;
                                if (function5.invoke().booleanValue()) {
                                    z2 = false;
                                    c21192 = null;
                                    throw new IllegalStateException("Check failed.");
                                }
                                synchronized (grblReadGateway.writeLock) {
                                    grblReadGateway.maintenanceActive = false;
                                    Unit unit111114 = Unit.INSTANCE;
                                    Unit unit111115 = Unit.INSTANCE;
                                    r3.unlock(null);
                                    return unit111115;
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                z2 = false;
                                c21192 = null;
                            }
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th17) {
                    th = th17;
                    r3 = obj2;
                }
            } catch (Throwable th18) {
                th = th18;
                r11 = r3;
                r11.unlock(c21192);
                throw th;
            }
        } catch (Throwable th19) {
            th = th19;
            r3 = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object synchronizeMode$lambda$103$stationary$98(Function0<Boolean> function0, GrblReadGateway grblReadGateway, boolean z, Continuation<? super Unit> continuation) {
        GrblReadGateway$synchronizeMode$2$stationary$1 grblReadGateway$synchronizeMode$2$stationary$1;
        boolean z2;
        GrblReadGateway grblReadGateway2;
        GrblReadGateway grblReadGateway3;
        if (continuation instanceof GrblReadGateway$synchronizeMode$2$stationary$1) {
            grblReadGateway$synchronizeMode$2$stationary$1 = (GrblReadGateway$synchronizeMode$2$stationary$1) continuation;
            if ((grblReadGateway$synchronizeMode$2$stationary$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$synchronizeMode$2$stationary$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$synchronizeMode$2$stationary$1 = new GrblReadGateway$synchronizeMode$2$stationary$1(continuation);
            }
        } else {
            grblReadGateway$synchronizeMode$2$stationary$1 = new GrblReadGateway$synchronizeMode$2$stationary$1(continuation);
        }
        GrblReadGateway$synchronizeMode$2$stationary$1 grblReadGateway$synchronizeMode$2$stationary$2 = grblReadGateway$synchronizeMode$2$stationary$1;
        Object objExchange$default = grblReadGateway$synchronizeMode$2$stationary$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = grblReadGateway$synchronizeMode$2$stationary$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExchange$default);
            if (!function0.invoke().booleanValue()) {
                throw new IllegalStateException("设备连接已改变".toString());
            }
            Query query = Query.STATUS;
            grblReadGateway$synchronizeMode$2$stationary$2.L$0 = SpillingKt.nullOutSpilledVariable(function0);
            grblReadGateway$synchronizeMode$2$stationary$2.L$1 = grblReadGateway;
            grblReadGateway$synchronizeMode$2$stationary$2.L$2 = grblReadGateway;
            z2 = z;
            grblReadGateway$synchronizeMode$2$stationary$2.Z$0 = z2;
            grblReadGateway$synchronizeMode$2$stationary$2.label = 1;
            objExchange$default = exchange$default(grblReadGateway, query, 0L, null, function0, false, null, null, null, null, grblReadGateway$synchronizeMode$2$stationary$2, 502, null);
            if (objExchange$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            grblReadGateway2 = grblReadGateway;
            grblReadGateway3 = grblReadGateway2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = grblReadGateway$synchronizeMode$2$stationary$2.Z$0;
            grblReadGateway2 = (GrblReadGateway) grblReadGateway$synchronizeMode$2$stationary$2.L$2;
            grblReadGateway3 = (GrblReadGateway) grblReadGateway$synchronizeMode$2$stationary$2.L$1;
            ResultKt.throwOnFailure(objExchange$default);
            z2 = z3;
        }
        GrblStatus status = grblReadGateway2.parseStatus((String) CollectionsKt.single((List) objExchange$default));
        if (status == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (z2 && grblReadGateway3.dialect != ControllerDialect.GRBL) {
            throw new IllegalArgumentException("当前固件不支持激光控制".toString());
        }
        if (status.getIdleBlockReason() != null) {
            String idleBlockReason = status.getIdleBlockReason();
            Intrinsics.checkNotNull(idleBlockReason);
            throw new IllegalArgumentException(idleBlockReason.toString());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object synchronizeMode$lambda$103$write(GrblReadGateway grblReadGateway, Function0<Boolean> function0, boolean z, String str, boolean z2, Continuation<? super List<String>> continuation) {
        GrblReadGateway$synchronizeMode$2$write$1 grblReadGateway$synchronizeMode$2$write$1;
        Function0<Boolean> function1;
        boolean z3;
        String str2;
        boolean z4;
        GrblReadGateway grblReadGateway2 = grblReadGateway;
        if (continuation instanceof GrblReadGateway$synchronizeMode$2$write$1) {
            grblReadGateway$synchronizeMode$2$write$1 = (GrblReadGateway$synchronizeMode$2$write$1) continuation;
            if ((grblReadGateway$synchronizeMode$2$write$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$synchronizeMode$2$write$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$synchronizeMode$2$write$1 = new GrblReadGateway$synchronizeMode$2$write$1(continuation);
            }
        } else {
            grblReadGateway$synchronizeMode$2$write$1 = new GrblReadGateway$synchronizeMode$2$write$1(continuation);
        }
        Object obj = grblReadGateway$synchronizeMode$2$write$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = grblReadGateway$synchronizeMode$2$write$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            grblReadGateway$synchronizeMode$2$write$1.L$0 = grblReadGateway2;
            grblReadGateway$synchronizeMode$2$write$1.L$1 = function0;
            grblReadGateway$synchronizeMode$2$write$1.L$2 = str;
            grblReadGateway$synchronizeMode$2$write$1.Z$0 = z;
            grblReadGateway$synchronizeMode$2$write$1.Z$1 = z2;
            grblReadGateway$synchronizeMode$2$write$1.label = 1;
            if (synchronizeMode$lambda$103$stationary$98(function0, grblReadGateway2, z, grblReadGateway$synchronizeMode$2$write$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            function1 = function0;
            z3 = z;
            str2 = str;
            z4 = z2;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z5 = grblReadGateway$synchronizeMode$2$write$1.Z$1;
                boolean z6 = grblReadGateway$synchronizeMode$2$write$1.Z$0;
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            boolean z7 = grblReadGateway$synchronizeMode$2$write$1.Z$1;
            z3 = grblReadGateway$synchronizeMode$2$write$1.Z$0;
            String str3 = (String) grblReadGateway$synchronizeMode$2$write$1.L$2;
            Function0<Boolean> function2 = (Function0) grblReadGateway$synchronizeMode$2$write$1.L$1;
            GrblReadGateway grblReadGateway3 = (GrblReadGateway) grblReadGateway$synchronizeMode$2$write$1.L$0;
            ResultKt.throwOnFailure(obj);
            z4 = z7;
            str2 = str3;
            function1 = function2;
            grblReadGateway2 = grblReadGateway3;
        }
        grblReadGateway$synchronizeMode$2$write$1.L$0 = SpillingKt.nullOutSpilledVariable(grblReadGateway2);
        grblReadGateway$synchronizeMode$2$write$1.L$1 = SpillingKt.nullOutSpilledVariable(function1);
        grblReadGateway$synchronizeMode$2$write$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
        grblReadGateway$synchronizeMode$2$write$1.Z$0 = z3;
        grblReadGateway$synchronizeMode$2$write$1.Z$1 = z4;
        grblReadGateway$synchronizeMode$2$write$1.label = 2;
        Object objExchange$default = exchange$default(grblReadGateway2, null, 0L, str2, function1, z4, null, null, null, null, grblReadGateway$synchronizeMode$2$write$1, Videoio.CAP_PROP_XI_CC_MATRIX_03, null);
        return objExchange$default == coroutine_suspended ? coroutine_suspended : objExchange$default;
    }

    static /* synthetic */ Object synchronizeMode$lambda$103$write$default(GrblReadGateway grblReadGateway, Function0 function0, boolean z, String str, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return synchronizeMode$lambda$103$write(grblReadGateway, function0, z, str, z2, continuation);
    }

    private static final Double synchronizeMode$lambda$103$value(List<String> list, String str) {
        Object next;
        String strSubstringAfter$default;
        String strSubstringBefore$default;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.startsWith$default((String) next, "$" + str + "=", false, 2, (Object) null));
        String str2 = (String) next;
        if (str2 == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str2, '=', (String) null, 2, (Object) null)) == null || (strSubstringBefore$default = StringsKt.substringBefore$default(strSubstringAfter$default, ' ', (String) null, 2, (Object) null)) == null) {
            return null;
        }
        return StringsKt.toDoubleOrNull(strSubstringBefore$default);
    }

    public final Object readBoardSettings(Function0<Boolean> function0, Continuation<? super List<BoardParameter>> continuation) {
        return boardSettingsTransaction(null, MapsKt.emptyMap(), function0, continuation);
    }

    public final Object saveBoardSettings(List<BoardParameter> list, Map<Integer, String> map, Function0<Boolean> function0, Continuation<? super List<BoardParameter>> continuation) {
        return boardSettingsTransaction(list, map, function0, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:120:0x03f6 A[Catch: all -> 0x05da, TRY_LEAVE, TryCatch #17 {all -> 0x05da, blocks: (B:118:0x03f0, B:120:0x03f6, B:137:0x050d), top: B:250:0x03f0 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x044a  */
    /* JADX WARN: Code duplicated, block: B:129:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v51, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x04e0 -> B:130:0x04f9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object boardSettingsTransaction(java.util.List<com.example.xie.workbench.machine.BoardParameter> r31, java.util.Map<java.lang.Integer, java.lang.String> r32, kotlin.jvm.functions.Function0<java.lang.Boolean> r33, kotlin.coroutines.Continuation<? super java.util.List<com.example.xie.workbench.machine.BoardParameter>> r34) {
        /*
            Method dump skipped, instruction units count: 1684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.boardSettingsTransaction(java.util.List, java.util.Map, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void boardSettingsTransaction$lambda$124$current$107(Function0<Boolean> function0) {
        if (!function0.invoke().booleanValue()) {
            throw new IllegalStateException("设备连接已改变，请重新读取参数".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object boardSettingsTransaction$lambda$124$status(GrblReadGateway grblReadGateway, Function0<Boolean> function0, boolean z, Continuation<? super Unit> continuation) {
        GrblReadGateway$boardSettingsTransaction$2$status$1 grblReadGateway$boardSettingsTransaction$2$status$1;
        char c;
        Object objExchange$default;
        GrblReadGateway grblReadGateway2;
        boolean z2;
        if (continuation instanceof GrblReadGateway$boardSettingsTransaction$2$status$1) {
            grblReadGateway$boardSettingsTransaction$2$status$1 = (GrblReadGateway$boardSettingsTransaction$2$status$1) continuation;
            if ((grblReadGateway$boardSettingsTransaction$2$status$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$boardSettingsTransaction$2$status$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$boardSettingsTransaction$2$status$1 = new GrblReadGateway$boardSettingsTransaction$2$status$1(continuation);
            }
        } else {
            grblReadGateway$boardSettingsTransaction$2$status$1 = new GrblReadGateway$boardSettingsTransaction$2$status$1(continuation);
        }
        GrblReadGateway$boardSettingsTransaction$2$status$1 grblReadGateway$boardSettingsTransaction$2$status$2 = grblReadGateway$boardSettingsTransaction$2$status$1;
        Object obj = grblReadGateway$boardSettingsTransaction$2$status$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = grblReadGateway$boardSettingsTransaction$2$status$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boardSettingsTransaction$lambda$124$current$107(function0);
            Query query = Query.STATUS;
            grblReadGateway$boardSettingsTransaction$2$status$2.L$0 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
            grblReadGateway$boardSettingsTransaction$2$status$2.L$1 = SpillingKt.nullOutSpilledVariable(function0);
            grblReadGateway$boardSettingsTransaction$2$status$2.L$2 = grblReadGateway;
            grblReadGateway$boardSettingsTransaction$2$status$2.Z$0 = z;
            grblReadGateway$boardSettingsTransaction$2$status$2.label = 1;
            c = 1;
            objExchange$default = exchange$default(grblReadGateway, query, 0L, null, null, false, null, null, null, null, grblReadGateway$boardSettingsTransaction$2$status$2, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
            if (objExchange$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            grblReadGateway2 = grblReadGateway;
            z2 = z;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = grblReadGateway$boardSettingsTransaction$2$status$2.Z$0;
            grblReadGateway2 = (GrblReadGateway) grblReadGateway$boardSettingsTransaction$2$status$2.L$2;
            ResultKt.throwOnFailure(obj);
            objExchange$default = obj;
            c = 1;
        }
        GrblStatus status = grblReadGateway2.parseStatus((String) CollectionsKt.single((List) objExchange$default));
        if (status == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (z2) {
            if (status.getIdleBlockReason() != null) {
                String idleBlockReason = status.getIdleBlockReason();
                Intrinsics.checkNotNull(idleBlockReason);
                throw new IllegalArgumentException(idleBlockReason.toString());
            }
        } else {
            String[] strArr = new String[2];
            strArr[0] = "Idle";
            strArr[c] = "Alarm";
            if (!CollectionsKt.listOf((Object[]) strArr).contains(status.getState())) {
                throw new IllegalArgumentException("请先停止书写，再读取主板参数".toString());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object boardSettingsTransaction$lambda$124$read(GrblReadGateway grblReadGateway, Function0<Boolean> function0, Continuation<? super List<BoardParameter>> continuation) {
        GrblReadGateway$boardSettingsTransaction$2$read$1 grblReadGateway$boardSettingsTransaction$2$read$1;
        boolean z;
        Object objExchange$default;
        GrblReadGateway grblReadGateway2;
        Function0<Boolean> function1;
        if (continuation instanceof GrblReadGateway$boardSettingsTransaction$2$read$1) {
            grblReadGateway$boardSettingsTransaction$2$read$1 = (GrblReadGateway$boardSettingsTransaction$2$read$1) continuation;
            if ((grblReadGateway$boardSettingsTransaction$2$read$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$boardSettingsTransaction$2$read$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$boardSettingsTransaction$2$read$1 = new GrblReadGateway$boardSettingsTransaction$2$read$1(continuation);
            }
        } else {
            grblReadGateway$boardSettingsTransaction$2$read$1 = new GrblReadGateway$boardSettingsTransaction$2$read$1(continuation);
        }
        GrblReadGateway$boardSettingsTransaction$2$read$1 grblReadGateway$boardSettingsTransaction$2$read$2 = grblReadGateway$boardSettingsTransaction$2$read$1;
        Object obj = grblReadGateway$boardSettingsTransaction$2$read$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = grblReadGateway$boardSettingsTransaction$2$read$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boardSettingsTransaction$lambda$124$current$107(function0);
            Query query = Query.SETTINGS;
            grblReadGateway$boardSettingsTransaction$2$read$2.L$0 = grblReadGateway;
            grblReadGateway$boardSettingsTransaction$2$read$2.L$1 = function0;
            grblReadGateway$boardSettingsTransaction$2$read$2.label = 1;
            z = true;
            objExchange$default = exchange$default(grblReadGateway, query, 0L, null, null, false, null, null, null, null, grblReadGateway$boardSettingsTransaction$2$read$2, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
            if (objExchange$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            grblReadGateway2 = grblReadGateway;
            function1 = function0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function0) grblReadGateway$boardSettingsTransaction$2$read$2.L$1;
            grblReadGateway2 = (GrblReadGateway) grblReadGateway$boardSettingsTransaction$2$read$2.L$0;
            ResultKt.throwOnFailure(obj);
            objExchange$default = obj;
            z = true;
        }
        List<String> list = (List) objExchange$default;
        boardSettingsTransaction$lambda$124$current$107(function1);
        List<BoardParameter> list2 = BoardParameter.INSTANCE.parse(list);
        grblReadGateway2.readLimitConfiguration(list);
        Iterator<T> it = list2.iterator();
        Object obj2 = null;
        boolean z2 = false;
        Object obj3 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z2) {
                    break;
                }
                obj2 = obj3;
                break;
            }
            Object next = it.next();
            if (((BoardParameter) next).getNumber() == 13) {
                if (z2) {
                    break;
                }
                z2 = z;
                obj3 = next;
            }
        }
        BoardParameter boardParameter = (BoardParameter) obj2;
        if (boardParameter != null) {
            grblReadGateway2.setReportInches(Double.parseDouble(boardParameter.getValue()) == 1.0d ? z : false);
        }
        return list2;
    }

    public final void arm(MotionPlan candidate, WritePermitVerifier.VerifiedPlan verified, Function0<Boolean> stillValid) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(verified, "verified");
        Intrinsics.checkNotNullParameter(stillValid, "stillValid");
        synchronized (this.writeLock) {
            if (candidate.getIsTrialWrite()) {
                throw new IllegalStateException("试写任务不能冒用服务器许可通道".toString());
            }
            if (this.stopped || this.plan != null || this.maintenanceActive || !stillValid.invoke().booleanValue()) {
                throw new IllegalStateException("连接或授权状态无效".toString());
            }
            if (!Intrinsics.areEqual(verified.getBinding().getJobId(), candidate.getId()) || !Intrinsics.areEqual(verified.getBinding().getSource(), candidate.getSource()) || !Intrinsics.areEqual(verified.getLines(), candidate.getLines()) || !Intrinsics.areEqual(verified.getProgramSha256(), candidate.getHash())) {
                throw new IllegalStateException("已验签内容与落盘任务不一致".toString());
            }
            if (!verified.executionValid()) {
                throw new IllegalStateException("书写许可已过期，请重新申请".toString());
            }
            if (verified.getPageScoped() && (!candidate.isPageWrite() || !verified.startValid())) {
                throw new IllegalStateException("整页许可超过开始时限或任务类型不符".toString());
            }
            if (!this.usedPermits.add(verified.getPermitId())) {
                throw new IllegalStateException("许可不能重放".toString());
            }
            resetMotionAckTracking();
            this.plan = candidate;
            this.permit = verified;
            this.valid = stillValid;
            this.nextLine = 0;
            this.pageStarted = false;
            this.paused = false;
            this.holdRequested = false;
            this.resumeDeadline = 0L;
            this.lastMotionSent = "未发送";
            this.lastMotionAck = -1;
            this.nextWritingStatus = 0L;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void armTrial(MotionPlan candidate, Function0<Boolean> stillValid) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(stillValid, "stillValid");
        synchronized (this.writeLock) {
            if (!candidate.getIsTrialWrite() || !Intrinsics.areEqual(candidate.getSourceTextSha256(), TrialWritePolicy.INSTANCE.getTextSha256()) || StringsKt.isBlank(candidate.getPathHash())) {
                throw new IllegalStateException("本地任务不是固定内容试写".toString());
            }
            if (this.stopped || this.plan != null || this.maintenanceActive || !stillValid.invoke().booleanValue()) {
                throw new IllegalStateException("连接或试写任务状态无效".toString());
            }
            if (!this.usedLocalJobs.add(candidate.getId())) {
                throw new IllegalStateException("试写任务不能重放".toString());
            }
            resetMotionAckTracking();
            this.plan = candidate;
            this.permit = null;
            this.valid = stillValid;
            this.nextLine = 0;
            this.paused = false;
            this.holdRequested = false;
            this.resumeDeadline = 0L;
            this.lastMotionSent = "未发送";
            this.lastMotionAck = -1;
            this.nextWritingStatus = 0L;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void armLocalControl(MotionPlan candidate, Function0<Boolean> stillValid) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(stillValid, "stillValid");
        synchronized (this.writeLock) {
            if (!candidate.isLocalControl()) {
                throw new IllegalStateException("本机控制仅支持点动和抬落笔".toString());
            }
            if (this.stopped || this.plan != null || this.maintenanceActive || !stillValid.invoke().booleanValue()) {
                throw new IllegalStateException("设备连接或手动任务状态无效".toString());
            }
            if (!this.usedLocalJobs.add(candidate.getId())) {
                throw new IllegalStateException("手动任务不能重放".toString());
            }
            resetMotionAckTracking();
            this.plan = candidate;
            this.permit = null;
            this.valid = stillValid;
            this.nextLine = 0;
            this.pageStarted = false;
            this.paused = false;
            this.holdRequested = false;
            this.resumeDeadline = 0L;
            this.lastMotionSent = "未发送";
            this.lastMotionAck = -1;
            this.nextWritingStatus = 0L;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void renewPermit(MotionPlan expected, WritePermitVerifier.VerifiedPlan verified) {
        Intrinsics.checkNotNullParameter(expected, "expected");
        Intrinsics.checkNotNullParameter(verified, "verified");
        synchronized (this.writeLock) {
            checkAuthority();
            WritePermitVerifier.VerifiedPlan verifiedPlan = this.permit;
            if (verifiedPlan == null) {
                throw new IllegalStateException("固定内容试写不需要续期".toString());
            }
            if (verifiedPlan.getPageScoped() || verified.getPageScoped()) {
                throw new IllegalStateException("整页授权不能续期或转换许可类型".toString());
            }
            if (this.plan != expected || expected.getIsTrialWrite() || StringsKt.isBlank(expected.getPathHash()) || expected.getRecoveryFor() != null) {
                throw new IllegalStateException("续期任务与当前书写任务不一致".toString());
            }
            if (!Intrinsics.areEqual(verified.getBinding(), verifiedPlan.getBinding()) || !Intrinsics.areEqual(verified.getLines(), expected.getLines()) || !Intrinsics.areEqual(verified.getProgramSha256(), expected.getHash())) {
                throw new IllegalStateException("续期许可与原任务、账号或设备不匹配".toString());
            }
            if (verified.getExpiresAt().compareTo(verifiedPlan.getExpiresAt()) <= 0 || Instant.now().compareTo(verified.getExpiresAt()) >= 0) {
                throw new IllegalStateException("续期许可没有延长有效时间".toString());
            }
            if (!this.usedPermits.add(verified.getPermitId())) {
                throw new IllegalStateException("许可不能重放".toString());
            }
            this.permit = verified;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAuthority() {
        MotionPlan motionPlan = this.plan;
        if (this.stopped || motionPlan == null || !this.valid.invoke().booleanValue()) {
            throw new IllegalStateException("设备连接或登录会话已失效，停止继续发送".toString());
        }
        if (motionPlan.getIsTrialWrite() || (motionPlan.isLocalControl() && this.permit == null)) {
            if (this.permit != null) {
                throw new IllegalStateException("本机任务授权类型无效".toString());
            }
            return;
        }
        WritePermitVerifier.VerifiedPlan verifiedPlan = this.permit;
        if (verifiedPlan == null || !verifiedPlan.executionValid()) {
            throw new IllegalStateException("本次书写许可执行时间已到期，停止继续发送".toString());
        }
        WritePermitVerifier.VerifiedPlan verifiedPlan2 = this.permit;
        if (verifiedPlan2 == null || !verifiedPlan2.getPageScoped() || this.pageStarted) {
            return;
        }
        WritePermitVerifier.VerifiedPlan verifiedPlan3 = this.permit;
        Intrinsics.checkNotNull(verifiedPlan3);
        if (!verifiedPlan3.startValid()) {
            throw new IllegalStateException("本页许可超过开始时限，请重新准备".toString());
        }
    }

    public final boolean getSupportsBufferedWriting() {
        return this.dialect == ControllerDialect.GRBL;
    }

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$QueuedStopReturn;", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "permit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "valid", "Lkotlin/Function0;", "", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;Lkotlin/jvm/functions/Function0;)V", "getPlan", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getPermit", "()Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "getValid", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class QueuedStopReturn {
        public static final int $stable = 8;
        private final WritePermitVerifier.VerifiedPlan permit;
        private final MotionPlan plan;
        private final Function0<Boolean> valid;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueuedStopReturn copy$default(QueuedStopReturn queuedStopReturn, MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = queuedStopReturn.plan;
            }
            if ((i & 2) != 0) {
                verifiedPlan = queuedStopReturn.permit;
            }
            if ((i & 4) != 0) {
                function0 = queuedStopReturn.valid;
            }
            return queuedStopReturn.copy(motionPlan, verifiedPlan, function0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final WritePermitVerifier.VerifiedPlan getPermit() {
            return this.permit;
        }

        public final Function0<Boolean> component3() {
            return this.valid;
        }

        public final QueuedStopReturn copy(MotionPlan plan, WritePermitVerifier.VerifiedPlan permit, Function0<Boolean> valid) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(valid, "valid");
            return new QueuedStopReturn(plan, permit, valid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueuedStopReturn)) {
                return false;
            }
            QueuedStopReturn queuedStopReturn = (QueuedStopReturn) other;
            return Intrinsics.areEqual(this.plan, queuedStopReturn.plan) && Intrinsics.areEqual(this.permit, queuedStopReturn.permit) && Intrinsics.areEqual(this.valid, queuedStopReturn.valid);
        }

        public int hashCode() {
            int iHashCode = this.plan.hashCode() * 31;
            WritePermitVerifier.VerifiedPlan verifiedPlan = this.permit;
            return ((iHashCode + (verifiedPlan == null ? 0 : verifiedPlan.hashCode())) * 31) + this.valid.hashCode();
        }

        public String toString() {
            return "QueuedStopReturn(plan=" + this.plan + ", permit=" + this.permit + ", valid=" + this.valid + ")";
        }

        public QueuedStopReturn(MotionPlan plan, WritePermitVerifier.VerifiedPlan verifiedPlan, Function0<Boolean> valid) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(valid, "valid");
            this.plan = plan;
            this.permit = verifiedPlan;
            this.valid = valid;
        }

        public final WritePermitVerifier.VerifiedPlan getPermit() {
            return this.permit;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }

        public final Function0<Boolean> getValid() {
            return this.valid;
        }
    }

    public final boolean getSupportsQueuedStopReturn$app() {
        return getRequiresCommandBoundaryStop() && this.transport == DeviceTransport.BLUETOOTH;
    }

    private final void resetMotionAckTracking() {
        this.pendingMotionAcks = 0;
        this.motionWriteFailed = false;
        this.armedStopRecoveryId = null;
        this.boundaryStopping = false;
        this.stoppedAtCommandBoundary = false;
        this.queuedPause = false;
        this.queuedResume = false;
        this.pausedPosition = null;
        this.plannedPauseEndpoint = null;
        this.pauseSequence = 0;
        this.pauseRequestedAt = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeMotionBytes(byte[] bytes) throws Exception {
        this.pendingMotionAcks++;
        try {
            writeSerial(bytes, 1000);
        } catch (Exception e) {
            this.motionWriteFailed = true;
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (new kotlin.text.Regex("G[01] X-?[0-9]+(?:\\.[0-9]{1,3})? Y-?[0-9]+(?:\\.[0-9]{1,3})? F[0-9]+(?:\\.[0-9]{1,3})?").matches(r7) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
    
        if (new kotlin.text.Regex("G1(?: [XYZF]-?[0-9]+(?:\\.[0-9]{1,3})?){2,4}").matches(r7) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
    
        throw new java.lang.IllegalStateException("任务指令超出受控输出白名单".toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] checkedMotionBytes(java.lang.String r7) {
        /*
            r6 = this;
            com.example.xie.workbench.machine.MotionPlan r6 = r6.plan
            if (r6 == 0) goto Lf
            com.example.xie.workbench.machine.MachineSafety r6 = r6.getSafety()
            if (r6 == 0) goto Lf
            com.example.xie.workbench.ModePreferences r6 = r6.getMode()
            goto L10
        Lf:
            r6 = 0
        L10:
            r0 = 2
            r1 = 0
            java.lang.String r2 = "G90"
            r3 = 1
            if (r6 == 0) goto L73
            boolean r4 = r6.getLaser()
            if (r4 != r3) goto L73
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r2 != 0) goto La8
            java.lang.String r2 = "M5 S0"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r2 != 0) goto La8
            java.lang.String[] r0 = new java.lang.String[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            int r2 = r6.getEngravingPower()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "M4 S"
            r4.<init>(r5)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r2 = r2.toString()
            r0[r1] = r2
            int r6 = r6.getBoundaryPower()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            r0[r3] = r6
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r0)
            boolean r6 = r6.contains(r7)
            if (r6 != 0) goto La8
            kotlin.text.Regex r6 = new kotlin.text.Regex
            java.lang.String r0 = "G[01] X-?[0-9]+(?:\\.[0-9]{1,3})? Y-?[0-9]+(?:\\.[0-9]{1,3})? F[0-9]+(?:\\.[0-9]{1,3})?"
            r6.<init>(r0)
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r6 = r6.matches(r0)
            if (r6 == 0) goto L9b
            goto La8
        L73:
            r6 = 3
            java.lang.String[] r6 = new java.lang.String[r6]
            java.lang.String r4 = "G21"
            r6[r1] = r4
            r6[r3] = r2
            java.lang.String r1 = "G94"
            r6[r0] = r1
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r6)
            boolean r6 = r6.contains(r7)
            if (r6 != 0) goto La8
            kotlin.text.Regex r6 = new kotlin.text.Regex
            java.lang.String r0 = "G1(?: [XYZF]-?[0-9]+(?:\\.[0-9]{1,3})?){2,4}"
            r6.<init>(r0)
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r6 = r6.matches(r0)
            if (r6 == 0) goto L9b
            goto La8
        L9b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "任务指令超出受控输出白名单"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        La8:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = "\n"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.nio.charset.Charset r7 = kotlin.text.Charsets.US_ASCII
            byte[] r6 = r6.getBytes(r7)
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.checkedMotionBytes(java.lang.String):byte[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object sendWritingBuffered$default(GrblReadGateway grblReadGateway, long j, Integer num, Function2 function2, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 8000;
        }
        return grblReadGateway.sendWritingBuffered(j, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : function2, function1, continuation);
    }

    public final Object sendWritingBuffered(long j, Integer num, Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function2, Function1<? super Integer, Unit> function1, Continuation<? super Boolean> continuation) {
        return sendBuffered(j, num, false, function1, function2, continuation);
    }

    public static /* synthetic */ Object sendStopRecoveryBuffered$default(GrblReadGateway grblReadGateway, long j, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 8000;
        }
        return grblReadGateway.sendStopRecoveryBuffered(j, function1, continuation);
    }

    public final Object sendStopRecoveryBuffered(long j, Function1<? super Integer, Unit> function1, Continuation<? super Boolean> continuation) {
        return sendBuffered$default(this, j, null, true, function1, null, continuation, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x035c  */
    /* JADX WARN: Code duplicated, block: B:119:0x03af A[Catch: all -> 0x03e1, TryCatch #0 {, blocks: (B:103:0x0365, B:106:0x0372, B:111:0x037c, B:116:0x038b, B:117:0x03a3, B:119:0x03af, B:120:0x03b6, B:114:0x0383), top: B:135:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0365 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x022e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0230  */
    /* JADX WARN: Code duplicated, block: B:73:0x025d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0260  */
    /* JADX WARN: Code duplicated, block: B:77:0x0275  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code duplicated, block: B:81:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x030a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0344  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x02d9 -> B:82:0x02ea). Please report as a decompilation issue!!! */
    public final Object reconcileBufferedCompletion(MotionPlan motionPlan, long j, int i, long j2, Continuation<? super Unit> continuation) {
        C21131 c21131;
        Object obj;
        char c;
        Object obj2;
        long j3;
        long j4;
        long j5;
        MotionPlan motionPlan2;
        int i2;
        List<String> list;
        int i3;
        MotionCompletion motionCompletion;
        Object obj3;
        int i4;
        long j6;
        int i5;
        int i6;
        MotionPlan motionPlan3;
        long j7;
        long j8;
        long j9;
        List<String> list2;
        MotionPlan motionPlan4;
        long j10;
        int i7;
        long j11;
        int i8;
        MotionCompletion motionCompletion2;
        int i9;
        int i10;
        long j12;
        List<String> list3;
        MotionPlan motionPlan5;
        MotionCompletion motionCompletion3;
        int i11;
        long j13;
        int i12;
        long j14;
        int i13;
        int i14;
        Object obj4;
        Object objExchange$default;
        List<String> list4;
        GrblReadGateway grblReadGateway;
        int i15;
        MotionCompletion motionCompletion4;
        long j15;
        long j16;
        Object obj5;
        MotionPlan motionPlan6;
        int i16;
        long j17;
        Object obj6;
        int i17;
        int i18;
        int i19;
        int i20;
        Long l;
        long jLongValue;
        Long l2;
        Long l3;
        GrblStatus status;
        if (continuation instanceof C21131) {
            c21131 = (C21131) continuation;
            if ((c21131.label & Integer.MIN_VALUE) != 0) {
                c21131.label -= Integer.MIN_VALUE;
            } else {
                c21131 = new C21131(continuation);
            }
        } else {
            c21131 = new C21131(continuation);
        }
        C21131 c21132 = c21131;
        Object obj7 = c21132.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i21 = c21132.label;
        if (i21 == 0) {
            ResultKt.throwOnFailure(obj7);
            reconcileBufferedCompletion$current$154(this, motionPlan, j);
            Long l4 = (Long) this.diagnosticSession.invoke();
            if (l4 != null) {
                long jLongValue2 = l4.longValue();
                synchronized (this.diagnosticLock) {
                    Long l5 = (Long) this.diagnosticSession.invoke();
                    if (l5 != null && l5.longValue() == jLongValue2) {
                        Long l6 = this.traceSession;
                        if (l6 != null && l6.longValue() == jLongValue2) {
                            obj = null;
                        } else {
                            this.traceSession = Boxing.boxLong(jLongValue2);
                            this.recentCommunication.clear();
                            this.lastMotionSent = "未发送";
                            obj = null;
                            this.tracedStatus = null;
                        }
                        c = '@';
                        if (this.recentCommunication.size() == 64) {
                            this.recentCommunication.removeFirst();
                        }
                        this.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("完成边界核验：完整程序已发出，尚缺" + i + " 条旧应答；只读核验，不重发运动")));
                        Unit unit = Unit.INSTANCE;
                    } else {
                        obj = null;
                        c = '@';
                    }
                }
            } else {
                obj = null;
                c = '@';
            }
            long jCoerceIn = RangesKt.coerceIn(j2, 500L, 2500L);
            Query query = Query.MODAL;
            GrblReadGateway$reconcileBufferedCompletion$replies$1 grblReadGateway$reconcileBufferedCompletion$replies$1 = new GrblReadGateway$reconcileBufferedCompletion$replies$1(this, motionPlan, j);
            c21132.L$0 = motionPlan;
            c21132.J$0 = j;
            c21132.I$0 = i;
            c21132.J$1 = j2;
            c21132.J$2 = jCoerceIn;
            c21132.label = 1;
            obj2 = coroutine_suspended;
            Object objExchange$default2 = exchange$default(this, query, jCoerceIn, null, grblReadGateway$reconcileBufferedCompletion$replies$1, false, null, "[GC:", null, motionPlan, c21132, 180, null);
            if (objExchange$default2 == obj2) {
                return obj2;
            }
            j3 = j;
            j4 = j2;
            j5 = jCoerceIn;
            motionPlan2 = motionPlan;
            obj7 = objExchange$default2;
            i2 = i;
        } else {
            if (i21 == 1) {
                j5 = c21132.J$2;
                j4 = c21132.J$1;
                i2 = c21132.I$0;
                j3 = c21132.J$0;
                motionPlan2 = (MotionPlan) c21132.L$0;
                ResultKt.throwOnFailure(obj7);
                obj2 = coroutine_suspended;
            } else if (i21 == 2) {
                int i22 = c21132.I$4;
                i20 = c21132.I$3;
                i18 = c21132.I$2;
                i17 = c21132.I$1;
                long j18 = c21132.J$2;
                j17 = c21132.J$1;
                i16 = c21132.I$0;
                j6 = c21132.J$0;
                motionCompletion = (MotionCompletion) c21132.L$2;
                List<String> list5 = (List) c21132.L$1;
                motionPlan3 = (MotionPlan) c21132.L$0;
                ResultKt.throwOnFailure(obj7);
                list = list5;
                j9 = j18;
                obj6 = coroutine_suspended;
                i19 = i22;
                obj3 = obj6;
                j11 = j17;
                i8 = i19;
                i7 = i17;
                motionCompletion2 = motionCompletion;
                list2 = list;
                i9 = i18;
                i6 = i16;
                j10 = j6;
                motionPlan4 = motionPlan3;
                i10 = i20;
                j12 = j9;
                reconcileBufferedCompletion$current$154(this, motionPlan4, j10);
                Query query2 = Query.STATUS;
                list3 = list2;
                GrblReadGateway$reconcileBufferedCompletion$6$status$1 grblReadGateway$reconcileBufferedCompletion$6$status$1 = new GrblReadGateway$reconcileBufferedCompletion$6$status$1(this, motionPlan4, j10);
                c21132.L$0 = motionPlan4;
                motionPlan5 = motionPlan4;
                c21132.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                c21132.L$2 = motionCompletion2;
                c21132.L$3 = this;
                c21132.J$0 = j10;
                c21132.I$0 = i6;
                c21132.J$1 = j11;
                c21132.J$2 = j12;
                c21132.I$1 = i7;
                c21132.I$2 = i9;
                c21132.I$3 = i10;
                c21132.I$4 = i8;
                c21132.label = 3;
                motionCompletion3 = motionCompletion2;
                i11 = i9;
                j13 = j11;
                i12 = i7;
                j14 = j10;
                Object obj8 = obj3;
                i13 = i10;
                i14 = i6;
                obj4 = obj8;
                objExchange$default = exchange$default(this, query2, j12, null, grblReadGateway$reconcileBufferedCompletion$6$status$1, false, null, null, null, null, c21132, 500, null);
                if (objExchange$default == obj4) {
                    return obj4;
                }
                list4 = list3;
                grblReadGateway = this;
                j8 = j12;
                i6 = i14;
                i15 = i13;
                motionCompletion4 = motionCompletion3;
                j15 = j13;
                j16 = j14;
                obj5 = objExchange$default;
                motionPlan6 = motionPlan5;
            } else {
                if (i21 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i23 = c21132.I$4;
                int i24 = c21132.I$3;
                int i25 = c21132.I$2;
                int i26 = c21132.I$1;
                long j19 = c21132.J$2;
                j15 = c21132.J$1;
                int i27 = c21132.I$0;
                j16 = c21132.J$0;
                grblReadGateway = (GrblReadGateway) c21132.L$3;
                MotionCompletion motionCompletion5 = (MotionCompletion) c21132.L$2;
                List<String> list6 = (List) c21132.L$1;
                motionPlan6 = (MotionPlan) c21132.L$0;
                ResultKt.throwOnFailure(obj7);
                i11 = i25;
                i12 = i26;
                i6 = i27;
                obj5 = obj7;
                i15 = i24;
                list4 = list6;
                obj4 = coroutine_suspended;
                motionCompletion4 = motionCompletion5;
                j8 = j19;
            }
            status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) obj5));
            Intrinsics.checkNotNull(status);
            reconcileBufferedCompletion$current$154(this, motionPlan6, j16);
            MotionPlan motionPlan7 = motionPlan6;
            if (Intrinsics.areEqual(status.getState(), "Idle") || !status.getFeedIsZeroOrAbsent()) {
                throw new IllegalStateException("完成核验时机器尚未停稳".toString());
            }
            boolean zObserve = motionCompletion4.observe(status);
            if (i15 == 1 && !zObserve) {
                throw new IllegalStateException("完成核验缺少完整终点坐标".toString());
            }
            long j20 = j16;
            i4 = i11 + 1;
            motionPlan3 = motionPlan7;
            obj3 = obj4;
            motionCompletion = motionCompletion4;
            j6 = j20;
            list = list4;
            j7 = j15;
            i5 = i12;
            if (i4 >= i5) {
                if (i4 > 0) {
                    c21132.L$0 = motionPlan3;
                    c21132.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    c21132.L$2 = motionCompletion;
                    c21132.L$3 = null;
                    c21132.J$0 = j6;
                    c21132.I$0 = i6;
                    c21132.J$1 = j7;
                    c21132.J$2 = j8;
                    c21132.I$1 = i5;
                    c21132.I$2 = i4;
                    c21132.I$3 = i4;
                    c21132.I$4 = 0;
                    c21132.label = 2;
                    j9 = j8;
                    obj6 = obj3;
                    if (DelayKt.delay(100L, c21132) == obj6) {
                        return obj6;
                    }
                    i17 = i5;
                    j17 = j7;
                    i20 = i4;
                    i19 = 0;
                    i16 = i6;
                    i18 = i20;
                    obj3 = obj6;
                    j11 = j17;
                    i8 = i19;
                    i7 = i17;
                    motionCompletion2 = motionCompletion;
                    list2 = list;
                    i9 = i18;
                    i6 = i16;
                    j10 = j6;
                    motionPlan4 = motionPlan3;
                    i10 = i20;
                } else {
                    j9 = j8;
                    i7 = i5;
                    motionCompletion2 = motionCompletion;
                    i8 = 0;
                    list2 = list;
                    j11 = j7;
                    i9 = i4;
                    j10 = j6;
                    motionPlan4 = motionPlan3;
                    i10 = i9;
                }
                j12 = j9;
                reconcileBufferedCompletion$current$154(this, motionPlan4, j10);
                Query query3 = Query.STATUS;
                list3 = list2;
                GrblReadGateway$reconcileBufferedCompletion$6$status$1 grblReadGateway$reconcileBufferedCompletion$6$status$2 = new GrblReadGateway$reconcileBufferedCompletion$6$status$1(this, motionPlan4, j10);
                c21132.L$0 = motionPlan4;
                motionPlan5 = motionPlan4;
                c21132.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                c21132.L$2 = motionCompletion2;
                c21132.L$3 = this;
                c21132.J$0 = j10;
                c21132.I$0 = i6;
                c21132.J$1 = j11;
                c21132.J$2 = j12;
                c21132.I$1 = i7;
                c21132.I$2 = i9;
                c21132.I$3 = i10;
                c21132.I$4 = i8;
                c21132.label = 3;
                motionCompletion3 = motionCompletion2;
                i11 = i9;
                j13 = j11;
                i12 = i7;
                j14 = j10;
                Object obj9 = obj3;
                i13 = i10;
                i14 = i6;
                obj4 = obj9;
                objExchange$default = exchange$default(this, query3, j12, null, grblReadGateway$reconcileBufferedCompletion$6$status$2, false, null, null, null, null, c21132, 500, null);
                if (objExchange$default == obj4) {
                    return obj4;
                }
                list4 = list3;
                grblReadGateway = this;
                j8 = j12;
                i6 = i14;
                i15 = i13;
                motionCompletion4 = motionCompletion3;
                j15 = j13;
                j16 = j14;
                obj5 = objExchange$default;
                motionPlan6 = motionPlan5;
                status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) obj5));
                Intrinsics.checkNotNull(status);
                reconcileBufferedCompletion$current$154(this, motionPlan6, j16);
                MotionPlan motionPlan8 = motionPlan6;
                if (Intrinsics.areEqual(status.getState(), "Idle")) {
                }
                throw new IllegalStateException("完成核验时机器尚未停稳".toString());
            }
            synchronized (this.writeLock) {
                reconcileBufferedCompletion$current$154(this, motionPlan3, j6);
                this.pendingMotionAcks = 0;
                Unit unit2 = Unit.INSTANCE;
            }
            l = (Long) this.diagnosticSession.invoke();
            if (l != null) {
                jLongValue = l.longValue();
                synchronized (this.diagnosticLock) {
                    l2 = (Long) this.diagnosticSession.invoke();
                    if (l2 != null && l2.longValue() == jLongValue) {
                        l3 = this.traceSession;
                        if (l3 != null || l3.longValue() != jLongValue) {
                            this.traceSession = Boxing.boxLong(jLongValue);
                            this.recentCommunication.clear();
                            this.lastMotionSent = "未发送";
                            this.tracedStatus = null;
                        }
                        if (this.recentCommunication.size() == 64) {
                            this.recentCommunication.removeFirst();
                        }
                        this.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) "完成边界核验：新模式标记、两次空闲和实际终点一致；未重发运动或急停复位"));
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        list = (List) obj7;
        reconcileBufferedCompletion$current$154(this, motionPlan2, j3);
        List<String> list7 = list;
        if ((list7 instanceof Collection) && list7.isEmpty()) {
            i3 = 0;
        } else {
            Iterator it = list7.iterator();
            i3 = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual((String) it.next(), "ok") && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i3 > i2) {
            throw new IllegalStateException("完成边界出现多余旧应答".toString());
        }
        if (!GrblMotionModal.INSTANCE.parse(list).setupCommands().isEmpty()) {
            throw new IllegalStateException("完成核验时坐标模式改变".toString());
        }
        motionCompletion = new MotionCompletion(motionPlan2, false, null, 6, null);
        obj3 = obj2;
        i4 = 0;
        j6 = j3;
        i5 = 2;
        long j21 = j5;
        i6 = i2;
        motionPlan3 = motionPlan2;
        j7 = j4;
        j8 = j21;
        if (i4 >= i5) {
            if (i4 > 0) {
                c21132.L$0 = motionPlan3;
                c21132.L$1 = SpillingKt.nullOutSpilledVariable(list);
                c21132.L$2 = motionCompletion;
                c21132.L$3 = null;
                c21132.J$0 = j6;
                c21132.I$0 = i6;
                c21132.J$1 = j7;
                c21132.J$2 = j8;
                c21132.I$1 = i5;
                c21132.I$2 = i4;
                c21132.I$3 = i4;
                c21132.I$4 = 0;
                c21132.label = 2;
                j9 = j8;
                obj6 = obj3;
                if (DelayKt.delay(100L, c21132) == obj6) {
                    return obj6;
                }
                i17 = i5;
                j17 = j7;
                i20 = i4;
                i19 = 0;
                i16 = i6;
                i18 = i20;
                obj3 = obj6;
                j11 = j17;
                i8 = i19;
                i7 = i17;
                motionCompletion2 = motionCompletion;
                list2 = list;
                i9 = i18;
                i6 = i16;
                j10 = j6;
                motionPlan4 = motionPlan3;
                i10 = i20;
            } else {
                j9 = j8;
                i7 = i5;
                motionCompletion2 = motionCompletion;
                i8 = 0;
                list2 = list;
                j11 = j7;
                i9 = i4;
                j10 = j6;
                motionPlan4 = motionPlan3;
                i10 = i9;
            }
            j12 = j9;
            reconcileBufferedCompletion$current$154(this, motionPlan4, j10);
            Query query4 = Query.STATUS;
            list3 = list2;
            GrblReadGateway$reconcileBufferedCompletion$6$status$1 grblReadGateway$reconcileBufferedCompletion$6$status$3 = new GrblReadGateway$reconcileBufferedCompletion$6$status$1(this, motionPlan4, j10);
            c21132.L$0 = motionPlan4;
            motionPlan5 = motionPlan4;
            c21132.L$1 = SpillingKt.nullOutSpilledVariable(list3);
            c21132.L$2 = motionCompletion2;
            c21132.L$3 = this;
            c21132.J$0 = j10;
            c21132.I$0 = i6;
            c21132.J$1 = j11;
            c21132.J$2 = j12;
            c21132.I$1 = i7;
            c21132.I$2 = i9;
            c21132.I$3 = i10;
            c21132.I$4 = i8;
            c21132.label = 3;
            motionCompletion3 = motionCompletion2;
            i11 = i9;
            j13 = j11;
            i12 = i7;
            j14 = j10;
            Object obj10 = obj3;
            i13 = i10;
            i14 = i6;
            obj4 = obj10;
            objExchange$default = exchange$default(this, query4, j12, null, grblReadGateway$reconcileBufferedCompletion$6$status$3, false, null, null, null, null, c21132, 500, null);
            if (objExchange$default == obj4) {
                return obj4;
            }
            list4 = list3;
            grblReadGateway = this;
            j8 = j12;
            i6 = i14;
            i15 = i13;
            motionCompletion4 = motionCompletion3;
            j15 = j13;
            j16 = j14;
            obj5 = objExchange$default;
            motionPlan6 = motionPlan5;
            status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) obj5));
            Intrinsics.checkNotNull(status);
            reconcileBufferedCompletion$current$154(this, motionPlan6, j16);
            MotionPlan motionPlan9 = motionPlan6;
            if (Intrinsics.areEqual(status.getState(), "Idle")) {
            }
            throw new IllegalStateException("完成核验时机器尚未停稳".toString());
        }
        synchronized (this.writeLock) {
            reconcileBufferedCompletion$current$154(this, motionPlan3, j6);
            this.pendingMotionAcks = 0;
            Unit unit4 = Unit.INSTANCE;
            l = (Long) this.diagnosticSession.invoke();
            if (l != null) {
                jLongValue = l.longValue();
                synchronized (this.diagnosticLock) {
                    l2 = (Long) this.diagnosticSession.invoke();
                    if (l2 != null) {
                        l3 = this.traceSession;
                        if (l3 != null) {
                        }
                        this.traceSession = Boxing.boxLong(jLongValue);
                        this.recentCommunication.clear();
                        this.lastMotionSent = "未发送";
                        this.tracedStatus = null;
                        if (this.recentCommunication.size() == 64) {
                            this.recentCommunication.removeFirst();
                        }
                        this.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) "完成边界核验：新模式标记、两次空闲和实际终点一致；未重发运动或急停复位"));
                        Unit unit5 = Unit.INSTANCE;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean reconcileBufferedCompletion$current$154(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        synchronized (grblReadGateway.writeLock) {
            grblReadGateway.checkAuthority();
            if (grblReadGateway.plan != motionPlan || !grblReadGateway.getRequiresCommandBoundaryStop() || grblReadGateway.controllerGeneration != j || grblReadGateway.motionWriteFailed || grblReadGateway.paused || grblReadGateway.holdRequested || motionPlan.getSafety().getMode().getLaser()) {
                throw new IllegalStateException("完成核验期间任务或主板状态改变".toString());
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object sendBuffered(long j, Integer num, boolean z, Function1<? super Integer, Unit> function1, Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function2, Continuation<? super Boolean> continuation) throws Throwable {
        C21151 c21151;
        Integer num2;
        long j2;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function3;
        Function1<? super Integer, Unit> function4;
        Mutex mutex;
        boolean z2;
        int i;
        Mutex mutex2;
        Object obj;
        if (continuation instanceof C21151) {
            c21151 = (C21151) continuation;
            if ((c21151.label & Integer.MIN_VALUE) != 0) {
                c21151.label -= Integer.MIN_VALUE;
            } else {
                c21151 = new C21151(continuation);
            }
        } else {
            c21151 = new C21151(continuation);
        }
        C21151 c21152 = c21151;
        Object objWithContext = c21152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c21152.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                Mutex mutex3 = this.gate;
                c21152.L$0 = num;
                c21152.L$1 = function1;
                c21152.L$2 = function2;
                c21152.L$3 = mutex3;
                c21152.J$0 = j;
                c21152.Z$0 = z;
                c21152.I$0 = 0;
                c21152.label = 1;
                if (mutex3.lock(null, c21152) != coroutine_suspended) {
                    num2 = num;
                    j2 = j;
                    function3 = function2;
                    function4 = function1;
                    mutex = mutex3;
                    z2 = z;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                int i3 = c21152.I$0;
                boolean z3 = c21152.Z$0;
                long j3 = c21152.J$0;
                Mutex mutex4 = (Mutex) c21152.L$3;
                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function5 = (Function2) c21152.L$2;
                Function1<? super Integer, Unit> function6 = (Function1) c21152.L$1;
                Integer num3 = (Integer) c21152.L$0;
                ResultKt.throwOnFailure(objWithContext);
                i = i3;
                z2 = z3;
                j2 = j3;
                function4 = function6;
                num2 = num3;
                mutex = mutex4;
                function3 = function5;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = c21152.I$1;
                int i5 = c21152.I$0;
                boolean z4 = c21152.Z$0;
                long j4 = c21152.J$0;
                mutex2 = (Mutex) c21152.L$3;
                try {
                    ResultKt.throwOnFailure(objWithContext);
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    mutex2.unlock(obj);
                    throw th;
                }
            }
            try {
                Boolean boolBoxBoolean = Boxing.boxBoolean(((Boolean) objWithContext).booleanValue());
                mutex2.unlock(null);
                return boolBoxBoolean;
            } catch (Throwable th2) {
                th = th2;
                obj = null;
                mutex2.unlock(obj);
                throw th;
            }
            CoroutineDispatcher io = Dispatchers.getIO();
            GrblReadGateway$sendBuffered$2$1 grblReadGateway$sendBuffered$2$1 = new GrblReadGateway$sendBuffered$2$1(this, j2, num2, function4, function3, z2, null);
            c21152.L$0 = SpillingKt.nullOutSpilledVariable(num2);
            c21152.L$1 = SpillingKt.nullOutSpilledVariable(function4);
            c21152.L$2 = SpillingKt.nullOutSpilledVariable(function3);
            c21152.L$3 = mutex;
            c21152.J$0 = j2;
            c21152.Z$0 = z2;
            c21152.I$0 = i;
            c21152.I$1 = 0;
            c21152.label = 2;
            objWithContext = BuildersKt.withContext(io, grblReadGateway$sendBuffered$2$1, c21152);
            if (objWithContext != coroutine_suspended) {
                mutex2 = mutex;
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(((Boolean) objWithContext).booleanValue());
                mutex2.unlock(null);
                return boolBoxBoolean2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            obj = null;
            mutex2.unlock(obj);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object sendBuffered$default(GrblReadGateway grblReadGateway, long j, Integer num, boolean z, Function1 function1, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            function2 = null;
        }
        return grblReadGateway.sendBuffered(j, num, z, function1, function2, continuation);
    }

    public static /* synthetic */ Object sendNext$default(GrblReadGateway grblReadGateway, int i, long j, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 8000;
        }
        return grblReadGateway.sendNext(i, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object sendNext(int i, long j, Continuation<? super Unit> continuation) throws Throwable {
        C21161 c21161;
        long j2;
        int i2;
        Mutex mutex;
        int i3;
        long j3;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof C21161) {
            c21161 = (C21161) continuation;
            if ((c21161.label & Integer.MIN_VALUE) != 0) {
                c21161.label -= Integer.MIN_VALUE;
            } else {
                c21161 = new C21161(continuation);
            }
        } else {
            c21161 = new C21161(continuation);
        }
        Object obj = c21161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c21161.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex3 = this.gate;
                c21161.L$0 = mutex3;
                c21161.I$0 = i;
                j2 = j;
                c21161.J$0 = j2;
                c21161.I$1 = 0;
                c21161.label = 1;
                if (mutex3.lock(null, c21161) != coroutine_suspended) {
                    i2 = i;
                    mutex = mutex3;
                    i3 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = c21161.I$2;
                int i6 = c21161.I$1;
                long j4 = c21161.J$0;
                int i7 = c21161.I$0;
                mutex2 = (Mutex) c21161.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i3 = c21161.I$1;
            j2 = c21161.J$0;
            int i8 = c21161.I$0;
            mutex = (Mutex) c21161.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i8;
            CoroutineDispatcher io = Dispatchers.getIO();
            GrblReadGateway$sendNext$2$1 grblReadGateway$sendNext$2$1 = new GrblReadGateway$sendNext$2$1(this, j3, i2, null);
            c21161.L$0 = mutex;
            c21161.I$0 = i2;
            c21161.J$0 = j3;
            c21161.I$1 = i3;
            c21161.I$2 = 0;
            c21161.label = 2;
            if (BuildersKt.withContext(io, grblReadGateway$sendNext$2$1, c21161) != coroutine_suspended) {
                mutex2 = mutex;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return unit2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
        j3 = j2;
    }

    public final void requestHold() {
        this.holdRequested = true;
    }

    public final void requestQueuedPause() {
        synchronized (this.writeLock) {
            if (!getSupportsQueuedPause()) {
                throw new IllegalStateException("Check failed.");
            }
            if (!this.queuedPause) {
                this.pauseSequence++;
                this.pauseRequestedAt = System.nanoTime();
            }
            this.holdRequested = true;
            this.queuedPause = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (serveQueuedPause$default(r10, 0, null, null, r5, 7, null) == r0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitQueuedResume(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.example.xie.workbench.machine.GrblReadGateway.C21041
            if (r0 == 0) goto L14
            r0 = r11
            com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1 r0 = (com.example.xie.workbench.machine.GrblReadGateway.C21041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1 r0 = new com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1
            r0.<init>(r11)
        L19:
            r5 = r0
            java.lang.Object r11 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 2
            r4 = 1
            r8 = 0
            if (r1 == 0) goto L4e
            if (r1 == r4) goto L43
            if (r1 != r3) goto L3b
            int r10 = r5.I$1
            int r10 = r5.I$0
            java.lang.Object r10 = r5.L$0
            kotlinx.coroutines.sync.Mutex r10 = (kotlinx.coroutines.sync.Mutex) r10
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L38
            goto L7b
        L38:
            r0 = move-exception
            r11 = r0
            goto L86
        L3b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L43:
            int r1 = r5.I$0
            java.lang.Object r4 = r5.L$0
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r4
            goto L61
        L4e:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.sync.Mutex r11 = r10.gate
            r5.L$0 = r11
            r5.I$0 = r2
            r5.label = r4
            java.lang.Object r1 = r11.lock(r8, r5)
            if (r1 != r0) goto L60
            goto L79
        L60:
            r1 = r2
        L61:
            boolean r4 = r10.queuedPause     // Catch: java.lang.Throwable -> L81
            if (r4 == 0) goto L7a
            r5.L$0 = r11     // Catch: java.lang.Throwable -> L81
            r5.I$0 = r1     // Catch: java.lang.Throwable -> L81
            r5.I$1 = r2     // Catch: java.lang.Throwable -> L81
            r5.label = r3     // Catch: java.lang.Throwable -> L81
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 7
            r7 = 0
            r1 = r10
            java.lang.Object r10 = serveQueuedPause$default(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L81
            if (r10 != r0) goto L7a
        L79:
            return r0
        L7a:
            r10 = r11
        L7b:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L38
            r10.unlock(r8)
            return r11
        L81:
            r0 = move-exception
            r10 = r0
            r9 = r11
            r11 = r10
            r10 = r9
        L86:
            r10.unlock(r8)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.awaitQueuedResume(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:110:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:113:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:120:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:122:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:123:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:146:0x058e A[Catch: all -> 0x05c0, TryCatch #0 {, blocks: (B:130:0x0544, B:133:0x0551, B:138:0x055b, B:143:0x056a, B:144:0x0582, B:146:0x058e, B:147:0x0595, B:141:0x0562), top: B:352:0x0544 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:157:0x05da  */
    /* JADX WARN: Code duplicated, block: B:161:0x0603  */
    /* JADX WARN: Code duplicated, block: B:165:0x060f A[Catch: all -> 0x06e4, TRY_LEAVE, TryCatch #3 {, blocks: (B:163:0x0608, B:165:0x060f, B:209:0x06d7, B:210:0x06e3), top: B:357:0x0608 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x061f A[LOOP:1: B:169:0x061f->B:171:0x0628, LOOP_START, PHI: r5
      0x061f: PHI (r5v36 int) = (r5v22 int), (r5v37 int) binds: [B:168:0x061d, B:171:0x0628] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:171:0x0628 A[LOOP:1: B:169:0x061f->B:171:0x0628, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:174:0x0637  */
    /* JADX WARN: Code duplicated, block: B:178:0x064c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x064d A[Catch: all -> 0x06cd, TRY_LEAVE, TryCatch #7 {all -> 0x06cd, blocks: (B:176:0x0640, B:179:0x064d, B:184:0x0658, B:189:0x0667, B:190:0x067f, B:192:0x068b, B:193:0x0692, B:187:0x065f), top: B:363:0x0640 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x065e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x065f A[Catch: all -> 0x06cd, TryCatch #7 {all -> 0x06cd, blocks: (B:176:0x0640, B:179:0x064d, B:184:0x0658, B:189:0x0667, B:190:0x067f, B:192:0x068b, B:193:0x0692, B:187:0x065f), top: B:363:0x0640 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x068b A[Catch: all -> 0x06cd, TryCatch #7 {all -> 0x06cd, blocks: (B:176:0x0640, B:179:0x064d, B:184:0x0658, B:189:0x0667, B:190:0x067f, B:192:0x068b, B:193:0x0692, B:187:0x065f), top: B:363:0x0640 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:198:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:208:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:209:0x06d7 A[Catch: all -> 0x06e4, TRY_ENTER, TryCatch #3 {, blocks: (B:163:0x0608, B:165:0x060f, B:209:0x06d7, B:210:0x06e3), top: B:357:0x0608 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:217:0x0731  */
    /* JADX WARN: Code duplicated, block: B:218:0x0734  */
    /* JADX WARN: Code duplicated, block: B:221:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:224:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:227:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:231:0x0842  */
    /* JADX WARN: Code duplicated, block: B:234:0x084f  */
    /* JADX WARN: Code duplicated, block: B:236:0x0854  */
    /* JADX WARN: Code duplicated, block: B:238:0x0864  */
    /* JADX WARN: Code duplicated, block: B:240:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:243:0x08da  */
    /* JADX WARN: Code duplicated, block: B:247:0x08ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:248:0x08f0 A[Catch: all -> 0x0982, TRY_LEAVE, TryCatch #1 {, blocks: (B:245:0x08e3, B:248:0x08f0, B:253:0x08fb, B:258:0x090a, B:259:0x0922, B:261:0x092e, B:262:0x0935, B:256:0x0902), top: B:354:0x08e3 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0901 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:256:0x0902 A[Catch: all -> 0x0982, TryCatch #1 {, blocks: (B:245:0x08e3, B:248:0x08f0, B:253:0x08fb, B:258:0x090a, B:259:0x0922, B:261:0x092e, B:262:0x0935, B:256:0x0902), top: B:354:0x08e3 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x092e A[Catch: all -> 0x0982, TryCatch #1 {, blocks: (B:245:0x08e3, B:248:0x08f0, B:253:0x08fb, B:258:0x090a, B:259:0x0922, B:261:0x092e, B:262:0x0935, B:256:0x0902), top: B:354:0x08e3 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0985  */
    /* JADX WARN: Code duplicated, block: B:272:0x099e  */
    /* JADX WARN: Code duplicated, block: B:275:0x0a0c  */
    /* JADX WARN: Code duplicated, block: B:278:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0b19  */
    /* JADX WARN: Code duplicated, block: B:304:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0b8e  */
    /* JADX WARN: Code duplicated, block: B:308:0x0ba0  */
    /* JADX WARN: Code duplicated, block: B:310:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:313:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:317:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0c59  */
    /* JADX WARN: Code duplicated, block: B:322:0x0c60  */
    /* JADX WARN: Code duplicated, block: B:328:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:336:0x0c91  */
    /* JADX WARN: Code duplicated, block: B:338:0x0c9d  */
    /* JADX WARN: Code duplicated, block: B:352:0x0544 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x08e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0608 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x0640 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0c68 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x062b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x04e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x04cd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v57, types: [java.lang.StringBuilder] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:297:0x0aef -> B:298:0x0aff). Please report as a decompilation issue!!! */
    public final Object serveQueuedPause(int i, Function1<? super Integer, Unit> function1, Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function2, Continuation<? super Boolean> continuation) throws Throwable {
        C21171 c21171;
        final MotionPlan motionPlan;
        C21171 c21172;
        List list;
        Object obj;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function3;
        MotionPlan motionPlan2;
        Function1<? super Integer, Unit> function4;
        int i2;
        long j;
        Ref.BooleanRef booleanRef;
        int i3;
        int i4;
        MotionPlan motionPlan3;
        int i5;
        long j2;
        Ref.BooleanRef booleanRef2;
        Object obj2;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function5;
        List list2;
        boolean z;
        double dDoubleValue;
        long j3;
        boolean z2;
        int i6;
        Ref.BooleanRef booleanRef3;
        double d;
        int i7;
        MotionPlan motionPlan4;
        long j4;
        List list3;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function6;
        double penUp;
        double d2;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function7;
        long j5;
        Function1<? super Integer, Unit> function8;
        int i8;
        Long l;
        long jLongValue;
        Object obj3;
        Object obj4;
        Long l2;
        Long l3;
        String str;
        List<String> list4;
        List<String> list5;
        Iterator it;
        int i9;
        int i10;
        boolean z3;
        Long l4;
        long jLongValue2;
        Long l5;
        Long l6;
        MotionPlan motionPlan5;
        List mutableList;
        Object objServeQueuedPause$stationary$196;
        MotionPlan motionPlan6;
        Ref.BooleanRef booleanRef4;
        long j6;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function9;
        Object obj5;
        int i11;
        GrblStatus grblStatus;
        MachineFrame machineFrameFromCompleteOrNull;
        Function1<? super GrblStatus, Unit> function10;
        Long l7;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function11;
        MachineFrame machineFrame;
        List list6;
        int i12;
        int i13;
        List list7;
        double d3;
        GrblStatus grblStatus2;
        MotionPlan motionPlan7;
        long j7;
        Ref.BooleanRef booleanRef5;
        long jLongValue3;
        Long l8;
        Long l9;
        List list8;
        Ref.BooleanRef booleanRef6;
        MotionPlan motionPlan8;
        Object objExchange$default;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function12;
        Object obj6;
        GrblReadGateway grblReadGateway;
        MachineFrame machineFrame2;
        List list9;
        int i14;
        int i15;
        long j8;
        double d4;
        GrblStatus status;
        MachineFrame machineFrame3;
        double d5;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function13;
        int i16;
        List list10;
        int i17;
        List list11;
        long j9;
        double d6;
        MotionPlan motionPlan9;
        Object obj7;
        Object objServeQueuedPause$stationary$196$default;
        Object obj8;
        List list12;
        int i18;
        Ref.BooleanRef booleanRef7;
        MachineFrame machineFrame4;
        double d7;
        long j10;
        int i19;
        List list13;
        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function14;
        int i20;
        List list14;
        int i21;
        List list15;
        MotionPlan motionPlan10;
        long j11;
        double d8;
        GrblStatus grblStatus3;
        List list16;
        String str2;
        String str3;
        ?? r2;
        Ref.BooleanRef booleanRef8;
        MachineFrame machineFrame5;
        boolean z4;
        List list17;
        Object obj9;
        GrblReadGateway grblReadGateway2;
        boolean z5;
        GrblStatus grblStatus4;
        long j12;
        MotionPlan motionPlan11;
        MotionPlan motionPlan12;
        Function1<? super GrblStatus, Unit> function15;
        final GrblReadGateway grblReadGateway3 = this;
        if (continuation instanceof C21171) {
            c21171 = (C21171) continuation;
            if ((c21171.label & Integer.MIN_VALUE) != 0) {
                c21171.label -= Integer.MIN_VALUE;
            } else {
                c21171 = grblReadGateway3.new C21171(continuation);
            }
        } else {
            c21171 = grblReadGateway3.new C21171(continuation);
        }
        C21171 c21173 = c21171;
        Object obj10 = c21173.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c21173.label) {
            case 0:
                ResultKt.throwOnFailure(obj10);
                synchronized (grblReadGateway3.writeLock) {
                    grblReadGateway3.checkAuthority();
                    if (!grblReadGateway3.getSupportsQueuedPause() || !grblReadGateway3.queuedPause) {
                        throw new IllegalStateException("Check failed.");
                    }
                    int i22 = grblReadGateway3.nextLine;
                    MotionPlan motionPlan13 = grblReadGateway3.plan;
                    Intrinsics.checkNotNull(motionPlan13);
                    if (i > motionPlan13.getLines().size() || i22 > i) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!(i == grblReadGateway3.nextLine ? grblReadGateway3.pendingMotionAcks == 0 : grblReadGateway3.getRequiresCommandBoundaryStop())) {
                        throw new IllegalStateException("Check failed.");
                    }
                    motionPlan = grblReadGateway3.plan;
                    Intrinsics.checkNotNull(motionPlan);
                }
                ?? r1 = i > grblReadGateway3.nextLine ? 1 : 0;
                Ref.BooleanRef booleanRef9 = new Ref.BooleanRef();
                booleanRef9.element = r1;
                grblReadGateway3.recordPauseDiagnostic("进入暂停队列", "已发=" + i + "/" + motionPlan.getLines().size() + "；已确认=" + grblReadGateway3.nextLine + "；未收应答=" + grblReadGateway3.pendingMotionAcks + "；需要模式标记=" + r1);
                final long j13 = grblReadGateway3.controllerGeneration;
                List mutableList2 = CollectionsKt.toMutableList((Collection) motionPlan.getFrame().getWork());
                for (int i23 = 0; i23 < i; i23++) {
                    if (i23 % 256 == 0) {
                        JobKt.ensureActive(c21173.getContext());
                    }
                    for (MatchResult matchResult : Regex.findAll$default(motionCoordinateWords, motionPlan.getLines().get(i23), 0, 2, null)) {
                        mutableList2.set(StringsKt.indexOf$default((CharSequence) "XYZ", matchResult.getGroupValues().get(1), 0, false, 6, (Object) null), Boxing.boxDouble(Double.parseDouble(matchResult.getGroupValues().get(2))));
                    }
                }
                synchronized (grblReadGateway3.writeLock) {
                    serveQueuedPause$current$172(grblReadGateway3, motionPlan, j13);
                    if (grblReadGateway3.getRequiresCommandBoundaryStop()) {
                        List mutableList3 = CollectionsKt.toMutableList((Collection) mutableList2);
                        mutableList3.set(2, Boxing.boxDouble(motionPlan.getSafety().getPenUp()));
                        List list18 = CollectionsKt.toList(mutableList3);
                        List list19 = list18;
                        List<Double> offset = motionPlan.getFrame().getOffset();
                        Iterator it2 = list19.iterator();
                        Iterator it3 = offset.iterator();
                        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list19, 10), CollectionsKt.collectionSizeOrDefault(offset, 10)));
                        while (it2.hasNext() && it3.hasNext()) {
                            arrayList.add(Boxing.boxDouble(((Number) it2.next()).doubleValue() + ((Number) it3.next()).doubleValue()));
                        }
                        ArrayList arrayList2 = arrayList;
                        if (!motionPlan.getSafety().contains(arrayList2)) {
                            throw new IllegalStateException("暂停抬笔超出任务范围".toString());
                        }
                        grblReadGateway3.plannedPauseEndpoint = new PlannedPauseEndpoint(motionPlan, j13, new MachineFrame(arrayList2, list18, motionPlan.getFrame().getOffset(), motionPlan.getFrame().getCoordinateReportInches()));
                    }
                    Unit unit = Unit.INSTANCE;
                }
                if (r1 != 0) {
                    Long l10 = (Long) grblReadGateway3.diagnosticSession.invoke();
                    if (l10 != null) {
                        long jLongValue4 = l10.longValue();
                        synchronized (grblReadGateway3.diagnosticLock) {
                            Long l11 = (Long) grblReadGateway3.diagnosticSession.invoke();
                            if (l11 != null && l11.longValue() == jLongValue4) {
                                Long l12 = grblReadGateway3.traceSession;
                                if (l12 == null || l12.longValue() != jLongValue4) {
                                    grblReadGateway3.traceSession = Boxing.boxLong(jLongValue4);
                                    grblReadGateway3.recentCommunication.clear();
                                    grblReadGateway3.lastMotionSent = "未发送";
                                    grblReadGateway3.tracedStatus = null;
                                }
                                if (grblReadGateway3.recentCommunication.size() == 64) {
                                    grblReadGateway3.recentCommunication.removeFirst();
                                }
                                grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停边界核验：尚缺" + grblReadGateway3.pendingMotionAcks + " 条旧应答，发送只读模式标记")));
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                    }
                    Query query = Query.MODAL;
                    Function0 function0 = new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(GrblReadGateway.serveQueuedPause$lambda$178(this.f$0, motionPlan, j13));
                        }
                    };
                    c21173.L$0 = function1;
                    c21173.L$1 = function2;
                    c21173.L$2 = motionPlan;
                    c21173.L$3 = booleanRef9;
                    c21173.L$4 = mutableList2;
                    c21173.I$0 = i;
                    c21173.I$1 = r1;
                    c21173.J$0 = j13;
                    c21173.label = 1;
                    ?? r22 = r1;
                    c21172 = c21173;
                    list = mutableList2;
                    Object objExchange$default2 = exchange$default(grblReadGateway3, query, 120000L, null, function0, false, null, "[GC:", motionPlan, null, c21172, 308, null);
                    obj = coroutine_suspended;
                    if (objExchange$default2 != obj) {
                        i4 = i;
                        motionPlan3 = motionPlan;
                        function4 = function1;
                        i5 = r22 == true ? 1 : 0;
                        j2 = j13;
                        booleanRef2 = booleanRef9;
                        obj2 = objExchange$default2;
                        function5 = function2;
                        list4 = (List) obj2;
                        serveQueuedPause$current$172(grblReadGateway3, motionPlan3, j2);
                        if (GrblMotionModal.INSTANCE.parse(list4).setupCommands().isEmpty()) {
                            throw new IllegalStateException("暂停期间坐标模式改变".toString());
                        }
                        list5 = list4;
                        if ((list5 instanceof Collection) || !list5.isEmpty()) {
                            it = list5.iterator();
                            i9 = 0;
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual((String) it.next(), "ok") && (i9 = i9 + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        } else {
                            i9 = 0;
                        }
                        i10 = grblReadGateway3.nextLine;
                        if (i9 <= i4 - i10) {
                            throw new IllegalStateException("暂停边界出现多余应答".toString());
                        }
                        if (i9 < i4 - i10) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        booleanRef2.element = z3;
                        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function16 = function5;
                        grblReadGateway3.recordPauseDiagnostic("模式标记已确认", "标记前收到旧应答=" + i9 + "/" + (i4 - grblReadGateway3.nextLine) + "；仍缺旧应答=" + booleanRef2.element);
                        if (!booleanRef2.element && (l4 = (Long) grblReadGateway3.diagnosticSession.invoke()) != null) {
                            jLongValue2 = l4.longValue();
                            synchronized (grblReadGateway3.diagnosticLock) {
                                l5 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                if (l5 != null && l5.longValue() == jLongValue2) {
                                    l6 = grblReadGateway3.traceSession;
                                    if (l6 != null || l6.longValue() != jLongValue2) {
                                        grblReadGateway3.traceSession = Boxing.boxLong(jLongValue2);
                                        grblReadGateway3.recentCommunication.clear();
                                        grblReadGateway3.lastMotionSent = "未发送";
                                        grblReadGateway3.tracedStatus = null;
                                    }
                                    if (grblReadGateway3.recentCommunication.size() == 64) {
                                        grblReadGateway3.recentCommunication.removeFirst();
                                    }
                                    grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) "暂停边界核验：旧应答已自然收齐，正常收笔连续排队"));
                                    Unit unit3 = Unit.INSTANCE;
                                }
                            }
                        }
                        j = j2;
                        i2 = i5;
                        booleanRef = booleanRef2;
                        motionPlan2 = motionPlan3;
                        function3 = function16;
                        i3 = i4;
                        list2 = list;
                        if (i2 != 0) {
                            int i24 = grblReadGateway3.nextLine;
                            synchronized (grblReadGateway3.writeLock) {
                                serveQueuedPause$current$172(grblReadGateway3, motionPlan2, j);
                                if (grblReadGateway3.motionWriteFailed) {
                                    throw new IllegalStateException("存在未完整发送的指令，不能恢复书写".toString());
                                }
                                grblReadGateway3.pendingMotionAcks = 0;
                                grblReadGateway3.nextLine = i3;
                                grblReadGateway3.lastMotionAck = i3 - 1;
                                Unit unit4 = Unit.INSTANCE;
                            }
                            i8 = i24 + 1;
                            if (i8 <= i3) {
                                while (true) {
                                    function4.invoke(Boxing.boxInt(i8));
                                    if (i8 != i3) {
                                        i8++;
                                    }
                                }
                            }
                            l = (Long) grblReadGateway3.diagnosticSession.invoke();
                            if (l != null) {
                                jLongValue = l.longValue();
                                obj3 = grblReadGateway3.diagnosticLock;
                                synchronized (obj3) {
                                    try {
                                        l2 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                        if (l2 == null && l2.longValue() == jLongValue) {
                                            l3 = grblReadGateway3.traceSession;
                                            if (l3 != null || l3.longValue() != jLongValue) {
                                                grblReadGateway3.traceSession = Boxing.boxLong(jLongValue);
                                                grblReadGateway3.recentCommunication.clear();
                                                grblReadGateway3.lastMotionSent = "未发送";
                                                grblReadGateway3.tracedStatus = null;
                                            }
                                            if (grblReadGateway3.recentCommunication.size() == 64) {
                                                grblReadGateway3.recentCommunication.removeFirst();
                                            }
                                            ArrayDeque arrayDeque = grblReadGateway3.recentCommunication;
                                            obj4 = obj3;
                                            try {
                                                long jNanoTime = System.nanoTime() / AnimationKt.MillisToNanos;
                                                z = true;
                                                if (booleanRef.element) {
                                                    str = "暂停边界核验：新模式标记及其应答已确认；仅排入正常收笔，随后核对真实停稳与终点；不重发旧运动";
                                                } else {
                                                    str = "暂停边界核验：新模式标记及全部旧应答已确认；不重发旧运动";
                                                }
                                                arrayDeque.addLast(jNanoTime + "ms " + ((Object) str));
                                                Unit unit5 = Unit.INSTANCE;
                                            } catch (Throwable th) {
                                                th = th;
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj4 = obj3;
                                    }
                                }
                                z = true;
                            } else {
                                z = true;
                            }
                        } else {
                            z = true;
                        }
                        dDoubleValue = ((Number) list2.get(2)).doubleValue();
                        String str4 = MotionPlan.INSTANCE.format(dDoubleValue);
                        String str5 = MotionPlan.INSTANCE.format(motionPlan2.getSafety().getPenUp());
                        j3 = j;
                        String str6 = MotionPlan.INSTANCE.format(motionPlan2.getSafety().getZFeed());
                        if (Math.abs(dDoubleValue - motionPlan2.getSafety().getPenUp()) > 0.001d) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        i6 = i2;
                        booleanRef3 = booleanRef;
                        grblReadGateway3.recordPauseDiagnostic("准备正常收笔", "原Z=" + str4 + "；目标Z=" + str5 + "；Z速度=" + str6 + "；需要抬笔=" + z2 + "；仍缺旧应答=" + booleanRef.element + "；收笔后核对终点=true；回程额外高度=" + MotionPlan.INSTANCE.format(motionPlan2.getSafety().getReturnLift()) + "（暂停不使用）");
                        if (Math.abs(dDoubleValue - motionPlan2.getSafety().getPenUp()) > 0.001d) {
                            penUp = motionPlan2.getSafety().getPenUp();
                            c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                            c21172.L$1 = function3;
                            c21172.L$2 = motionPlan2;
                            c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                            c21172.L$4 = list2;
                            c21172.I$0 = i3;
                            i7 = i6 == true ? 1 : 0;
                            c21172.I$1 = i7 == true ? 1 : 0;
                            c21172.J$0 = j3;
                            c21172.D$0 = dDoubleValue;
                            c21172.label = 2;
                            motionPlan4 = motionPlan2;
                            if (serveQueuedPause$movePen(motionPlan4, list2, grblReadGateway3, j3, penUp, c21172) != obj) {
                                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function17 = function3;
                                list3 = list2;
                                d2 = dDoubleValue;
                                function7 = function17;
                                j5 = j3;
                                function8 = function4;
                                j4 = j5;
                                function4 = function8;
                                double d9 = d2;
                                function6 = function7;
                                d = d9;
                                motionPlan5 = motionPlan4;
                                mutableList = CollectionsKt.toMutableList((Collection) list3);
                                mutableList.set(2, Boxing.boxDouble(motionPlan5.getSafety().getPenUp()));
                                c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                c21172.L$1 = function6;
                                c21172.L$2 = motionPlan5;
                                c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                                c21172.L$4 = list3;
                                c21172.L$5 = mutableList;
                                c21172.I$0 = i3;
                                c21172.I$1 = i7;
                                c21172.J$0 = j4;
                                c21172.D$0 = d;
                                c21172.label = 3;
                                grblReadGateway3 = this;
                                objServeQueuedPause$stationary$196 = serveQueuedPause$stationary$196(grblReadGateway3, function6, motionPlan5, j4, mutableList, true, c21172);
                                if (objServeQueuedPause$stationary$196 != obj) {
                                    motionPlan6 = motionPlan5;
                                    booleanRef4 = booleanRef3;
                                    j6 = j4;
                                    function9 = function6;
                                    obj5 = objServeQueuedPause$stationary$196;
                                    i11 = i7;
                                    grblStatus = (GrblStatus) obj5;
                                    if (grblStatus == null) {
                                        return Boxing.boxBoolean(z);
                                    }
                                    machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(grblStatus, motionPlan6.getFrame().getCoordinateReportInches());
                                    if (machineFrameFromCompleteOrNull != null) {
                                        throw new IllegalArgumentException("Required value was null.".toString());
                                    }
                                    grblReadGateway3.pausedPosition = new PausedPosition(motionPlan6, j6, machineFrameFromCompleteOrNull.getMachine(), System.nanoTime());
                                    Ref.BooleanRef booleanRef10 = booleanRef4;
                                    Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function18 = function9;
                                    grblReadGateway3.recordPauseDiagnostic("暂停已确认", "实际XYZ=" + CollectionsKt.joinToString$default(machineFrameFromCompleteOrNull.getWork(), ",", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj11) {
                                            return MotionPlan.INSTANCE.format(((Double) obj11).doubleValue());
                                        }
                                    }, 30, null) + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                    grblReadGateway3.paused = z;
                                    function10 = grblReadGateway3.onStatus;
                                    if (function10 != null) {
                                        function10.invoke(grblStatus);
                                        Unit unit6 = Unit.INSTANCE;
                                    }
                                    l7 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                    if (l7 != null) {
                                        jLongValue3 = l7.longValue();
                                        synchronized (grblReadGateway3.diagnosticLock) {
                                            l8 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                            if (l8 != null && l8.longValue() == jLongValue3) {
                                                l9 = grblReadGateway3.traceSession;
                                                if (l9 != null || l9.longValue() != jLongValue3) {
                                                    grblReadGateway3.traceSession = Boxing.boxLong(jLongValue3);
                                                    grblReadGateway3.recentCommunication.clear();
                                                    grblReadGateway3.lastMotionSent = "未发送";
                                                    grblReadGateway3.tracedStatus = null;
                                                }
                                                if (grblReadGateway3.recentCommunication.size() == 64) {
                                                    grblReadGateway3.recentCommunication.removeFirst();
                                                }
                                                grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护：已抬笔停稳，保留第" + (grblReadGateway3.nextLine + 1) + "行及原落笔高度")));
                                                Unit unit7 = Unit.INSTANCE;
                                            }
                                        }
                                    }
                                    function11 = function18;
                                    machineFrame = machineFrameFromCompleteOrNull;
                                    list6 = mutableList;
                                    i12 = i11;
                                    i13 = i3;
                                    list7 = list3;
                                    d3 = d;
                                    grblStatus2 = grblStatus;
                                    motionPlan7 = motionPlan6;
                                    j7 = j6;
                                    booleanRef5 = booleanRef10;
                                    if (!grblReadGateway3.queuedResume) {
                                        JobKt.ensureActive(c21172.getContext());
                                        serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                                        GrblStatus grblStatus5 = grblStatus2;
                                        Query query2 = Query.STATUS;
                                        c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                        c21172.L$1 = function11;
                                        c21172.L$2 = motionPlan7;
                                        c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                        c21172.L$4 = list7;
                                        c21172.L$5 = list6;
                                        c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus5);
                                        c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                        c21172.L$8 = grblReadGateway3;
                                        c21172.I$0 = i13;
                                        c21172.I$1 = i12;
                                        c21172.J$0 = j7;
                                        c21172.D$0 = d3;
                                        c21172.label = 4;
                                        function14 = function11;
                                        i20 = i12;
                                        list14 = list6;
                                        i21 = i13;
                                        list15 = list7;
                                        motionPlan10 = motionPlan7;
                                        j11 = j7;
                                        d8 = d3;
                                        obj6 = obj;
                                        objExchange$default = exchange$default(grblReadGateway3, query2, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                                        if (objExchange$default == obj6) {
                                            return obj6;
                                        }
                                        grblReadGateway = this;
                                        motionPlan8 = motionPlan10;
                                        booleanRef6 = booleanRef5;
                                        machineFrame2 = machineFrame;
                                        list8 = list14;
                                        function12 = function14;
                                        d4 = d8;
                                        j8 = j11;
                                        list9 = list15;
                                        i14 = i21;
                                        i15 = i20 == true ? 1 : 0;
                                        status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                                        Intrinsics.checkNotNull(status);
                                        MachineFrame machineFrame6 = machineFrame2;
                                        MachineFrame machineFrameFromCompleteOrNull2 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                                        if (Intrinsics.areEqual(status.getState(), "Idle") || !status.getFeedIsZeroOrAbsent()) {
                                            throw new IllegalStateException("暂停期间机器状态改变".toString());
                                        }
                                        if (machineFrameFromCompleteOrNull2 != null) {
                                            List<Pair> listZip = CollectionsKt.zip(machineFrameFromCompleteOrNull2.getWork(), list8);
                                            if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                                                for (Pair pair : listZip) {
                                                    if (Math.abs(((Number) pair.component1()).doubleValue() - ((Number) pair.component2()).doubleValue()) > 0.06d) {
                                                        throw new IllegalStateException("暂停期间笔位改变".toString());
                                                    }
                                                }
                                            }
                                        }
                                        c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                        c21172.L$1 = function12;
                                        c21172.L$2 = motionPlan8;
                                        c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef6);
                                        c21172.L$4 = list9;
                                        c21172.L$5 = list8;
                                        c21172.L$6 = SpillingKt.nullOutSpilledVariable(status);
                                        c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame6);
                                        c21172.L$8 = SpillingKt.nullOutSpilledVariable(machineFrameFromCompleteOrNull2);
                                        c21172.I$0 = i14;
                                        c21172.I$1 = i15;
                                        c21172.J$0 = j8;
                                        c21172.D$0 = d4;
                                        c21172.label = 5;
                                        if (DelayKt.delay(100L, c21172) == obj6) {
                                            return obj6;
                                        }
                                        machineFrame3 = machineFrame6;
                                        grblStatus2 = status;
                                        d5 = d4;
                                        i12 = i15;
                                        list7 = list9;
                                        function11 = function12;
                                        long j14 = j8;
                                        i13 = i14;
                                        list6 = list8;
                                        motionPlan7 = motionPlan8;
                                        j7 = j14;
                                        machineFrame = machineFrame3;
                                        obj = obj6;
                                        d3 = d5;
                                        grblReadGateway3 = this;
                                        booleanRef5 = booleanRef6;
                                        if (!grblReadGateway3.queuedResume) {
                                            JobKt.ensureActive(c21172.getContext());
                                            serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                                            GrblStatus grblStatus6 = grblStatus2;
                                            Query query3 = Query.STATUS;
                                            c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                            c21172.L$1 = function11;
                                            c21172.L$2 = motionPlan7;
                                            c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                            c21172.L$4 = list7;
                                            c21172.L$5 = list6;
                                            c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus6);
                                            c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                            c21172.L$8 = grblReadGateway3;
                                            c21172.I$0 = i13;
                                            c21172.I$1 = i12;
                                            c21172.J$0 = j7;
                                            c21172.D$0 = d3;
                                            c21172.label = 4;
                                            function14 = function11;
                                            i20 = i12;
                                            list14 = list6;
                                            i21 = i13;
                                            list15 = list7;
                                            motionPlan10 = motionPlan7;
                                            j11 = j7;
                                            d8 = d3;
                                            obj6 = obj;
                                            objExchange$default = exchange$default(grblReadGateway3, query3, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                                            if (objExchange$default == obj6) {
                                                return obj6;
                                            }
                                            grblReadGateway = this;
                                            motionPlan8 = motionPlan10;
                                            booleanRef6 = booleanRef5;
                                            machineFrame2 = machineFrame;
                                            list8 = list14;
                                            function12 = function14;
                                            d4 = d8;
                                            j8 = j11;
                                            list9 = list15;
                                            i14 = i21;
                                            i15 = i20 == true ? 1 : 0;
                                            status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                                            Intrinsics.checkNotNull(status);
                                            MachineFrame machineFrame7 = machineFrame2;
                                            MachineFrame machineFrameFromCompleteOrNull3 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                                            if (Intrinsics.areEqual(status.getState(), "Idle")) {
                                            }
                                            throw new IllegalStateException("暂停期间机器状态改变".toString());
                                        }
                                        function13 = function11;
                                        i16 = i12;
                                        list10 = list6;
                                        i17 = i13;
                                        list11 = list7;
                                        j9 = j7;
                                        d6 = d3;
                                        motionPlan9 = motionPlan7;
                                        obj7 = obj;
                                        c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                        c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                        c21172.L$2 = motionPlan9;
                                        c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                        c21172.L$4 = list11;
                                        c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                                        c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                                        c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                        c21172.L$8 = null;
                                        c21172.I$0 = i17;
                                        c21172.I$1 = i16 == true ? 1 : 0;
                                        c21172.J$0 = j9;
                                        c21172.D$0 = d6;
                                        c21172.label = 6;
                                        grblReadGateway3 = this;
                                        objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                                        if (objServeQueuedPause$stationary$196$default == obj7) {
                                            return obj7;
                                        }
                                        obj8 = objServeQueuedPause$stationary$196$default;
                                        list12 = list11;
                                        c21173 = c21172;
                                        i18 = i17;
                                        booleanRef7 = booleanRef5;
                                        machineFrame4 = machineFrame;
                                        d7 = d6;
                                        j10 = j9;
                                        i19 = i16 == true ? 1 : 0;
                                        list13 = list10;
                                        if (obj8 == null) {
                                            throw new IllegalArgumentException("Required value was null.".toString());
                                        }
                                        grblStatus3 = (GrblStatus) obj8;
                                        list16 = list12;
                                        str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                                        if (str2 != null) {
                                            str3 = str2;
                                            if (!new Regex(" [XY]").containsMatchIn(str3) && Math.abs(d7 - motionPlan9.getSafety().getPenUp()) > 0.001d) {
                                                r2 = 1;
                                            }
                                            booleanRef8 = booleanRef7;
                                            machineFrame5 = machineFrame4;
                                            z4 = true;
                                            list17 = list13;
                                            obj9 = obj7;
                                            grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                            if (r2 != 0) {
                                                c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                                c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                                c21173.L$2 = motionPlan9;
                                                c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                                c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                                c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                                c21173.L$6 = grblStatus3;
                                                c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                                c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                                c21173.I$0 = i18;
                                                c21173.I$1 = i19;
                                                c21173.J$0 = j10;
                                                c21173.D$0 = d7;
                                                c21173.I$2 = 0;
                                                c21173.I$3 = r2;
                                                c21173.label = 7;
                                                grblReadGateway2 = grblReadGateway3;
                                                grblStatus4 = grblStatus3;
                                                j12 = j10;
                                                motionPlan11 = motionPlan9;
                                                if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                                    return obj9;
                                                }
                                                motionPlan12 = motionPlan11;
                                                motionPlan9 = motionPlan12;
                                                z5 = z4;
                                                grblStatus3 = grblStatus4;
                                                j10 = j12;
                                            } else {
                                                grblReadGateway2 = grblReadGateway3;
                                                z5 = false;
                                            }
                                            synchronized (grblReadGateway2.writeLock) {
                                                serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                                grblReadGateway2.queuedPause = false;
                                                grblReadGateway2.queuedResume = false;
                                                grblReadGateway2.paused = false;
                                                grblReadGateway2.holdRequested = false;
                                                grblReadGateway2.pausedPosition = null;
                                                grblReadGateway2.plannedPauseEndpoint = null;
                                                Unit unit8 = Unit.INSTANCE;
                                            }
                                            if (!z5 && (function15 = grblReadGateway2.onStatus) != null) {
                                                function15.invoke(grblStatus3);
                                                Unit unit9 = Unit.INSTANCE;
                                            }
                                            return Boxing.boxBoolean(false);
                                        }
                                        str3 = str2;
                                        r2 = 0;
                                        booleanRef8 = booleanRef7;
                                        machineFrame5 = machineFrame4;
                                        z4 = true;
                                        list17 = list13;
                                        obj9 = obj7;
                                        grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                        if (r2 != 0) {
                                            c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                            c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                            c21173.L$2 = motionPlan9;
                                            c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                            c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                            c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                            c21173.L$6 = grblStatus3;
                                            c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                            c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                            c21173.I$0 = i18;
                                            c21173.I$1 = i19;
                                            c21173.J$0 = j10;
                                            c21173.D$0 = d7;
                                            c21173.I$2 = 0;
                                            c21173.I$3 = r2;
                                            c21173.label = 7;
                                            grblReadGateway2 = grblReadGateway3;
                                            grblStatus4 = grblStatus3;
                                            j12 = j10;
                                            motionPlan11 = motionPlan9;
                                            if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                                return obj9;
                                            }
                                            motionPlan12 = motionPlan11;
                                            motionPlan9 = motionPlan12;
                                            z5 = z4;
                                            grblStatus3 = grblStatus4;
                                            j10 = j12;
                                        } else {
                                            grblReadGateway2 = grblReadGateway3;
                                            z5 = false;
                                        }
                                        synchronized (grblReadGateway2.writeLock) {
                                            serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                            grblReadGateway2.queuedPause = false;
                                            grblReadGateway2.queuedResume = false;
                                            grblReadGateway2.paused = false;
                                            grblReadGateway2.holdRequested = false;
                                            grblReadGateway2.pausedPosition = null;
                                            grblReadGateway2.plannedPauseEndpoint = null;
                                            Unit unit10 = Unit.INSTANCE;
                                            if (!z5) {
                                                function15.invoke(grblStatus3);
                                                Unit unit11 = Unit.INSTANCE;
                                            }
                                            return Boxing.boxBoolean(false);
                                        }
                                    }
                                    function13 = function11;
                                    i16 = i12;
                                    list10 = list6;
                                    i17 = i13;
                                    list11 = list7;
                                    j9 = j7;
                                    d6 = d3;
                                    motionPlan9 = motionPlan7;
                                    obj7 = obj;
                                    c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                    c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                    c21172.L$2 = motionPlan9;
                                    c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                    c21172.L$4 = list11;
                                    c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                                    c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                                    c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                    c21172.L$8 = null;
                                    c21172.I$0 = i17;
                                    c21172.I$1 = i16 == true ? 1 : 0;
                                    c21172.J$0 = j9;
                                    c21172.D$0 = d6;
                                    c21172.label = 6;
                                    grblReadGateway3 = this;
                                    objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                                    if (objServeQueuedPause$stationary$196$default == obj7) {
                                        return obj7;
                                    }
                                    obj8 = objServeQueuedPause$stationary$196$default;
                                    list12 = list11;
                                    c21173 = c21172;
                                    i18 = i17;
                                    booleanRef7 = booleanRef5;
                                    machineFrame4 = machineFrame;
                                    d7 = d6;
                                    j10 = j9;
                                    i19 = i16 == true ? 1 : 0;
                                    list13 = list10;
                                    if (obj8 == null) {
                                        throw new IllegalArgumentException("Required value was null.".toString());
                                    }
                                    grblStatus3 = (GrblStatus) obj8;
                                    list16 = list12;
                                    str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                                    if (str2 != null) {
                                        str3 = str2;
                                        if (!new Regex(" [XY]").containsMatchIn(str3)) {
                                        }
                                        booleanRef8 = booleanRef7;
                                        machineFrame5 = machineFrame4;
                                        z4 = true;
                                        list17 = list13;
                                        obj9 = obj7;
                                        grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                        if (r2 != 0) {
                                            c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                            c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                            c21173.L$2 = motionPlan9;
                                            c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                            c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                            c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                            c21173.L$6 = grblStatus3;
                                            c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                            c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                            c21173.I$0 = i18;
                                            c21173.I$1 = i19;
                                            c21173.J$0 = j10;
                                            c21173.D$0 = d7;
                                            c21173.I$2 = 0;
                                            c21173.I$3 = r2;
                                            c21173.label = 7;
                                            grblReadGateway2 = grblReadGateway3;
                                            grblStatus4 = grblStatus3;
                                            j12 = j10;
                                            motionPlan11 = motionPlan9;
                                            if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                                return obj9;
                                            }
                                            motionPlan12 = motionPlan11;
                                            motionPlan9 = motionPlan12;
                                            z5 = z4;
                                            grblStatus3 = grblStatus4;
                                            j10 = j12;
                                        } else {
                                            grblReadGateway2 = grblReadGateway3;
                                            z5 = false;
                                        }
                                        synchronized (grblReadGateway2.writeLock) {
                                            serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                            grblReadGateway2.queuedPause = false;
                                            grblReadGateway2.queuedResume = false;
                                            grblReadGateway2.paused = false;
                                            grblReadGateway2.holdRequested = false;
                                            grblReadGateway2.pausedPosition = null;
                                            grblReadGateway2.plannedPauseEndpoint = null;
                                            Unit unit12 = Unit.INSTANCE;
                                            if (!z5) {
                                                function15.invoke(grblStatus3);
                                                Unit unit13 = Unit.INSTANCE;
                                            }
                                            return Boxing.boxBoolean(false);
                                        }
                                    }
                                    str3 = str2;
                                    r2 = 0;
                                    booleanRef8 = booleanRef7;
                                    machineFrame5 = machineFrame4;
                                    z4 = true;
                                    list17 = list13;
                                    obj9 = obj7;
                                    grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                    if (r2 != 0) {
                                        c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                        c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                        c21173.L$2 = motionPlan9;
                                        c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                        c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                        c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                        c21173.L$6 = grblStatus3;
                                        c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                        c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                        c21173.I$0 = i18;
                                        c21173.I$1 = i19;
                                        c21173.J$0 = j10;
                                        c21173.D$0 = d7;
                                        c21173.I$2 = 0;
                                        c21173.I$3 = r2;
                                        c21173.label = 7;
                                        grblReadGateway2 = grblReadGateway3;
                                        grblStatus4 = grblStatus3;
                                        j12 = j10;
                                        motionPlan11 = motionPlan9;
                                        if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                            return obj9;
                                        }
                                        motionPlan12 = motionPlan11;
                                        motionPlan9 = motionPlan12;
                                        z5 = z4;
                                        grblStatus3 = grblStatus4;
                                        j10 = j12;
                                    } else {
                                        grblReadGateway2 = grblReadGateway3;
                                        z5 = false;
                                    }
                                    synchronized (grblReadGateway2.writeLock) {
                                        serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                        grblReadGateway2.queuedPause = false;
                                        grblReadGateway2.queuedResume = false;
                                        grblReadGateway2.paused = false;
                                        grblReadGateway2.holdRequested = false;
                                        grblReadGateway2.pausedPosition = null;
                                        grblReadGateway2.plannedPauseEndpoint = null;
                                        Unit unit14 = Unit.INSTANCE;
                                        if (!z5) {
                                            function15.invoke(grblStatus3);
                                            Unit unit15 = Unit.INSTANCE;
                                        }
                                        return Boxing.boxBoolean(false);
                                    }
                                }
                            }
                        } else {
                            d = dDoubleValue;
                            i7 = i6 == true ? 1 : 0;
                            motionPlan4 = motionPlan2;
                            j4 = j3;
                            Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function19 = function3;
                            list3 = list2;
                            function6 = function19;
                            motionPlan5 = motionPlan4;
                            mutableList = CollectionsKt.toMutableList((Collection) list3);
                            mutableList.set(2, Boxing.boxDouble(motionPlan5.getSafety().getPenUp()));
                            c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                            c21172.L$1 = function6;
                            c21172.L$2 = motionPlan5;
                            c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                            c21172.L$4 = list3;
                            c21172.L$5 = mutableList;
                            c21172.I$0 = i3;
                            c21172.I$1 = i7;
                            c21172.J$0 = j4;
                            c21172.D$0 = d;
                            c21172.label = 3;
                            grblReadGateway3 = this;
                            objServeQueuedPause$stationary$196 = serveQueuedPause$stationary$196(grblReadGateway3, function6, motionPlan5, j4, mutableList, true, c21172);
                            if (objServeQueuedPause$stationary$196 != obj) {
                                motionPlan6 = motionPlan5;
                                booleanRef4 = booleanRef3;
                                j6 = j4;
                                function9 = function6;
                                obj5 = objServeQueuedPause$stationary$196;
                                i11 = i7;
                                grblStatus = (GrblStatus) obj5;
                                if (grblStatus == null) {
                                    return Boxing.boxBoolean(z);
                                }
                                machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(grblStatus, motionPlan6.getFrame().getCoordinateReportInches());
                                if (machineFrameFromCompleteOrNull != null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                grblReadGateway3.pausedPosition = new PausedPosition(motionPlan6, j6, machineFrameFromCompleteOrNull.getMachine(), System.nanoTime());
                                Ref.BooleanRef booleanRef11 = booleanRef4;
                                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function110 = function9;
                                grblReadGateway3.recordPauseDiagnostic("暂停已确认", "实际XYZ=" + CollectionsKt.joinToString$default(machineFrameFromCompleteOrNull.getWork(), ",", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj11) {
                                        return MotionPlan.INSTANCE.format(((Double) obj11).doubleValue());
                                    }
                                }, 30, null) + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                grblReadGateway3.paused = z;
                                function10 = grblReadGateway3.onStatus;
                                if (function10 != null) {
                                    function10.invoke(grblStatus);
                                    Unit unit16 = Unit.INSTANCE;
                                }
                                l7 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                if (l7 != null) {
                                    jLongValue3 = l7.longValue();
                                    synchronized (grblReadGateway3.diagnosticLock) {
                                        l8 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                        if (l8 != null) {
                                            l9 = grblReadGateway3.traceSession;
                                            if (l9 != null) {
                                            }
                                            grblReadGateway3.traceSession = Boxing.boxLong(jLongValue3);
                                            grblReadGateway3.recentCommunication.clear();
                                            grblReadGateway3.lastMotionSent = "未发送";
                                            grblReadGateway3.tracedStatus = null;
                                            if (grblReadGateway3.recentCommunication.size() == 64) {
                                                grblReadGateway3.recentCommunication.removeFirst();
                                            }
                                            grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护：已抬笔停稳，保留第" + (grblReadGateway3.nextLine + 1) + "行及原落笔高度")));
                                            Unit unit17 = Unit.INSTANCE;
                                        }
                                    }
                                }
                                function11 = function110;
                                machineFrame = machineFrameFromCompleteOrNull;
                                list6 = mutableList;
                                i12 = i11;
                                i13 = i3;
                                list7 = list3;
                                d3 = d;
                                grblStatus2 = grblStatus;
                                motionPlan7 = motionPlan6;
                                j7 = j6;
                                booleanRef5 = booleanRef11;
                                if (!grblReadGateway3.queuedResume) {
                                    JobKt.ensureActive(c21172.getContext());
                                    serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                                    GrblStatus grblStatus7 = grblStatus2;
                                    Query query4 = Query.STATUS;
                                    c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                    c21172.L$1 = function11;
                                    c21172.L$2 = motionPlan7;
                                    c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                    c21172.L$4 = list7;
                                    c21172.L$5 = list6;
                                    c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus7);
                                    c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                    c21172.L$8 = grblReadGateway3;
                                    c21172.I$0 = i13;
                                    c21172.I$1 = i12;
                                    c21172.J$0 = j7;
                                    c21172.D$0 = d3;
                                    c21172.label = 4;
                                    function14 = function11;
                                    i20 = i12;
                                    list14 = list6;
                                    i21 = i13;
                                    list15 = list7;
                                    motionPlan10 = motionPlan7;
                                    j11 = j7;
                                    d8 = d3;
                                    obj6 = obj;
                                    objExchange$default = exchange$default(grblReadGateway3, query4, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                                    if (objExchange$default == obj6) {
                                        return obj6;
                                    }
                                    grblReadGateway = this;
                                    motionPlan8 = motionPlan10;
                                    booleanRef6 = booleanRef5;
                                    machineFrame2 = machineFrame;
                                    list8 = list14;
                                    function12 = function14;
                                    d4 = d8;
                                    j8 = j11;
                                    list9 = list15;
                                    i14 = i21;
                                    i15 = i20 == true ? 1 : 0;
                                    status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                                    Intrinsics.checkNotNull(status);
                                    MachineFrame machineFrame8 = machineFrame2;
                                    MachineFrame machineFrameFromCompleteOrNull4 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                                    if (Intrinsics.areEqual(status.getState(), "Idle")) {
                                    }
                                    throw new IllegalStateException("暂停期间机器状态改变".toString());
                                }
                                function13 = function11;
                                i16 = i12;
                                list10 = list6;
                                i17 = i13;
                                list11 = list7;
                                j9 = j7;
                                d6 = d3;
                                motionPlan9 = motionPlan7;
                                obj7 = obj;
                                c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                c21172.L$2 = motionPlan9;
                                c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                c21172.L$4 = list11;
                                c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                                c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                                c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                c21172.L$8 = null;
                                c21172.I$0 = i17;
                                c21172.I$1 = i16 == true ? 1 : 0;
                                c21172.J$0 = j9;
                                c21172.D$0 = d6;
                                c21172.label = 6;
                                grblReadGateway3 = this;
                                objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                                if (objServeQueuedPause$stationary$196$default == obj7) {
                                    return obj7;
                                }
                                obj8 = objServeQueuedPause$stationary$196$default;
                                list12 = list11;
                                c21173 = c21172;
                                i18 = i17;
                                booleanRef7 = booleanRef5;
                                machineFrame4 = machineFrame;
                                d7 = d6;
                                j10 = j9;
                                i19 = i16 == true ? 1 : 0;
                                list13 = list10;
                                if (obj8 == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                grblStatus3 = (GrblStatus) obj8;
                                list16 = list12;
                                str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                                if (str2 != null) {
                                    str3 = str2;
                                    if (!new Regex(" [XY]").containsMatchIn(str3)) {
                                    }
                                    booleanRef8 = booleanRef7;
                                    machineFrame5 = machineFrame4;
                                    z4 = true;
                                    list17 = list13;
                                    obj9 = obj7;
                                    grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                    if (r2 != 0) {
                                        c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                        c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                        c21173.L$2 = motionPlan9;
                                        c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                        c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                        c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                        c21173.L$6 = grblStatus3;
                                        c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                        c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                        c21173.I$0 = i18;
                                        c21173.I$1 = i19;
                                        c21173.J$0 = j10;
                                        c21173.D$0 = d7;
                                        c21173.I$2 = 0;
                                        c21173.I$3 = r2;
                                        c21173.label = 7;
                                        grblReadGateway2 = grblReadGateway3;
                                        grblStatus4 = grblStatus3;
                                        j12 = j10;
                                        motionPlan11 = motionPlan9;
                                        if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                            return obj9;
                                        }
                                        motionPlan12 = motionPlan11;
                                        motionPlan9 = motionPlan12;
                                        z5 = z4;
                                        grblStatus3 = grblStatus4;
                                        j10 = j12;
                                    } else {
                                        grblReadGateway2 = grblReadGateway3;
                                        z5 = false;
                                    }
                                    synchronized (grblReadGateway2.writeLock) {
                                        serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                        grblReadGateway2.queuedPause = false;
                                        grblReadGateway2.queuedResume = false;
                                        grblReadGateway2.paused = false;
                                        grblReadGateway2.holdRequested = false;
                                        grblReadGateway2.pausedPosition = null;
                                        grblReadGateway2.plannedPauseEndpoint = null;
                                        Unit unit18 = Unit.INSTANCE;
                                        if (!z5) {
                                            function15.invoke(grblStatus3);
                                            Unit unit19 = Unit.INSTANCE;
                                        }
                                        return Boxing.boxBoolean(false);
                                    }
                                }
                                str3 = str2;
                                r2 = 0;
                                booleanRef8 = booleanRef7;
                                machineFrame5 = machineFrame4;
                                z4 = true;
                                list17 = list13;
                                obj9 = obj7;
                                grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                if (r2 != 0) {
                                    c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                    c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                    c21173.L$2 = motionPlan9;
                                    c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                    c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                    c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                    c21173.L$6 = grblStatus3;
                                    c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                    c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                    c21173.I$0 = i18;
                                    c21173.I$1 = i19;
                                    c21173.J$0 = j10;
                                    c21173.D$0 = d7;
                                    c21173.I$2 = 0;
                                    c21173.I$3 = r2;
                                    c21173.label = 7;
                                    grblReadGateway2 = grblReadGateway3;
                                    grblStatus4 = grblStatus3;
                                    j12 = j10;
                                    motionPlan11 = motionPlan9;
                                    if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                        return obj9;
                                    }
                                    motionPlan12 = motionPlan11;
                                    motionPlan9 = motionPlan12;
                                    z5 = z4;
                                    grblStatus3 = grblStatus4;
                                    j10 = j12;
                                } else {
                                    grblReadGateway2 = grblReadGateway3;
                                    z5 = false;
                                }
                                synchronized (grblReadGateway2.writeLock) {
                                    serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                    grblReadGateway2.queuedPause = false;
                                    grblReadGateway2.queuedResume = false;
                                    grblReadGateway2.paused = false;
                                    grblReadGateway2.holdRequested = false;
                                    grblReadGateway2.pausedPosition = null;
                                    grblReadGateway2.plannedPauseEndpoint = null;
                                    Unit unit110 = Unit.INSTANCE;
                                    if (!z5) {
                                        function15.invoke(grblStatus3);
                                        Unit unit111 = Unit.INSTANCE;
                                    }
                                    return Boxing.boxBoolean(false);
                                }
                            }
                        }
                    }
                } else {
                    c21172 = c21173;
                    list = mutableList2;
                    obj = coroutine_suspended;
                    function3 = function2;
                    motionPlan2 = motionPlan;
                    function4 = function1;
                    i2 = r1 == true ? 1 : 0;
                    j = j13;
                    booleanRef = booleanRef9;
                    i3 = i;
                    list2 = list;
                    if (i2 != 0) {
                        int i25 = grblReadGateway3.nextLine;
                        synchronized (grblReadGateway3.writeLock) {
                            serveQueuedPause$current$172(grblReadGateway3, motionPlan2, j);
                            if (grblReadGateway3.motionWriteFailed) {
                                throw new IllegalStateException("存在未完整发送的指令，不能恢复书写".toString());
                            }
                            grblReadGateway3.pendingMotionAcks = 0;
                            grblReadGateway3.nextLine = i3;
                            grblReadGateway3.lastMotionAck = i3 - 1;
                            Unit unit20 = Unit.INSTANCE;
                            i8 = i25 + 1;
                            if (i8 <= i3) {
                                while (true) {
                                    function4.invoke(Boxing.boxInt(i8));
                                    if (i8 != i3) {
                                        i8++;
                                    }
                                }
                            }
                            l = (Long) grblReadGateway3.diagnosticSession.invoke();
                            if (l != null) {
                                jLongValue = l.longValue();
                                obj3 = grblReadGateway3.diagnosticLock;
                                synchronized (obj3) {
                                    l2 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                    if (l2 == null) {
                                        l3 = grblReadGateway3.traceSession;
                                        if (l3 != null) {
                                        }
                                        grblReadGateway3.traceSession = Boxing.boxLong(jLongValue);
                                        grblReadGateway3.recentCommunication.clear();
                                        grblReadGateway3.lastMotionSent = "未发送";
                                        grblReadGateway3.tracedStatus = null;
                                        if (grblReadGateway3.recentCommunication.size() == 64) {
                                            grblReadGateway3.recentCommunication.removeFirst();
                                        }
                                        ArrayDeque arrayDeque2 = grblReadGateway3.recentCommunication;
                                        obj4 = obj3;
                                        long jNanoTime2 = System.nanoTime() / AnimationKt.MillisToNanos;
                                        z = true;
                                        if (booleanRef.element) {
                                            str = "暂停边界核验：新模式标记及其应答已确认；仅排入正常收笔，随后核对真实停稳与终点；不重发旧运动";
                                        } else {
                                            str = "暂停边界核验：新模式标记及全部旧应答已确认；不重发旧运动";
                                        }
                                        arrayDeque2.addLast(jNanoTime2 + "ms " + ((Object) str));
                                        Unit unit21 = Unit.INSTANCE;
                                    }
                                    z = true;
                                }
                            } else {
                                z = true;
                            }
                        }
                    } else {
                        z = true;
                    }
                    dDoubleValue = ((Number) list2.get(2)).doubleValue();
                    String str7 = MotionPlan.INSTANCE.format(dDoubleValue);
                    String str8 = MotionPlan.INSTANCE.format(motionPlan2.getSafety().getPenUp());
                    j3 = j;
                    String str9 = MotionPlan.INSTANCE.format(motionPlan2.getSafety().getZFeed());
                    if (Math.abs(dDoubleValue - motionPlan2.getSafety().getPenUp()) > 0.001d) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    i6 = i2;
                    booleanRef3 = booleanRef;
                    grblReadGateway3.recordPauseDiagnostic("准备正常收笔", "原Z=" + str7 + "；目标Z=" + str8 + "；Z速度=" + str9 + "；需要抬笔=" + z2 + "；仍缺旧应答=" + booleanRef.element + "；收笔后核对终点=true；回程额外高度=" + MotionPlan.INSTANCE.format(motionPlan2.getSafety().getReturnLift()) + "（暂停不使用）");
                    if (Math.abs(dDoubleValue - motionPlan2.getSafety().getPenUp()) > 0.001d) {
                        penUp = motionPlan2.getSafety().getPenUp();
                        c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21172.L$1 = function3;
                        c21172.L$2 = motionPlan2;
                        c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                        c21172.L$4 = list2;
                        c21172.I$0 = i3;
                        i7 = i6 == true ? 1 : 0;
                        c21172.I$1 = i7 == true ? 1 : 0;
                        c21172.J$0 = j3;
                        c21172.D$0 = dDoubleValue;
                        c21172.label = 2;
                        motionPlan4 = motionPlan2;
                        if (serveQueuedPause$movePen(motionPlan4, list2, grblReadGateway3, j3, penUp, c21172) != obj) {
                            Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function111 = function3;
                            list3 = list2;
                            d2 = dDoubleValue;
                            function7 = function111;
                            j5 = j3;
                            function8 = function4;
                            j4 = j5;
                            function4 = function8;
                            double d10 = d2;
                            function6 = function7;
                            d = d10;
                            motionPlan5 = motionPlan4;
                            mutableList = CollectionsKt.toMutableList((Collection) list3);
                            mutableList.set(2, Boxing.boxDouble(motionPlan5.getSafety().getPenUp()));
                            c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                            c21172.L$1 = function6;
                            c21172.L$2 = motionPlan5;
                            c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                            c21172.L$4 = list3;
                            c21172.L$5 = mutableList;
                            c21172.I$0 = i3;
                            c21172.I$1 = i7;
                            c21172.J$0 = j4;
                            c21172.D$0 = d;
                            c21172.label = 3;
                            grblReadGateway3 = this;
                            objServeQueuedPause$stationary$196 = serveQueuedPause$stationary$196(grblReadGateway3, function6, motionPlan5, j4, mutableList, true, c21172);
                            if (objServeQueuedPause$stationary$196 != obj) {
                                motionPlan6 = motionPlan5;
                                booleanRef4 = booleanRef3;
                                j6 = j4;
                                function9 = function6;
                                obj5 = objServeQueuedPause$stationary$196;
                                i11 = i7;
                                grblStatus = (GrblStatus) obj5;
                                if (grblStatus == null) {
                                    return Boxing.boxBoolean(z);
                                }
                                machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(grblStatus, motionPlan6.getFrame().getCoordinateReportInches());
                                if (machineFrameFromCompleteOrNull != null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                grblReadGateway3.pausedPosition = new PausedPosition(motionPlan6, j6, machineFrameFromCompleteOrNull.getMachine(), System.nanoTime());
                                Ref.BooleanRef booleanRef12 = booleanRef4;
                                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function112 = function9;
                                grblReadGateway3.recordPauseDiagnostic("暂停已确认", "实际XYZ=" + CollectionsKt.joinToString$default(machineFrameFromCompleteOrNull.getWork(), ",", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj11) {
                                        return MotionPlan.INSTANCE.format(((Double) obj11).doubleValue());
                                    }
                                }, 30, null) + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                grblReadGateway3.paused = z;
                                function10 = grblReadGateway3.onStatus;
                                if (function10 != null) {
                                    function10.invoke(grblStatus);
                                    Unit unit112 = Unit.INSTANCE;
                                }
                                l7 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                if (l7 != null) {
                                    jLongValue3 = l7.longValue();
                                    synchronized (grblReadGateway3.diagnosticLock) {
                                        l8 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                        if (l8 != null) {
                                            l9 = grblReadGateway3.traceSession;
                                            if (l9 != null) {
                                            }
                                            grblReadGateway3.traceSession = Boxing.boxLong(jLongValue3);
                                            grblReadGateway3.recentCommunication.clear();
                                            grblReadGateway3.lastMotionSent = "未发送";
                                            grblReadGateway3.tracedStatus = null;
                                            if (grblReadGateway3.recentCommunication.size() == 64) {
                                                grblReadGateway3.recentCommunication.removeFirst();
                                            }
                                            grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护：已抬笔停稳，保留第" + (grblReadGateway3.nextLine + 1) + "行及原落笔高度")));
                                            Unit unit113 = Unit.INSTANCE;
                                        }
                                    }
                                }
                                function11 = function112;
                                machineFrame = machineFrameFromCompleteOrNull;
                                list6 = mutableList;
                                i12 = i11;
                                i13 = i3;
                                list7 = list3;
                                d3 = d;
                                grblStatus2 = grblStatus;
                                motionPlan7 = motionPlan6;
                                j7 = j6;
                                booleanRef5 = booleanRef12;
                                if (!grblReadGateway3.queuedResume) {
                                    JobKt.ensureActive(c21172.getContext());
                                    serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                                    GrblStatus grblStatus8 = grblStatus2;
                                    Query query5 = Query.STATUS;
                                    c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                    c21172.L$1 = function11;
                                    c21172.L$2 = motionPlan7;
                                    c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                    c21172.L$4 = list7;
                                    c21172.L$5 = list6;
                                    c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus8);
                                    c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                    c21172.L$8 = grblReadGateway3;
                                    c21172.I$0 = i13;
                                    c21172.I$1 = i12;
                                    c21172.J$0 = j7;
                                    c21172.D$0 = d3;
                                    c21172.label = 4;
                                    function14 = function11;
                                    i20 = i12;
                                    list14 = list6;
                                    i21 = i13;
                                    list15 = list7;
                                    motionPlan10 = motionPlan7;
                                    j11 = j7;
                                    d8 = d3;
                                    obj6 = obj;
                                    objExchange$default = exchange$default(grblReadGateway3, query5, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                                    if (objExchange$default == obj6) {
                                        return obj6;
                                    }
                                    grblReadGateway = this;
                                    motionPlan8 = motionPlan10;
                                    booleanRef6 = booleanRef5;
                                    machineFrame2 = machineFrame;
                                    list8 = list14;
                                    function12 = function14;
                                    d4 = d8;
                                    j8 = j11;
                                    list9 = list15;
                                    i14 = i21;
                                    i15 = i20 == true ? 1 : 0;
                                    status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                                    Intrinsics.checkNotNull(status);
                                    MachineFrame machineFrame9 = machineFrame2;
                                    MachineFrame machineFrameFromCompleteOrNull5 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                                    if (Intrinsics.areEqual(status.getState(), "Idle")) {
                                    }
                                    throw new IllegalStateException("暂停期间机器状态改变".toString());
                                }
                                function13 = function11;
                                i16 = i12;
                                list10 = list6;
                                i17 = i13;
                                list11 = list7;
                                j9 = j7;
                                d6 = d3;
                                motionPlan9 = motionPlan7;
                                obj7 = obj;
                                c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                c21172.L$2 = motionPlan9;
                                c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                c21172.L$4 = list11;
                                c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                                c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                                c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                c21172.L$8 = null;
                                c21172.I$0 = i17;
                                c21172.I$1 = i16 == true ? 1 : 0;
                                c21172.J$0 = j9;
                                c21172.D$0 = d6;
                                c21172.label = 6;
                                grblReadGateway3 = this;
                                objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                                if (objServeQueuedPause$stationary$196$default == obj7) {
                                    return obj7;
                                }
                                obj8 = objServeQueuedPause$stationary$196$default;
                                list12 = list11;
                                c21173 = c21172;
                                i18 = i17;
                                booleanRef7 = booleanRef5;
                                machineFrame4 = machineFrame;
                                d7 = d6;
                                j10 = j9;
                                i19 = i16 == true ? 1 : 0;
                                list13 = list10;
                                if (obj8 == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                grblStatus3 = (GrblStatus) obj8;
                                list16 = list12;
                                str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                                if (str2 != null) {
                                    str3 = str2;
                                    if (!new Regex(" [XY]").containsMatchIn(str3)) {
                                    }
                                    booleanRef8 = booleanRef7;
                                    machineFrame5 = machineFrame4;
                                    z4 = true;
                                    list17 = list13;
                                    obj9 = obj7;
                                    grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                    if (r2 != 0) {
                                        c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                        c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                        c21173.L$2 = motionPlan9;
                                        c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                        c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                        c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                        c21173.L$6 = grblStatus3;
                                        c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                        c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                        c21173.I$0 = i18;
                                        c21173.I$1 = i19;
                                        c21173.J$0 = j10;
                                        c21173.D$0 = d7;
                                        c21173.I$2 = 0;
                                        c21173.I$3 = r2;
                                        c21173.label = 7;
                                        grblReadGateway2 = grblReadGateway3;
                                        grblStatus4 = grblStatus3;
                                        j12 = j10;
                                        motionPlan11 = motionPlan9;
                                        if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                            return obj9;
                                        }
                                        motionPlan12 = motionPlan11;
                                        motionPlan9 = motionPlan12;
                                        z5 = z4;
                                        grblStatus3 = grblStatus4;
                                        j10 = j12;
                                    } else {
                                        grblReadGateway2 = grblReadGateway3;
                                        z5 = false;
                                    }
                                    synchronized (grblReadGateway2.writeLock) {
                                        serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                        grblReadGateway2.queuedPause = false;
                                        grblReadGateway2.queuedResume = false;
                                        grblReadGateway2.paused = false;
                                        grblReadGateway2.holdRequested = false;
                                        grblReadGateway2.pausedPosition = null;
                                        grblReadGateway2.plannedPauseEndpoint = null;
                                        Unit unit114 = Unit.INSTANCE;
                                        if (!z5) {
                                            function15.invoke(grblStatus3);
                                            Unit unit115 = Unit.INSTANCE;
                                        }
                                        return Boxing.boxBoolean(false);
                                    }
                                }
                                str3 = str2;
                                r2 = 0;
                                booleanRef8 = booleanRef7;
                                machineFrame5 = machineFrame4;
                                z4 = true;
                                list17 = list13;
                                obj9 = obj7;
                                grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                if (r2 != 0) {
                                    c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                    c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                    c21173.L$2 = motionPlan9;
                                    c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                    c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                    c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                    c21173.L$6 = grblStatus3;
                                    c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                    c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                    c21173.I$0 = i18;
                                    c21173.I$1 = i19;
                                    c21173.J$0 = j10;
                                    c21173.D$0 = d7;
                                    c21173.I$2 = 0;
                                    c21173.I$3 = r2;
                                    c21173.label = 7;
                                    grblReadGateway2 = grblReadGateway3;
                                    grblStatus4 = grblStatus3;
                                    j12 = j10;
                                    motionPlan11 = motionPlan9;
                                    if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                        return obj9;
                                    }
                                    motionPlan12 = motionPlan11;
                                    motionPlan9 = motionPlan12;
                                    z5 = z4;
                                    grblStatus3 = grblStatus4;
                                    j10 = j12;
                                } else {
                                    grblReadGateway2 = grblReadGateway3;
                                    z5 = false;
                                }
                                synchronized (grblReadGateway2.writeLock) {
                                    serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                    grblReadGateway2.queuedPause = false;
                                    grblReadGateway2.queuedResume = false;
                                    grblReadGateway2.paused = false;
                                    grblReadGateway2.holdRequested = false;
                                    grblReadGateway2.pausedPosition = null;
                                    grblReadGateway2.plannedPauseEndpoint = null;
                                    Unit unit116 = Unit.INSTANCE;
                                    if (!z5) {
                                        function15.invoke(grblStatus3);
                                        Unit unit117 = Unit.INSTANCE;
                                    }
                                    return Boxing.boxBoolean(false);
                                }
                            }
                        }
                    } else {
                        d = dDoubleValue;
                        i7 = i6 == true ? 1 : 0;
                        motionPlan4 = motionPlan2;
                        j4 = j3;
                        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function113 = function3;
                        list3 = list2;
                        function6 = function113;
                        motionPlan5 = motionPlan4;
                        mutableList = CollectionsKt.toMutableList((Collection) list3);
                        mutableList.set(2, Boxing.boxDouble(motionPlan5.getSafety().getPenUp()));
                        c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21172.L$1 = function6;
                        c21172.L$2 = motionPlan5;
                        c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                        c21172.L$4 = list3;
                        c21172.L$5 = mutableList;
                        c21172.I$0 = i3;
                        c21172.I$1 = i7;
                        c21172.J$0 = j4;
                        c21172.D$0 = d;
                        c21172.label = 3;
                        grblReadGateway3 = this;
                        objServeQueuedPause$stationary$196 = serveQueuedPause$stationary$196(grblReadGateway3, function6, motionPlan5, j4, mutableList, true, c21172);
                        if (objServeQueuedPause$stationary$196 != obj) {
                            motionPlan6 = motionPlan5;
                            booleanRef4 = booleanRef3;
                            j6 = j4;
                            function9 = function6;
                            obj5 = objServeQueuedPause$stationary$196;
                            i11 = i7;
                            grblStatus = (GrblStatus) obj5;
                            if (grblStatus == null) {
                                return Boxing.boxBoolean(z);
                            }
                            machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(grblStatus, motionPlan6.getFrame().getCoordinateReportInches());
                            if (machineFrameFromCompleteOrNull != null) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            grblReadGateway3.pausedPosition = new PausedPosition(motionPlan6, j6, machineFrameFromCompleteOrNull.getMachine(), System.nanoTime());
                            Ref.BooleanRef booleanRef13 = booleanRef4;
                            Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function114 = function9;
                            grblReadGateway3.recordPauseDiagnostic("暂停已确认", "实际XYZ=" + CollectionsKt.joinToString$default(machineFrameFromCompleteOrNull.getWork(), ",", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj11) {
                                    return MotionPlan.INSTANCE.format(((Double) obj11).doubleValue());
                                }
                            }, 30, null) + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                            grblReadGateway3.paused = z;
                            function10 = grblReadGateway3.onStatus;
                            if (function10 != null) {
                                function10.invoke(grblStatus);
                                Unit unit118 = Unit.INSTANCE;
                            }
                            l7 = (Long) grblReadGateway3.diagnosticSession.invoke();
                            if (l7 != null) {
                                jLongValue3 = l7.longValue();
                                synchronized (grblReadGateway3.diagnosticLock) {
                                    l8 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                    if (l8 != null) {
                                        l9 = grblReadGateway3.traceSession;
                                        if (l9 != null) {
                                        }
                                        grblReadGateway3.traceSession = Boxing.boxLong(jLongValue3);
                                        grblReadGateway3.recentCommunication.clear();
                                        grblReadGateway3.lastMotionSent = "未发送";
                                        grblReadGateway3.tracedStatus = null;
                                        if (grblReadGateway3.recentCommunication.size() == 64) {
                                            grblReadGateway3.recentCommunication.removeFirst();
                                        }
                                        grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护：已抬笔停稳，保留第" + (grblReadGateway3.nextLine + 1) + "行及原落笔高度")));
                                        Unit unit119 = Unit.INSTANCE;
                                    }
                                }
                            }
                            function11 = function114;
                            machineFrame = machineFrameFromCompleteOrNull;
                            list6 = mutableList;
                            i12 = i11;
                            i13 = i3;
                            list7 = list3;
                            d3 = d;
                            grblStatus2 = grblStatus;
                            motionPlan7 = motionPlan6;
                            j7 = j6;
                            booleanRef5 = booleanRef13;
                            if (!grblReadGateway3.queuedResume) {
                                JobKt.ensureActive(c21172.getContext());
                                serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                                GrblStatus grblStatus9 = grblStatus2;
                                Query query6 = Query.STATUS;
                                c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                c21172.L$1 = function11;
                                c21172.L$2 = motionPlan7;
                                c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                c21172.L$4 = list7;
                                c21172.L$5 = list6;
                                c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus9);
                                c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                c21172.L$8 = grblReadGateway3;
                                c21172.I$0 = i13;
                                c21172.I$1 = i12;
                                c21172.J$0 = j7;
                                c21172.D$0 = d3;
                                c21172.label = 4;
                                function14 = function11;
                                i20 = i12;
                                list14 = list6;
                                i21 = i13;
                                list15 = list7;
                                motionPlan10 = motionPlan7;
                                j11 = j7;
                                d8 = d3;
                                obj6 = obj;
                                objExchange$default = exchange$default(grblReadGateway3, query6, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                                if (objExchange$default == obj6) {
                                    return obj6;
                                }
                                grblReadGateway = this;
                                motionPlan8 = motionPlan10;
                                booleanRef6 = booleanRef5;
                                machineFrame2 = machineFrame;
                                list8 = list14;
                                function12 = function14;
                                d4 = d8;
                                j8 = j11;
                                list9 = list15;
                                i14 = i21;
                                i15 = i20 == true ? 1 : 0;
                                status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                                Intrinsics.checkNotNull(status);
                                MachineFrame machineFrame10 = machineFrame2;
                                MachineFrame machineFrameFromCompleteOrNull6 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                                if (Intrinsics.areEqual(status.getState(), "Idle")) {
                                }
                                throw new IllegalStateException("暂停期间机器状态改变".toString());
                            }
                            function13 = function11;
                            i16 = i12;
                            list10 = list6;
                            i17 = i13;
                            list11 = list7;
                            j9 = j7;
                            d6 = d3;
                            motionPlan9 = motionPlan7;
                            obj7 = obj;
                            c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                            c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                            c21172.L$2 = motionPlan9;
                            c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                            c21172.L$4 = list11;
                            c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                            c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                            c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                            c21172.L$8 = null;
                            c21172.I$0 = i17;
                            c21172.I$1 = i16 == true ? 1 : 0;
                            c21172.J$0 = j9;
                            c21172.D$0 = d6;
                            c21172.label = 6;
                            grblReadGateway3 = this;
                            objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                            if (objServeQueuedPause$stationary$196$default == obj7) {
                                return obj7;
                            }
                            obj8 = objServeQueuedPause$stationary$196$default;
                            list12 = list11;
                            c21173 = c21172;
                            i18 = i17;
                            booleanRef7 = booleanRef5;
                            machineFrame4 = machineFrame;
                            d7 = d6;
                            j10 = j9;
                            i19 = i16 == true ? 1 : 0;
                            list13 = list10;
                            if (obj8 == null) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            grblStatus3 = (GrblStatus) obj8;
                            list16 = list12;
                            str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                            if (str2 != null) {
                                str3 = str2;
                                if (!new Regex(" [XY]").containsMatchIn(str3)) {
                                }
                                booleanRef8 = booleanRef7;
                                machineFrame5 = machineFrame4;
                                z4 = true;
                                list17 = list13;
                                obj9 = obj7;
                                grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                if (r2 != 0) {
                                    c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                    c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                    c21173.L$2 = motionPlan9;
                                    c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                    c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                    c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                    c21173.L$6 = grblStatus3;
                                    c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                    c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                    c21173.I$0 = i18;
                                    c21173.I$1 = i19;
                                    c21173.J$0 = j10;
                                    c21173.D$0 = d7;
                                    c21173.I$2 = 0;
                                    c21173.I$3 = r2;
                                    c21173.label = 7;
                                    grblReadGateway2 = grblReadGateway3;
                                    grblStatus4 = grblStatus3;
                                    j12 = j10;
                                    motionPlan11 = motionPlan9;
                                    if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                        return obj9;
                                    }
                                    motionPlan12 = motionPlan11;
                                    motionPlan9 = motionPlan12;
                                    z5 = z4;
                                    grblStatus3 = grblStatus4;
                                    j10 = j12;
                                } else {
                                    grblReadGateway2 = grblReadGateway3;
                                    z5 = false;
                                }
                                synchronized (grblReadGateway2.writeLock) {
                                    serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                    grblReadGateway2.queuedPause = false;
                                    grblReadGateway2.queuedResume = false;
                                    grblReadGateway2.paused = false;
                                    grblReadGateway2.holdRequested = false;
                                    grblReadGateway2.pausedPosition = null;
                                    grblReadGateway2.plannedPauseEndpoint = null;
                                    Unit unit1110 = Unit.INSTANCE;
                                    if (!z5) {
                                        function15.invoke(grblStatus3);
                                        Unit unit1111 = Unit.INSTANCE;
                                    }
                                    return Boxing.boxBoolean(false);
                                }
                            }
                            str3 = str2;
                            r2 = 0;
                            booleanRef8 = booleanRef7;
                            machineFrame5 = machineFrame4;
                            z4 = true;
                            list17 = list13;
                            obj9 = obj7;
                            grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                            if (r2 != 0) {
                                c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                c21173.L$2 = motionPlan9;
                                c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                c21173.L$6 = grblStatus3;
                                c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                c21173.I$0 = i18;
                                c21173.I$1 = i19;
                                c21173.J$0 = j10;
                                c21173.D$0 = d7;
                                c21173.I$2 = 0;
                                c21173.I$3 = r2;
                                c21173.label = 7;
                                grblReadGateway2 = grblReadGateway3;
                                grblStatus4 = grblStatus3;
                                j12 = j10;
                                motionPlan11 = motionPlan9;
                                if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                    return obj9;
                                }
                                motionPlan12 = motionPlan11;
                                motionPlan9 = motionPlan12;
                                z5 = z4;
                                grblStatus3 = grblStatus4;
                                j10 = j12;
                            } else {
                                grblReadGateway2 = grblReadGateway3;
                                z5 = false;
                            }
                            synchronized (grblReadGateway2.writeLock) {
                                serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                grblReadGateway2.queuedPause = false;
                                grblReadGateway2.queuedResume = false;
                                grblReadGateway2.paused = false;
                                grblReadGateway2.holdRequested = false;
                                grblReadGateway2.pausedPosition = null;
                                grblReadGateway2.plannedPauseEndpoint = null;
                                Unit unit1112 = Unit.INSTANCE;
                                if (!z5) {
                                    function15.invoke(grblStatus3);
                                    Unit unit1113 = Unit.INSTANCE;
                                }
                                return Boxing.boxBoolean(false);
                            }
                        }
                    }
                }
                return obj;
            case 1:
                obj2 = obj10;
                long j15 = c21173.J$0;
                i5 = c21173.I$1;
                i4 = c21173.I$0;
                List list20 = (List) c21173.L$4;
                booleanRef2 = (Ref.BooleanRef) c21173.L$3;
                motionPlan3 = (MotionPlan) c21173.L$2;
                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function20 = (Function2) c21173.L$1;
                function4 = (Function1) c21173.L$0;
                ResultKt.throwOnFailure(obj2);
                j2 = j15;
                list = list20;
                function5 = function20;
                obj = coroutine_suspended;
                c21172 = c21173;
                list4 = (List) obj2;
                serveQueuedPause$current$172(grblReadGateway3, motionPlan3, j2);
                if (GrblMotionModal.INSTANCE.parse(list4).setupCommands().isEmpty()) {
                    throw new IllegalStateException("暂停期间坐标模式改变".toString());
                }
                list5 = list4;
                if (list5 instanceof Collection) {
                    it = list5.iterator();
                    i9 = 0;
                    while (it.hasNext()) {
                        if (!Intrinsics.areEqual((String) it.next(), "ok")) {
                        }
                    }
                } else {
                    it = list5.iterator();
                    i9 = 0;
                    while (it.hasNext()) {
                        if (!Intrinsics.areEqual((String) it.next(), "ok")) {
                        }
                    }
                }
                i10 = grblReadGateway3.nextLine;
                if (i9 <= i4 - i10) {
                    throw new IllegalStateException("暂停边界出现多余应答".toString());
                }
                if (i9 < i4 - i10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                booleanRef2.element = z3;
                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function115 = function5;
                grblReadGateway3.recordPauseDiagnostic("模式标记已确认", "标记前收到旧应答=" + i9 + "/" + (i4 - grblReadGateway3.nextLine) + "；仍缺旧应答=" + booleanRef2.element);
                if (!booleanRef2.element) {
                    jLongValue2 = l4.longValue();
                    synchronized (grblReadGateway3.diagnosticLock) {
                        l5 = (Long) grblReadGateway3.diagnosticSession.invoke();
                        if (l5 != null) {
                            l6 = grblReadGateway3.traceSession;
                            if (l6 != null) {
                                break;
                            }
                            grblReadGateway3.traceSession = Boxing.boxLong(jLongValue2);
                            grblReadGateway3.recentCommunication.clear();
                            grblReadGateway3.lastMotionSent = "未发送";
                            grblReadGateway3.tracedStatus = null;
                            if (grblReadGateway3.recentCommunication.size() == 64) {
                                grblReadGateway3.recentCommunication.removeFirst();
                            }
                            grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) "暂停边界核验：旧应答已自然收齐，正常收笔连续排队"));
                            Unit unit22 = Unit.INSTANCE;
                        }
                    }
                }
                j = j2;
                i2 = i5;
                booleanRef = booleanRef2;
                motionPlan2 = motionPlan3;
                function3 = function115;
                i3 = i4;
                list2 = list;
                if (i2 != 0) {
                    int i26 = grblReadGateway3.nextLine;
                    synchronized (grblReadGateway3.writeLock) {
                        serveQueuedPause$current$172(grblReadGateway3, motionPlan2, j);
                        if (grblReadGateway3.motionWriteFailed) {
                            throw new IllegalStateException("存在未完整发送的指令，不能恢复书写".toString());
                        }
                        grblReadGateway3.pendingMotionAcks = 0;
                        grblReadGateway3.nextLine = i3;
                        grblReadGateway3.lastMotionAck = i3 - 1;
                        Unit unit23 = Unit.INSTANCE;
                        i8 = i26 + 1;
                        if (i8 <= i3) {
                            while (true) {
                                function4.invoke(Boxing.boxInt(i8));
                                if (i8 != i3) {
                                    i8++;
                                }
                            }
                        }
                        l = (Long) grblReadGateway3.diagnosticSession.invoke();
                        if (l != null) {
                            jLongValue = l.longValue();
                            obj3 = grblReadGateway3.diagnosticLock;
                            synchronized (obj3) {
                                l2 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                if (l2 == null) {
                                    l3 = grblReadGateway3.traceSession;
                                    if (l3 != null) {
                                        break;
                                    }
                                    grblReadGateway3.traceSession = Boxing.boxLong(jLongValue);
                                    grblReadGateway3.recentCommunication.clear();
                                    grblReadGateway3.lastMotionSent = "未发送";
                                    grblReadGateway3.tracedStatus = null;
                                    if (grblReadGateway3.recentCommunication.size() == 64) {
                                        grblReadGateway3.recentCommunication.removeFirst();
                                    }
                                    ArrayDeque arrayDeque3 = grblReadGateway3.recentCommunication;
                                    obj4 = obj3;
                                    long jNanoTime3 = System.nanoTime() / AnimationKt.MillisToNanos;
                                    z = true;
                                    if (booleanRef.element) {
                                        str = "暂停边界核验：新模式标记及其应答已确认；仅排入正常收笔，随后核对真实停稳与终点；不重发旧运动";
                                    } else {
                                        str = "暂停边界核验：新模式标记及全部旧应答已确认；不重发旧运动";
                                    }
                                    arrayDeque3.addLast(jNanoTime3 + "ms " + ((Object) str));
                                    Unit unit24 = Unit.INSTANCE;
                                }
                                z = true;
                            }
                        } else {
                            z = true;
                        }
                    }
                } else {
                    z = true;
                }
                dDoubleValue = ((Number) list2.get(2)).doubleValue();
                String str10 = MotionPlan.INSTANCE.format(dDoubleValue);
                String str11 = MotionPlan.INSTANCE.format(motionPlan2.getSafety().getPenUp());
                j3 = j;
                String str12 = MotionPlan.INSTANCE.format(motionPlan2.getSafety().getZFeed());
                if (Math.abs(dDoubleValue - motionPlan2.getSafety().getPenUp()) > 0.001d) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                i6 = i2;
                booleanRef3 = booleanRef;
                grblReadGateway3.recordPauseDiagnostic("准备正常收笔", "原Z=" + str10 + "；目标Z=" + str11 + "；Z速度=" + str12 + "；需要抬笔=" + z2 + "；仍缺旧应答=" + booleanRef.element + "；收笔后核对终点=true；回程额外高度=" + MotionPlan.INSTANCE.format(motionPlan2.getSafety().getReturnLift()) + "（暂停不使用）");
                if (Math.abs(dDoubleValue - motionPlan2.getSafety().getPenUp()) > 0.001d) {
                    penUp = motionPlan2.getSafety().getPenUp();
                    c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                    c21172.L$1 = function3;
                    c21172.L$2 = motionPlan2;
                    c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                    c21172.L$4 = list2;
                    c21172.I$0 = i3;
                    i7 = i6 == true ? 1 : 0;
                    c21172.I$1 = i7 == true ? 1 : 0;
                    c21172.J$0 = j3;
                    c21172.D$0 = dDoubleValue;
                    c21172.label = 2;
                    motionPlan4 = motionPlan2;
                    if (serveQueuedPause$movePen(motionPlan4, list2, grblReadGateway3, j3, penUp, c21172) != obj) {
                        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function116 = function3;
                        list3 = list2;
                        d2 = dDoubleValue;
                        function7 = function116;
                        j5 = j3;
                        function8 = function4;
                        j4 = j5;
                        function4 = function8;
                        double d11 = d2;
                        function6 = function7;
                        d = d11;
                        motionPlan5 = motionPlan4;
                        mutableList = CollectionsKt.toMutableList((Collection) list3);
                        mutableList.set(2, Boxing.boxDouble(motionPlan5.getSafety().getPenUp()));
                        c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21172.L$1 = function6;
                        c21172.L$2 = motionPlan5;
                        c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                        c21172.L$4 = list3;
                        c21172.L$5 = mutableList;
                        c21172.I$0 = i3;
                        c21172.I$1 = i7;
                        c21172.J$0 = j4;
                        c21172.D$0 = d;
                        c21172.label = 3;
                        grblReadGateway3 = this;
                        objServeQueuedPause$stationary$196 = serveQueuedPause$stationary$196(grblReadGateway3, function6, motionPlan5, j4, mutableList, true, c21172);
                        if (objServeQueuedPause$stationary$196 != obj) {
                            motionPlan6 = motionPlan5;
                            booleanRef4 = booleanRef3;
                            j6 = j4;
                            function9 = function6;
                            obj5 = objServeQueuedPause$stationary$196;
                            i11 = i7;
                            grblStatus = (GrblStatus) obj5;
                            if (grblStatus == null) {
                                return Boxing.boxBoolean(z);
                            }
                            machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(grblStatus, motionPlan6.getFrame().getCoordinateReportInches());
                            if (machineFrameFromCompleteOrNull != null) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            grblReadGateway3.pausedPosition = new PausedPosition(motionPlan6, j6, machineFrameFromCompleteOrNull.getMachine(), System.nanoTime());
                            Ref.BooleanRef booleanRef14 = booleanRef4;
                            Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function117 = function9;
                            grblReadGateway3.recordPauseDiagnostic("暂停已确认", "实际XYZ=" + CollectionsKt.joinToString$default(machineFrameFromCompleteOrNull.getWork(), ",", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj11) {
                                    return MotionPlan.INSTANCE.format(((Double) obj11).doubleValue());
                                }
                            }, 30, null) + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                            grblReadGateway3.paused = z;
                            function10 = grblReadGateway3.onStatus;
                            if (function10 != null) {
                                function10.invoke(grblStatus);
                                Unit unit1114 = Unit.INSTANCE;
                            }
                            l7 = (Long) grblReadGateway3.diagnosticSession.invoke();
                            if (l7 != null) {
                                jLongValue3 = l7.longValue();
                                synchronized (grblReadGateway3.diagnosticLock) {
                                    l8 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                    if (l8 != null) {
                                        l9 = grblReadGateway3.traceSession;
                                        if (l9 != null) {
                                            break;
                                        }
                                        grblReadGateway3.traceSession = Boxing.boxLong(jLongValue3);
                                        grblReadGateway3.recentCommunication.clear();
                                        grblReadGateway3.lastMotionSent = "未发送";
                                        grblReadGateway3.tracedStatus = null;
                                        if (grblReadGateway3.recentCommunication.size() == 64) {
                                            grblReadGateway3.recentCommunication.removeFirst();
                                        }
                                        grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护：已抬笔停稳，保留第" + (grblReadGateway3.nextLine + 1) + "行及原落笔高度")));
                                        Unit unit1115 = Unit.INSTANCE;
                                    }
                                }
                            }
                            function11 = function117;
                            machineFrame = machineFrameFromCompleteOrNull;
                            list6 = mutableList;
                            i12 = i11;
                            i13 = i3;
                            list7 = list3;
                            d3 = d;
                            grblStatus2 = grblStatus;
                            motionPlan7 = motionPlan6;
                            j7 = j6;
                            booleanRef5 = booleanRef14;
                            if (!grblReadGateway3.queuedResume) {
                                JobKt.ensureActive(c21172.getContext());
                                serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                                GrblStatus grblStatus10 = grblStatus2;
                                Query query7 = Query.STATUS;
                                c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                c21172.L$1 = function11;
                                c21172.L$2 = motionPlan7;
                                c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                                c21172.L$4 = list7;
                                c21172.L$5 = list6;
                                c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus10);
                                c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                                c21172.L$8 = grblReadGateway3;
                                c21172.I$0 = i13;
                                c21172.I$1 = i12;
                                c21172.J$0 = j7;
                                c21172.D$0 = d3;
                                c21172.label = 4;
                                function14 = function11;
                                i20 = i12;
                                list14 = list6;
                                i21 = i13;
                                list15 = list7;
                                motionPlan10 = motionPlan7;
                                j11 = j7;
                                d8 = d3;
                                obj6 = obj;
                                objExchange$default = exchange$default(grblReadGateway3, query7, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                                if (objExchange$default == obj6) {
                                    return obj6;
                                }
                                grblReadGateway = this;
                                motionPlan8 = motionPlan10;
                                booleanRef6 = booleanRef5;
                                machineFrame2 = machineFrame;
                                list8 = list14;
                                function12 = function14;
                                d4 = d8;
                                j8 = j11;
                                list9 = list15;
                                i14 = i21;
                                i15 = i20 == true ? 1 : 0;
                                status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                                Intrinsics.checkNotNull(status);
                                MachineFrame machineFrame11 = machineFrame2;
                                MachineFrame machineFrameFromCompleteOrNull7 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                                if (Intrinsics.areEqual(status.getState(), "Idle")) {
                                    break;
                                }
                                throw new IllegalStateException("暂停期间机器状态改变".toString());
                            }
                            function13 = function11;
                            i16 = i12;
                            list10 = list6;
                            i17 = i13;
                            list11 = list7;
                            j9 = j7;
                            d6 = d3;
                            motionPlan9 = motionPlan7;
                            obj7 = obj;
                            c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                            c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                            c21172.L$2 = motionPlan9;
                            c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                            c21172.L$4 = list11;
                            c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                            c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                            c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                            c21172.L$8 = null;
                            c21172.I$0 = i17;
                            c21172.I$1 = i16 == true ? 1 : 0;
                            c21172.J$0 = j9;
                            c21172.D$0 = d6;
                            c21172.label = 6;
                            grblReadGateway3 = this;
                            objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                            if (objServeQueuedPause$stationary$196$default == obj7) {
                                return obj7;
                            }
                            obj8 = objServeQueuedPause$stationary$196$default;
                            list12 = list11;
                            c21173 = c21172;
                            i18 = i17;
                            booleanRef7 = booleanRef5;
                            machineFrame4 = machineFrame;
                            d7 = d6;
                            j10 = j9;
                            i19 = i16 == true ? 1 : 0;
                            list13 = list10;
                            if (obj8 == null) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            grblStatus3 = (GrblStatus) obj8;
                            list16 = list12;
                            str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                            if (str2 != null) {
                                str3 = str2;
                                if (!new Regex(" [XY]").containsMatchIn(str3)) {
                                    break;
                                }
                                booleanRef8 = booleanRef7;
                                machineFrame5 = machineFrame4;
                                z4 = true;
                                list17 = list13;
                                obj9 = obj7;
                                grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                                if (r2 != 0) {
                                    c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                    c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                    c21173.L$2 = motionPlan9;
                                    c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                    c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                    c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                    c21173.L$6 = grblStatus3;
                                    c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                    c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                    c21173.I$0 = i18;
                                    c21173.I$1 = i19;
                                    c21173.J$0 = j10;
                                    c21173.D$0 = d7;
                                    c21173.I$2 = 0;
                                    c21173.I$3 = r2;
                                    c21173.label = 7;
                                    grblReadGateway2 = grblReadGateway3;
                                    grblStatus4 = grblStatus3;
                                    j12 = j10;
                                    motionPlan11 = motionPlan9;
                                    if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                        return obj9;
                                    }
                                    motionPlan12 = motionPlan11;
                                    motionPlan9 = motionPlan12;
                                    z5 = z4;
                                    grblStatus3 = grblStatus4;
                                    j10 = j12;
                                } else {
                                    grblReadGateway2 = grblReadGateway3;
                                    z5 = false;
                                }
                                synchronized (grblReadGateway2.writeLock) {
                                    serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                    grblReadGateway2.queuedPause = false;
                                    grblReadGateway2.queuedResume = false;
                                    grblReadGateway2.paused = false;
                                    grblReadGateway2.holdRequested = false;
                                    grblReadGateway2.pausedPosition = null;
                                    grblReadGateway2.plannedPauseEndpoint = null;
                                    Unit unit1116 = Unit.INSTANCE;
                                    if (!z5) {
                                        function15.invoke(grblStatus3);
                                        Unit unit1117 = Unit.INSTANCE;
                                    }
                                    return Boxing.boxBoolean(false);
                                }
                            }
                            str3 = str2;
                            r2 = 0;
                            booleanRef8 = booleanRef7;
                            machineFrame5 = machineFrame4;
                            z4 = true;
                            list17 = list13;
                            obj9 = obj7;
                            grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                            if (r2 != 0) {
                                c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                c21173.L$2 = motionPlan9;
                                c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                c21173.L$6 = grblStatus3;
                                c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                c21173.I$0 = i18;
                                c21173.I$1 = i19;
                                c21173.J$0 = j10;
                                c21173.D$0 = d7;
                                c21173.I$2 = 0;
                                c21173.I$3 = r2;
                                c21173.label = 7;
                                grblReadGateway2 = grblReadGateway3;
                                grblStatus4 = grblStatus3;
                                j12 = j10;
                                motionPlan11 = motionPlan9;
                                if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                    return obj9;
                                }
                                motionPlan12 = motionPlan11;
                                motionPlan9 = motionPlan12;
                                z5 = z4;
                                grblStatus3 = grblStatus4;
                                j10 = j12;
                            } else {
                                grblReadGateway2 = grblReadGateway3;
                                z5 = false;
                            }
                            synchronized (grblReadGateway2.writeLock) {
                                serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                grblReadGateway2.queuedPause = false;
                                grblReadGateway2.queuedResume = false;
                                grblReadGateway2.paused = false;
                                grblReadGateway2.holdRequested = false;
                                grblReadGateway2.pausedPosition = null;
                                grblReadGateway2.plannedPauseEndpoint = null;
                                Unit unit1118 = Unit.INSTANCE;
                                if (!z5) {
                                    function15.invoke(grblStatus3);
                                    Unit unit1119 = Unit.INSTANCE;
                                }
                                return Boxing.boxBoolean(false);
                            }
                        }
                    }
                } else {
                    d = dDoubleValue;
                    i7 = i6 == true ? 1 : 0;
                    motionPlan4 = motionPlan2;
                    j4 = j3;
                    Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function118 = function3;
                    list3 = list2;
                    function6 = function118;
                    motionPlan5 = motionPlan4;
                    mutableList = CollectionsKt.toMutableList((Collection) list3);
                    mutableList.set(2, Boxing.boxDouble(motionPlan5.getSafety().getPenUp()));
                    c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                    c21172.L$1 = function6;
                    c21172.L$2 = motionPlan5;
                    c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                    c21172.L$4 = list3;
                    c21172.L$5 = mutableList;
                    c21172.I$0 = i3;
                    c21172.I$1 = i7;
                    c21172.J$0 = j4;
                    c21172.D$0 = d;
                    c21172.label = 3;
                    grblReadGateway3 = this;
                    objServeQueuedPause$stationary$196 = serveQueuedPause$stationary$196(grblReadGateway3, function6, motionPlan5, j4, mutableList, true, c21172);
                    if (objServeQueuedPause$stationary$196 != obj) {
                        motionPlan6 = motionPlan5;
                        booleanRef4 = booleanRef3;
                        j6 = j4;
                        function9 = function6;
                        obj5 = objServeQueuedPause$stationary$196;
                        i11 = i7;
                        grblStatus = (GrblStatus) obj5;
                        if (grblStatus == null) {
                            return Boxing.boxBoolean(z);
                        }
                        machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(grblStatus, motionPlan6.getFrame().getCoordinateReportInches());
                        if (machineFrameFromCompleteOrNull != null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        grblReadGateway3.pausedPosition = new PausedPosition(motionPlan6, j6, machineFrameFromCompleteOrNull.getMachine(), System.nanoTime());
                        Ref.BooleanRef booleanRef15 = booleanRef4;
                        Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function119 = function9;
                        grblReadGateway3.recordPauseDiagnostic("暂停已确认", "实际XYZ=" + CollectionsKt.joinToString$default(machineFrameFromCompleteOrNull.getWork(), ",", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj11) {
                                return MotionPlan.INSTANCE.format(((Double) obj11).doubleValue());
                            }
                        }, 30, null) + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                        grblReadGateway3.paused = z;
                        function10 = grblReadGateway3.onStatus;
                        if (function10 != null) {
                            function10.invoke(grblStatus);
                            Unit unit11110 = Unit.INSTANCE;
                        }
                        l7 = (Long) grblReadGateway3.diagnosticSession.invoke();
                        if (l7 != null) {
                            jLongValue3 = l7.longValue();
                            synchronized (grblReadGateway3.diagnosticLock) {
                                l8 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                if (l8 != null) {
                                    l9 = grblReadGateway3.traceSession;
                                    if (l9 != null) {
                                        break;
                                    }
                                    grblReadGateway3.traceSession = Boxing.boxLong(jLongValue3);
                                    grblReadGateway3.recentCommunication.clear();
                                    grblReadGateway3.lastMotionSent = "未发送";
                                    grblReadGateway3.tracedStatus = null;
                                    if (grblReadGateway3.recentCommunication.size() == 64) {
                                        grblReadGateway3.recentCommunication.removeFirst();
                                    }
                                    grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护：已抬笔停稳，保留第" + (grblReadGateway3.nextLine + 1) + "行及原落笔高度")));
                                    Unit unit11111 = Unit.INSTANCE;
                                }
                            }
                        }
                        function11 = function119;
                        machineFrame = machineFrameFromCompleteOrNull;
                        list6 = mutableList;
                        i12 = i11;
                        i13 = i3;
                        list7 = list3;
                        d3 = d;
                        grblStatus2 = grblStatus;
                        motionPlan7 = motionPlan6;
                        j7 = j6;
                        booleanRef5 = booleanRef15;
                        if (!grblReadGateway3.queuedResume) {
                            JobKt.ensureActive(c21172.getContext());
                            serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                            GrblStatus grblStatus11 = grblStatus2;
                            Query query8 = Query.STATUS;
                            c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                            c21172.L$1 = function11;
                            c21172.L$2 = motionPlan7;
                            c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                            c21172.L$4 = list7;
                            c21172.L$5 = list6;
                            c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus11);
                            c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                            c21172.L$8 = grblReadGateway3;
                            c21172.I$0 = i13;
                            c21172.I$1 = i12;
                            c21172.J$0 = j7;
                            c21172.D$0 = d3;
                            c21172.label = 4;
                            function14 = function11;
                            i20 = i12;
                            list14 = list6;
                            i21 = i13;
                            list15 = list7;
                            motionPlan10 = motionPlan7;
                            j11 = j7;
                            d8 = d3;
                            obj6 = obj;
                            objExchange$default = exchange$default(grblReadGateway3, query8, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                            if (objExchange$default == obj6) {
                                return obj6;
                            }
                            grblReadGateway = this;
                            motionPlan8 = motionPlan10;
                            booleanRef6 = booleanRef5;
                            machineFrame2 = machineFrame;
                            list8 = list14;
                            function12 = function14;
                            d4 = d8;
                            j8 = j11;
                            list9 = list15;
                            i14 = i21;
                            i15 = i20 == true ? 1 : 0;
                            status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                            Intrinsics.checkNotNull(status);
                            MachineFrame machineFrame12 = machineFrame2;
                            MachineFrame machineFrameFromCompleteOrNull8 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                            if (Intrinsics.areEqual(status.getState(), "Idle")) {
                                break;
                            }
                            throw new IllegalStateException("暂停期间机器状态改变".toString());
                        }
                        function13 = function11;
                        i16 = i12;
                        list10 = list6;
                        i17 = i13;
                        list11 = list7;
                        j9 = j7;
                        d6 = d3;
                        motionPlan9 = motionPlan7;
                        obj7 = obj;
                        c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                        c21172.L$2 = motionPlan9;
                        c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                        c21172.L$4 = list11;
                        c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                        c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                        c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                        c21172.L$8 = null;
                        c21172.I$0 = i17;
                        c21172.I$1 = i16 == true ? 1 : 0;
                        c21172.J$0 = j9;
                        c21172.D$0 = d6;
                        c21172.label = 6;
                        grblReadGateway3 = this;
                        objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                        if (objServeQueuedPause$stationary$196$default == obj7) {
                            return obj7;
                        }
                        obj8 = objServeQueuedPause$stationary$196$default;
                        list12 = list11;
                        c21173 = c21172;
                        i18 = i17;
                        booleanRef7 = booleanRef5;
                        machineFrame4 = machineFrame;
                        d7 = d6;
                        j10 = j9;
                        i19 = i16 == true ? 1 : 0;
                        list13 = list10;
                        if (obj8 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        grblStatus3 = (GrblStatus) obj8;
                        list16 = list12;
                        str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                        if (str2 != null) {
                            str3 = str2;
                            if (!new Regex(" [XY]").containsMatchIn(str3)) {
                                break;
                            }
                            booleanRef8 = booleanRef7;
                            machineFrame5 = machineFrame4;
                            z4 = true;
                            list17 = list13;
                            obj9 = obj7;
                            grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                            if (r2 != 0) {
                                c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                                c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                                c21173.L$2 = motionPlan9;
                                c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                                c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                                c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                                c21173.L$6 = grblStatus3;
                                c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                                c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                                c21173.I$0 = i18;
                                c21173.I$1 = i19;
                                c21173.J$0 = j10;
                                c21173.D$0 = d7;
                                c21173.I$2 = 0;
                                c21173.I$3 = r2;
                                c21173.label = 7;
                                grblReadGateway2 = grblReadGateway3;
                                grblStatus4 = grblStatus3;
                                j12 = j10;
                                motionPlan11 = motionPlan9;
                                if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                    return obj9;
                                }
                                motionPlan12 = motionPlan11;
                                motionPlan9 = motionPlan12;
                                z5 = z4;
                                grblStatus3 = grblStatus4;
                                j10 = j12;
                            } else {
                                grblReadGateway2 = grblReadGateway3;
                                z5 = false;
                            }
                            synchronized (grblReadGateway2.writeLock) {
                                serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                                grblReadGateway2.queuedPause = false;
                                grblReadGateway2.queuedResume = false;
                                grblReadGateway2.paused = false;
                                grblReadGateway2.holdRequested = false;
                                grblReadGateway2.pausedPosition = null;
                                grblReadGateway2.plannedPauseEndpoint = null;
                                Unit unit11112 = Unit.INSTANCE;
                                if (!z5) {
                                    function15.invoke(grblStatus3);
                                    Unit unit11113 = Unit.INSTANCE;
                                }
                                return Boxing.boxBoolean(false);
                            }
                        }
                        str3 = str2;
                        r2 = 0;
                        booleanRef8 = booleanRef7;
                        machineFrame5 = machineFrame4;
                        z4 = true;
                        list17 = list13;
                        obj9 = obj7;
                        grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                        if (r2 != 0) {
                            c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                            c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                            c21173.L$2 = motionPlan9;
                            c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                            c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                            c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                            c21173.L$6 = grblStatus3;
                            c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                            c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                            c21173.I$0 = i18;
                            c21173.I$1 = i19;
                            c21173.J$0 = j10;
                            c21173.D$0 = d7;
                            c21173.I$2 = 0;
                            c21173.I$3 = r2;
                            c21173.label = 7;
                            grblReadGateway2 = grblReadGateway3;
                            grblStatus4 = grblStatus3;
                            j12 = j10;
                            motionPlan11 = motionPlan9;
                            if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                return obj9;
                            }
                            motionPlan12 = motionPlan11;
                            motionPlan9 = motionPlan12;
                            z5 = z4;
                            grblStatus3 = grblStatus4;
                            j10 = j12;
                        } else {
                            grblReadGateway2 = grblReadGateway3;
                            z5 = false;
                        }
                        synchronized (grblReadGateway2.writeLock) {
                            serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                            grblReadGateway2.queuedPause = false;
                            grblReadGateway2.queuedResume = false;
                            grblReadGateway2.paused = false;
                            grblReadGateway2.holdRequested = false;
                            grblReadGateway2.pausedPosition = null;
                            grblReadGateway2.plannedPauseEndpoint = null;
                            Unit unit11114 = Unit.INSTANCE;
                            if (!z5) {
                                function15.invoke(grblStatus3);
                                Unit unit11115 = Unit.INSTANCE;
                            }
                            return Boxing.boxBoolean(false);
                        }
                    }
                }
                return obj;
            case 2:
                d2 = c21173.D$0;
                j5 = c21173.J$0;
                int i27 = c21173.I$1;
                i3 = c21173.I$0;
                list3 = (List) c21173.L$4;
                Ref.BooleanRef booleanRef16 = (Ref.BooleanRef) c21173.L$3;
                MotionPlan motionPlan14 = (MotionPlan) c21173.L$2;
                function7 = (Function2) c21173.L$1;
                function8 = (Function1) c21173.L$0;
                ResultKt.throwOnFailure(obj10);
                booleanRef3 = booleanRef16;
                motionPlan4 = motionPlan14;
                z = true;
                c21172 = c21173;
                i7 = i27;
                obj = coroutine_suspended;
                j4 = j5;
                function4 = function8;
                double d12 = d2;
                function6 = function7;
                d = d12;
                motionPlan5 = motionPlan4;
                mutableList = CollectionsKt.toMutableList((Collection) list3);
                mutableList.set(2, Boxing.boxDouble(motionPlan5.getSafety().getPenUp()));
                c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                c21172.L$1 = function6;
                c21172.L$2 = motionPlan5;
                c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                c21172.L$4 = list3;
                c21172.L$5 = mutableList;
                c21172.I$0 = i3;
                c21172.I$1 = i7;
                c21172.J$0 = j4;
                c21172.D$0 = d;
                c21172.label = 3;
                grblReadGateway3 = this;
                objServeQueuedPause$stationary$196 = serveQueuedPause$stationary$196(grblReadGateway3, function6, motionPlan5, j4, mutableList, true, c21172);
                if (objServeQueuedPause$stationary$196 != obj) {
                    motionPlan6 = motionPlan5;
                    booleanRef4 = booleanRef3;
                    j6 = j4;
                    function9 = function6;
                    obj5 = objServeQueuedPause$stationary$196;
                    i11 = i7;
                    grblStatus = (GrblStatus) obj5;
                    if (grblStatus == null) {
                        return Boxing.boxBoolean(z);
                    }
                    machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(grblStatus, motionPlan6.getFrame().getCoordinateReportInches());
                    if (machineFrameFromCompleteOrNull != null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    grblReadGateway3.pausedPosition = new PausedPosition(motionPlan6, j6, machineFrameFromCompleteOrNull.getMachine(), System.nanoTime());
                    Ref.BooleanRef booleanRef17 = booleanRef4;
                    Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function1110 = function9;
                    grblReadGateway3.recordPauseDiagnostic("暂停已确认", "实际XYZ=" + CollectionsKt.joinToString$default(machineFrameFromCompleteOrNull.getWork(), ",", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj11) {
                            return MotionPlan.INSTANCE.format(((Double) obj11).doubleValue());
                        }
                    }, 30, null) + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                    grblReadGateway3.paused = z;
                    function10 = grblReadGateway3.onStatus;
                    if (function10 != null) {
                        function10.invoke(grblStatus);
                        Unit unit11116 = Unit.INSTANCE;
                    }
                    l7 = (Long) grblReadGateway3.diagnosticSession.invoke();
                    if (l7 != null) {
                        jLongValue3 = l7.longValue();
                        synchronized (grblReadGateway3.diagnosticLock) {
                            l8 = (Long) grblReadGateway3.diagnosticSession.invoke();
                            if (l8 != null) {
                                l9 = grblReadGateway3.traceSession;
                                if (l9 != null) {
                                    break;
                                }
                                grblReadGateway3.traceSession = Boxing.boxLong(jLongValue3);
                                grblReadGateway3.recentCommunication.clear();
                                grblReadGateway3.lastMotionSent = "未发送";
                                grblReadGateway3.tracedStatus = null;
                                if (grblReadGateway3.recentCommunication.size() == 64) {
                                    grblReadGateway3.recentCommunication.removeFirst();
                                }
                                grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护：已抬笔停稳，保留第" + (grblReadGateway3.nextLine + 1) + "行及原落笔高度")));
                                Unit unit11117 = Unit.INSTANCE;
                            }
                        }
                    }
                    function11 = function1110;
                    machineFrame = machineFrameFromCompleteOrNull;
                    list6 = mutableList;
                    i12 = i11;
                    i13 = i3;
                    list7 = list3;
                    d3 = d;
                    grblStatus2 = grblStatus;
                    motionPlan7 = motionPlan6;
                    j7 = j6;
                    booleanRef5 = booleanRef17;
                    if (!grblReadGateway3.queuedResume) {
                        JobKt.ensureActive(c21172.getContext());
                        serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                        GrblStatus grblStatus12 = grblStatus2;
                        Query query9 = Query.STATUS;
                        c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21172.L$1 = function11;
                        c21172.L$2 = motionPlan7;
                        c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                        c21172.L$4 = list7;
                        c21172.L$5 = list6;
                        c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus12);
                        c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                        c21172.L$8 = grblReadGateway3;
                        c21172.I$0 = i13;
                        c21172.I$1 = i12;
                        c21172.J$0 = j7;
                        c21172.D$0 = d3;
                        c21172.label = 4;
                        function14 = function11;
                        i20 = i12;
                        list14 = list6;
                        i21 = i13;
                        list15 = list7;
                        motionPlan10 = motionPlan7;
                        j11 = j7;
                        d8 = d3;
                        obj6 = obj;
                        objExchange$default = exchange$default(grblReadGateway3, query9, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                        if (objExchange$default == obj6) {
                            return obj6;
                        }
                        grblReadGateway = this;
                        motionPlan8 = motionPlan10;
                        booleanRef6 = booleanRef5;
                        machineFrame2 = machineFrame;
                        list8 = list14;
                        function12 = function14;
                        d4 = d8;
                        j8 = j11;
                        list9 = list15;
                        i14 = i21;
                        i15 = i20 == true ? 1 : 0;
                        status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                        Intrinsics.checkNotNull(status);
                        MachineFrame machineFrame13 = machineFrame2;
                        MachineFrame machineFrameFromCompleteOrNull9 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                        if (Intrinsics.areEqual(status.getState(), "Idle")) {
                            break;
                        }
                        throw new IllegalStateException("暂停期间机器状态改变".toString());
                    }
                    function13 = function11;
                    i16 = i12;
                    list10 = list6;
                    i17 = i13;
                    list11 = list7;
                    j9 = j7;
                    d6 = d3;
                    motionPlan9 = motionPlan7;
                    obj7 = obj;
                    c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                    c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                    c21172.L$2 = motionPlan9;
                    c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                    c21172.L$4 = list11;
                    c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                    c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                    c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                    c21172.L$8 = null;
                    c21172.I$0 = i17;
                    c21172.I$1 = i16 == true ? 1 : 0;
                    c21172.J$0 = j9;
                    c21172.D$0 = d6;
                    c21172.label = 6;
                    grblReadGateway3 = this;
                    objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                    if (objServeQueuedPause$stationary$196$default == obj7) {
                        return obj7;
                    }
                    obj8 = objServeQueuedPause$stationary$196$default;
                    list12 = list11;
                    c21173 = c21172;
                    i18 = i17;
                    booleanRef7 = booleanRef5;
                    machineFrame4 = machineFrame;
                    d7 = d6;
                    j10 = j9;
                    i19 = i16 == true ? 1 : 0;
                    list13 = list10;
                    if (obj8 == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    grblStatus3 = (GrblStatus) obj8;
                    list16 = list12;
                    str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                    if (str2 != null) {
                        str3 = str2;
                        if (!new Regex(" [XY]").containsMatchIn(str3)) {
                            break;
                        }
                        booleanRef8 = booleanRef7;
                        machineFrame5 = machineFrame4;
                        z4 = true;
                        list17 = list13;
                        obj9 = obj7;
                        grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                        if (r2 != 0) {
                            c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                            c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                            c21173.L$2 = motionPlan9;
                            c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                            c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                            c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                            c21173.L$6 = grblStatus3;
                            c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                            c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                            c21173.I$0 = i18;
                            c21173.I$1 = i19;
                            c21173.J$0 = j10;
                            c21173.D$0 = d7;
                            c21173.I$2 = 0;
                            c21173.I$3 = r2;
                            c21173.label = 7;
                            grblReadGateway2 = grblReadGateway3;
                            grblStatus4 = grblStatus3;
                            j12 = j10;
                            motionPlan11 = motionPlan9;
                            if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                                return obj9;
                            }
                            motionPlan12 = motionPlan11;
                            motionPlan9 = motionPlan12;
                            z5 = z4;
                            grblStatus3 = grblStatus4;
                            j10 = j12;
                        } else {
                            grblReadGateway2 = grblReadGateway3;
                            z5 = false;
                        }
                        synchronized (grblReadGateway2.writeLock) {
                            serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                            grblReadGateway2.queuedPause = false;
                            grblReadGateway2.queuedResume = false;
                            grblReadGateway2.paused = false;
                            grblReadGateway2.holdRequested = false;
                            grblReadGateway2.pausedPosition = null;
                            grblReadGateway2.plannedPauseEndpoint = null;
                            Unit unit11118 = Unit.INSTANCE;
                            if (!z5) {
                                function15.invoke(grblStatus3);
                                Unit unit11119 = Unit.INSTANCE;
                            }
                            return Boxing.boxBoolean(false);
                        }
                    }
                    str3 = str2;
                    r2 = 0;
                    booleanRef8 = booleanRef7;
                    machineFrame5 = machineFrame4;
                    z4 = true;
                    list17 = list13;
                    obj9 = obj7;
                    grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                    if (r2 != 0) {
                        c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                        c21173.L$2 = motionPlan9;
                        c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                        c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                        c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                        c21173.L$6 = grblStatus3;
                        c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                        c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                        c21173.I$0 = i18;
                        c21173.I$1 = i19;
                        c21173.J$0 = j10;
                        c21173.D$0 = d7;
                        c21173.I$2 = 0;
                        c21173.I$3 = r2;
                        c21173.label = 7;
                        grblReadGateway2 = grblReadGateway3;
                        grblStatus4 = grblStatus3;
                        j12 = j10;
                        motionPlan11 = motionPlan9;
                        if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                            return obj9;
                        }
                        motionPlan12 = motionPlan11;
                        motionPlan9 = motionPlan12;
                        z5 = z4;
                        grblStatus3 = grblStatus4;
                        j10 = j12;
                    } else {
                        grblReadGateway2 = grblReadGateway3;
                        z5 = false;
                    }
                    synchronized (grblReadGateway2.writeLock) {
                        serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                        grblReadGateway2.queuedPause = false;
                        grblReadGateway2.queuedResume = false;
                        grblReadGateway2.paused = false;
                        grblReadGateway2.holdRequested = false;
                        grblReadGateway2.pausedPosition = null;
                        grblReadGateway2.plannedPauseEndpoint = null;
                        Unit unit111110 = Unit.INSTANCE;
                        if (!z5) {
                            function15.invoke(grblStatus3);
                            Unit unit111111 = Unit.INSTANCE;
                        }
                        return Boxing.boxBoolean(false);
                    }
                }
                return obj;
            case 3:
                double d13 = c21173.D$0;
                long j16 = c21173.J$0;
                i11 = c21173.I$1;
                int i28 = c21173.I$0;
                List list21 = (List) c21173.L$5;
                list3 = (List) c21173.L$4;
                Ref.BooleanRef booleanRef18 = (Ref.BooleanRef) c21173.L$3;
                MotionPlan motionPlan15 = (MotionPlan) c21173.L$2;
                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function21 = (Function2) c21173.L$1;
                Function1<? super Integer, Unit> function22 = (Function1) c21173.L$0;
                ResultKt.throwOnFailure(obj10);
                j6 = j16;
                mutableList = list21;
                motionPlan6 = motionPlan15;
                function9 = function21;
                z = true;
                i3 = i28;
                obj = coroutine_suspended;
                c21172 = c21173;
                booleanRef4 = booleanRef18;
                obj5 = obj10;
                function4 = function22;
                d = d13;
                grblStatus = (GrblStatus) obj5;
                if (grblStatus == null) {
                    return Boxing.boxBoolean(z);
                }
                machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(grblStatus, motionPlan6.getFrame().getCoordinateReportInches());
                if (machineFrameFromCompleteOrNull != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                grblReadGateway3.pausedPosition = new PausedPosition(motionPlan6, j6, machineFrameFromCompleteOrNull.getMachine(), System.nanoTime());
                Ref.BooleanRef booleanRef19 = booleanRef4;
                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function1111 = function9;
                grblReadGateway3.recordPauseDiagnostic("暂停已确认", "实际XYZ=" + CollectionsKt.joinToString$default(machineFrameFromCompleteOrNull.getWork(), ",", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj11) {
                        return MotionPlan.INSTANCE.format(((Double) obj11).doubleValue());
                    }
                }, 30, null) + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                grblReadGateway3.paused = z;
                function10 = grblReadGateway3.onStatus;
                if (function10 != null) {
                    function10.invoke(grblStatus);
                    Unit unit111112 = Unit.INSTANCE;
                }
                l7 = (Long) grblReadGateway3.diagnosticSession.invoke();
                if (l7 != null) {
                    jLongValue3 = l7.longValue();
                    synchronized (grblReadGateway3.diagnosticLock) {
                        l8 = (Long) grblReadGateway3.diagnosticSession.invoke();
                        if (l8 != null) {
                            l9 = grblReadGateway3.traceSession;
                            if (l9 != null) {
                                break;
                            }
                            grblReadGateway3.traceSession = Boxing.boxLong(jLongValue3);
                            grblReadGateway3.recentCommunication.clear();
                            grblReadGateway3.lastMotionSent = "未发送";
                            grblReadGateway3.tracedStatus = null;
                            if (grblReadGateway3.recentCommunication.size() == 64) {
                                grblReadGateway3.recentCommunication.removeFirst();
                            }
                            grblReadGateway3.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护：已抬笔停稳，保留第" + (grblReadGateway3.nextLine + 1) + "行及原落笔高度")));
                            Unit unit111113 = Unit.INSTANCE;
                        }
                    }
                }
                function11 = function1111;
                machineFrame = machineFrameFromCompleteOrNull;
                list6 = mutableList;
                i12 = i11;
                i13 = i3;
                list7 = list3;
                d3 = d;
                grblStatus2 = grblStatus;
                motionPlan7 = motionPlan6;
                j7 = j6;
                booleanRef5 = booleanRef19;
                if (!grblReadGateway3.queuedResume) {
                    JobKt.ensureActive(c21172.getContext());
                    serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                    GrblStatus grblStatus13 = grblStatus2;
                    Query query10 = Query.STATUS;
                    c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                    c21172.L$1 = function11;
                    c21172.L$2 = motionPlan7;
                    c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                    c21172.L$4 = list7;
                    c21172.L$5 = list6;
                    c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus13);
                    c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                    c21172.L$8 = grblReadGateway3;
                    c21172.I$0 = i13;
                    c21172.I$1 = i12;
                    c21172.J$0 = j7;
                    c21172.D$0 = d3;
                    c21172.label = 4;
                    function14 = function11;
                    i20 = i12;
                    list14 = list6;
                    i21 = i13;
                    list15 = list7;
                    motionPlan10 = motionPlan7;
                    j11 = j7;
                    d8 = d3;
                    obj6 = obj;
                    objExchange$default = exchange$default(grblReadGateway3, query10, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                    if (objExchange$default == obj6) {
                        return obj6;
                    }
                    grblReadGateway = this;
                    motionPlan8 = motionPlan10;
                    booleanRef6 = booleanRef5;
                    machineFrame2 = machineFrame;
                    list8 = list14;
                    function12 = function14;
                    d4 = d8;
                    j8 = j11;
                    list9 = list15;
                    i14 = i21;
                    i15 = i20 == true ? 1 : 0;
                    status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                    Intrinsics.checkNotNull(status);
                    MachineFrame machineFrame14 = machineFrame2;
                    MachineFrame machineFrameFromCompleteOrNull10 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                    if (Intrinsics.areEqual(status.getState(), "Idle")) {
                        break;
                    }
                    throw new IllegalStateException("暂停期间机器状态改变".toString());
                }
                function13 = function11;
                i16 = i12;
                list10 = list6;
                i17 = i13;
                list11 = list7;
                j9 = j7;
                d6 = d3;
                motionPlan9 = motionPlan7;
                obj7 = obj;
                c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                c21172.L$2 = motionPlan9;
                c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                c21172.L$4 = list11;
                c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                c21172.L$8 = null;
                c21172.I$0 = i17;
                c21172.I$1 = i16 == true ? 1 : 0;
                c21172.J$0 = j9;
                c21172.D$0 = d6;
                c21172.label = 6;
                grblReadGateway3 = this;
                objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                if (objServeQueuedPause$stationary$196$default == obj7) {
                    return obj7;
                }
                obj8 = objServeQueuedPause$stationary$196$default;
                list12 = list11;
                c21173 = c21172;
                i18 = i17;
                booleanRef7 = booleanRef5;
                machineFrame4 = machineFrame;
                d7 = d6;
                j10 = j9;
                i19 = i16 == true ? 1 : 0;
                list13 = list10;
                if (obj8 == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                grblStatus3 = (GrblStatus) obj8;
                list16 = list12;
                str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                if (str2 != null) {
                    str3 = str2;
                    if (!new Regex(" [XY]").containsMatchIn(str3)) {
                        break;
                    }
                    booleanRef8 = booleanRef7;
                    machineFrame5 = machineFrame4;
                    z4 = true;
                    list17 = list13;
                    obj9 = obj7;
                    grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                    if (r2 != 0) {
                        c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                        c21173.L$2 = motionPlan9;
                        c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                        c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                        c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                        c21173.L$6 = grblStatus3;
                        c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                        c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                        c21173.I$0 = i18;
                        c21173.I$1 = i19;
                        c21173.J$0 = j10;
                        c21173.D$0 = d7;
                        c21173.I$2 = 0;
                        c21173.I$3 = r2;
                        c21173.label = 7;
                        grblReadGateway2 = grblReadGateway3;
                        grblStatus4 = grblStatus3;
                        j12 = j10;
                        motionPlan11 = motionPlan9;
                        if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                            return obj9;
                        }
                        motionPlan12 = motionPlan11;
                        motionPlan9 = motionPlan12;
                        z5 = z4;
                        grblStatus3 = grblStatus4;
                        j10 = j12;
                    } else {
                        grblReadGateway2 = grblReadGateway3;
                        z5 = false;
                    }
                    synchronized (grblReadGateway2.writeLock) {
                        serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                        grblReadGateway2.queuedPause = false;
                        grblReadGateway2.queuedResume = false;
                        grblReadGateway2.paused = false;
                        grblReadGateway2.holdRequested = false;
                        grblReadGateway2.pausedPosition = null;
                        grblReadGateway2.plannedPauseEndpoint = null;
                        Unit unit111114 = Unit.INSTANCE;
                        if (!z5) {
                            function15.invoke(grblStatus3);
                            Unit unit111115 = Unit.INSTANCE;
                        }
                        return Boxing.boxBoolean(false);
                    }
                }
                str3 = str2;
                r2 = 0;
                booleanRef8 = booleanRef7;
                machineFrame5 = machineFrame4;
                z4 = true;
                list17 = list13;
                obj9 = obj7;
                grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                if (r2 != 0) {
                    c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                    c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                    c21173.L$2 = motionPlan9;
                    c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                    c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                    c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                    c21173.L$6 = grblStatus3;
                    c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                    c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                    c21173.I$0 = i18;
                    c21173.I$1 = i19;
                    c21173.J$0 = j10;
                    c21173.D$0 = d7;
                    c21173.I$2 = 0;
                    c21173.I$3 = r2;
                    c21173.label = 7;
                    grblReadGateway2 = grblReadGateway3;
                    grblStatus4 = grblStatus3;
                    j12 = j10;
                    motionPlan11 = motionPlan9;
                    if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                        return obj9;
                    }
                    motionPlan12 = motionPlan11;
                    motionPlan9 = motionPlan12;
                    z5 = z4;
                    grblStatus3 = grblStatus4;
                    j10 = j12;
                } else {
                    grblReadGateway2 = grblReadGateway3;
                    z5 = false;
                }
                synchronized (grblReadGateway2.writeLock) {
                    serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                    grblReadGateway2.queuedPause = false;
                    grblReadGateway2.queuedResume = false;
                    grblReadGateway2.paused = false;
                    grblReadGateway2.holdRequested = false;
                    grblReadGateway2.pausedPosition = null;
                    grblReadGateway2.plannedPauseEndpoint = null;
                    Unit unit111116 = Unit.INSTANCE;
                    if (!z5) {
                        function15.invoke(grblStatus3);
                        Unit unit111117 = Unit.INSTANCE;
                    }
                    return Boxing.boxBoolean(false);
                }
            case 4:
                double d14 = c21173.D$0;
                long j17 = c21173.J$0;
                int i29 = c21173.I$1;
                int i30 = c21173.I$0;
                GrblReadGateway grblReadGateway4 = (GrblReadGateway) c21173.L$8;
                MachineFrame machineFrame15 = (MachineFrame) c21173.L$7;
                list8 = (List) c21173.L$5;
                List list22 = (List) c21173.L$4;
                booleanRef6 = (Ref.BooleanRef) c21173.L$3;
                motionPlan8 = (MotionPlan) c21173.L$2;
                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function23 = (Function2) c21173.L$1;
                Function1<? super Integer, Unit> function24 = (Function1) c21173.L$0;
                ResultKt.throwOnFailure(obj10);
                function4 = function24;
                objExchange$default = obj10;
                function12 = function23;
                obj6 = coroutine_suspended;
                grblReadGateway = grblReadGateway4;
                machineFrame2 = machineFrame15;
                list9 = list22;
                c21172 = c21173;
                i14 = i30;
                i15 = i29;
                j8 = j17;
                d4 = d14;
                status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                Intrinsics.checkNotNull(status);
                MachineFrame machineFrame16 = machineFrame2;
                MachineFrame machineFrameFromCompleteOrNull11 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                if (Intrinsics.areEqual(status.getState(), "Idle")) {
                    break;
                }
                throw new IllegalStateException("暂停期间机器状态改变".toString());
            case 5:
                double d15 = c21173.D$0;
                long j18 = c21173.J$0;
                int i31 = c21173.I$1;
                int i32 = c21173.I$0;
                machineFrame3 = (MachineFrame) c21173.L$7;
                GrblStatus grblStatus14 = (GrblStatus) c21173.L$6;
                List list23 = (List) c21173.L$5;
                List list24 = (List) c21173.L$4;
                booleanRef6 = (Ref.BooleanRef) c21173.L$3;
                MotionPlan motionPlan16 = (MotionPlan) c21173.L$2;
                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function25 = (Function2) c21173.L$1;
                d5 = d15;
                Function1<? super Integer, Unit> function26 = (Function1) c21173.L$0;
                ResultKt.throwOnFailure(obj10);
                function4 = function26;
                grblStatus2 = grblStatus14;
                function11 = function25;
                obj6 = coroutine_suspended;
                i12 = i31;
                i13 = i32;
                list7 = list24;
                c21172 = c21173;
                list6 = list23;
                j7 = j18;
                motionPlan7 = motionPlan16;
                machineFrame = machineFrame3;
                obj = obj6;
                d3 = d5;
                grblReadGateway3 = this;
                booleanRef5 = booleanRef6;
                if (!grblReadGateway3.queuedResume) {
                    JobKt.ensureActive(c21172.getContext());
                    serveQueuedPause$current$172(grblReadGateway3, motionPlan7, j7);
                    GrblStatus grblStatus15 = grblStatus2;
                    Query query11 = Query.STATUS;
                    c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                    c21172.L$1 = function11;
                    c21172.L$2 = motionPlan7;
                    c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                    c21172.L$4 = list7;
                    c21172.L$5 = list6;
                    c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus15);
                    c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                    c21172.L$8 = grblReadGateway3;
                    c21172.I$0 = i13;
                    c21172.I$1 = i12;
                    c21172.J$0 = j7;
                    c21172.D$0 = d3;
                    c21172.label = 4;
                    function14 = function11;
                    i20 = i12;
                    list14 = list6;
                    i21 = i13;
                    list15 = list7;
                    motionPlan10 = motionPlan7;
                    j11 = j7;
                    d8 = d3;
                    obj6 = obj;
                    objExchange$default = exchange$default(grblReadGateway3, query11, 0L, null, null, false, null, null, null, null, c21172, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null);
                    if (objExchange$default == obj6) {
                        return obj6;
                    }
                    grblReadGateway = this;
                    motionPlan8 = motionPlan10;
                    booleanRef6 = booleanRef5;
                    machineFrame2 = machineFrame;
                    list8 = list14;
                    function12 = function14;
                    d4 = d8;
                    j8 = j11;
                    list9 = list15;
                    i14 = i21;
                    i15 = i20 == true ? 1 : 0;
                    status = grblReadGateway.parseStatus((String) CollectionsKt.single((List) objExchange$default));
                    Intrinsics.checkNotNull(status);
                    MachineFrame machineFrame17 = machineFrame2;
                    MachineFrame machineFrameFromCompleteOrNull12 = MachineFrame.INSTANCE.fromCompleteOrNull(status, motionPlan8.getFrame().getCoordinateReportInches());
                    if (Intrinsics.areEqual(status.getState(), "Idle")) {
                        break;
                    }
                    throw new IllegalStateException("暂停期间机器状态改变".toString());
                }
                function13 = function11;
                i16 = i12;
                list10 = list6;
                i17 = i13;
                list11 = list7;
                j9 = j7;
                d6 = d3;
                motionPlan9 = motionPlan7;
                obj7 = obj;
                c21172.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                c21172.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                c21172.L$2 = motionPlan9;
                c21172.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef5);
                c21172.L$4 = list11;
                c21172.L$5 = SpillingKt.nullOutSpilledVariable(list10);
                c21172.L$6 = SpillingKt.nullOutSpilledVariable(grblStatus2);
                c21172.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame);
                c21172.L$8 = null;
                c21172.I$0 = i17;
                c21172.I$1 = i16 == true ? 1 : 0;
                c21172.J$0 = j9;
                c21172.D$0 = d6;
                c21172.label = 6;
                grblReadGateway3 = this;
                objServeQueuedPause$stationary$196$default = serveQueuedPause$stationary$196$default(grblReadGateway3, function13, motionPlan9, j9, list10, false, c21172, 32, null);
                if (objServeQueuedPause$stationary$196$default == obj7) {
                    return obj7;
                }
                obj8 = objServeQueuedPause$stationary$196$default;
                list12 = list11;
                c21173 = c21172;
                i18 = i17;
                booleanRef7 = booleanRef5;
                machineFrame4 = machineFrame;
                d7 = d6;
                j10 = j9;
                i19 = i16 == true ? 1 : 0;
                list13 = list10;
                if (obj8 == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                grblStatus3 = (GrblStatus) obj8;
                list16 = list12;
                str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                if (str2 != null) {
                    str3 = str2;
                    if (!new Regex(" [XY]").containsMatchIn(str3)) {
                        break;
                    }
                    booleanRef8 = booleanRef7;
                    machineFrame5 = machineFrame4;
                    z4 = true;
                    list17 = list13;
                    obj9 = obj7;
                    grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                    if (r2 != 0) {
                        c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                        c21173.L$2 = motionPlan9;
                        c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                        c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                        c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                        c21173.L$6 = grblStatus3;
                        c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                        c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                        c21173.I$0 = i18;
                        c21173.I$1 = i19;
                        c21173.J$0 = j10;
                        c21173.D$0 = d7;
                        c21173.I$2 = 0;
                        c21173.I$3 = r2;
                        c21173.label = 7;
                        grblReadGateway2 = grblReadGateway3;
                        grblStatus4 = grblStatus3;
                        j12 = j10;
                        motionPlan11 = motionPlan9;
                        if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                            return obj9;
                        }
                        motionPlan12 = motionPlan11;
                        motionPlan9 = motionPlan12;
                        z5 = z4;
                        grblStatus3 = grblStatus4;
                        j10 = j12;
                    } else {
                        grblReadGateway2 = grblReadGateway3;
                        z5 = false;
                    }
                    synchronized (grblReadGateway2.writeLock) {
                        serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                        grblReadGateway2.queuedPause = false;
                        grblReadGateway2.queuedResume = false;
                        grblReadGateway2.paused = false;
                        grblReadGateway2.holdRequested = false;
                        grblReadGateway2.pausedPosition = null;
                        grblReadGateway2.plannedPauseEndpoint = null;
                        Unit unit111118 = Unit.INSTANCE;
                        if (!z5) {
                            function15.invoke(grblStatus3);
                            Unit unit111119 = Unit.INSTANCE;
                        }
                        return Boxing.boxBoolean(false);
                    }
                }
                str3 = str2;
                r2 = 0;
                booleanRef8 = booleanRef7;
                machineFrame5 = machineFrame4;
                z4 = true;
                list17 = list13;
                obj9 = obj7;
                grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                if (r2 != 0) {
                    c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                    c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                    c21173.L$2 = motionPlan9;
                    c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                    c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                    c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                    c21173.L$6 = grblStatus3;
                    c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                    c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                    c21173.I$0 = i18;
                    c21173.I$1 = i19;
                    c21173.J$0 = j10;
                    c21173.D$0 = d7;
                    c21173.I$2 = 0;
                    c21173.I$3 = r2;
                    c21173.label = 7;
                    grblReadGateway2 = grblReadGateway3;
                    grblStatus4 = grblStatus3;
                    j12 = j10;
                    motionPlan11 = motionPlan9;
                    if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                        return obj9;
                    }
                    motionPlan12 = motionPlan11;
                    motionPlan9 = motionPlan12;
                    z5 = z4;
                    grblStatus3 = grblStatus4;
                    j10 = j12;
                } else {
                    grblReadGateway2 = grblReadGateway3;
                    z5 = false;
                }
                synchronized (grblReadGateway2.writeLock) {
                    serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                    grblReadGateway2.queuedPause = false;
                    grblReadGateway2.queuedResume = false;
                    grblReadGateway2.paused = false;
                    grblReadGateway2.holdRequested = false;
                    grblReadGateway2.pausedPosition = null;
                    grblReadGateway2.plannedPauseEndpoint = null;
                    Unit unit1111110 = Unit.INSTANCE;
                    if (!z5) {
                        function15.invoke(grblStatus3);
                        Unit unit1111111 = Unit.INSTANCE;
                    }
                    return Boxing.boxBoolean(false);
                }
            case 6:
                double d16 = c21173.D$0;
                j10 = c21173.J$0;
                i19 = c21173.I$1;
                i18 = c21173.I$0;
                machineFrame4 = (MachineFrame) c21173.L$7;
                list13 = (List) c21173.L$5;
                List list25 = (List) c21173.L$4;
                booleanRef7 = (Ref.BooleanRef) c21173.L$3;
                MotionPlan motionPlan17 = (MotionPlan) c21173.L$2;
                Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function27 = (Function2) c21173.L$1;
                Function1<? super Integer, Unit> function28 = (Function1) c21173.L$0;
                ResultKt.throwOnFailure(obj10);
                function4 = function28;
                obj8 = obj10;
                function13 = function27;
                motionPlan9 = motionPlan17;
                d7 = d16;
                list12 = list25;
                obj7 = coroutine_suspended;
                if (obj8 == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                grblStatus3 = (GrblStatus) obj8;
                list16 = list12;
                str2 = (String) CollectionsKt.getOrNull(motionPlan9.getLines(), grblReadGateway3.nextLine);
                if (str2 != null) {
                    str3 = str2;
                    if (!new Regex(" [XY]").containsMatchIn(str3)) {
                        break;
                    }
                    booleanRef8 = booleanRef7;
                    machineFrame5 = machineFrame4;
                    z4 = true;
                    list17 = list13;
                    obj9 = obj7;
                    grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                    if (r2 != 0) {
                        c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                        c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                        c21173.L$2 = motionPlan9;
                        c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                        c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                        c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                        c21173.L$6 = grblStatus3;
                        c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                        c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                        c21173.I$0 = i18;
                        c21173.I$1 = i19;
                        c21173.J$0 = j10;
                        c21173.D$0 = d7;
                        c21173.I$2 = 0;
                        c21173.I$3 = r2;
                        c21173.label = 7;
                        grblReadGateway2 = grblReadGateway3;
                        grblStatus4 = grblStatus3;
                        j12 = j10;
                        motionPlan11 = motionPlan9;
                        if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                            return obj9;
                        }
                        motionPlan12 = motionPlan11;
                        motionPlan9 = motionPlan12;
                        z5 = z4;
                        grblStatus3 = grblStatus4;
                        j10 = j12;
                    } else {
                        grblReadGateway2 = grblReadGateway3;
                        z5 = false;
                    }
                    synchronized (grblReadGateway2.writeLock) {
                        serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                        grblReadGateway2.queuedPause = false;
                        grblReadGateway2.queuedResume = false;
                        grblReadGateway2.paused = false;
                        grblReadGateway2.holdRequested = false;
                        grblReadGateway2.pausedPosition = null;
                        grblReadGateway2.plannedPauseEndpoint = null;
                        Unit unit1111112 = Unit.INSTANCE;
                        if (!z5) {
                            function15.invoke(grblStatus3);
                            Unit unit1111113 = Unit.INSTANCE;
                        }
                        return Boxing.boxBoolean(false);
                    }
                }
                str3 = str2;
                r2 = 0;
                booleanRef8 = booleanRef7;
                machineFrame5 = machineFrame4;
                z4 = true;
                list17 = list13;
                obj9 = obj7;
                grblReadGateway3.recordPauseDiagnostic("准备继续书写", "恢复原Z=" + MotionPlan.INSTANCE.format(d7) + "；需要落笔=" + r2 + "；下一原程序行=" + (grblReadGateway3.nextLine + 1));
                if (r2 != 0) {
                    c21173.L$0 = SpillingKt.nullOutSpilledVariable(function4);
                    c21173.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                    c21173.L$2 = motionPlan9;
                    c21173.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef8);
                    c21173.L$4 = SpillingKt.nullOutSpilledVariable(list16);
                    c21173.L$5 = SpillingKt.nullOutSpilledVariable(list17);
                    c21173.L$6 = grblStatus3;
                    c21173.L$7 = SpillingKt.nullOutSpilledVariable(machineFrame5);
                    c21173.L$8 = SpillingKt.nullOutSpilledVariable(str3);
                    c21173.I$0 = i18;
                    c21173.I$1 = i19;
                    c21173.J$0 = j10;
                    c21173.D$0 = d7;
                    c21173.I$2 = 0;
                    c21173.I$3 = r2;
                    c21173.label = 7;
                    grblReadGateway2 = grblReadGateway3;
                    grblStatus4 = grblStatus3;
                    j12 = j10;
                    motionPlan11 = motionPlan9;
                    if (serveQueuedPause$movePen(motionPlan11, list16, grblReadGateway2, j12, d7, c21173) == obj9) {
                        return obj9;
                    }
                    motionPlan12 = motionPlan11;
                    motionPlan9 = motionPlan12;
                    z5 = z4;
                    grblStatus3 = grblStatus4;
                    j10 = j12;
                } else {
                    grblReadGateway2 = grblReadGateway3;
                    z5 = false;
                }
                synchronized (grblReadGateway2.writeLock) {
                    serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                    grblReadGateway2.queuedPause = false;
                    grblReadGateway2.queuedResume = false;
                    grblReadGateway2.paused = false;
                    grblReadGateway2.holdRequested = false;
                    grblReadGateway2.pausedPosition = null;
                    grblReadGateway2.plannedPauseEndpoint = null;
                    Unit unit1111114 = Unit.INSTANCE;
                    if (!z5) {
                        function15.invoke(grblStatus3);
                        Unit unit1111115 = Unit.INSTANCE;
                    }
                    return Boxing.boxBoolean(false);
                }
            case 7:
                int i33 = c21173.I$3;
                int i34 = c21173.I$2;
                double d17 = c21173.D$0;
                long j19 = c21173.J$0;
                int i35 = c21173.I$1;
                int i36 = c21173.I$0;
                GrblStatus grblStatus16 = (GrblStatus) c21173.L$6;
                motionPlan12 = (MotionPlan) c21173.L$2;
                ResultKt.throwOnFailure(obj10);
                grblStatus4 = grblStatus16;
                z4 = true;
                j12 = j19;
                grblReadGateway2 = grblReadGateway3;
                motionPlan9 = motionPlan12;
                z5 = z4;
                grblStatus3 = grblStatus4;
                j10 = j12;
                synchronized (grblReadGateway2.writeLock) {
                    serveQueuedPause$current$172(grblReadGateway2, motionPlan9, j10);
                    grblReadGateway2.queuedPause = false;
                    grblReadGateway2.queuedResume = false;
                    grblReadGateway2.paused = false;
                    grblReadGateway2.holdRequested = false;
                    grblReadGateway2.pausedPosition = null;
                    grblReadGateway2.plannedPauseEndpoint = null;
                    Unit unit1111116 = Unit.INSTANCE;
                    if (!z5) {
                        function15.invoke(grblStatus3);
                        Unit unit1111117 = Unit.INSTANCE;
                    }
                    return Boxing.boxBoolean(false);
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object serveQueuedPause$default(GrblReadGateway grblReadGateway, int i, Function1 function1, Function2 function2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = grblReadGateway.nextLine;
        }
        if ((i2 & 2) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    ((Integer) obj2).intValue();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i2 & 4) != 0) {
            function2 = null;
        }
        return grblReadGateway.serveQueuedPause(i, function1, function2, continuation);
    }

    private static final void serveQueuedPause$current$172(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        grblReadGateway.checkAuthority();
        if (grblReadGateway.plan != motionPlan || !grblReadGateway.queuedPause || grblReadGateway.controllerGeneration != j) {
            throw new IllegalStateException("暂停任务或主板状态已改变".toString());
        }
    }

    static final boolean serveQueuedPause$lambda$178(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:132:0x0583  */
    /* JADX WARN: Code duplicated, block: B:133:0x0592  */
    /* JADX WARN: Code duplicated, block: B:136:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:166:0x0673  */
    /* JADX WARN: Code duplicated, block: B:169:0x067a  */
    /* JADX WARN: Code duplicated, block: B:172:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:175:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:177:0x06c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x06c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:179:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:24:0x0193  */
    /* JADX WARN: Code duplicated, block: B:26:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:32:0x0222  */
    /* JADX WARN: Code duplicated, block: B:34:0x0228  */
    /* JADX WARN: Code duplicated, block: B:37:0x0235  */
    /* JADX WARN: Code duplicated, block: B:38:0x0237  */
    /* JADX WARN: Code duplicated, block: B:45:0x025f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x06a9 -> B:173:0x06ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:174:0x06b0 -> B:23:0x0191). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object serveQueuedPause$stationary$196(com.example.xie.workbench.machine.GrblReadGateway r40, kotlin.jvm.functions.Function2<? super com.example.xie.workbench.machine.MotionPlan, ? super kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblReadGateway.QueuedStopReturn>, ? extends java.lang.Object> r41, com.example.xie.workbench.machine.MotionPlan r42, long r43, java.util.List<java.lang.Double> r45, boolean r46, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r47) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.serveQueuedPause$stationary$196(com.example.xie.workbench.machine.GrblReadGateway, kotlin.jvm.functions.Function2, com.example.xie.workbench.machine.MotionPlan, long, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object serveQueuedPause$stationary$196$default(GrblReadGateway grblReadGateway, Function2 function2, MotionPlan motionPlan, long j, List list, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        return serveQueuedPause$stationary$196(grblReadGateway, function2, motionPlan, j, list, z, continuation);
    }

    static final boolean serveQueuedPause$stationary$196$lambda$185(QueuedStopReturn queuedStopReturn, GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
        return queuedStopReturn.getValid().invoke().booleanValue();
    }

    static final boolean serveQueuedPause$stationary$196$lambda$187(QueuedStopReturn queuedStopReturn, GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
        return queuedStopReturn.getValid().invoke().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object serveQueuedPause$movePen(MotionPlan motionPlan, List<Double> list, GrblReadGateway grblReadGateway, long j, double d, Continuation<? super Unit> continuation) throws IOException {
        serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
        MachineSafety safety = motionPlan.getSafety();
        List listListOf = CollectionsKt.listOf((Object[]) new Double[]{list.get(0), list.get(1), Boxing.boxDouble(d)});
        List<Double> offset = motionPlan.getFrame().getOffset();
        Iterator it = listListOf.iterator();
        Iterator<T> it2 = offset.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(listListOf, 10), CollectionsKt.collectionSizeOrDefault(offset, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(Boxing.boxDouble(((Number) it.next()).doubleValue() + ((Number) it2.next()).doubleValue()));
        }
        if (!safety.contains(arrayList)) {
            throw new IllegalStateException("暂停抬落笔超出任务范围".toString());
        }
        String str = "G1 Z" + MotionPlan.INSTANCE.format(d) + " F" + MotionPlan.INSTANCE.format(motionPlan.getSafety().getZFeed());
        byte[] bArr = new byte[2048];
        long jNanoTime = System.nanoTime() + 8000000000L;
        grblReadGateway.clearMotionBoundary();
        synchronized (grblReadGateway.writeLock) {
            serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
            Long l = (Long) grblReadGateway.diagnosticSession.invoke();
            if (l != null) {
                long jLongValue = l.longValue();
                synchronized (grblReadGateway.diagnosticLock) {
                    Long l2 = (Long) grblReadGateway.diagnosticSession.invoke();
                    if (l2 != null && l2.longValue() == jLongValue) {
                        Long l3 = grblReadGateway.traceSession;
                        if (l3 == null || l3.longValue() != jLongValue) {
                            grblReadGateway.traceSession = Boxing.boxLong(jLongValue);
                            grblReadGateway.recentCommunication.clear();
                            grblReadGateway.lastMotionSent = "未发送";
                            grblReadGateway.tracedStatus = null;
                        }
                        if (grblReadGateway.recentCommunication.size() == 64) {
                            grblReadGateway.recentCommunication.removeFirst();
                        }
                        grblReadGateway.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("暂停维护 " + str)));
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            grblReadGateway.writeMotionBytes(grblReadGateway.checkedMotionBytes(str));
            Unit unit2 = Unit.INSTANCE;
        }
        boolean z = false;
        while (true) {
            JobKt.ensureActive(continuation.getContext());
            serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
            while (!grblReadGateway.lines.isEmpty()) {
                String strRemoveFirst = grblReadGateway.lines.removeFirst();
                if (Intrinsics.areEqual(strRemoveFirst, "ok")) {
                    if (z) {
                        throw new IllegalStateException("暂停维护出现多余应答".toString());
                    }
                    z = true;
                } else if (!grblReadGateway.acceptStatus(strRemoveFirst)) {
                    throw new IOException("暂停维护回复异常：" + strRemoveFirst);
                }
            }
            if (z) {
                if (grblReadGateway.pendingMotionAcks == 0) {
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("Check failed.");
            }
            if (System.nanoTime() >= jNanoTime) {
                throw new IllegalStateException("暂停抬落笔应答超时".toString());
            }
            grblReadGateway.appendBytes(bArr, grblReadGateway.readSerial(bArr, 100));
        }
    }

    public final void hold() {
        requestHold();
        synchronized (this.writeLock) {
            if (this.queuedPause) {
                return;
            }
            if (!getSupportsReliablePause()) {
                throw new IllegalStateException("当前固件不支持可靠暂停，请使用停止并等待当前命令结束".toString());
            }
            if (this.plan != null && !this.stopped) {
                this.paused = true;
                this.resumeDeadline = 0L;
                writeSerial(new byte[]{33}, 1000);
                this.realtimeStatusVersion++;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Object resumeVerified() {
        Object objValueOf;
        synchronized (this.writeLock) {
            checkAuthority();
            if (!this.paused) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.queuedPause) {
                this.queuedResume = true;
                objValueOf = Unit.INSTANCE;
            } else {
                this.resumeDeadline = System.nanoTime() + 8000000000L;
                writeSerial(new byte[]{126}, 1000);
                this.holdRequested = false;
                long j = this.realtimeStatusVersion;
                this.realtimeStatusVersion = 1 + j;
                objValueOf = Long.valueOf(j);
            }
        }
        return objValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean latchStop() {
        boolean z = this.plan != null;
        this.stopped = true;
        this.paused = true;
        this.resumeDeadline = 0L;
        this.pausedPosition = null;
        this.plannedPauseEndpoint = null;
        this.stoppedMachinePosition = null;
        this.boundaryStopping = false;
        this.stoppedAtCommandBoundary = false;
        this.stoppedResetGeneration = null;
        this.stoppedResetFirmware = null;
        this.stopRecoveryFault = null;
        MotionPlan motionPlan = this.plan;
        if (motionPlan != null) {
            this.stoppedPlan = motionPlan;
        }
        this.plan = null;
        this.permit = null;
        this.valid = new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GrblReadGateway.latchStop$lambda$216());
            }
        };
        return z;
    }

    public final boolean abort() {
        boolean z;
        Object objM8696constructorimpl;
        Object objM8696constructorimpl2;
        synchronized (this.writeLock) {
            z = true;
            if (latchStop() && this.dialect.getSupportsRealtimeControl()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    GrblReadGateway grblReadGateway = this;
                    writeStopByte((byte) 33, "紧急保持");
                    objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                boolean zM8703isSuccessimpl = Result.m8703isSuccessimpl(objM8696constructorimpl);
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    GrblReadGateway grblReadGateway2 = this;
                    writeStopByte((byte) 24, "紧急软复位");
                    objM8696constructorimpl2 = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM8696constructorimpl2 = Result.m8696constructorimpl(ResultKt.createFailure(th2));
                }
                boolean zM8703isSuccessimpl2 = Result.m8703isSuccessimpl(objM8696constructorimpl2);
                if (!zM8703isSuccessimpl || !zM8703isSuccessimpl2) {
                    z = false;
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object freshStopStatus(long j, Continuation<? super GrblStatus> continuation) throws Throwable {
        C21091 c21091;
        long j2;
        Mutex mutex;
        int i;
        Mutex mutex2;
        if (continuation instanceof C21091) {
            c21091 = (C21091) continuation;
            if ((c21091.label & Integer.MIN_VALUE) != 0) {
                c21091.label -= Integer.MIN_VALUE;
            } else {
                c21091 = new C21091(continuation);
            }
        } else {
            c21091 = new C21091(continuation);
        }
        Object objWithContext = c21091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c21091.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                Mutex mutex3 = this.gate;
                c21091.L$0 = mutex3;
                c21091.J$0 = j;
                c21091.I$0 = 0;
                c21091.label = 1;
                if (mutex3.lock(null, c21091) != coroutine_suspended) {
                    j2 = j;
                    mutex = mutex3;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = c21091.I$1;
                int i4 = c21091.I$0;
                long j3 = c21091.J$0;
                mutex2 = (Mutex) c21091.L$0;
                try {
                    ResultKt.throwOnFailure(objWithContext);
                    GrblStatus grblStatus = (GrblStatus) objWithContext;
                    mutex2.unlock(null);
                    return grblStatus;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = c21091.I$0;
            j2 = c21091.J$0;
            mutex = (Mutex) c21091.L$0;
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io = Dispatchers.getIO();
            GrblReadGateway$freshStopStatus$2$1 grblReadGateway$freshStopStatus$2$1 = new GrblReadGateway$freshStopStatus$2$1(j2, this, null);
            c21091.L$0 = mutex;
            c21091.J$0 = j2;
            c21091.I$0 = i;
            c21091.I$1 = 0;
            c21091.label = 2;
            objWithContext = BuildersKt.withContext(io, grblReadGateway$freshStopStatus$2$1, c21091);
            if (objWithContext != coroutine_suspended) {
                mutex2 = mutex;
                GrblStatus grblStatus2 = (GrblStatus) objWithContext;
                mutex2.unlock(null);
                return grblStatus2;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:173:0x029a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x028d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x028e, code lost:
    
        r2 = 0;
        r4 = 1;
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0293, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014e, code lost:
    
        r2 = com.example.xie.workbench.machine.GrblReadGateway.Query.MODAL;
        r5 = new com.example.xie.workbench.machine.GrblReadGateway$confirmStoppedInputBoundary$2$response$1(r28, r0, r13);
        r12.L$0 = r6;
        r12.L$1 = r0;
        r10 = r10;
        r12.J$0 = r10;
        r12.J$1 = r13;
        r12.I$0 = r4;
        r12.I$1 = 0;
        r12.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016b, code lost:
    
        r7 = r6;
        r24 = r13;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x018b, code lost:
    
        r2 = exchange$default(r28, r2, r10, null, r5, false, null, "[GC:", null, null, r12, org.opencv.videoio.Videoio.CAP_PROP_XI_SHUTTER_TYPE, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x018f, code lost:
    
        if (r2 != r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0192, code lost:
    
        r0 = r2;
        r4 = r0;
        r6 = r7;
        r2 = r24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [long] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.example.xie.workbench.machine.MotionPlan] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v16, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object confirmStoppedInputBoundary(long r29, long r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.confirmStoppedInputBoundary(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean confirmStoppedInputBoundary$lambda$231$current$222(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        return grblReadGateway.stopped && grblReadGateway.plan == null && motionPlan != null && grblReadGateway.stoppedPlan == motionPlan && grblReadGateway.getRequiresCommandBoundaryStop() && grblReadGateway.controllerGeneration == j && !grblReadGateway.motionWriteFailed && grblReadGateway.stopRecoveryFault == null;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0}, m457l = {1324}, m458m = "invokeSuspend", m459n = {"$this$withContext", "confirmedPause", "stopConfirmed", "boundaryStop", "active", "generation"}, m460s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "J$0"})
    static final class C21182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21182(long j, Continuation<? super C21182> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21182 c21182 = GrblReadGateway.this.new C21182(this.$timeoutMs, continuation);
            c21182.L$0 = obj;
            return c21182;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C21182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:182:0x033e  */
        /* JADX WARN: Code duplicated, block: B:196:0x0378  */
        /* JADX WARN: Code duplicated, block: B:203:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:206:0x0357 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:60:0x00e9 A[Catch: all -> 0x0379, TryCatch #6 {, blocks: (B:14:0x0045, B:16:0x004f, B:18:0x0055, B:20:0x005b, B:22:0x0061, B:24:0x0067, B:29:0x0071, B:32:0x0079, B:34:0x007f, B:36:0x0085, B:38:0x008b, B:40:0x0091, B:42:0x009e, B:44:0x00aa, B:46:0x00bb, B:48:0x00c1, B:53:0x00cc, B:58:0x00d7, B:60:0x00e9, B:62:0x00ef), top: B:210:0x0045 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            long j;
            boolean zLatchStop;
            boolean z;
            Triple triple;
            List<Double> machine;
            Throwable th;
            Ref.BooleanRef booleanRef;
            boolean z2;
            long j2;
            MotionPlan motionPlan;
            MachineSafety safety;
            ModePreferences mode;
            Object obj2;
            GrblReadGateway grblReadGateway;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj3 = GrblReadGateway.this.writeLock;
                GrblReadGateway grblReadGateway2 = GrblReadGateway.this;
                synchronized (obj3) {
                    boolean z3 = (grblReadGateway2.getDialect().getSupportsRealtimeControl() && (!grblReadGateway2.getRequiresCommandBoundaryStop() || (motionPlan = grblReadGateway2.plan) == null || (safety = motionPlan.getSafety()) == null || (mode = safety.getMode()) == null || mode.getLaser())) ? false : true;
                    PausedPosition pausedPosition = grblReadGateway2.pausedPosition;
                    if (pausedPosition != null && z3 && grblReadGateway2.getPaused() && grblReadGateway2.queuedPause && !grblReadGateway2.queuedResume && grblReadGateway2.holdRequested) {
                        j = AnimationKt.MillisToNanos;
                        if (pausedPosition.getPlan() != grblReadGateway2.plan || pausedPosition.getGeneration() != grblReadGateway2.getControllerGeneration() || System.nanoTime() - pausedPosition.getObservedAt() >= 1000000000 || grblReadGateway2.pendingMotionAcks != 0 || grblReadGateway2.motionWriteFailed) {
                        }
                        zLatchStop = grblReadGateway2.latchStop();
                        if (zLatchStop || !z3) {
                            z = false;
                        } else {
                            z = true;
                        }
                        grblReadGateway2.boundaryStopping = z;
                        grblReadGateway2.pausedPosition = null;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(z3);
                        Boolean boolBoxBoolean2 = Boxing.boxBoolean(zLatchStop);
                        if (pausedPosition != null) {
                            machine = pausedPosition.getMachine();
                        } else {
                            machine = null;
                        }
                        triple = new Triple(boolBoxBoolean, boolBoxBoolean2, machine);
                    } else {
                        j = AnimationKt.MillisToNanos;
                    }
                    pausedPosition = null;
                    zLatchStop = grblReadGateway2.latchStop();
                    if (zLatchStop) {
                        z = false;
                    } else {
                        z = false;
                    }
                    grblReadGateway2.boundaryStopping = z;
                    grblReadGateway2.pausedPosition = null;
                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(z3);
                    Boolean boolBoxBoolean4 = Boxing.boxBoolean(zLatchStop);
                    if (pausedPosition != null) {
                        machine = pausedPosition.getMachine();
                    } else {
                        machine = null;
                    }
                    triple = new Triple(boolBoxBoolean3, boolBoxBoolean4, machine);
                }
                boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
                boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
                List list = (List) triple.component3();
                if (!zBooleanValue2) {
                    return Boxing.boxBoolean(true);
                }
                long controllerGeneration = GrblReadGateway.this.getControllerGeneration();
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                GrblReadGateway grblReadGateway3 = GrblReadGateway.this;
                try {
                    if (zBooleanValue) {
                        Long l = (Long) grblReadGateway3.diagnosticSession.invoke();
                        if (l != null) {
                            long jLongValue = l.longValue();
                            synchronized (grblReadGateway3.diagnosticLock) {
                                Long l2 = (Long) grblReadGateway3.diagnosticSession.invoke();
                                if (l2 != null && l2.longValue() == jLongValue) {
                                    Long l3 = grblReadGateway3.traceSession;
                                    if (l3 == null || l3.longValue() != jLongValue) {
                                        grblReadGateway3.traceSession = Boxing.boxLong(jLongValue);
                                        grblReadGateway3.recentCommunication.clear();
                                        grblReadGateway3.lastMotionSent = "未发送";
                                        grblReadGateway3.tracedStatus = null;
                                    }
                                    if (grblReadGateway3.recentCommunication.size() == 64) {
                                        grblReadGateway3.recentCommunication.removeFirst();
                                    }
                                    grblReadGateway3.recentCommunication.addLast((System.nanoTime() / j) + "ms 用户停止：停止发送，等待已发指令全部应答并执行结束；不发送急停保持");
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                        }
                    } else {
                        Object obj4 = grblReadGateway3.writeLock;
                        GrblReadGateway grblReadGateway4 = GrblReadGateway.this;
                        synchronized (obj4) {
                            grblReadGateway4.writeStopByte((byte) 33, "用户停止：保持");
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                    long j3 = this.$timeoutMs;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(list, GrblReadGateway.this, this.$timeoutMs, controllerGeneration, zBooleanValue, null);
                    z2 = zBooleanValue;
                    this.L$0 = coroutineScope;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$2 = booleanRef2;
                    this.Z$0 = z2;
                    this.Z$1 = zBooleanValue2;
                    this.J$0 = controllerGeneration;
                    this.label = 1;
                    if (TimeoutKt.withTimeout(j3, anonymousClass4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef = booleanRef2;
                    j2 = controllerGeneration;
                } catch (Throwable th2) {
                    th = th2;
                    booleanRef = booleanRef2;
                    if (!booleanRef.element) {
                        throw th;
                    }
                    obj2 = GrblReadGateway.this.writeLock;
                    grblReadGateway = GrblReadGateway.this;
                    synchronized (obj2) {
                        grblReadGateway.boundaryStopping = false;
                        grblReadGateway.stoppedPlan = null;
                        if (grblReadGateway.getDialect().getSupportsRealtimeControl()) {
                            Result.Companion companion = Result.INSTANCE;
                            grblReadGateway.writeStopByte((byte) 24, "停止未确认：紧急软复位，禁止回程");
                            Result.m8696constructorimpl(Unit.INSTANCE);
                        }
                        Unit unit3 = Unit.INSTANCE;
                    }
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = this.J$0;
                z2 = this.Z$0;
                booleanRef = (Ref.BooleanRef) this.L$2;
                try {
                    ResultKt.throwOnFailure(obj);
                    j = AnimationKt.MillisToNanos;
                } catch (Throwable th3) {
                    th = th3;
                    if (!booleanRef.element) {
                        throw th;
                    }
                    obj2 = GrblReadGateway.this.writeLock;
                    grblReadGateway = GrblReadGateway.this;
                    synchronized (obj2) {
                        grblReadGateway.boundaryStopping = false;
                        grblReadGateway.stoppedPlan = null;
                        if (grblReadGateway.getDialect().getSupportsRealtimeControl()) {
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                grblReadGateway.writeStopByte((byte) 24, "停止未确认：紧急软复位，禁止回程");
                                Result.m8696constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th4) {
                                Result.Companion companion3 = Result.INSTANCE;
                                Result.m8696constructorimpl(ResultKt.createFailure(th4));
                            }
                        }
                        Unit unit4 = Unit.INSTANCE;
                        throw th;
                    }
                }
            }
            Object obj5 = GrblReadGateway.this.writeLock;
            GrblReadGateway grblReadGateway5 = GrblReadGateway.this;
            synchronized (obj5) {
                if (grblReadGateway5.stopRecoveryFault != null) {
                    String str = grblReadGateway5.stopRecoveryFault;
                    Intrinsics.checkNotNull(str);
                    throw new IllegalStateException(str.toString());
                }
                if (z2) {
                    if (grblReadGateway5.pendingMotionAcks == 0 && !grblReadGateway5.motionWriteFailed && grblReadGateway5.getControllerGeneration() == j2) {
                        grblReadGateway5.stoppedAtCommandBoundary = true;
                        grblReadGateway5.boundaryStopping = false;
                        Long l4 = (Long) grblReadGateway5.diagnosticSession.invoke();
                        if (l4 != null) {
                            long jLongValue2 = l4.longValue();
                            synchronized (grblReadGateway5.diagnosticLock) {
                                Long l5 = (Long) grblReadGateway5.diagnosticSession.invoke();
                                if (l5 != null && l5.longValue() == jLongValue2) {
                                    Long l6 = grblReadGateway5.traceSession;
                                    if (l6 == null || l6.longValue() != jLongValue2) {
                                        grblReadGateway5.traceSession = Boxing.boxLong(jLongValue2);
                                        grblReadGateway5.recentCommunication.clear();
                                        grblReadGateway5.lastMotionSent = "未发送";
                                        grblReadGateway5.tracedStatus = null;
                                    }
                                    if (grblReadGateway5.recentCommunication.size() == 64) {
                                        grblReadGateway5.recentCommunication.removeFirst();
                                    }
                                    grblReadGateway5.recentCommunication.addLast((System.nanoTime() / j) + "ms 用户停止：已确认旧输入处理边界和连续两次空闲停稳；旧任务作废，无需复位");
                                    Unit unit5 = Unit.INSTANCE;
                                }
                            }
                        }
                    } else {
                        throw new IllegalStateException("Check failed.");
                    }
                } else {
                    grblReadGateway5.stoppedResetGeneration = Boxing.boxLong(grblReadGateway5.getControllerGeneration());
                    List list2 = grblReadGateway5.firmwareInformation;
                    grblReadGateway5.stoppedResetFirmware = list2 != null ? CollectionsKt.toList(list2) : null;
                    grblReadGateway5.writeStopByte((byte) 24, "用户停止：停稳后软复位");
                }
                booleanRef.element = true;
                Unit unit6 = Unit.INSTANCE;
            }
            if (!booleanRef.element) {
                Object obj6 = GrblReadGateway.this.writeLock;
                GrblReadGateway grblReadGateway6 = GrblReadGateway.this;
                synchronized (obj6) {
                    grblReadGateway6.boundaryStopping = false;
                    grblReadGateway6.stoppedPlan = null;
                    if (grblReadGateway6.getDialect().getSupportsRealtimeControl()) {
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            grblReadGateway6.writeStopByte((byte) 24, "停止未确认：紧急软复位，禁止回程");
                            Result.m8696constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            Result.Companion companion5 = Result.INSTANCE;
                            Result.m8696constructorimpl(ResultKt.createFailure(th5));
                        }
                    }
                    Unit unit7 = Unit.INSTANCE;
                }
            }
            return Boxing.boxBoolean(true);
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: GrblProtocol.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2$4", m455f = "GrblProtocol.kt", m456i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2}, m457l = {1328, 1335, 1344}, m458m = "invokeSuspend", m459n = {"previous", "stationary", "previous", NotificationCompat.CATEGORY_STATUS, "stationary", "previous", NotificationCompat.CATEGORY_STATUS, "position", "stationary", "accepted", "settled"}, m460s = {"L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "Z$0", "I$1"})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $boundaryStop;
            final /* synthetic */ List<Double> $confirmedPause;
            final /* synthetic */ long $generation;
            final /* synthetic */ long $timeoutMs;
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            boolean Z$0;
            int label;
            final /* synthetic */ GrblReadGateway this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(List<Double> list, GrblReadGateway grblReadGateway, long j, long j2, boolean z, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$confirmedPause = list;
                this.this$0 = grblReadGateway;
                this.$timeoutMs = j;
                this.$generation = j2;
                this.$boundaryStop = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$confirmedPause, this.this$0, this.$timeoutMs, this.$generation, this.$boundaryStop, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:128:0x01d8 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:129:? A[LOOP:0: B:89:0x01a7->B:129:?, LOOP_END, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:91:0x01ad  */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 591
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.C21182.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    public static /* synthetic */ Object stopAfterHold$default(GrblReadGateway grblReadGateway, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 4000;
        }
        return grblReadGateway.stopAfterHold(j, continuation);
    }

    public final Object stopAfterHold(long j, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C21182(j, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean allowsStoppedResetUnlock(MotionPlan parent) {
        Long l;
        return parent != null && this.stopped && this.plan == null && this.stoppedPlan == parent && this.stoppedMachinePosition != null && (l = this.stoppedResetGeneration) != null && l.longValue() + 1 == this.controllerGeneration && this.stopRecoveryFault == null && !StringsKt.isBlank(parent.getPathHash()) && parent.getRecoveryFor() == null && !parent.getSafety().getMode().getLaser();
    }

    /* JADX WARN: Code duplicated, block: B:188:0x05cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x0604  */
    /* JADX WARN: Code duplicated, block: B:202:0x066a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0682  */
    /* JADX WARN: Code duplicated, block: B:212:0x0687  */
    /* JADX WARN: Code duplicated, block: B:276:0x071d  */
    /* JADX WARN: Code duplicated, block: B:304:0x022c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x05cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v126 */
    /* JADX WARN: Type inference failed for: r0v127 */
    /* JADX WARN: Type inference failed for: r0v128 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v71, types: [int] */
    /* JADX WARN: Type inference failed for: r0v75, types: [int] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v63 */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r11v65 */
    /* JADX WARN: Type inference failed for: r11v66 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v57, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32, types: [int] */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x066a -> B:203:0x0674). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object recoverStoppedResetAlarm(com.example.xie.workbench.machine.MotionPlan r34, kotlin.jvm.functions.Function0<java.lang.Boolean> r35, kotlin.coroutines.Continuation<? super kotlin.Unit> r36) {
        /*
            Method dump skipped, instruction units count: 1878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.recoverStoppedResetAlarm(com.example.xie.workbench.machine.MotionPlan, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recoverStoppedResetAlarm$lambda$254$current$234(Function0<Boolean> function0, GrblReadGateway grblReadGateway, long j, MotionPlan motionPlan) {
        return function0.invoke().booleanValue() && grblReadGateway.controllerGeneration == j && grblReadGateway.allowsStoppedResetUnlock(motionPlan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object recoverStoppedResetAlarm$lambda$254$stationary$250(GrblReadGateway grblReadGateway, MotionPlan motionPlan, Function0<Boolean> function0, long j, boolean z, Continuation<? super GrblStatus> continuation) {
        GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1 grblReadGateway$recoverStoppedResetAlarm$2$stationary$1;
        MotionPlan motionPlan2;
        GrblReadGateway grblReadGateway2;
        GrblReadGateway grblReadGateway3;
        Function0<Boolean> function1;
        long j2;
        boolean z2;
        if (continuation instanceof GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1) {
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$1 = (GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1) continuation;
            if ((grblReadGateway$recoverStoppedResetAlarm$2$stationary$1.label & Integer.MIN_VALUE) != 0) {
                grblReadGateway$recoverStoppedResetAlarm$2$stationary$1.label -= Integer.MIN_VALUE;
            } else {
                grblReadGateway$recoverStoppedResetAlarm$2$stationary$1 = new GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1(continuation);
            }
        } else {
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$1 = new GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1(continuation);
        }
        GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1 grblReadGateway$recoverStoppedResetAlarm$2$stationary$2 = grblReadGateway$recoverStoppedResetAlarm$2$stationary$1;
        Object obj = grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Query query = Query.STATUS;
            GrblReadGateway$recoverStoppedResetAlarm$2$stationary$status$1 grblReadGateway$recoverStoppedResetAlarm$2$stationary$status$1 = new GrblReadGateway$recoverStoppedResetAlarm$2$stationary$status$1(function0, grblReadGateway, j, motionPlan);
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.L$0 = grblReadGateway;
            motionPlan2 = motionPlan;
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.L$1 = motionPlan2;
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.L$2 = function0;
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.L$3 = grblReadGateway;
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.J$0 = j;
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.Z$0 = z;
            grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.label = 1;
            Object objExchange$default = exchange$default(grblReadGateway, query, 0L, null, grblReadGateway$recoverStoppedResetAlarm$2$stationary$status$1, false, null, null, null, null, grblReadGateway$recoverStoppedResetAlarm$2$stationary$2, 502, null);
            if (objExchange$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            grblReadGateway2 = grblReadGateway;
            grblReadGateway3 = grblReadGateway2;
            function1 = function0;
            j2 = j;
            obj = objExchange$default;
            z2 = z;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.Z$0;
            j2 = grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.J$0;
            grblReadGateway2 = (GrblReadGateway) grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.L$3;
            function1 = (Function0) grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.L$2;
            MotionPlan motionPlan3 = (MotionPlan) grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.L$1;
            grblReadGateway3 = (GrblReadGateway) grblReadGateway$recoverStoppedResetAlarm$2$stationary$2.L$0;
            ResultKt.throwOnFailure(obj);
            motionPlan2 = motionPlan3;
        }
        GrblStatus status = grblReadGateway2.parseStatus((String) CollectionsKt.single((List) obj));
        if (status == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (!recoverStoppedResetAlarm$lambda$254$current$234(function1, grblReadGateway3, j2, motionPlan2)) {
            String str = grblReadGateway3.stopRecoveryFault;
            if (str == null) {
                str = "停止期间设备状态改变，请重新连接";
            }
            throw new IllegalStateException(str.toString());
        }
        if (status.getInputBlockReason() != null) {
            String inputBlockReason = status.getInputBlockReason();
            Intrinsics.checkNotNull(inputBlockReason);
            throw new IllegalStateException(inputBlockReason.toString());
        }
        if (!Intrinsics.areEqual(status.getState(), "Idle") && (!z2 || !Intrinsics.areEqual(status.getState(), "Alarm"))) {
            String idleBlockReason = status.getIdleBlockReason();
            if (idleBlockReason == null) {
                idleBlockReason = "设备尚未就绪";
            }
            throw new IllegalStateException(idleBlockReason.toString());
        }
        if (!status.getFeedIsZeroOrAbsent()) {
            throw new IllegalStateException("停止后设备仍有速度，禁止回程".toString());
        }
        List<Double> machinePosition = status.getMachinePosition();
        if (machinePosition == null) {
            throw new IllegalArgumentException("停止后缺少有效机器坐标，禁止回程".toString());
        }
        if (machinePosition.size() != 3 || !motionPlan2.getSafety().contains(machinePosition)) {
            throw new IllegalStateException("停止后缺少有效机器坐标，禁止回程".toString());
        }
        grblReadGateway3.verifyStoppedMachinePosition(machinePosition);
        ArrayList workOffset = status.getWorkOffset();
        if (workOffset == null) {
            List<Double> workPosition = status.getWorkPosition();
            if (workPosition != null) {
                List<Double> list = machinePosition;
                List<Double> list2 = workPosition;
                Iterator<T> it = list.iterator();
                Iterator<T> it2 = list2.iterator();
                ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list, 10), CollectionsKt.collectionSizeOrDefault(list2, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList.add(Boxing.boxDouble(((Number) it.next()).doubleValue() - ((Number) it2.next()).doubleValue()));
                }
                workOffset = arrayList;
            } else {
                workOffset = null;
            }
        }
        if (workOffset != null) {
            if (workOffset.size() == 3) {
                List<Pair> listZip = CollectionsKt.zip(workOffset, motionPlan2.getFrame().getOffset());
                if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                    for (Pair pair : listZip) {
                        if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) <= 0.01d) {
                        }
                    }
                }
            }
            throw new IllegalStateException("停止后工作坐标偏移改变，请重新核对笔位".toString());
        }
        return status;
    }

    public final Unit verifyStoppedPosition(MachineFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return verifyStoppedMachinePosition(frame.getMachine());
    }

    private final Unit verifyStoppedMachinePosition(List<Double> current) {
        Unit unit;
        synchronized (this.writeLock) {
            if (this.stopRecoveryFault != null) {
                String str = this.stopRecoveryFault;
                Intrinsics.checkNotNull(str);
                throw new IllegalStateException(str.toString());
            }
            List<Double> list = this.stoppedMachinePosition;
            if (list != null) {
                if (list.size() == current.size()) {
                    List<Pair> listZip = CollectionsKt.zip(list, current);
                    if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                        for (Pair pair : listZip) {
                            if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) <= 0.03d) {
                            }
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                throw new IllegalStateException("停止后机器坐标改变，请重新核对笔位".toString());
            }
            unit = null;
        }
        return unit;
    }

    public final void finishStopInPlace(MotionPlan parent, MachineFrame frame, Function0<Boolean> stillCurrent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(stillCurrent, "stillCurrent");
        synchronized (this.writeLock) {
            if (!this.stopped || this.plan != null || this.stoppedPlan != parent || this.stoppedMachinePosition == null || !stillCurrent.invoke().booleanValue()) {
                throw new IllegalStateException("停止任务或连接已失效".toString());
            }
            if (parent.getSafety().getReturnHome() || StringsKt.isBlank(parent.getPathHash())) {
                throw new IllegalStateException("Check failed.");
            }
            List<Pair> listZip = CollectionsKt.zip(frame.getOffset(), parent.getFrame().getOffset());
            if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                for (Pair pair : listZip) {
                    if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) > 0.01d) {
                        throw new IllegalStateException("停止后工作坐标偏移改变，请重新核对笔位".toString());
                    }
                }
            }
            if (!parent.getSafety().contains(frame.getMachine())) {
                throw new IllegalStateException("停止位置超出任务范围".toString());
            }
            verifyStoppedPosition(frame);
            this.stoppedPlan = null;
            this.stoppedMachinePosition = null;
            this.stopped = false;
            this.paused = false;
            this.resumeDeadline = 0L;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void validateStopRecovery(MotionPlan candidate, MotionPlan parent, WritePermitVerifier.VerifiedPlan verified) {
        if (!Intrinsics.areEqual(candidate.getRecoveryFor(), parent.getId()) || !Intrinsics.areEqual(candidate.getConnectionKey(), parent.getConnectionKey()) || !Intrinsics.areEqual(candidate.getSafety(), parent.getSafety()) || candidate.getIsTrialWrite() != parent.getIsTrialWrite() || !parent.getSafety().getReturnHome()) {
            throw new IllegalStateException("Check failed.");
        }
        MotionPlan motionPlanStopRecovery$app = MotionPlan.INSTANCE.stopRecovery$app(parent, candidate.getFrame());
        if (!Intrinsics.areEqual(candidate.getLines(), motionPlanStopRecovery$app.getLines()) || !Intrinsics.areEqual(candidate.getFinalWork(), motionPlanStopRecovery$app.getFinalWork())) {
            throw new IllegalStateException("Check failed.");
        }
        if (candidate.getIsTrialWrite()) {
            if (verified != null || !Intrinsics.areEqual(candidate.getSourceTextSha256(), TrialWritePolicy.INSTANCE.getTextSha256())) {
                throw new IllegalStateException("Check failed.");
            }
        } else if (verified == null || !Intrinsics.areEqual(verified.getLines(), candidate.getLines()) || !Intrinsics.areEqual(verified.getBinding().getJobId(), candidate.getId()) || !Intrinsics.areEqual(verified.getBinding().getSource(), candidate.getSource()) || !Intrinsics.areEqual(verified.getProgramSha256(), candidate.getHash()) || Instant.now().compareTo(verified.getExpiresAt()) >= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void armStopRecovery(MotionPlan candidate, MotionPlan parent, WritePermitVerifier.VerifiedPlan verified, Function0<Boolean> stillValid) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(stillValid, "stillValid");
        synchronized (this.writeLock) {
            if (!this.stopped || this.plan != null || this.stoppedPlan != parent || this.stoppedMachinePosition == null || !stillValid.invoke().booleanValue()) {
                throw new IllegalStateException("Check failed.");
            }
            verifyStoppedPosition(candidate.getFrame());
            validateStopRecovery(candidate, parent, verified);
            this.stopped = false;
            try {
                if (candidate.getIsTrialWrite()) {
                    armTrial(candidate, stillValid);
                } else {
                    Intrinsics.checkNotNull(verified);
                    arm(candidate, verified, stillValid);
                }
                this.armedStopRecoveryId = candidate.getId();
                this.stoppedPlan = null;
                this.stoppedMachinePosition = null;
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                this.stopped = true;
                throw e;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r3.permit == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finish() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.writeLock
            monitor-enter(r0)
            boolean r1 = r3.stopped     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L49
            com.example.xie.workbench.machine.MotionPlan r1 = r3.plan     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L49
            int r2 = r3.nextLine     // Catch: java.lang.Throwable -> L51
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L51
            java.util.List r1 = r1.getLines()     // Catch: java.lang.Throwable -> L51
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L51
            if (r2 != r1) goto L49
            com.example.xie.workbench.machine.MotionPlan r1 = r3.plan     // Catch: java.lang.Throwable -> L51
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L51
            boolean r1 = r1.getIsTrialWrite()     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L34
            com.example.xie.workbench.machine.MotionPlan r1 = r3.plan     // Catch: java.lang.Throwable -> L51
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L51
            boolean r1 = r1.isLocalControl()     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L34
            com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan r1 = r3.permit     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L49
        L34:
            r1 = 0
            r3.plan = r1     // Catch: java.lang.Throwable -> L51
            r3.permit = r1     // Catch: java.lang.Throwable -> L51
            com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda5 r1 = new com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda5     // Catch: java.lang.Throwable -> L51
            r1.<init>()     // Catch: java.lang.Throwable -> L51
            r3.valid = r1     // Catch: java.lang.Throwable -> L51
            r1 = 0
            r3.paused = r1     // Catch: java.lang.Throwable -> L51
            r3.holdRequested = r1     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L51
            monitor-exit(r0)
            return
        L49:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = "Check failed."
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L51
            throw r3     // Catch: java.lang.Throwable -> L51
        L51:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.finish():void");
    }

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$Companion;", "", "<init>", "()V", "motionCoordinateWords", "Lkotlin/text/Regex;", "getMotionCoordinateWords", "()Lkotlin/text/Regex;", "readOnlyCommands", "", "", "getReadOnlyCommands", "()Ljava/util/Set;", "modalCommands", "getModalCommands", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getMotionCoordinateWords() {
            return GrblReadGateway.motionCoordinateWords;
        }

        public final Set<String> getReadOnlyCommands() {
            return GrblReadGateway.readOnlyCommands;
        }

        public final Set<String> getModalCommands() {
            return GrblReadGateway.modalCommands;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        invalidateInspection();
        this.serial.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeStopByte(byte value, String label) throws IOException {
        Long l = (Long) this.diagnosticSession.invoke();
        if (l != null) {
            long jLongValue = l.longValue();
            synchronized (this.diagnosticLock) {
                Long l2 = (Long) this.diagnosticSession.invoke();
                if (l2 != null && l2.longValue() == jLongValue) {
                    Long l3 = this.traceSession;
                    if (l3 == null || l3.longValue() != jLongValue) {
                        this.traceSession = Long.valueOf(jLongValue);
                        this.recentCommunication.clear();
                        this.lastMotionSent = "未发送";
                        this.tracedStatus = null;
                    }
                    if (this.recentCommunication.size() == 64) {
                        this.recentCommunication.removeFirst();
                    }
                    this.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) label));
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        writeSerial(new byte[]{value}, 500);
    }
}
