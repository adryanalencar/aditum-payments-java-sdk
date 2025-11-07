/*     */ package br.com.aditum.data.v2.enums;
/*     */ 
/*     */ import android.os.Parcel;
/*     */ import android.os.Parcelable;
/*     */ import kotlin.Metadata;
/*     */ import kotlin.UInt;
/*     */ import kotlin.jvm.JvmField;
/*     */ import kotlin.jvm.JvmStatic;
/*     */ import kotlin.jvm.internal.DefaultConstructorMarker;
/*     */ import kotlin.jvm.internal.Intrinsics;
/*     */ import kotlin.jvm.internal.SourceDebugExtension;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\020\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\020\b\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b!\b\001\030\000 02\b\022\004\022\0020\0000\0012\0020\002:\0010B\022\b\002\022\006\020\003\032\0020\004ø\001\000¢\006\002\020\005J\b\020\t\032\0020\nH\026J\026\020\013\032\0020\004ø\001\002ø\001\001ø\001\000¢\006\004\b\f\020\007J\030\020\r\032\0020\0162\006\020\017\032\0020\0202\006\020\021\032\0020\nH\026R\034\020\003\032\0020\004ø\001\000ø\001\001ø\001\002¢\006\n\n\002\020\b\032\004\b\006\020\007j\002\b\022j\002\b\023j\002\b\024j\002\b\025j\002\b\026j\002\b\027j\002\b\030j\002\b\031j\002\b\032j\002\b\033j\002\b\034j\002\b\035j\002\b\036j\002\b\037j\002\b j\002\b!j\002\b\"j\002\b#j\002\b$j\002\b%j\002\b&j\002\b'j\002\b(j\002\b)j\002\b*j\002\b+j\002\b,j\002\b-j\002\b.j\002\b/\002\017\n\002\b\031\n\005\b¡\0360\001\n\002\b!¨\0061"}, d2 = {"Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;", "", "Landroid/os/Parcelable;", "value", "Lkotlin/UInt;", "(Ljava/lang/String;II)V", "getValue-pVg5ArA", "()I", "I", "describeContents", "", "toInt", "toInt-pVg5ArA", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Undefined", "Ddd", "DddRetype", "Phone", "PhoneRetype", "DddAndPhone", "DddAndPhoneRetype", "Cpf", "CpfRetype", "Rg", "RgRetype", "LastFourDigits", "Cvv", "Cnpj", "CnpjRetype", "Month", "Year", "CardNumber", "AbecsRangeEnd", "AutomobileLicensePlate", "AutomobileOdometer", "AutomobileHourmeter", "AutomobileDriverGetClearDataMessageIndex", "AutomobileProductQuantity", "BoardingAmount", "ArbitraryNumber", "ArbitraryText", "CpfOrCnpj", "ClientId", "DocTef", "Companion", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*     */ public enum GetClearDataMessageIndex
/*     */   implements Parcelable {
/*  17 */   Undefined(0),
/*     */ 
/*     */ 
/*     */   
/*  21 */   Ddd(1),
/*     */ 
/*     */ 
/*     */   
/*  25 */   DddRetype(2),
/*     */ 
/*     */ 
/*     */   
/*  29 */   Phone(3),
/*     */ 
/*     */ 
/*     */   
/*  33 */   PhoneRetype(4),
/*     */ 
/*     */ 
/*     */   
/*  37 */   DddAndPhone(5),
/*     */ 
/*     */ 
/*     */   
/*  41 */   DddAndPhoneRetype(6),
/*     */ 
/*     */ 
/*     */   
/*  45 */   Cpf(7),
/*     */ 
/*     */ 
/*     */   
/*  49 */   CpfRetype(8),
/*     */ 
/*     */ 
/*     */   
/*  53 */   Rg(9),
/*     */ 
/*     */ 
/*     */   
/*  57 */   RgRetype(10),
/*     */ 
/*     */ 
/*     */   
/*  61 */   LastFourDigits(11),
/*     */ 
/*     */ 
/*     */   
/*  65 */   Cvv(12),
/*     */ 
/*     */ 
/*     */   
/*  69 */   Cnpj(13),
/*     */ 
/*     */ 
/*     */   
/*  73 */   CnpjRetype(14),
/*     */ 
/*     */ 
/*     */   
/*  77 */   Month(19),
/*     */ 
/*     */ 
/*     */   
/*  81 */   Year(20),
/*     */ 
/*     */ 
/*     */   
/*  85 */   CardNumber(50),
/*     */ 
/*     */ 
/*     */   
/*  89 */   AbecsRangeEnd(65536),
/*     */ 
/*     */ 
/*     */   
/*  93 */   AutomobileLicensePlate(65537),
/*     */ 
/*     */ 
/*     */   
/*  97 */   AutomobileOdometer(65538),
/*     */ 
/*     */ 
/*     */   
/* 101 */   AutomobileHourmeter(65539),
/*     */ 
/*     */ 
/*     */   
/* 105 */   AutomobileDriverGetClearDataMessageIndex(65540),
/*     */ 
/*     */ 
/*     */   
/* 109 */   AutomobileProductQuantity(65541),
/*     */ 
/*     */ 
/*     */   
/* 113 */   BoardingAmount(65542),
/*     */ 
/*     */ 
/*     */   
/* 117 */   ArbitraryNumber(65543),
/*     */ 
/*     */ 
/*     */   
/* 121 */   ArbitraryText(65544),
/*     */ 
/*     */ 
/*     */   
/* 125 */   CpfOrCnpj(65545),
/*     */ 
/*     */ 
/*     */   
/* 129 */   ClientId(65546),
/*     */ 
/*     */ 
/*     */   
/* 133 */   DocTef(65547); @NotNull public static final Companion Companion; private final int value; @JvmField @NotNull public static final Parcelable.Creator<GetClearDataMessageIndex> CREATOR; GetClearDataMessageIndex(int value) { this.value = value; } public final int getValue-pVg5ArA() { return this.value; } public void writeToParcel(@NotNull Parcel parcel, int flags) { Intrinsics.checkNotNullParameter(parcel, "parcel"); parcel.writeInt(this.value); } public int describeContents() { return 0; } public final int toInt-pVg5ArA() { return this.value; } @JvmStatic @NotNull public static final GetClearDataMessageIndex fromInt-WZ4Q5Ns(int value) { return Companion.fromInt-WZ4Q5Ns(value); } static { Companion = new Companion(null);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 171 */     CREATOR = new GetClearDataMessageIndex$Companion$CREATOR$1(); } @JvmStatic @NotNull public static final GetClearDataMessageIndex fromUInt-WZ4Q5Ns(int value) { return Companion.fromUInt-WZ4Q5Ns(value); } @JvmStatic @NotNull public static final GetClearDataMessageIndex fromLong(long value) { return Companion.fromLong(value); } @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\002\b\002\n\002\030\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\003\n\002\020\t\n\002\b\003\b\003\030\0002\0020\001B\007\b\002¢\006\002\020\002J\035\020\006\032\0020\0052\006\020\007\032\0020\bH\007ø\001\000ø\001\001¢\006\004\b\t\020\nJ\020\020\013\032\0020\0052\006\020\007\032\0020\fH\007J\035\020\r\032\0020\0052\006\020\007\032\0020\bH\007ø\001\000ø\001\001¢\006\004\b\016\020\nR\026\020\003\032\b\022\004\022\0020\0050\0048\006X\004¢\006\002\n\000\002\013\n\005\b¡\0360\001\n\002\b\031¨\006\017"}, d2 = {"Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;", "fromInt", "value", "Lkotlin/UInt;", "fromInt-WZ4Q5Ns", "(I)Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;", "fromLong", "", "fromUInt", "fromUInt-WZ4Q5Ns", "AditumSdkIntegration-2.3.7-App2App.763915_release"}) @SourceDebugExtension({"SMAP\nGetClearDataMessageIndex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetClearDataMessageIndex.kt\nbr/com/aditum/data/v2/enums/GetClearDataMessageIndex$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,183:1\n1282#2,2:184\n*S KotlinDebug\n*F\n+ 1 GetClearDataMessageIndex.kt\nbr/com/aditum/data/v2/enums/GetClearDataMessageIndex$Companion\n*L\n157#1:184,2\n*E\n"}) public static final class Companion {
/*     */     private Companion() {} @JvmStatic @NotNull public final GetClearDataMessageIndex fromInt-WZ4Q5Ns(int value) { // Byte code:
/*     */       //   0: invokestatic values : ()[Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;
/*     */       //   3: astore_2
/*     */       //   4: iconst_0
/*     */       //   5: istore_3
/*     */       //   6: iconst_0
/*     */       //   7: istore #4
/*     */       //   9: aload_2
/*     */       //   10: arraylength
/*     */       //   11: istore #5
/*     */       //   13: iload #4
/*     */       //   15: iload #5
/*     */       //   17: if_icmpge -> 61
/*     */       //   20: aload_2
/*     */       //   21: iload #4
/*     */       //   23: aaload
/*     */       //   24: astore #6
/*     */       //   26: aload #6
/*     */       //   28: astore #7
/*     */       //   30: iconst_0
/*     */       //   31: istore #8
/*     */       //   33: aload #7
/*     */       //   35: invokevirtual getValue-pVg5ArA : ()I
/*     */       //   38: iload_1
/*     */       //   39: if_icmpne -> 46
/*     */       //   42: iconst_1
/*     */       //   43: goto -> 47
/*     */       //   46: iconst_0
/*     */       //   47: ifeq -> 55
/*     */       //   50: aload #6
/*     */       //   52: goto -> 62
/*     */       //   55: iinc #4, 1
/*     */       //   58: goto -> 13
/*     */       //   61: aconst_null
/*     */       //   62: dup
/*     */       //   63: ifnonnull -> 70
/*     */       //   66: pop
/*     */       //   67: getstatic br/com/aditum/data/v2/enums/GetClearDataMessageIndex.Undefined : Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;
/*     */       //   70: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #157	-> 0
/*     */       //   #184	-> 6
/*     */       //   #157	-> 33
/*     */       //   #184	-> 47
/*     */       //   #185	-> 61
/*     */       //   #157	-> 62
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   33	14	8	$i$a$-firstOrNull-GetClearDataMessageIndex$Companion$fromInt$1	I
/*     */       //   30	17	7	it	Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;
/*     */       //   26	29	6	element$iv	Ljava/lang/Object;
/*     */       //   6	56	3	$i$f$firstOrNull	I
/*     */       //   4	58	2	$this$firstOrNull$iv	[Ljava/lang/Object;
/*     */       //   0	71	0	this	Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex$Companion;
/*     */       //   0	71	1	value	I } @JvmStatic @NotNull public final GetClearDataMessageIndex fromUInt-WZ4Q5Ns(int value) { return fromInt-WZ4Q5Ns(value); } @JvmStatic @NotNull public final GetClearDataMessageIndex fromLong(long value) { return fromUInt-WZ4Q5Ns(UInt.constructor-impl((int)value)); } } @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000%\n\000\n\002\030\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\021\n\000\n\002\020\b\n\002\b\002*\001\000\b\n\030\0002\b\022\004\022\0020\0020\001J\020\020\003\032\0020\0022\006\020\004\032\0020\005H\026J\035\020\006\032\n\022\006\022\004\030\0010\0020\0072\006\020\b\032\0020\tH\026¢\006\002\020\n¨\006\013"}, d2 = {"br/com/aditum/data/v2/enums/GetClearDataMessageIndex$Companion$CREATOR$1", "Landroid/os/Parcelable$Creator;", "Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;", "AditumSdkIntegration-2.3.7-App2App.763915_release"}) public static final class GetClearDataMessageIndex$Companion$CREATOR$1 implements Parcelable.Creator<GetClearDataMessageIndex> {
/* 173 */     @NotNull public GetClearDataMessageIndex createFromParcel(@NotNull Parcel parcel) { Intrinsics.checkNotNullParameter(parcel, "parcel"); return GetClearDataMessageIndex.Companion.fromInt-WZ4Q5Ns(UInt.constructor-impl(parcel.readInt())); }
/*     */     
/*     */     @NotNull
/*     */     public GetClearDataMessageIndex[] newArray(int size) {
/* 177 */       return new GetClearDataMessageIndex[size];
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/enums/GetClearDataMessageIndex.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */