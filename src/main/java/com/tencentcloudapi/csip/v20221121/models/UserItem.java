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

public class UserItem extends AbstractModel {

    /**
    * <p>appid of the logged-in user.</p>
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * <p>User type.</p>
    */
    @SerializedName("AccountType")
    @Expose
    private Long AccountType;

    /**
    * <p>User payment type.</p>
    */
    @SerializedName("PayType")
    @Expose
    private Long PayType;

    /**
    * <p>Total quota.</p>
    */
    @SerializedName("TotalQuota")
    @Expose
    private Long TotalQuota;

    /**
    * <p>Consumed quota.</p>
    */
    @SerializedName("CostQuota")
    @Expose
    private Long CostQuota;

    /**
    * <p>Cloud vendor information.</p>
    */
    @SerializedName("Providers")
    @Expose
    private String [] Providers;

    /**
    * <p>refresh: refreshed next time; expire: not refreshed next time.</p>
    */
    @SerializedName("QuotaFlushType")
    @Expose
    private String QuotaFlushType;

    /**
    * <p>Next quota refresh time.</p>
    */
    @SerializedName("QuotaFlushTime")
    @Expose
    private String QuotaFlushTime;

    /**
    * <p>Purchase type.</p>
    */
    @SerializedName("QuotaSource")
    @Expose
    private Long QuotaSource;

    /**
    * <p>appid of the sharing party if shared, or 0 if self-purchased or no quota.</p>
    */
    @SerializedName("ShareFromAppID")
    @Expose
    private Long ShareFromAppID;

    /**
    * <p>Account of the quota sharing party.</p>
    */
    @SerializedName("ShareFromUser")
    @Expose
    private String ShareFromUser;

    /**
    * <p>Whether it is a trial order.</p>
    */
    @SerializedName("IsTrialOrder")
    @Expose
    private Long IsTrialOrder;

    /**
     * Get <p>appid of the logged-in user.</p> 
     * @return AppID <p>appid of the logged-in user.</p>
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set <p>appid of the logged-in user.</p>
     * @param AppID <p>appid of the logged-in user.</p>
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get <p>User type.</p> 
     * @return AccountType <p>User type.</p>
     */
    public Long getAccountType() {
        return this.AccountType;
    }

    /**
     * Set <p>User type.</p>
     * @param AccountType <p>User type.</p>
     */
    public void setAccountType(Long AccountType) {
        this.AccountType = AccountType;
    }

    /**
     * Get <p>User payment type.</p> 
     * @return PayType <p>User payment type.</p>
     */
    public Long getPayType() {
        return this.PayType;
    }

    /**
     * Set <p>User payment type.</p>
     * @param PayType <p>User payment type.</p>
     */
    public void setPayType(Long PayType) {
        this.PayType = PayType;
    }

    /**
     * Get <p>Total quota.</p> 
     * @return TotalQuota <p>Total quota.</p>
     */
    public Long getTotalQuota() {
        return this.TotalQuota;
    }

    /**
     * Set <p>Total quota.</p>
     * @param TotalQuota <p>Total quota.</p>
     */
    public void setTotalQuota(Long TotalQuota) {
        this.TotalQuota = TotalQuota;
    }

    /**
     * Get <p>Consumed quota.</p> 
     * @return CostQuota <p>Consumed quota.</p>
     */
    public Long getCostQuota() {
        return this.CostQuota;
    }

    /**
     * Set <p>Consumed quota.</p>
     * @param CostQuota <p>Consumed quota.</p>
     */
    public void setCostQuota(Long CostQuota) {
        this.CostQuota = CostQuota;
    }

    /**
     * Get <p>Cloud vendor information.</p> 
     * @return Providers <p>Cloud vendor information.</p>
     */
    public String [] getProviders() {
        return this.Providers;
    }

    /**
     * Set <p>Cloud vendor information.</p>
     * @param Providers <p>Cloud vendor information.</p>
     */
    public void setProviders(String [] Providers) {
        this.Providers = Providers;
    }

    /**
     * Get <p>refresh: refreshed next time; expire: not refreshed next time.</p> 
     * @return QuotaFlushType <p>refresh: refreshed next time; expire: not refreshed next time.</p>
     */
    public String getQuotaFlushType() {
        return this.QuotaFlushType;
    }

    /**
     * Set <p>refresh: refreshed next time; expire: not refreshed next time.</p>
     * @param QuotaFlushType <p>refresh: refreshed next time; expire: not refreshed next time.</p>
     */
    public void setQuotaFlushType(String QuotaFlushType) {
        this.QuotaFlushType = QuotaFlushType;
    }

    /**
     * Get <p>Next quota refresh time.</p> 
     * @return QuotaFlushTime <p>Next quota refresh time.</p>
     */
    public String getQuotaFlushTime() {
        return this.QuotaFlushTime;
    }

