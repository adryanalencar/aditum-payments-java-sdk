/*    */ package br.com.aditum.data.v2.model.report;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import br.com.aditum.data.v2.enums.ChargeStatus;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000J\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\b\020\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\002\n\002\020\016\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B7\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\003\022\030\b\002\020\005\032\022\022\004\022\0020\0070\006j\b\022\004\022\0020\007`\b¢\006\002\020\tJ\013\020\024\032\004\030\0010\003HÆ\003J\013\020\025\032\004\030\0010\003HÆ\003J\031\020\026\032\022\022\004\022\0020\0070\006j\b\022\004\022\0020\007`\bHÆ\003J;\020\027\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\0032\030\b\002\020\005\032\022\022\004\022\0020\0070\006j\b\022\004\022\0020\007`\bHÆ\001J\t\020\030\032\0020\031HÖ\001J\023\020\032\032\0020\0332\b\020\034\032\004\030\0010\035HÖ\003J\t\020\036\032\0020\031HÖ\001J\t\020\037\032\0020 HÖ\001J\031\020!\032\0020\"2\006\020#\032\0020$2\006\020%\032\0020\031HÖ\001R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\n\020\013\"\004\b\f\020\rR\034\020\004\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\016\020\013\"\004\b\017\020\rR*\020\005\032\022\022\004\022\0020\0070\006j\b\022\004\022\0020\007`\bX\016¢\006\016\n\000\032\004\b\020\020\021\"\004\b\022\020\023¨\006&"}, d2 = {"Lbr/com/aditum/data/v2/model/report/ReportRequest;", "Landroid/os/Parcelable;", "beginDate", "Ljava/util/Date;", "endDate", "statusList", "Ljava/util/ArrayList;", "Lbr/com/aditum/data/v2/enums/ChargeStatus;", "Lkotlin/collections/ArrayList;", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/ArrayList;)V", "getBeginDate", "()Ljava/util/Date;", "setBeginDate", "(Ljava/util/Date;)V", "getEndDate", "setEndDate", "getStatusList", "()Ljava/util/ArrayList;", "setStatusList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class ReportRequest implements Parcelable {
/*    */   @Nullable
/*    */   private Date beginDate;
/*    */   @Nullable
/*    */   private Date endDate;
/*    */   @NotNull
/*    */   private ArrayList<ChargeStatus> statusList;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<ReportRequest> CREATOR = new Creator();
/*    */   
/* 21 */   public ReportRequest(@Nullable Date beginDate, @Nullable Date endDate, @NotNull ArrayList<ChargeStatus> statusList) { this.beginDate = beginDate;
/* 22 */     this.endDate = endDate;
/* 23 */     this.statusList = statusList; } @Nullable public final Date getBeginDate() { return this.beginDate; } public final void setBeginDate(@Nullable Date <set-?>) { this.beginDate = <set-?>; } @NotNull public final ArrayList<ChargeStatus> getStatusList() { return this.statusList; } @Nullable public final Date getEndDate() { return this.endDate; } public final void setEndDate(@Nullable Date <set-?>) { this.endDate = <set-?>; } public final void setStatusList(@NotNull ArrayList<ChargeStatus> <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.statusList = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final Date component1() {
/*    */     return this.beginDate;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final Date component2() {
/*    */     return this.endDate;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final ArrayList<ChargeStatus> component3() {
/*    */     return this.statusList;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final ReportRequest copy(@Nullable Date beginDate, @Nullable Date endDate, @NotNull ArrayList<ChargeStatus> statusList) {
/*    */     Intrinsics.checkNotNullParameter(statusList, "statusList");
/*    */     return new ReportRequest(beginDate, endDate, statusList);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "ReportRequest(beginDate=" + this.beginDate + ", endDate=" + this.endDate + ", statusList=" + this.statusList + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.beginDate == null) ? 0 : this.beginDate.hashCode();
/*    */     result = result * 31 + ((this.endDate == null) ? 0 : this.endDate.hashCode());
/*    */     return result * 31 + this.statusList.hashCode();
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof ReportRequest))
/*    */       return false; 
/*    */     ReportRequest reportRequest = (ReportRequest)other;
/*    */     return !Intrinsics.areEqual(this.beginDate, reportRequest.beginDate) ? false : (!Intrinsics.areEqual(this.endDate, reportRequest.endDate) ? false : (!!Intrinsics.areEqual(this.statusList, reportRequest.statusList)));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeSerializable(this.beginDate);
/*    */     out.writeSerializable(this.endDate);
/*    */     ArrayList<ChargeStatus> arrayList = this.statusList;
/*    */     out.writeInt(arrayList.size());
/*    */     Iterator<ChargeStatus> iterator = arrayList.iterator();
/*    */     while (iterator.hasNext())
/*    */       ((ChargeStatus)iterator.next()).writeToParcel(out, flags); 
/*    */   }
/*    */   
/*    */   public ReportRequest() {
/*    */     this(null, null, null, 7, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<ReportRequest> {
/*    */     @NotNull
/*    */     public final ReportRequest[] newArray(int size) {
/*    */       return new ReportRequest[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final ReportRequest createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       int i = parcel.readInt();
/*    */       ArrayList<Object> arrayList1 = new ArrayList(i);
/*    */       int j = 0;
/*    */       Date date2 = (Date)parcel.readSerializable();
/*    */       Date date1 = (Date)parcel.readSerializable();
/*    */       while (j != i) {
/*    */         arrayList1.add(ChargeStatus.CREATOR.createFromParcel(parcel));
/*    */         j++;
/*    */       } 
/*    */       ArrayList<Object> arrayList2 = arrayList1;
/*    */       Date date3 = date2;
/*    */       Date date4 = date1;
/*    */       return new ReportRequest(date4, date3, (ArrayList)arrayList2);
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/report/ReportRequest.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */