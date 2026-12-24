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

public class LogAnalysisDeliveryConfig extends AbstractModel {

    /**
    * <p>Product name</p>
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>Log category.</p>
    */
    @SerializedName("LogCategory")
    @Expose
    private String LogCategory;

    /**
    * <p>Delivery switch. 1: Enabled. 0: Disabled.</p>
    */
    @SerializedName("Switch")
    @Expose
    private Long Switch;

    /**
    * <p>topic name.</p>
    */
    @SerializedName("TopicName")
    @Expose
    private String TopicName;

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Log subcategory.</p>
    */
    @SerializedName("LogSubCategory")
    @Expose
    private String [] LogSubCategory;

    /**
    * <p>Whether to include all categories.</p>
    */
    @SerializedName("IsAllSubCategory")
    @Expose
    private Long IsAllSubCategory;

    /**
    * <p>Log topic ID.</p>
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * <p>Region.</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>Log name.</p>
    */
    @SerializedName("LogsetName")
    @Expose
    private String LogsetName;

    /**
    * <p>Logset ID.</p>
    */
    @SerializedName("LogsetId")
    @Expose
    private String LogsetId;

    /**
    * <p>List of source account UINs.</p>
    */
    @SerializedName("Uin")
    @Expose
    private String [] Uin;

    /**
    * <p>Member IDs corresponding to the delivery configuration.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Delivery status. 1: Normal. 2: With errors. 3: Failed.</p>
    */
    @SerializedName("DeliveryStatus")
    @Expose
    private Long DeliveryStatus;

    /**
    * <p>Error information.</p>
    */
    @SerializedName("ErrorInfo")
    @Expose
    private String ErrorInfo;

    /**
    * <p>Last update time (read-only field).</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>List of source account AppIDs.</p>
    */
    @SerializedName("AppId")
    @Expose
    private String [] AppId;

    /**
     * Get <p>Product name</p> 
     * @return Product <p>Product name</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>Product name</p>
     * @param Product <p>Product name</p>
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>Log category.</p> 
     * @return LogCategory <p>Log category.</p>
     */
    public String getLogCategory() {
        return this.LogCategory;
    }

    /**
     * Set <p>Log category.</p>
     * @param LogCategory <p>Log category.</p>
     */
    public void setLogCategory(String LogCategory) {
        this.LogCategory = LogCategory;
    }

