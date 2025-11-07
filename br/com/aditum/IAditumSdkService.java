/*     */ package br.com.aditum;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ import br.com.aditum.data.v2.IPaymentCallback;
/*     */ import br.com.aditum.data.v2.model.MerchantData;
/*     */ import br.com.aditum.data.v2.model.cancelation.CancelationRequest;
/*     */ import br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback;
/*     */ import br.com.aditum.data.v2.model.deactivation.DeactivationResponseCallback;
/*     */ import br.com.aditum.data.v2.model.init.InitRequest;
/*     */ import br.com.aditum.data.v2.model.init.InitResponseCallback;
/*     */ import br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback;
/*     */ import br.com.aditum.data.v2.model.payment.PaymentRequest;
/*     */ import br.com.aditum.data.v2.model.payment.PaymentResponseCallback;
/*     */ import br.com.aditum.data.v2.model.report.ReportRequest;
/*     */ import br.com.aditum.data.v2.model.report.ReportResponseCallback;
/*     */ import br.com.aditum.data.v2.model.transactions.ChargeRequest;
/*     */ import br.com.aditum.data.v2.model.transactions.ChargeResponseCallback;
/*     */ import br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback;
/*     */ import br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback;
/*     */ import br.com.aditum.data.v2.model.transactions.SendReceiptRequest;
/*     */ import br.com.aditum.device.IDeviceSdk;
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
/*     */ public interface IAditumSdkService
/*     */   extends IInterface
/*     */ {
/*     */   void init(InitRequest paramInitRequest, InitResponseCallback paramInitResponseCallback) throws RemoteException;
/*     */   
/*     */   void pay(PaymentRequest paramPaymentRequest, PaymentResponseCallback paramPaymentResponseCallback) throws RemoteException;
/*     */   
/*     */   void cancel(CancelationRequest paramCancelationRequest, CancelationResponseCallback paramCancelationResponseCallback) throws RemoteException;
/*     */   
/*     */   void charge(ChargeRequest paramChargeRequest, ChargeResponseCallback paramChargeResponseCallback) throws RemoteException;
/*     */   
/*     */   void pendingTransactions(PendingTransactionsCallback paramPendingTransactionsCallback) throws RemoteException;
/*     */   
/*     */   void confirmTransaction(String paramString, ConfirmTransactionCallback paramConfirmTransactionCallback) throws RemoteException;
/*     */   
/*     */   void registerPaymentCallback(IPaymentCallback paramIPaymentCallback) throws RemoteException;
/*     */   
/*     */   void abortOperation() throws RemoteException;
/*     */   
/*     */   MerchantData getMerchantData() throws RemoteException;
/*     */   
/*     */   void updateEmvTables(UpdateEmvTablesCallback paramUpdateEmvTablesCallback) throws RemoteException;
/*     */   
/*     */   void deactivate(DeactivationResponseCallback paramDeactivationResponseCallback) throws RemoteException;
/*     */   
/*     */   void generateReport(ReportRequest paramReportRequest, ReportResponseCallback paramReportResponseCallback) throws RemoteException;
/*     */   
/*     */   IDeviceSdk getDeviceSdk() throws RemoteException;
/*     */   
/*     */   boolean sendReceipt(SendReceiptRequest paramSendReceiptRequest) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements IAditumSdkService
/*     */   {
/*     */     public void init(InitRequest request, InitResponseCallback callback) throws RemoteException {}
/*     */     
/*     */     public void pay(PaymentRequest request, PaymentResponseCallback callback) throws RemoteException {}
/*     */     
/*     */     public void cancel(CancelationRequest request, CancelationResponseCallback callback) throws RemoteException {}
/*     */     
/*     */     public void charge(ChargeRequest request, ChargeResponseCallback callback) throws RemoteException {}
/*     */     
/*     */     public void pendingTransactions(PendingTransactionsCallback callback) throws RemoteException {}
/*     */     
/*     */     public void confirmTransaction(String nsu, ConfirmTransactionCallback callback) throws RemoteException {}
/*     */     
/*     */     public void registerPaymentCallback(IPaymentCallback callback) throws RemoteException {}
/*     */     
/*     */     public void abortOperation() throws RemoteException {}
/*     */     
/*     */     public MerchantData getMerchantData() throws RemoteException {
/* 108 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void updateEmvTables(UpdateEmvTablesCallback callback) throws RemoteException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void deactivate(DeactivationResponseCallback callback) throws RemoteException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void generateReport(ReportRequest request, ReportResponseCallback callback) throws RemoteException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public IDeviceSdk getDeviceSdk() throws RemoteException {
/* 148 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean sendReceipt(SendReceiptRequest request) throws RemoteException {
/* 160 */       return false;
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/* 164 */       return null;
/*     */     } }
/*     */   public static abstract class Stub extends Binder implements IAditumSdkService { private static final String DESCRIPTOR = "br.com.aditum.IAditumSdkService"; static final int TRANSACTION_init = 1; static final int TRANSACTION_pay = 2; static final int TRANSACTION_cancel = 3; static final int TRANSACTION_charge = 4; static final int TRANSACTION_pendingTransactions = 5; static final int TRANSACTION_confirmTransaction = 6; static final int TRANSACTION_registerPaymentCallback = 7; static final int TRANSACTION_abortOperation = 8; static final int TRANSACTION_getMerchantData = 9;
/*     */     static final int TRANSACTION_updateEmvTables = 10;
/*     */     static final int TRANSACTION_deactivate = 11;
/*     */     static final int TRANSACTION_generateReport = 12;
/*     */     static final int TRANSACTION_getDeviceSdk = 13;
/*     */     static final int TRANSACTION_sendReceipt = 14;
/*     */     
/*     */     public Stub() {
/* 174 */       attachInterface(this, "br.com.aditum.IAditumSdkService");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static IAditumSdkService asInterface(IBinder obj) {
/* 182 */       if (obj == null) {
/* 183 */         return null;
/*     */       }
/* 185 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.IAditumSdkService");
/* 186 */       if (iin != null && iin instanceof IAditumSdkService) {
/* 187 */         return (IAditumSdkService)iin;
/*     */       }
/* 189 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/* 193 */       return (IBinder)this; } public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException { InitRequest initRequest; PaymentRequest paymentRequest; CancelationRequest cancelationRequest; ChargeRequest chargeRequest; PendingTransactionsCallback pendingTransactionsCallback; String str1; IPaymentCallback iPaymentCallback; MerchantData merchantData; UpdateEmvTablesCallback updateEmvTablesCallback; DeactivationResponseCallback deactivationResponseCallback; ReportRequest reportRequest; IDeviceSdk _result; SendReceiptRequest _arg0; InitResponseCallback initResponseCallback; PaymentResponseCallback paymentResponseCallback; CancelationResponseCallback cancelationResponseCallback; ChargeResponseCallback chargeResponseCallback;
/*     */       ConfirmTransactionCallback confirmTransactionCallback;
/*     */       ReportResponseCallback _arg1;
/*     */       boolean bool;
/* 197 */       String descriptor = "br.com.aditum.IAditumSdkService";
/* 198 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/* 202 */           reply.writeString(descriptor);
/* 203 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/* 207 */           data.enforceInterface(descriptor);
/*     */           
/* 209 */           if (0 != data.readInt()) {
/* 210 */             initRequest = (InitRequest)InitRequest.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 213 */             initRequest = null;
/*     */           } 
/*     */           
/* 216 */           initResponseCallback = InitResponseCallback.Stub.asInterface(data.readStrongBinder());
/* 217 */           init(initRequest, initResponseCallback);
/* 218 */           reply.writeNoException();
/* 219 */           return true;
/*     */ 
/*     */         
/*     */         case 2:
/* 223 */           data.enforceInterface(descriptor);
/*     */           
/* 225 */           if (0 != data.readInt()) {
/* 226 */             paymentRequest = (PaymentRequest)PaymentRequest.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 229 */             paymentRequest = null;
/*     */           } 
/*     */           
/* 232 */           paymentResponseCallback = PaymentResponseCallback.Stub.asInterface(data.readStrongBinder());
/* 233 */           pay(paymentRequest, paymentResponseCallback);
/* 234 */           reply.writeNoException();
/* 235 */           return true;
/*     */ 
/*     */         
/*     */         case 3:
/* 239 */           data.enforceInterface(descriptor);
/*     */           
/* 241 */           if (0 != data.readInt()) {
/* 242 */             cancelationRequest = (CancelationRequest)CancelationRequest.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 245 */             cancelationRequest = null;
/*     */           } 
/*     */           
/* 248 */           cancelationResponseCallback = CancelationResponseCallback.Stub.asInterface(data.readStrongBinder());
/* 249 */           cancel(cancelationRequest, cancelationResponseCallback);
/* 250 */           reply.writeNoException();
/* 251 */           return true;
/*     */ 
/*     */         
/*     */         case 4:
/* 255 */           data.enforceInterface(descriptor);
/*     */           
/* 257 */           if (0 != data.readInt()) {
/* 258 */             chargeRequest = (ChargeRequest)ChargeRequest.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 261 */             chargeRequest = null;
/*     */           } 
/*     */           
/* 264 */           chargeResponseCallback = ChargeResponseCallback.Stub.asInterface(data.readStrongBinder());
/* 265 */           charge(chargeRequest, chargeResponseCallback);
/* 266 */           reply.writeNoException();
/* 267 */           return true;
/*     */ 
/*     */         
/*     */         case 5:
/* 271 */           data.enforceInterface(descriptor);
/*     */           
/* 273 */           pendingTransactionsCallback = PendingTransactionsCallback.Stub.asInterface(data.readStrongBinder());
/* 274 */           pendingTransactions(pendingTransactionsCallback);
/* 275 */           reply.writeNoException();
/* 276 */           return true;
/*     */ 
/*     */         
/*     */         case 6:
/* 280 */           data.enforceInterface(descriptor);
/*     */           
/* 282 */           str1 = data.readString();
/*     */           
/* 284 */           confirmTransactionCallback = ConfirmTransactionCallback.Stub.asInterface(data.readStrongBinder());
/* 285 */           confirmTransaction(str1, confirmTransactionCallback);
/* 286 */           reply.writeNoException();
/* 287 */           return true;
/*     */ 
/*     */         
/*     */         case 7:
/* 291 */           data.enforceInterface(descriptor);
/*     */           
/* 293 */           iPaymentCallback = IPaymentCallback.Stub.asInterface(data.readStrongBinder());
/* 294 */           registerPaymentCallback(iPaymentCallback);
/* 295 */           reply.writeNoException();
/* 296 */           return true;
/*     */ 
/*     */         
/*     */         case 8:
/* 300 */           data.enforceInterface(descriptor);
/* 301 */           abortOperation();
/* 302 */           reply.writeNoException();
/* 303 */           return true;
/*     */ 
/*     */         
/*     */         case 9:
/* 307 */           data.enforceInterface(descriptor);
/* 308 */           merchantData = getMerchantData();
/* 309 */           reply.writeNoException();
/* 310 */           if (merchantData != null) {
/* 311 */             reply.writeInt(1);
/* 312 */             merchantData.writeToParcel(reply, 1);
/*     */           } else {
/*     */             
/* 315 */             reply.writeInt(0);
/*     */           } 
/* 317 */           return true;
/*     */ 
/*     */         
/*     */         case 10:
/* 321 */           data.enforceInterface(descriptor);
/*     */           
/* 323 */           updateEmvTablesCallback = UpdateEmvTablesCallback.Stub.asInterface(data.readStrongBinder());
/* 324 */           updateEmvTables(updateEmvTablesCallback);
/* 325 */           reply.writeNoException();
/* 326 */           return true;
/*     */ 
/*     */         
/*     */         case 11:
/* 330 */           data.enforceInterface(descriptor);
/*     */           
/* 332 */           deactivationResponseCallback = DeactivationResponseCallback.Stub.asInterface(data.readStrongBinder());
/* 333 */           deactivate(deactivationResponseCallback);
/* 334 */           reply.writeNoException();
/* 335 */           return true;
/*     */ 
/*     */         
/*     */         case 12:
/* 339 */           data.enforceInterface(descriptor);
/*     */           
/* 341 */           if (0 != data.readInt()) {
/* 342 */             reportRequest = (ReportRequest)ReportRequest.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 345 */             reportRequest = null;
/*     */           } 
/*     */           
/* 348 */           _arg1 = ReportResponseCallback.Stub.asInterface(data.readStrongBinder());
/* 349 */           generateReport(reportRequest, _arg1);
/* 350 */           reply.writeNoException();
/* 351 */           return true;
/*     */ 
/*     */         
/*     */         case 13:
/* 355 */           data.enforceInterface(descriptor);
/* 356 */           _result = getDeviceSdk();
/* 357 */           reply.writeNoException();
/* 358 */           reply.writeStrongBinder((_result != null) ? _result.asBinder() : null);
/* 359 */           return true;
/*     */ 
/*     */         
/*     */         case 14:
/* 363 */           data.enforceInterface(descriptor);
/*     */           
/* 365 */           if (0 != data.readInt()) {
/* 366 */             _arg0 = (SendReceiptRequest)SendReceiptRequest.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 369 */             _arg0 = null;
/*     */           } 
/* 371 */           bool = sendReceipt(_arg0);
/* 372 */           reply.writeNoException();
/* 373 */           reply.writeInt(bool ? 1 : 0);
/* 374 */           return true;
/*     */       } 
/*     */ 
/*     */       
/* 378 */       return super.onTransact(code, data, reply, flags); }
/*     */ 
/*     */     
/*     */     private static class Proxy
/*     */       implements IAditumSdkService {
/*     */       private IBinder mRemote;
/*     */       public static IAditumSdkService sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/* 387 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/* 391 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/* 395 */         return "br.com.aditum.IAditumSdkService";
/*     */       }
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
/*     */       public void init(InitRequest request, InitResponseCallback callback) throws RemoteException {
/* 408 */         Parcel _data = Parcel.obtain();
/* 409 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 411 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 412 */           if (request != null) {
/* 413 */             _data.writeInt(1);
/* 414 */             request.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 417 */             _data.writeInt(0);
/*     */           } 
/* 419 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 420 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 421 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 422 */             IAditumSdkService.Stub.getDefaultImpl().init(request, callback);
/*     */             return;
/*     */           } 
/* 425 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 428 */           _reply.recycle();
/* 429 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void pay(PaymentRequest request, PaymentResponseCallback callback) throws RemoteException {
/* 442 */         Parcel _data = Parcel.obtain();
/* 443 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 445 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 446 */           if (request != null) {
/* 447 */             _data.writeInt(1);
/* 448 */             request.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 451 */             _data.writeInt(0);
/*     */           } 
/* 453 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 454 */           boolean _status = this.mRemote.transact(2, _data, _reply, 0);
/* 455 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 456 */             IAditumSdkService.Stub.getDefaultImpl().pay(request, callback);
/*     */             return;
/*     */           } 
/* 459 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 462 */           _reply.recycle();
/* 463 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void cancel(CancelationRequest request, CancelationResponseCallback callback) throws RemoteException {
/* 476 */         Parcel _data = Parcel.obtain();
/* 477 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 479 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 480 */           if (request != null) {
/* 481 */             _data.writeInt(1);
/* 482 */             request.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 485 */             _data.writeInt(0);
/*     */           } 
/* 487 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 488 */           boolean _status = this.mRemote.transact(3, _data, _reply, 0);
/* 489 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 490 */             IAditumSdkService.Stub.getDefaultImpl().cancel(request, callback);
/*     */             return;
/*     */           } 
/* 493 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 496 */           _reply.recycle();
/* 497 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void charge(ChargeRequest request, ChargeResponseCallback callback) throws RemoteException {
/* 510 */         Parcel _data = Parcel.obtain();
/* 511 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 513 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 514 */           if (request != null) {
/* 515 */             _data.writeInt(1);
/* 516 */             request.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 519 */             _data.writeInt(0);
/*     */           } 
/* 521 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 522 */           boolean _status = this.mRemote.transact(4, _data, _reply, 0);
/* 523 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 524 */             IAditumSdkService.Stub.getDefaultImpl().charge(request, callback);
/*     */             return;
/*     */           } 
/* 527 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 530 */           _reply.recycle();
/* 531 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void pendingTransactions(PendingTransactionsCallback callback) throws RemoteException {
/* 543 */         Parcel _data = Parcel.obtain();
/* 544 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 546 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 547 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 548 */           boolean _status = this.mRemote.transact(5, _data, _reply, 0);
/* 549 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 550 */             IAditumSdkService.Stub.getDefaultImpl().pendingTransactions(callback);
/*     */             return;
/*     */           } 
/* 553 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 556 */           _reply.recycle();
/* 557 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void confirmTransaction(String nsu, ConfirmTransactionCallback callback) throws RemoteException {
/* 570 */         Parcel _data = Parcel.obtain();
/* 571 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 573 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 574 */           _data.writeString(nsu);
/* 575 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 576 */           boolean _status = this.mRemote.transact(6, _data, _reply, 0);
/* 577 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 578 */             IAditumSdkService.Stub.getDefaultImpl().confirmTransaction(nsu, callback);
/*     */             return;
/*     */           } 
/* 581 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 584 */           _reply.recycle();
/* 585 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void registerPaymentCallback(IPaymentCallback callback) throws RemoteException {
/* 596 */         Parcel _data = Parcel.obtain();
/* 597 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 599 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 600 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 601 */           boolean _status = this.mRemote.transact(7, _data, _reply, 0);
/* 602 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 603 */             IAditumSdkService.Stub.getDefaultImpl().registerPaymentCallback(callback);
/*     */             return;
/*     */           } 
/* 606 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 609 */           _reply.recycle();
/* 610 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void abortOperation() throws RemoteException {
/* 620 */         Parcel _data = Parcel.obtain();
/* 621 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 623 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 624 */           boolean _status = this.mRemote.transact(8, _data, _reply, 0);
/* 625 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 626 */             IAditumSdkService.Stub.getDefaultImpl().abortOperation();
/*     */             return;
/*     */           } 
/* 629 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 632 */           _reply.recycle();
/* 633 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public MerchantData getMerchantData() throws RemoteException {
/*     */         MerchantData _result;
/* 645 */         Parcel _data = Parcel.obtain();
/* 646 */         Parcel _reply = Parcel.obtain();
/*     */         
/*     */         try {
/* 649 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 650 */           boolean _status = this.mRemote.transact(9, _data, _reply, 0);
/* 651 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 652 */             return IAditumSdkService.Stub.getDefaultImpl().getMerchantData();
/*     */           }
/* 654 */           _reply.readException();
/* 655 */           if (0 != _reply.readInt()) {
/* 656 */             _result = (MerchantData)MerchantData.CREATOR.createFromParcel(_reply);
/*     */           } else {
/*     */             
/* 659 */             _result = null;
/*     */           } 
/*     */         } finally {
/*     */           
/* 663 */           _reply.recycle();
/* 664 */           _data.recycle();
/*     */         } 
/* 666 */         return _result;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void updateEmvTables(UpdateEmvTablesCallback callback) throws RemoteException {
/* 677 */         Parcel _data = Parcel.obtain();
/* 678 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 680 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 681 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 682 */           boolean _status = this.mRemote.transact(10, _data, _reply, 0);
/* 683 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 684 */             IAditumSdkService.Stub.getDefaultImpl().updateEmvTables(callback);
/*     */             return;
/*     */           } 
/* 687 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 690 */           _reply.recycle();
/* 691 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void deactivate(DeactivationResponseCallback callback) throws RemoteException {
/* 703 */         Parcel _data = Parcel.obtain();
/* 704 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 706 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 707 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 708 */           boolean _status = this.mRemote.transact(11, _data, _reply, 0);
/* 709 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 710 */             IAditumSdkService.Stub.getDefaultImpl().deactivate(callback);
/*     */             return;
/*     */           } 
/* 713 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 716 */           _reply.recycle();
/* 717 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void generateReport(ReportRequest request, ReportResponseCallback callback) throws RemoteException {
/* 729 */         Parcel _data = Parcel.obtain();
/* 730 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 732 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 733 */           if (request != null) {
/* 734 */             _data.writeInt(1);
/* 735 */             request.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 738 */             _data.writeInt(0);
/*     */           } 
/* 740 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 741 */           boolean _status = this.mRemote.transact(12, _data, _reply, 0);
/* 742 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 743 */             IAditumSdkService.Stub.getDefaultImpl().generateReport(request, callback);
/*     */             return;
/*     */           } 
/* 746 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 749 */           _reply.recycle();
/* 750 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public IDeviceSdk getDeviceSdk() throws RemoteException {
/*     */         IDeviceSdk _result;
/* 761 */         Parcel _data = Parcel.obtain();
/* 762 */         Parcel _reply = Parcel.obtain();
/*     */         
/*     */         try {
/* 765 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 766 */           boolean _status = this.mRemote.transact(13, _data, _reply, 0);
/* 767 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 768 */             return IAditumSdkService.Stub.getDefaultImpl().getDeviceSdk();
/*     */           }
/* 770 */           _reply.readException();
/* 771 */           _result = IDeviceSdk.Stub.asInterface(_reply.readStrongBinder());
/*     */         } finally {
/*     */           
/* 774 */           _reply.recycle();
/* 775 */           _data.recycle();
/*     */         } 
/* 777 */         return _result;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public boolean sendReceipt(SendReceiptRequest request) throws RemoteException {
/*     */         boolean _result;
/* 789 */         Parcel _data = Parcel.obtain();
/* 790 */         Parcel _reply = Parcel.obtain();
/*     */         
/*     */         try {
/* 793 */           _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/* 794 */           if (request != null) {
/* 795 */             _data.writeInt(1);
/* 796 */             request.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 799 */             _data.writeInt(0);
/*     */           } 
/* 801 */           boolean _status = this.mRemote.transact(14, _data, _reply, 0);
/* 802 */           if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/* 803 */             return IAditumSdkService.Stub.getDefaultImpl().sendReceipt(request);
/*     */           }
/* 805 */           _reply.readException();
/* 806 */           _result = (0 != _reply.readInt());
/*     */         } finally {
/*     */           
/* 809 */           _reply.recycle();
/* 810 */           _data.recycle();
/*     */         } 
/* 812 */         return _result;
/*     */       }
/*     */     }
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
/*     */     public static boolean setDefaultImpl(IAditumSdkService impl) {
/* 834 */       if (Proxy.sDefaultImpl != null) {
/* 835 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 837 */       if (impl != null) {
/* 838 */         Proxy.sDefaultImpl = impl;
/* 839 */         return true;
/*     */       } 
/* 841 */       return false;
/*     */     }
/*     */     public static IAditumSdkService getDefaultImpl() {
/* 844 */       return Proxy.sDefaultImpl;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class Proxy implements IAditumSdkService {
/*     */     private IBinder mRemote;
/*     */     public static IAditumSdkService sDefaultImpl;
/*     */     
/*     */     Proxy(IBinder remote) {
/*     */       this.mRemote = remote;
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*     */       return this.mRemote;
/*     */     }
/*     */     
/*     */     public String getInterfaceDescriptor() {
/*     */       return "br.com.aditum.IAditumSdkService";
/*     */     }
/*     */     
/*     */     public void init(InitRequest request, InitResponseCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         if (request != null) {
/*     */           _data.writeInt(1);
/*     */           request.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().init(request, callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void pay(PaymentRequest request, PaymentResponseCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         if (request != null) {
/*     */           _data.writeInt(1);
/*     */           request.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(2, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().pay(request, callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void cancel(CancelationRequest request, CancelationResponseCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         if (request != null) {
/*     */           _data.writeInt(1);
/*     */           request.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(3, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().cancel(request, callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void charge(ChargeRequest request, ChargeResponseCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         if (request != null) {
/*     */           _data.writeInt(1);
/*     */           request.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(4, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().charge(request, callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void pendingTransactions(PendingTransactionsCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(5, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().pendingTransactions(callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void confirmTransaction(String nsu, ConfirmTransactionCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         _data.writeString(nsu);
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(6, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().confirmTransaction(nsu, callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void registerPaymentCallback(IPaymentCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(7, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().registerPaymentCallback(callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void abortOperation() throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         boolean _status = this.mRemote.transact(8, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().abortOperation();
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public MerchantData getMerchantData() throws RemoteException {
/*     */       MerchantData _result;
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         boolean _status = this.mRemote.transact(9, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null)
/*     */           return IAditumSdkService.Stub.getDefaultImpl().getMerchantData(); 
/*     */         _reply.readException();
/*     */         if (0 != _reply.readInt()) {
/*     */           _result = (MerchantData)MerchantData.CREATOR.createFromParcel(_reply);
/*     */         } else {
/*     */           _result = null;
/*     */         } 
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */       return _result;
/*     */     }
/*     */     
/*     */     public void updateEmvTables(UpdateEmvTablesCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(10, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().updateEmvTables(callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void deactivate(DeactivationResponseCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(11, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().deactivate(callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void generateReport(ReportRequest request, ReportResponseCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         if (request != null) {
/*     */           _data.writeInt(1);
/*     */           request.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(12, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null) {
/*     */           IAditumSdkService.Stub.getDefaultImpl().generateReport(request, callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public IDeviceSdk getDeviceSdk() throws RemoteException {
/*     */       IDeviceSdk _result;
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         boolean _status = this.mRemote.transact(13, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null)
/*     */           return IAditumSdkService.Stub.getDefaultImpl().getDeviceSdk(); 
/*     */         _reply.readException();
/*     */         _result = IDeviceSdk.Stub.asInterface(_reply.readStrongBinder());
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */       return _result;
/*     */     }
/*     */     
/*     */     public boolean sendReceipt(SendReceiptRequest request) throws RemoteException {
/*     */       boolean _result;
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.IAditumSdkService");
/*     */         if (request != null) {
/*     */           _data.writeInt(1);
/*     */           request.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         boolean _status = this.mRemote.transact(14, _data, _reply, 0);
/*     */         if (!_status && IAditumSdkService.Stub.getDefaultImpl() != null)
/*     */           return IAditumSdkService.Stub.getDefaultImpl().sendReceipt(request); 
/*     */         _reply.readException();
/*     */         _result = (0 != _reply.readInt());
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */       return _result;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/IAditumSdkService.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */