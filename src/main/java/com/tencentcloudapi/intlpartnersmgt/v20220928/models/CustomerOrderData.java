/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.intlpartnersmgt.v20220928.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomerOrderData extends AbstractModel {

    /**
    * <p>Large order number.</p>
    */
    @SerializedName("BigDealId")
    @Expose
    private String BigDealId;

    /**
    * <p>Sub-order number.</p>
    */
    @SerializedName("OrderId")
    @Expose
    private String OrderId;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Payment time.</p>
    */
    @SerializedName("PayTime")
    @Expose
    private String PayTime;

    /**
    * <p>Order status.</p><p>Valid values:</p><ul><li>1: Unpaid</li><li>2: Processing</li><li>5: Completed</li><li>7: Canceled</li><li>8: Expired</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>Transaction type.</p><p>Valid values:</p><ul><li>prePurchase: Prepaid new purchase</li><li>preUpgrade: Prepaid upgrade</li><li>preDowngrade: Prepaid downgrade</li><li>preRenew: Prepaid renewal</li><li>preRefund: Prepaid refund</li><li>preModifyBand: Prepaid bandwidth adjustment</li><li>postPurchase: Postpaid new purchase</li><li>postModify: Postpaid configuration change</li></ul>
    */
    @SerializedName("Action")
    @Expose
    private String Action;

    /**
    * <p>Billing mode.</p><p>Valid values:</p><ul><li>0: Postpaid</li><li>1: Prepaid</li><li>2: Reserved instance</li><li>5: Spot instance</li></ul>
    */
    @SerializedName("PayMode")
    @Expose
    private Long PayMode;

    /**
    * <p>Payer uin.</p>
    */
    @SerializedName("PayerUin")
    @Expose
    private Long PayerUin;

    /**
    * <p>Order owner uin.</p>
    */
    @SerializedName("OwnerUin")
    @Expose
    private Long OwnerUin;

    /**
    * <p>Group management uin.</p>
    */
    @SerializedName("AdminUin")
    @Expose
    private Long AdminUin;

    /**
    * <p>Operator.</p>
    */
    @SerializedName("OperatorUin")
    @Expose
    private Long OperatorUin;

    /**
    * <p>Product code.</p>
    */
    @SerializedName("ProductCode")
    @Expose
    private String ProductCode;

    /**
    * <p>Product code name.</p>
    */
    @SerializedName("ProductName")
    @Expose
    private String ProductName;

    /**
    * <p>Subproduct code.</p>
    */
    @SerializedName("SubProductCode")
    @Expose
    private String SubProductCode;

    /**
    * <p>Subproduct code name.</p>
    */
    @SerializedName("SubProductName")
    @Expose
    private String SubProductName;

    /**
    * <p>Resource id.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Product details.</p>
    */
    @SerializedName("ProductInfo")
    @Expose
    private ProductInfo [] ProductInfo;

    /**
    * <p>Duration.</p>
    */
    @SerializedName("TimeSpan")
    @Expose
    private String TimeSpan;

    /**
    * <p>Time unit.</p>
    */
    @SerializedName("TimeUnit")
    @Expose
    private String TimeUnit;

    /**
    * <p>Currency.</p>
    */
    @SerializedName("Currency")
    @Expose
    private String Currency;

    /**
    * <p>Original price.</p>
    */
    @SerializedName("OriginalCost")
    @Expose
    private String OriginalCost;

    /**
    * <p>Discounted price.</p>
    */
    @SerializedName("DiscountCost")
    @Expose
    private String DiscountCost;

    /**
    * <p>Voucher expense.</p>
    */
    @SerializedName("VoucherDecline")
    @Expose
    private String VoucherDecline;

    /**
    * <p>Tax.</p>
    */
    @SerializedName("Tax")
    @Expose
    private String Tax;

    /**
    * <p>Total amount.</p>
    */
    @SerializedName("TotalCost")
    @Expose
    private String TotalCost;

    /**
     * Get <p>Large order number.</p> 
     * @return BigDealId <p>Large order number.</p>
     */
    public String getBigDealId() {
        return this.BigDealId;
    }

    /**
     * Set <p>Large order number.</p>
     * @param BigDealId <p>Large order number.</p>
     */
    public void setBigDealId(String BigDealId) {
        this.BigDealId = BigDealId;
    }

    /**
     * Get <p>Sub-order number.</p> 
     * @return OrderId <p>Sub-order number.</p>
     */
    public String getOrderId() {
        return this.OrderId;
    }

    /**
     * Set <p>Sub-order number.</p>
     * @param OrderId <p>Sub-order number.</p>
     */
    public void setOrderId(String OrderId) {
        this.OrderId = OrderId;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Payment time.</p> 
     * @return PayTime <p>Payment time.</p>
     */
    public String getPayTime() {
        return this.PayTime;
    }

    /**
     * Set <p>Payment time.</p>
     * @param PayTime <p>Payment time.</p>
     */
    public void setPayTime(String PayTime) {
        this.PayTime = PayTime;
    }

    /**
     * Get <p>Order status.</p><p>Valid values:</p><ul><li>1: Unpaid</li><li>2: Processing</li><li>5: Completed</li><li>7: Canceled</li><li>8: Expired</li></ul> 
     * @return Status <p>Order status.</p><p>Valid values:</p><ul><li>1: Unpaid</li><li>2: Processing</li><li>5: Completed</li><li>7: Canceled</li><li>8: Expired</li></ul>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Order status.</p><p>Valid values:</p><ul><li>1: Unpaid</li><li>2: Processing</li><li>5: Completed</li><li>7: Canceled</li><li>8: Expired</li></ul>
     * @param Status <p>Order status.</p><p>Valid values:</p><ul><li>1: Unpaid</li><li>2: Processing</li><li>5: Completed</li><li>7: Canceled</li><li>8: Expired</li></ul>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Transaction type.</p><p>Valid values:</p><ul><li>prePurchase: Prepaid new purchase</li><li>preUpgrade: Prepaid upgrade</li><li>preDowngrade: Prepaid downgrade</li><li>preRenew: Prepaid renewal</li><li>preRefund: Prepaid refund</li><li>preModifyBand: Prepaid bandwidth adjustment</li><li>postPurchase: Postpaid new purchase</li><li>postModify: Postpaid configuration change</li></ul> 
     * @return Action <p>Transaction type.</p><p>Valid values:</p><ul><li>prePurchase: Prepaid new purchase</li><li>preUpgrade: Prepaid upgrade</li><li>preDowngrade: Prepaid downgrade</li><li>preRenew: Prepaid renewal</li><li>preRefund: Prepaid refund</li><li>preModifyBand: Prepaid bandwidth adjustment</li><li>postPurchase: Postpaid new purchase</li><li>postModify: Postpaid configuration change</li></ul>
     */
    public String getAction() {
        return this.Action;
    }

    /**
     * Set <p>Transaction type.</p><p>Valid values:</p><ul><li>prePurchase: Prepaid new purchase</li><li>preUpgrade: Prepaid upgrade</li><li>preDowngrade: Prepaid downgrade</li><li>preRenew: Prepaid renewal</li><li>preRefund: Prepaid refund</li><li>preModifyBand: Prepaid bandwidth adjustment</li><li>postPurchase: Postpaid new purchase</li><li>postModify: Postpaid configuration change</li></ul>
     * @param Action <p>Transaction type.</p><p>Valid values:</p><ul><li>prePurchase: Prepaid new purchase</li><li>preUpgrade: Prepaid upgrade</li><li>preDowngrade: Prepaid downgrade</li><li>preRenew: Prepaid renewal</li><li>preRefund: Prepaid refund</li><li>preModifyBand: Prepaid bandwidth adjustment</li><li>postPurchase: Postpaid new purchase</li><li>postModify: Postpaid configuration change</li></ul>
     */
    public void setAction(String Action) {
        this.Action = Action;
    }

    /**
     * Get <p>Billing mode.</p><p>Valid values:</p><ul><li>0: Postpaid</li><li>1: Prepaid</li><li>2: Reserved instance</li><li>5: Spot instance</li></ul> 
     * @return PayMode <p>Billing mode.</p><p>Valid values:</p><ul><li>0: Postpaid</li><li>1: Prepaid</li><li>2: Reserved instance</li><li>5: Spot instance</li></ul>
     */
    public Long getPayMode() {
        return this.PayMode;
    }

    /**
     * Set <p>Billing mode.</p><p>Valid values:</p><ul><li>0: Postpaid</li><li>1: Prepaid</li><li>2: Reserved instance</li><li>5: Spot instance</li></ul>
     * @param PayMode <p>Billing mode.</p><p>Valid values:</p><ul><li>0: Postpaid</li><li>1: Prepaid</li><li>2: Reserved instance</li><li>5: Spot instance</li></ul>
     */
    public void setPayMode(Long PayMode) {
        this.PayMode = PayMode;
    }

    /**
     * Get <p>Payer uin.</p> 
     * @return PayerUin <p>Payer uin.</p>
     */
    public Long getPayerUin() {
        return this.PayerUin;
    }

    /**
     * Set <p>Payer uin.</p>
     * @param PayerUin <p>Payer uin.</p>
     */
    public void setPayerUin(Long PayerUin) {
        this.PayerUin = PayerUin;
    }

    /**
     * Get <p>Order owner uin.</p> 
     * @return OwnerUin <p>Order owner uin.</p>
     */
    public Long getOwnerUin() {
        return this.OwnerUin;
    }

    /**
     * Set <p>Order owner uin.</p>
     * @param OwnerUin <p>Order owner uin.</p>
     */
    public void setOwnerUin(Long OwnerUin) {
        this.OwnerUin = OwnerUin;
    }

    /**
     * Get <p>Group management uin.</p> 
     * @return AdminUin <p>Group management uin.</p>
     */
    public Long getAdminUin() {
        return this.AdminUin;
    }

    /**
     * Set <p>Group management uin.</p>
     * @param AdminUin <p>Group management uin.</p>
     */
    public void setAdminUin(Long AdminUin) {
        this.AdminUin = AdminUin;
    }

    /**
     * Get <p>Operator.</p> 
     * @return OperatorUin <p>Operator.</p>
     */
    public Long getOperatorUin() {
        return this.OperatorUin;
    }

    /**
     * Set <p>Operator.</p>
     * @param OperatorUin <p>Operator.</p>
     */
    public void setOperatorUin(Long OperatorUin) {
        this.OperatorUin = OperatorUin;
    }

    /**
     * Get <p>Product code.</p> 
     * @return ProductCode <p>Product code.</p>
     */
    public String getProductCode() {
        return this.ProductCode;
    }

    /**
     * Set <p>Product code.</p>
     * @param ProductCode <p>Product code.</p>
     */
    public void setProductCode(String ProductCode) {
        this.ProductCode = ProductCode;
    }

    /**
     * Get <p>Product code name.</p> 
     * @return ProductName <p>Product code name.</p>
     */
    public String getProductName() {
        return this.ProductName;
    }

    /**
     * Set <p>Product code name.</p>
     * @param ProductName <p>Product code name.</p>
     */
    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    /**
     * Get <p>Subproduct code.</p> 
     * @return SubProductCode <p>Subproduct code.</p>
     */
    public String getSubProductCode() {
        return this.SubProductCode;
    }

    /**
     * Set <p>Subproduct code.</p>
     * @param SubProductCode <p>Subproduct code.</p>
     */
    public void setSubProductCode(String SubProductCode) {
        this.SubProductCode = SubProductCode;
    }

    /**
     * Get <p>Subproduct code name.</p> 
     * @return SubProductName <p>Subproduct code name.</p>
     */
    public String getSubProductName() {
        return this.SubProductName;
    }

    /**
     * Set <p>Subproduct code name.</p>
     * @param SubProductName <p>Subproduct code name.</p>
     */
    public void setSubProductName(String SubProductName) {
        this.SubProductName = SubProductName;
    }

    /**
     * Get <p>Resource id.</p> 
     * @return ResourceId <p>Resource id.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Resource id.</p>
     * @param ResourceId <p>Resource id.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Product details.</p> 
     * @return ProductInfo <p>Product details.</p>
     */
    public ProductInfo [] getProductInfo() {
        return this.ProductInfo;
    }

    /**
     * Set <p>Product details.</p>
     * @param ProductInfo <p>Product details.</p>
     */
    public void setProductInfo(ProductInfo [] ProductInfo) {
        this.ProductInfo = ProductInfo;
    }

    /**
     * Get <p>Duration.</p> 
     * @return TimeSpan <p>Duration.</p>
     */
    public String getTimeSpan() {
        return this.TimeSpan;
    }

    /**
     * Set <p>Duration.</p>
     * @param TimeSpan <p>Duration.</p>
     */
    public void setTimeSpan(String TimeSpan) {
        this.TimeSpan = TimeSpan;
    }

    /**
     * Get <p>Time unit.</p> 
     * @return TimeUnit <p>Time unit.</p>
     */
    public String getTimeUnit() {
        return this.TimeUnit;
    }

    /**
     * Set <p>Time unit.</p>
     * @param TimeUnit <p>Time unit.</p>
     */
    public void setTimeUnit(String TimeUnit) {
        this.TimeUnit = TimeUnit;
    }

    /**
     * Get <p>Currency.</p> 
     * @return Currency <p>Currency.</p>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>Currency.</p>
     * @param Currency <p>Currency.</p>
     */
    public void setCurrency(String Currency) {
        this.Currency = Currency;
    }

    /**
     * Get <p>Original price.</p> 
     * @return OriginalCost <p>Original price.</p>
     */
    public String getOriginalCost() {
        return this.OriginalCost;
    }

    /**
     * Set <p>Original price.</p>
     * @param OriginalCost <p>Original price.</p>
     */
    public void setOriginalCost(String OriginalCost) {
        this.OriginalCost = OriginalCost;
    }

    /**
     * Get <p>Discounted price.</p> 
     * @return DiscountCost <p>Discounted price.</p>
     */
    public String getDiscountCost() {
        return this.DiscountCost;
    }

    /**
     * Set <p>Discounted price.</p>
     * @param DiscountCost <p>Discounted price.</p>
     */
    public void setDiscountCost(String DiscountCost) {
        this.DiscountCost = DiscountCost;
    }

    /**
     * Get <p>Voucher expense.</p> 
     * @return VoucherDecline <p>Voucher expense.</p>
     */
    public String getVoucherDecline() {
        return this.VoucherDecline;
    }

    /**
     * Set <p>Voucher expense.</p>
     * @param VoucherDecline <p>Voucher expense.</p>
     */
    public void setVoucherDecline(String VoucherDecline) {
        this.VoucherDecline = VoucherDecline;
    }

    /**
     * Get <p>Tax.</p> 
     * @return Tax <p>Tax.</p>
     */
    public String getTax() {
        return this.Tax;
    }

    /**
     * Set <p>Tax.</p>
     * @param Tax <p>Tax.</p>
     */
    public void setTax(String Tax) {
        this.Tax = Tax;
    }

    /**
     * Get <p>Total amount.</p> 
     * @return TotalCost <p>Total amount.</p>
     */
    public String getTotalCost() {
        return this.TotalCost;
    }

    /**
     * Set <p>Total amount.</p>
     * @param TotalCost <p>Total amount.</p>
     */
    public void setTotalCost(String TotalCost) {
        this.TotalCost = TotalCost;
    }

    public CustomerOrderData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomerOrderData(CustomerOrderData source) {
        if (source.BigDealId != null) {
            this.BigDealId = new String(source.BigDealId);
        }
        if (source.OrderId != null) {
            this.OrderId = new String(source.OrderId);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.PayTime != null) {
            this.PayTime = new String(source.PayTime);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.Action != null) {
            this.Action = new String(source.Action);
        }
        if (source.PayMode != null) {
            this.PayMode = new Long(source.PayMode);
        }
        if (source.PayerUin != null) {
            this.PayerUin = new Long(source.PayerUin);
        }
        if (source.OwnerUin != null) {
            this.OwnerUin = new Long(source.OwnerUin);
        }
        if (source.AdminUin != null) {
            this.AdminUin = new Long(source.AdminUin);
        }
        if (source.OperatorUin != null) {
            this.OperatorUin = new Long(source.OperatorUin);
        }
        if (source.ProductCode != null) {
            this.ProductCode = new String(source.ProductCode);
        }
        if (source.ProductName != null) {
            this.ProductName = new String(source.ProductName);
        }
        if (source.SubProductCode != null) {
            this.SubProductCode = new String(source.SubProductCode);
        }
        if (source.SubProductName != null) {
            this.SubProductName = new String(source.SubProductName);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ProductInfo != null) {
            this.ProductInfo = new ProductInfo[source.ProductInfo.length];
            for (int i = 0; i < source.ProductInfo.length; i++) {
                this.ProductInfo[i] = new ProductInfo(source.ProductInfo[i]);
            }
        }
        if (source.TimeSpan != null) {
            this.TimeSpan = new String(source.TimeSpan);
        }
        if (source.TimeUnit != null) {
            this.TimeUnit = new String(source.TimeUnit);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
        if (source.OriginalCost != null) {
            this.OriginalCost = new String(source.OriginalCost);
        }
        if (source.DiscountCost != null) {
            this.DiscountCost = new String(source.DiscountCost);
        }
        if (source.VoucherDecline != null) {
            this.VoucherDecline = new String(source.VoucherDecline);
        }
        if (source.Tax != null) {
            this.Tax = new String(source.Tax);
        }
        if (source.TotalCost != null) {
            this.TotalCost = new String(source.TotalCost);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BigDealId", this.BigDealId);
        this.setParamSimple(map, prefix + "OrderId", this.OrderId);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "PayTime", this.PayTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Action", this.Action);
        this.setParamSimple(map, prefix + "PayMode", this.PayMode);
        this.setParamSimple(map, prefix + "PayerUin", this.PayerUin);
        this.setParamSimple(map, prefix + "OwnerUin", this.OwnerUin);
        this.setParamSimple(map, prefix + "AdminUin", this.AdminUin);
        this.setParamSimple(map, prefix + "OperatorUin", this.OperatorUin);
        this.setParamSimple(map, prefix + "ProductCode", this.ProductCode);
        this.setParamSimple(map, prefix + "ProductName", this.ProductName);
        this.setParamSimple(map, prefix + "SubProductCode", this.SubProductCode);
        this.setParamSimple(map, prefix + "SubProductName", this.SubProductName);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamArrayObj(map, prefix + "ProductInfo.", this.ProductInfo);
        this.setParamSimple(map, prefix + "TimeSpan", this.TimeSpan);
        this.setParamSimple(map, prefix + "TimeUnit", this.TimeUnit);
        this.setParamSimple(map, prefix + "Currency", this.Currency);
        this.setParamSimple(map, prefix + "OriginalCost", this.OriginalCost);
        this.setParamSimple(map, prefix + "DiscountCost", this.DiscountCost);
        this.setParamSimple(map, prefix + "VoucherDecline", this.VoucherDecline);
        this.setParamSimple(map, prefix + "Tax", this.Tax);
        this.setParamSimple(map, prefix + "TotalCost", this.TotalCost);

    }
}