    /**
     * Set <p>Next quota refresh time.</p>
     * @param QuotaFlushTime <p>Next quota refresh time.</p>
     */
    public void setQuotaFlushTime(String QuotaFlushTime) {
        this.QuotaFlushTime = QuotaFlushTime;
    }

    /**
     * Get <p>Purchase type.</p> 
     * @return QuotaSource <p>Purchase type.</p>
     */
    public Long getQuotaSource() {
        return this.QuotaSource;
    }

    /**
     * Set <p>Purchase type.</p>
     * @param QuotaSource <p>Purchase type.</p>
     */
    public void setQuotaSource(Long QuotaSource) {
        this.QuotaSource = QuotaSource;
    }

    /**
     * Get <p>appid of the sharing party if shared, or 0 if self-purchased or no quota.</p> 
     * @return ShareFromAppID <p>appid of the sharing party if shared, or 0 if self-purchased or no quota.</p>
     */
    public Long getShareFromAppID() {
        return this.ShareFromAppID;
    }

    /**
     * Set <p>appid of the sharing party if shared, or 0 if self-purchased or no quota.</p>
     * @param ShareFromAppID <p>appid of the sharing party if shared, or 0 if self-purchased or no quota.</p>
     */
    public void setShareFromAppID(Long ShareFromAppID) {
        this.ShareFromAppID = ShareFromAppID;
    }

    /**
     * Get <p>Account of the quota sharing party.</p> 
     * @return ShareFromUser <p>Account of the quota sharing party.</p>
     */
    public String getShareFromUser() {
        return this.ShareFromUser;
    }

    /**
     * Set <p>Account of the quota sharing party.</p>
     * @param ShareFromUser <p>Account of the quota sharing party.</p>
     */
    public void setShareFromUser(String ShareFromUser) {
        this.ShareFromUser = ShareFromUser;
    }

    /**
     * Get <p>Whether it is a trial order.</p> 
     * @return IsTrialOrder <p>Whether it is a trial order.</p>
     */
    public Long getIsTrialOrder() {
        return this.IsTrialOrder;
    }

    /**
     * Set <p>Whether it is a trial order.</p>
     * @param IsTrialOrder <p>Whether it is a trial order.</p>
     */
    public void setIsTrialOrder(Long IsTrialOrder) {
        this.IsTrialOrder = IsTrialOrder;
    }

    public UserItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UserItem(UserItem source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.AccountType != null) {
            this.AccountType = new Long(source.AccountType);
        }
        if (source.PayType != null) {
            this.PayType = new Long(source.PayType);
        }
        if (source.TotalQuota != null) {
            this.TotalQuota = new Long(source.TotalQuota);
        }
        if (source.CostQuota != null) {
            this.CostQuota = new Long(source.CostQuota);
        }
        if (source.Providers != null) {
            this.Providers = new String[source.Providers.length];
            for (int i = 0; i < source.Providers.length; i++) {
                this.Providers[i] = new String(source.Providers[i]);
            }
        }
        if (source.QuotaFlushType != null) {
            this.QuotaFlushType = new String(source.QuotaFlushType);
        }
        if (source.QuotaFlushTime != null) {
            this.QuotaFlushTime = new String(source.QuotaFlushTime);
        }
        if (source.QuotaSource != null) {
            this.QuotaSource = new Long(source.QuotaSource);
        }
        if (source.ShareFromAppID != null) {
            this.ShareFromAppID = new Long(source.ShareFromAppID);
        }
        if (source.ShareFromUser != null) {
            this.ShareFromUser = new String(source.ShareFromUser);
        }
        if (source.IsTrialOrder != null) {
            this.IsTrialOrder = new Long(source.IsTrialOrder);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "AccountType", this.AccountType);
        this.setParamSimple(map, prefix + "PayType", this.PayType);
        this.setParamSimple(map, prefix + "TotalQuota", this.TotalQuota);
        this.setParamSimple(map, prefix + "CostQuota", this.CostQuota);
        this.setParamArraySimple(map, prefix + "Providers.", this.Providers);
        this.setParamSimple(map, prefix + "QuotaFlushType", this.QuotaFlushType);
        this.setParamSimple(map, prefix + "QuotaFlushTime", this.QuotaFlushTime);
        this.setParamSimple(map, prefix + "QuotaSource", this.QuotaSource);
        this.setParamSimple(map, prefix + "ShareFromAppID", this.ShareFromAppID);
        this.setParamSimple(map, prefix + "ShareFromUser", this.ShareFromUser);
        this.setParamSimple(map, prefix + "IsTrialOrder", this.IsTrialOrder);

    }
}

