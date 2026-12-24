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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LogAnalysisPayItem extends AbstractModel {

    /**
    * Entitlement type. Valid values: paid: paid order; granted: granted entitlement.
    */
    @SerializedName("ItemType")
    @Expose
    private String ItemType;

    /**
    * Log storage capacity (GB).
    */
    @SerializedName("LogStorage")
    @Expose
    private Long LogStorage;

    /**
    * Log collection volume (GB).
    */
    @SerializedName("LogIngestion")
    @Expose
    private Long LogIngestion;

    /**
    * Entitlement effective time.
    */
    @SerializedName("BeginTime")
    @Expose
    private String BeginTime;

    /**
    * Entitlement expiration time.
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * Order status. Valid values: 0: Not purchased; 1: Normal; 2: Isolated; 3: Destroyed.
    */
    @SerializedName("OrderStatus")
    @Expose
    private Long OrderStatus;

    /**
    * Payment mode. Valid values: 0: postpaid; 1: prepaid.
    */
    @SerializedName("PayMode")
    @Expose
    private Long PayMode;

    /**
    * Auto-renewal flag. Valid values: 0: Not set; 1: Auto-renewal; 2: No auto-renewal (the value is always 0 for granted entitlements).
    */
    @SerializedName("AutoRenew")
    @Expose
    private Long AutoRenew;

    /**
    * Purchase duration.
    */
    @SerializedName("TimeSpan")
    @Expose
    private Long TimeSpan;

    /**
    * Duration unit.
    */
    @SerializedName("TimeUnit")
    @Expose
    private String TimeUnit;

    /**
    * Resource ID
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
     * Get Entitlement type. Valid values: paid: paid order; granted: granted entitlement. 
     * @return ItemType Entitlement type. Valid values: paid: paid order; granted: granted entitlement.
     */
    public String getItemType() {
        return this.ItemType;
    }

    /**
     * Set Entitlement type. Valid values: paid: paid order; granted: granted entitlement.
     * @param ItemType Entitlement type. Valid values: paid: paid order; granted: granted entitlement.
     */
    public void setItemType(String ItemType) {
        this.ItemType = ItemType;
    }

    /**
     * Get Log storage capacity (GB). 
     * @return LogStorage Log storage capacity (GB).
     */
    public Long getLogStorage() {
        return this.LogStorage;
    }

    /**
     * Set Log storage capacity (GB).
     * @param LogStorage Log storage capacity (GB).
     */
    public void setLogStorage(Long LogStorage) {
        this.LogStorage = LogStorage;
    }

    /**
     * Get Log collection volume (GB). 
     * @return LogIngestion Log collection volume (GB).
     */
    public Long getLogIngestion() {
        return this.LogIngestion;
    }

    /**
     * Set Log collection volume (GB).
     * @param LogIngestion Log collection volume (GB).
     */
    public void setLogIngestion(Long LogIngestion) {
        this.LogIngestion = LogIngestion;
    }

    /**
     * Get Entitlement effective time. 
     * @return BeginTime Entitlement effective time.
     */
    public String getBeginTime() {
        return this.BeginTime;
    }

    /**
     * Set Entitlement effective time.
     * @param BeginTime Entitlement effective time.
     */
    public void setBeginTime(String BeginTime) {
        this.BeginTime = BeginTime;
    }

    /**
     * Get Entitlement expiration time. 
     * @return EndTime Entitlement expiration time.
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set Entitlement expiration time.
     * @param EndTime Entitlement expiration time.
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get Order status. Valid values: 0: Not purchased; 1: Normal; 2: Isolated; 3: Destroyed. 
     * @return OrderStatus Order status. Valid values: 0: Not purchased; 1: Normal; 2: Isolated; 3: Destroyed.
     */
    public Long getOrderStatus() {
        return this.OrderStatus;
    }

    /**
     * Set Order status. Valid values: 0: Not purchased; 1: Normal; 2: Isolated; 3: Destroyed.
     * @param OrderStatus Order status. Valid values: 0: Not purchased; 1: Normal; 2: Isolated; 3: Destroyed.
     */
    public void setOrderStatus(Long OrderStatus) {
        this.OrderStatus = OrderStatus;
    }

    /**
     * Get Payment mode. Valid values: 0: postpaid; 1: prepaid. 
     * @return PayMode Payment mode. Valid values: 0: postpaid; 1: prepaid.
     */
    public Long getPayMode() {
        return this.PayMode;
    }

    /**
     * Set Payment mode. Valid values: 0: postpaid; 1: prepaid.
     * @param PayMode Payment mode. Valid values: 0: postpaid; 1: prepaid.
     */
    public void setPayMode(Long PayMode) {
        this.PayMode = PayMode;
    }

    /**
     * Get Auto-renewal flag. Valid values: 0: Not set; 1: Auto-renewal; 2: No auto-renewal (the value is always 0 for granted entitlements). 
     * @return AutoRenew Auto-renewal flag. Valid values: 0: Not set; 1: Auto-renewal; 2: No auto-renewal (the value is always 0 for granted entitlements).
     */
    public Long getAutoRenew() {
        return this.AutoRenew;
    }

    /**
     * Set Auto-renewal flag. Valid values: 0: Not set; 1: Auto-renewal; 2: No auto-renewal (the value is always 0 for granted entitlements).
     * @param AutoRenew Auto-renewal flag. Valid values: 0: Not set; 1: Auto-renewal; 2: No auto-renewal (the value is always 0 for granted entitlements).
     */
    public void setAutoRenew(Long AutoRenew) {
        this.AutoRenew = AutoRenew;
    }

    /**
     * Get Purchase duration. 
     * @return TimeSpan Purchase duration.
     */
    public Long getTimeSpan() {
        return this.TimeSpan;
    }

    /**
     * Set Purchase duration.
     * @param TimeSpan Purchase duration.
     */
    public void setTimeSpan(Long TimeSpan) {
        this.TimeSpan = TimeSpan;
    }

    /**
     * Get Duration unit. 
     * @return TimeUnit Duration unit.
     */
    public String getTimeUnit() {
        return this.TimeUnit;
    }

    /**
     * Set Duration unit.
     * @param TimeUnit Duration unit.
     */
    public void setTimeUnit(String TimeUnit) {
        this.TimeUnit = TimeUnit;
    }

    /**
     * Get Resource ID 
     * @return ResourceId Resource ID
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set Resource ID
     * @param ResourceId Resource ID
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    public LogAnalysisPayItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisPayItem(LogAnalysisPayItem source) {
        if (source.ItemType != null) {
            this.ItemType = new String(source.ItemType);
        }
        if (source.LogStorage != null) {
            this.LogStorage = new Long(source.LogStorage);
        }
        if (source.LogIngestion != null) {
            this.LogIngestion = new Long(source.LogIngestion);
        }
        if (source.BeginTime != null) {
            this.BeginTime = new String(source.BeginTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.OrderStatus != null) {
            this.OrderStatus = new Long(source.OrderStatus);
        }
        if (source.PayMode != null) {
            this.PayMode = new Long(source.PayMode);
        }
        if (source.AutoRenew != null) {
            this.AutoRenew = new Long(source.AutoRenew);
        }
        if (source.TimeSpan != null) {
            this.TimeSpan = new Long(source.TimeSpan);
        }
        if (source.TimeUnit != null) {
            this.TimeUnit = new String(source.TimeUnit);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemType", this.ItemType);
        this.setParamSimple(map, prefix + "LogStorage", this.LogStorage);
        this.setParamSimple(map, prefix + "LogIngestion", this.LogIngestion);
        this.setParamSimple(map, prefix + "BeginTime", this.BeginTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "OrderStatus", this.OrderStatus);
        this.setParamSimple(map, prefix + "PayMode", this.PayMode);
        this.setParamSimple(map, prefix + "AutoRenew", this.AutoRenew);
        this.setParamSimple(map, prefix + "TimeSpan", this.TimeSpan);
        this.setParamSimple(map, prefix + "TimeUnit", this.TimeUnit);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);

    }
}