    /**
     * Get <p>Delivery switch. 1: Enabled. 0: Disabled.</p> 
     * @return Switch <p>Delivery switch. 1: Enabled. 0: Disabled.</p>
     */
    public Long getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>Delivery switch. 1: Enabled. 0: Disabled.</p>
     * @param Switch <p>Delivery switch. 1: Enabled. 0: Disabled.</p>
     */
    public void setSwitch(Long Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>topic name.</p> 
     * @return TopicName <p>topic name.</p>
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set <p>topic name.</p>
     * @param TopicName <p>topic name.</p>
     */
    public void setTopicName(String TopicName) {
        this.TopicName = TopicName;
    }

    /**
     * Get <p>Instance ID.</p> 
     * @return InstanceId <p>Instance ID.</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>Instance ID.</p>
     * @param InstanceId <p>Instance ID.</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>Log subcategory.</p> 
     * @return LogSubCategory <p>Log subcategory.</p>
     */
    public String [] getLogSubCategory() {
        return this.LogSubCategory;
    }

    /**
     * Set <p>Log subcategory.</p>
     * @param LogSubCategory <p>Log subcategory.</p>
     */
    public void setLogSubCategory(String [] LogSubCategory) {
        this.LogSubCategory = LogSubCategory;
    }

    /**
     * Get <p>Whether to include all categories.</p> 
     * @return IsAllSubCategory <p>Whether to include all categories.</p>
     */
    public Long getIsAllSubCategory() {
        return this.IsAllSubCategory;
    }

    /**
     * Set <p>Whether to include all categories.</p>
     * @param IsAllSubCategory <p>Whether to include all categories.</p>
     */
    public void setIsAllSubCategory(Long IsAllSubCategory) {
        this.IsAllSubCategory = IsAllSubCategory;
    }

    /**
     * Get <p>Log topic ID.</p> 
     * @return TopicId <p>Log topic ID.</p>
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set <p>Log topic ID.</p>
     * @param TopicId <p>Log topic ID.</p>
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get <p>Region.</p> 
     * @return Region <p>Region.</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>Region.</p>
     * @param Region <p>Region.</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>Log name.</p> 
     * @return LogsetName <p>Log name.</p>
     */
    public String getLogsetName() {
        return this.LogsetName;
    }

    /**
     * Set <p>Log name.</p>
     * @param LogsetName <p>Log name.</p>
     */
    public void setLogsetName(String LogsetName) {
        this.LogsetName = LogsetName;
    }

    /**
     * Get <p>Logset ID.</p> 
     * @return LogsetId <p>Logset ID.</p>
     */
    public String getLogsetId() {
        return this.LogsetId;
    }

    /**
     * Set <p>Logset ID.</p>
     * @param LogsetId <p>Logset ID.</p>
     */
    public void setLogsetId(String LogsetId) {
        this.LogsetId = LogsetId;
    }

    /**
     * Get <p>List of source account UINs.</p> 
     * @return Uin <p>List of source account UINs.</p>
     */
    public String [] getUin() {
        return this.Uin;
    }

    /**
     * Set <p>List of source account UINs.</p>
     * @param Uin <p>List of source account UINs.</p>
     */
    public void setUin(String [] Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>Member IDs corresponding to the delivery configuration.</p> 
     * @return MemberId <p>Member IDs corresponding to the delivery configuration.</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member IDs corresponding to the delivery configuration.</p>
     * @param MemberId <p>Member IDs corresponding to the delivery configuration.</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Delivery status. 1: Normal. 2: With errors. 3: Failed.</p> 
     * @return DeliveryStatus <p>Delivery status. 1: Normal. 2: With errors. 3: Failed.</p>
     */
    public Long getDeliveryStatus() {
        return this.DeliveryStatus;
    }

    /**
     * Set <p>Delivery status. 1: Normal. 2: With errors. 3: Failed.</p>
     * @param DeliveryStatus <p>Delivery status. 1: Normal. 2: With errors. 3: Failed.</p>
     */
    public void setDeliveryStatus(Long DeliveryStatus) {
        this.DeliveryStatus = DeliveryStatus;
    }

    /**
     * Get <p>Error information.</p> 
     * @return ErrorInfo <p>Error information.</p>
     */
    public String getErrorInfo() {
        return this.ErrorInfo;
    }

    /**
     * Set <p>Error information.</p>
     * @param ErrorInfo <p>Error information.</p>
     */
    public void setErrorInfo(String ErrorInfo) {
        this.ErrorInfo = ErrorInfo;
    }

    /**
     * Get <p>Last update time (read-only field).</p> 
     * @return UpdateTime <p>Last update time (read-only field).</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Last update time (read-only field).</p>
     * @param UpdateTime <p>Last update time (read-only field).</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>List of source account AppIDs.</p> 
     * @return AppId <p>List of source account AppIDs.</p>
     */
    public String [] getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>List of source account AppIDs.</p>
     * @param AppId <p>List of source account AppIDs.</p>
     */
    public void setAppId(String [] AppId) {
        this.AppId = AppId;
    }

    public LogAnalysisDeliveryConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisDeliveryConfig(LogAnalysisDeliveryConfig source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.LogCategory != null) {
            this.LogCategory = new String(source.LogCategory);
        }
        if (source.Switch != null) {
            this.Switch = new Long(source.Switch);
        }
        if (source.TopicName != null) {
            this.TopicName = new String(source.TopicName);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.LogSubCategory != null) {
            this.LogSubCategory = new String[source.LogSubCategory.length];
            for (int i = 0; i < source.LogSubCategory.length; i++) {
                this.LogSubCategory[i] = new String(source.LogSubCategory[i]);
            }
        }
        if (source.IsAllSubCategory != null) {
            this.IsAllSubCategory = new Long(source.IsAllSubCategory);
        }
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.LogsetName != null) {
            this.LogsetName = new String(source.LogsetName);
        }
        if (source.LogsetId != null) {
            this.LogsetId = new String(source.LogsetId);
        }
        if (source.Uin != null) {
            this.Uin = new String[source.Uin.length];
            for (int i = 0; i < source.Uin.length; i++) {
                this.Uin[i] = new String(source.Uin[i]);
            }
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.DeliveryStatus != null) {
            this.DeliveryStatus = new Long(source.DeliveryStatus);
        }
        if (source.ErrorInfo != null) {
            this.ErrorInfo = new String(source.ErrorInfo);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.AppId != null) {
            this.AppId = new String[source.AppId.length];
            for (int i = 0; i < source.AppId.length; i++) {
                this.AppId[i] = new String(source.AppId[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "LogCategory", this.LogCategory);
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamSimple(map, prefix + "TopicName", this.TopicName);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamArraySimple(map, prefix + "LogSubCategory.", this.LogSubCategory);
        this.setParamSimple(map, prefix + "IsAllSubCategory", this.IsAllSubCategory);
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "LogsetName", this.LogsetName);
        this.setParamSimple(map, prefix + "LogsetId", this.LogsetId);
        this.setParamArraySimple(map, prefix + "Uin.", this.Uin);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "DeliveryStatus", this.DeliveryStatus);
        this.setParamSimple(map, prefix + "ErrorInfo", this.ErrorInfo);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamArraySimple(map, prefix + "AppId.", this.AppId);

    }
}

