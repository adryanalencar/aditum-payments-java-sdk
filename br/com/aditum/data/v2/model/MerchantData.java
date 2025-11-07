/*    */ package br.com.aditum.data.v2.model;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000D\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\003\n\002\020\013\n\002\b\006\n\002\020 \n\002\030\002\n\002\b'\n\002\020\b\n\002\b\002\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001Bw\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\003\022\n\b\002\020\005\032\004\030\0010\003\022\b\b\002\020\006\032\0020\007\022\b\b\002\020\b\032\0020\007\022\b\b\002\020\t\032\0020\007\022\b\b\002\020\n\032\0020\007\022\b\b\002\020\013\032\0020\007\022\b\b\002\020\f\032\0020\007\022\020\b\002\020\r\032\n\022\004\022\0020\017\030\0010\016¢\006\002\020\020J\013\020+\032\004\030\0010\003HÆ\003J\021\020,\032\n\022\004\022\0020\017\030\0010\016HÆ\003J\013\020-\032\004\030\0010\003HÆ\003J\013\020.\032\004\030\0010\003HÆ\003J\t\020/\032\0020\007HÆ\003J\t\0200\032\0020\007HÆ\003J\t\0201\032\0020\007HÆ\003J\t\0202\032\0020\007HÆ\003J\t\0203\032\0020\007HÆ\003J\t\0204\032\0020\007HÆ\003J{\0205\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\0032\n\b\002\020\005\032\004\030\0010\0032\b\b\002\020\006\032\0020\0072\b\b\002\020\b\032\0020\0072\b\b\002\020\t\032\0020\0072\b\b\002\020\n\032\0020\0072\b\b\002\020\013\032\0020\0072\b\b\002\020\f\032\0020\0072\020\b\002\020\r\032\n\022\004\022\0020\017\030\0010\016HÆ\001J\t\0206\032\00207HÖ\001J\023\0208\032\0020\0072\b\0209\032\004\030\0010:HÖ\003J\t\020;\032\00207HÖ\001J\t\020<\032\0020\003HÖ\001J\031\020=\032\0020>2\006\020?\032\0020@2\006\020A\032\00207HÖ\001R\032\020\013\032\0020\007X\016¢\006\016\n\000\032\004\b\021\020\022\"\004\b\023\020\024R\032\020\n\032\0020\007X\016¢\006\016\n\000\032\004\b\025\020\022\"\004\b\026\020\024R\034\020\005\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\027\020\030\"\004\b\031\020\032R\034\020\004\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\033\020\030\"\004\b\034\020\032R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\035\020\030\"\004\b\036\020\032R\032\020\006\032\0020\007X\016¢\006\016\n\000\032\004\b\037\020\022\"\004\b \020\024R\"\020\r\032\n\022\004\022\0020\017\030\0010\016X\016¢\006\016\n\000\032\004\b!\020\"\"\004\b#\020$R\032\020\b\032\0020\007X\016¢\006\016\n\000\032\004\b%\020\022\"\004\b&\020\024R\032\020\t\032\0020\007X\016¢\006\016\n\000\032\004\b'\020\022\"\004\b(\020\024R\032\020\f\032\0020\007X\016¢\006\016\n\000\032\004\b)\020\022\"\004\b*\020\024¨\006B"}, d2 = {"Lbr/com/aditum/data/v2/model/MerchantData;", "Landroid/os/Parcelable;", "id", "", "fantasyName", "document", "incrementalPreAuthorizationEnabled", "", "preAuthorizationEnabled", "preAuthorizationInstallmentEnabled", "contaclessEnabled", "allowPartialCancel", "typedPanEnabled", "paymentScheme", "", "Lbr/com/aditum/data/v2/model/payment/PaymentScheme;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZLjava/util/List;)V", "getAllowPartialCancel", "()Z", "setAllowPartialCancel", "(Z)V", "getContaclessEnabled", "setContaclessEnabled", "getDocument", "()Ljava/lang/String;", "setDocument", "(Ljava/lang/String;)V", "getFantasyName", "setFantasyName", "getId", "setId", "getIncrementalPreAuthorizationEnabled", "setIncrementalPreAuthorizationEnabled", "getPaymentScheme", "()Ljava/util/List;", "setPaymentScheme", "(Ljava/util/List;)V", "getPreAuthorizationEnabled", "setPreAuthorizationEnabled", "getPreAuthorizationInstallmentEnabled", "setPreAuthorizationInstallmentEnabled", "getTypedPanEnabled", "setTypedPanEnabled", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class MerchantData implements Parcelable {
/*    */   @Nullable
/*    */   private String id;
/*    */   @Nullable
/*    */   private String fantasyName;
/*    */   @Nullable
/*    */   private String document;
/*    */   private boolean incrementalPreAuthorizationEnabled;
/*    */   private boolean preAuthorizationEnabled;
/*    */   private boolean preAuthorizationInstallmentEnabled;
/*    */   private boolean contaclessEnabled;
/*    */   private boolean allowPartialCancel;
/*    */   private boolean typedPanEnabled;
/*    */   @Nullable
/*    */   private List<PaymentScheme> paymentScheme;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<MerchantData> CREATOR = new Creator();
/*    */   
/* 26 */   public MerchantData(@Nullable String id, @Nullable String fantasyName, @Nullable String document, boolean incrementalPreAuthorizationEnabled, boolean preAuthorizationEnabled, boolean preAuthorizationInstallmentEnabled, boolean contaclessEnabled, boolean allowPartialCancel, boolean typedPanEnabled, @Nullable List<PaymentScheme> paymentScheme) { this.id = id;
/* 27 */     this.fantasyName = fantasyName;
/* 28 */     this.document = document;
/* 29 */     this.incrementalPreAuthorizationEnabled = incrementalPreAuthorizationEnabled;
/* 30 */     this.preAuthorizationEnabled = preAuthorizationEnabled;
/* 31 */     this.preAuthorizationInstallmentEnabled = preAuthorizationInstallmentEnabled;
/* 32 */     this.contaclessEnabled = contaclessEnabled;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 40 */     this.allowPartialCancel = allowPartialCancel;
/* 41 */     this.typedPanEnabled = typedPanEnabled;
/* 42 */     this.paymentScheme = paymentScheme; } @Nullable public final String getId() { return this.id; } public final void setId(@Nullable String <set-?>) { this.id = <set-?>; } @Nullable public final String getFantasyName() { return this.fantasyName; } public final void setFantasyName(@Nullable String <set-?>) { this.fantasyName = <set-?>; } @Nullable public final String getDocument() { return this.document; } public final void setDocument(@Nullable String <set-?>) { this.document = <set-?>; } public final boolean getIncrementalPreAuthorizationEnabled() { return this.incrementalPreAuthorizationEnabled; } public final void setIncrementalPreAuthorizationEnabled(boolean <set-?>) { this.incrementalPreAuthorizationEnabled = <set-?>; } public final boolean getPreAuthorizationEnabled() { return this.preAuthorizationEnabled; } @Nullable public final List<PaymentScheme> getPaymentScheme() { return this.paymentScheme; } public final void setPreAuthorizationEnabled(boolean <set-?>) { this.preAuthorizationEnabled = <set-?>; } public final boolean getPreAuthorizationInstallmentEnabled() { return this.preAuthorizationInstallmentEnabled; } public final void setPreAuthorizationInstallmentEnabled(boolean <set-?>) { this.preAuthorizationInstallmentEnabled = <set-?>; } public final boolean getContaclessEnabled() { return this.contaclessEnabled; } public final void setContaclessEnabled(boolean <set-?>) { this.contaclessEnabled = <set-?>; } public final boolean getAllowPartialCancel() { return this.allowPartialCancel; } public final void setAllowPartialCancel(boolean <set-?>) { this.allowPartialCancel = <set-?>; } public final boolean getTypedPanEnabled() { return this.typedPanEnabled; } public final void setTypedPanEnabled(boolean <set-?>) { this.typedPanEnabled = <set-?>; } public final void setPaymentScheme(@Nullable List<PaymentScheme> <set-?>) { this.paymentScheme = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final String component1() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component2() {
/*    */     return this.fantasyName;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component3() {
/*    */     return this.document;
/*    */   }
/*    */   
/*    */   public final boolean component4() {
/*    */     return this.incrementalPreAuthorizationEnabled;
/*    */   }
/*    */   
/*    */   public final boolean component5() {
/*    */     return this.preAuthorizationEnabled;
/*    */   }
/*    */   
/*    */   public final boolean component6() {
/*    */     return this.preAuthorizationInstallmentEnabled;
/*    */   }
/*    */   
/*    */   public final boolean component7() {
/*    */     return this.contaclessEnabled;
/*    */   }
/*    */   
/*    */   public final boolean component8() {
/*    */     return this.allowPartialCancel;
/*    */   }
/*    */   
/*    */   public final boolean component9() {
/*    */     return this.typedPanEnabled;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final List<PaymentScheme> component10() {
/*    */     return this.paymentScheme;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final MerchantData copy(@Nullable String id, @Nullable String fantasyName, @Nullable String document, boolean incrementalPreAuthorizationEnabled, boolean preAuthorizationEnabled, boolean preAuthorizationInstallmentEnabled, boolean contaclessEnabled, boolean allowPartialCancel, boolean typedPanEnabled, @Nullable List<PaymentScheme> paymentScheme) {
/*    */     return new MerchantData(id, fantasyName, document, incrementalPreAuthorizationEnabled, preAuthorizationEnabled, preAuthorizationInstallmentEnabled, contaclessEnabled, allowPartialCancel, typedPanEnabled, paymentScheme);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "MerchantData(id=" + this.id + ", fantasyName=" + this.fantasyName + ", document=" + this.document + ", incrementalPreAuthorizationEnabled=" + this.incrementalPreAuthorizationEnabled + ", preAuthorizationEnabled=" + this.preAuthorizationEnabled + ", preAuthorizationInstallmentEnabled=" + this.preAuthorizationInstallmentEnabled + ", contaclessEnabled=" + this.contaclessEnabled + ", allowPartialCancel=" + this.allowPartialCancel + ", typedPanEnabled=" + this.typedPanEnabled + ", paymentScheme=" + this.paymentScheme + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.id == null) ? 0 : this.id.hashCode();
/*    */     result = result * 31 + ((this.fantasyName == null) ? 0 : this.fantasyName.hashCode());
/*    */     result = result * 31 + ((this.document == null) ? 0 : this.document.hashCode());
/*    */     if (this.incrementalPreAuthorizationEnabled);
/*    */     result = result * 31 + 1;
/*    */     if (this.preAuthorizationEnabled);
/*    */     result = result * 31 + 1;
/*    */     if (this.preAuthorizationInstallmentEnabled);
/*    */     result = result * 31 + 1;
/*    */     if (this.contaclessEnabled);
/*    */     result = result * 31 + 1;
/*    */     if (this.allowPartialCancel);
/*    */     result = result * 31 + 1;
/*    */     if (this.typedPanEnabled);
/*    */     result = result * 31 + 1;
/*    */     return result * 31 + ((this.paymentScheme == null) ? 0 : this.paymentScheme.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof MerchantData))
/*    */       return false; 
/*    */     MerchantData merchantData = (MerchantData)other;
/*    */     return !Intrinsics.areEqual(this.id, merchantData.id) ? false : (!Intrinsics.areEqual(this.fantasyName, merchantData.fantasyName) ? false : (!Intrinsics.areEqual(this.document, merchantData.document) ? false : ((this.incrementalPreAuthorizationEnabled != merchantData.incrementalPreAuthorizationEnabled) ? false : ((this.preAuthorizationEnabled != merchantData.preAuthorizationEnabled) ? false : ((this.preAuthorizationInstallmentEnabled != merchantData.preAuthorizationInstallmentEnabled) ? false : ((this.contaclessEnabled != merchantData.contaclessEnabled) ? false : ((this.allowPartialCancel != merchantData.allowPartialCancel) ? false : ((this.typedPanEnabled != merchantData.typedPanEnabled) ? false : (!!Intrinsics.areEqual(this.paymentScheme, merchantData.paymentScheme))))))))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeString(this.id);
/*    */     out.writeString(this.fantasyName);
/*    */     out.writeString(this.document);
/*    */     out.writeInt(this.incrementalPreAuthorizationEnabled ? 1 : 0);
/*    */     out.writeInt(this.preAuthorizationEnabled ? 1 : 0);
/*    */     out.writeInt(this.preAuthorizationInstallmentEnabled ? 1 : 0);
/*    */     out.writeInt(this.contaclessEnabled ? 1 : 0);
/*    */     out.writeInt(this.allowPartialCancel ? 1 : 0);
/*    */     out.writeInt(this.typedPanEnabled ? 1 : 0);
/*    */     List<PaymentScheme> list = this.paymentScheme;
/*    */     if (list == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(list.size());
/*    */       Iterator<PaymentScheme> iterator = list.iterator();
/*    */       while (iterator.hasNext())
/*    */         ((PaymentScheme)iterator.next()).writeToParcel(out, flags); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public MerchantData() {
/*    */     this(null, null, null, false, false, false, false, false, false, null, 1023, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<MerchantData> {
/*    */     @NotNull
/*    */     public final MerchantData[] newArray(int size) {
/*    */       return new MerchantData[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final MerchantData createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       int i = parcel.readInt();
/*    */       ArrayList<Object> arrayList1 = new ArrayList(i);
/*    */       int j = 0;
/*    */       boolean bool6 = (parcel.readInt() != 0) ? true : false;
/*    */       boolean bool5 = (parcel.readInt() != 0) ? true : false;
/*    */       boolean bool4 = (parcel.readInt() != 0) ? true : false;
/*    */       boolean bool3 = (parcel.readInt() != 0) ? true : false;
/*    */       boolean bool2 = (parcel.readInt() != 0) ? true : false;
/*    */       boolean bool1 = (parcel.readInt() != 0) ? true : false;
/*    */       String str3 = parcel.readString();
/*    */       String str2 = parcel.readString();
/*    */       String str1 = parcel.readString();
/*    */       while (j != i) {
/*    */         arrayList1.add(PaymentScheme.CREATOR.createFromParcel(parcel));
/*    */         j++;
/*    */       } 
/*    */       ArrayList<Object> arrayList2 = (parcel.readInt() == 0) ? null : arrayList1;
/*    */       boolean bool7 = bool6;
/*    */       boolean bool8 = bool5;
/*    */       boolean bool9 = bool4;
/*    */       boolean bool10 = bool3;
/*    */       boolean bool11 = bool2;
/*    */       boolean bool12 = bool1;
/*    */       String str4 = str3;
/*    */       String str5 = str2;
/*    */       String str6 = str1;
/*    */       return new MerchantData(str6, str5, str4, bool12, bool11, bool10, bool9, bool8, bool7, arrayList2);
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/MerchantData.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */