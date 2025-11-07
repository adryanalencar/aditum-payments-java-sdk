/*    */ package br.com.aditum.data.v2.model.report;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import android.os.Parcelable;
/*    */ import br.com.aditum.data.v2.model.payment.SummarizedPayment;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import kotlin.Metadata;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000J\n\002\030\002\n\002\030\002\n\000\n\002\020\t\n\002\b\006\n\002\030\002\n\002\030\002\n\002\030\002\n\002\b\034\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\002\n\002\020\016\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B[\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\003\022\b\b\002\020\005\032\0020\003\022\b\b\002\020\006\032\0020\003\022\b\b\002\020\007\032\0020\003\022\b\b\002\020\b\032\0020\003\022\030\b\002\020\t\032\022\022\004\022\0020\0130\nj\b\022\004\022\0020\013`\f¢\006\002\020\rJ\t\020 \032\0020\003HÆ\003J\t\020!\032\0020\003HÆ\003J\t\020\"\032\0020\003HÆ\003J\t\020#\032\0020\003HÆ\003J\t\020$\032\0020\003HÆ\003J\t\020%\032\0020\003HÆ\003J\031\020&\032\022\022\004\022\0020\0130\nj\b\022\004\022\0020\013`\fHÆ\003J_\020'\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0032\b\b\002\020\b\032\0020\0032\030\b\002\020\t\032\022\022\004\022\0020\0130\nj\b\022\004\022\0020\013`\fHÆ\001J\t\020(\032\0020)HÖ\001J\023\020*\032\0020+2\b\020,\032\004\030\0010-HÖ\003J\t\020.\032\0020)HÖ\001J\t\020/\032\00200HÖ\001J\031\0201\032\002022\006\0203\032\002042\006\0205\032\0020)HÖ\001R\032\020\002\032\0020\003X\016¢\006\016\n\000\032\004\b\016\020\017\"\004\b\020\020\021R\032\020\005\032\0020\003X\016¢\006\016\n\000\032\004\b\022\020\017\"\004\b\023\020\021R\032\020\006\032\0020\003X\016¢\006\016\n\000\032\004\b\024\020\017\"\004\b\025\020\021R\032\020\b\032\0020\003X\016¢\006\016\n\000\032\004\b\026\020\017\"\004\b\027\020\021R\032\020\007\032\0020\003X\016¢\006\016\n\000\032\004\b\030\020\017\"\004\b\031\020\021R\032\020\004\032\0020\003X\016¢\006\016\n\000\032\004\b\032\020\017\"\004\b\033\020\021R*\020\t\032\022\022\004\022\0020\0130\nj\b\022\004\022\0020\013`\fX\016¢\006\016\n\000\032\004\b\034\020\035\"\004\b\036\020\037¨\0066"}, d2 = {"Lbr/com/aditum/data/v2/model/report/ReportResponse;", "Landroid/os/Parcelable;", "totalAuthorizedAmount", "", "totalPreAuthorizedAmount", "totalCanceledAmount", "totalNumberAuthorized", "totalNumberPreAuthorized", "totalNumberCanceled", "transactions", "Ljava/util/ArrayList;", "Lbr/com/aditum/data/v2/model/payment/SummarizedPayment;", "Lkotlin/collections/ArrayList;", "(JJJJJJLjava/util/ArrayList;)V", "getTotalAuthorizedAmount", "()J", "setTotalAuthorizedAmount", "(J)V", "getTotalCanceledAmount", "setTotalCanceledAmount", "getTotalNumberAuthorized", "setTotalNumberAuthorized", "getTotalNumberCanceled", "setTotalNumberCanceled", "getTotalNumberPreAuthorized", "setTotalNumberPreAuthorized", "getTotalPreAuthorizedAmount", "setTotalPreAuthorizedAmount", "getTransactions", "()Ljava/util/ArrayList;", "setTransactions", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class ReportResponse implements Parcelable {
/*    */   private long totalAuthorizedAmount;
/*    */   private long totalPreAuthorizedAmount;
/*    */   private long totalCanceledAmount;
/*    */   private long totalNumberAuthorized;
/*    */   private long totalNumberPreAuthorized;
/*    */   private long totalNumberCanceled;
/*    */   @NotNull
/*    */   private ArrayList<SummarizedPayment> transactions;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<ReportResponse> CREATOR = new Creator();
/*    */   
/* 26 */   public ReportResponse(long totalAuthorizedAmount, long totalPreAuthorizedAmount, long totalCanceledAmount, long totalNumberAuthorized, long totalNumberPreAuthorized, long totalNumberCanceled, @NotNull ArrayList<SummarizedPayment> transactions) { this.totalAuthorizedAmount = totalAuthorizedAmount;
/* 27 */     this.totalPreAuthorizedAmount = totalPreAuthorizedAmount;
/* 28 */     this.totalCanceledAmount = totalCanceledAmount;
/* 29 */     this.totalNumberAuthorized = totalNumberAuthorized;
/* 30 */     this.totalNumberPreAuthorized = totalNumberPreAuthorized;
/* 31 */     this.totalNumberCanceled = totalNumberCanceled;
/* 32 */     this.transactions = transactions; } public final long getTotalAuthorizedAmount() { return this.totalAuthorizedAmount; } public final void setTotalAuthorizedAmount(long <set-?>) { this.totalAuthorizedAmount = <set-?>; } public final long getTotalPreAuthorizedAmount() { return this.totalPreAuthorizedAmount; } public final void setTotalPreAuthorizedAmount(long <set-?>) { this.totalPreAuthorizedAmount = <set-?>; } public final long getTotalCanceledAmount() { return this.totalCanceledAmount; } public final void setTotalCanceledAmount(long <set-?>) { this.totalCanceledAmount = <set-?>; } @NotNull public final ArrayList<SummarizedPayment> getTransactions() { return this.transactions; } public final long getTotalNumberAuthorized() { return this.totalNumberAuthorized; } public final void setTotalNumberAuthorized(long <set-?>) { this.totalNumberAuthorized = <set-?>; } public final long getTotalNumberPreAuthorized() { return this.totalNumberPreAuthorized; } public final void setTotalNumberPreAuthorized(long <set-?>) { this.totalNumberPreAuthorized = <set-?>; } public final long getTotalNumberCanceled() { return this.totalNumberCanceled; } public final void setTotalNumberCanceled(long <set-?>) { this.totalNumberCanceled = <set-?>; } public final void setTransactions(@NotNull ArrayList<SummarizedPayment> <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.transactions = <set-?>; }
/*    */ 
/*    */   
/*    */   public final long component1() {
/*    */     return this.totalAuthorizedAmount;
/*    */   }
/*    */   
/*    */   public final long component2() {
/*    */     return this.totalPreAuthorizedAmount;
/*    */   }
/*    */   
/*    */   public final long component3() {
/*    */     return this.totalCanceledAmount;
/*    */   }
/*    */   
/*    */   public final long component4() {
/*    */     return this.totalNumberAuthorized;
/*    */   }
/*    */   
/*    */   public final long component5() {
/*    */     return this.totalNumberPreAuthorized;
/*    */   }
/*    */   
/*    */   public final long component6() {
/*    */     return this.totalNumberCanceled;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final ArrayList<SummarizedPayment> component7() {
/*    */     return this.transactions;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final ReportResponse copy(long totalAuthorizedAmount, long totalPreAuthorizedAmount, long totalCanceledAmount, long totalNumberAuthorized, long totalNumberPreAuthorized, long totalNumberCanceled, @NotNull ArrayList<SummarizedPayment> transactions) {
/*    */     Intrinsics.checkNotNullParameter(transactions, "transactions");
/*    */     return new ReportResponse(totalAuthorizedAmount, totalPreAuthorizedAmount, totalCanceledAmount, totalNumberAuthorized, totalNumberPreAuthorized, totalNumberCanceled, transactions);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "ReportResponse(totalAuthorizedAmount=" + this.totalAuthorizedAmount + ", totalPreAuthorizedAmount=" + this.totalPreAuthorizedAmount + ", totalCanceledAmount=" + this.totalCanceledAmount + ", totalNumberAuthorized=" + this.totalNumberAuthorized + ", totalNumberPreAuthorized=" + this.totalNumberPreAuthorized + ", totalNumberCanceled=" + this.totalNumberCanceled + ", transactions=" + this.transactions + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = Long.hashCode(this.totalAuthorizedAmount);
/*    */     result = result * 31 + Long.hashCode(this.totalPreAuthorizedAmount);
/*    */     result = result * 31 + Long.hashCode(this.totalCanceledAmount);
/*    */     result = result * 31 + Long.hashCode(this.totalNumberAuthorized);
/*    */     result = result * 31 + Long.hashCode(this.totalNumberPreAuthorized);
/*    */     result = result * 31 + Long.hashCode(this.totalNumberCanceled);
/*    */     return result * 31 + this.transactions.hashCode();
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof ReportResponse))
/*    */       return false; 
/*    */     ReportResponse reportResponse = (ReportResponse)other;
/*    */     return (this.totalAuthorizedAmount != reportResponse.totalAuthorizedAmount) ? false : ((this.totalPreAuthorizedAmount != reportResponse.totalPreAuthorizedAmount) ? false : ((this.totalCanceledAmount != reportResponse.totalCanceledAmount) ? false : ((this.totalNumberAuthorized != reportResponse.totalNumberAuthorized) ? false : ((this.totalNumberPreAuthorized != reportResponse.totalNumberPreAuthorized) ? false : ((this.totalNumberCanceled != reportResponse.totalNumberCanceled) ? false : (!!Intrinsics.areEqual(this.transactions, reportResponse.transactions)))))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeLong(this.totalAuthorizedAmount);
/*    */     out.writeLong(this.totalPreAuthorizedAmount);
/*    */     out.writeLong(this.totalCanceledAmount);
/*    */     out.writeLong(this.totalNumberAuthorized);
/*    */     out.writeLong(this.totalNumberPreAuthorized);
/*    */     out.writeLong(this.totalNumberCanceled);
/*    */     ArrayList<SummarizedPayment> arrayList = this.transactions;
/*    */     out.writeInt(arrayList.size());
/*    */     Iterator<SummarizedPayment> iterator = arrayList.iterator();
/*    */     while (iterator.hasNext())
/*    */       ((SummarizedPayment)iterator.next()).writeToParcel(out, flags); 
/*    */   }
/*    */   
/*    */   public ReportResponse() {
/*    */     this(0L, 0L, 0L, 0L, 0L, 0L, null, 127, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<ReportResponse> {
/*    */     @NotNull
/*    */     public final ReportResponse[] newArray(int size) {
/*    */       return new ReportResponse[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final ReportResponse createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       int i = parcel.readInt();
/*    */       ArrayList<Object> arrayList1 = new ArrayList(i);
/*    */       int j = 0;
/*    */       long l6 = parcel.readLong();
/*    */       long l5 = parcel.readLong();
/*    */       long l4 = parcel.readLong();
/*    */       long l3 = parcel.readLong();
/*    */       long l2 = parcel.readLong();
/*    */       long l1 = parcel.readLong();
/*    */       while (j != i) {
/*    */         arrayList1.add(SummarizedPayment.CREATOR.createFromParcel(parcel));
/*    */         j++;
/*    */       } 
/*    */       ArrayList<Object> arrayList2 = arrayList1;
/*    */       long l7 = l6;
/*    */       long l8 = l5;
/*    */       long l9 = l4;
/*    */       long l10 = l3;
/*    */       long l11 = l2;
/*    */       long l12 = l1;
/*    */       return new ReportResponse(l12, l11, l10, l9, l8, l7, (ArrayList)arrayList2);
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/report/ReportResponse.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */