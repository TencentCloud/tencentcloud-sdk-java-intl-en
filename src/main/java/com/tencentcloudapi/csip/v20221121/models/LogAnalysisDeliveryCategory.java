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

public class LogAnalysisDeliveryCategory extends AbstractModel {

    /**
    * <p>Product name.</p>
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
    * <p>Category-level shipping switch. 0: Disabled; 1: Enabled.</p>
    */
    @SerializedName("Switch")
    @Expose
    private Long Switch;

    /**
    * <p>Category-level aggregation shipping status. Read-only field, ignored when writing. 0: Not configured; 1: Normal; 2: Abnormal; 4: Disabled.</p>
    */
    @SerializedName("DeliveryStatus")
    @Expose
    private Long DeliveryStatus;

    /**
    * <p>All shipping rule groups under this category. The request is the complete set: Rule groups that exist in the database but are not submitted this time will be deleted.</p>
    */
    @SerializedName("RuleGroups")
    @Expose
    private LogAnalysisDeliveryRuleGroup [] RuleGroups;

    /**
     * Get <p>Product name.</p> 
     * @return Product <p>Product name.</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>Product name.</p>
     * @param Product <p>Product name.</p>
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
     * Get <p>Category-level shipping switch. 0: Disabled; 1: Enabled.</p> 
     * @return Switch <p>Category-level shipping switch. 0: Disabled; 1: Enabled.</p>
     */
    public Long getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>Category-level shipping switch. 0: Disabled; 1: Enabled.</p>
     * @param Switch <p>Category-level shipping switch. 0: Disabled; 1: Enabled.</p>
     */
    public void setSwitch(Long Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>Category-level aggregation shipping status. Read-only field, ignored when writing. 0: Not configured; 1: Normal; 2: Abnormal; 4: Disabled.</p> 
     * @return DeliveryStatus <p>Category-level aggregation shipping status. Read-only field, ignored when writing. 0: Not configured; 1: Normal; 2: Abnormal; 4: Disabled.</p>
     */
    public Long getDeliveryStatus() {
        return this.DeliveryStatus;
    }

    /**
     * Set <p>Category-level aggregation shipping status. Read-only field, ignored when writing. 0: Not configured; 1: Normal; 2: Abnormal; 4: Disabled.</p>
     * @param DeliveryStatus <p>Category-level aggregation shipping status. Read-only field, ignored when writing. 0: Not configured; 1: Normal; 2: Abnormal; 4: Disabled.</p>
     */
    public void setDeliveryStatus(Long DeliveryStatus) {
        this.DeliveryStatus = DeliveryStatus;
    }

    /**
     * Get <p>All shipping rule groups under this category. The request is the complete set: Rule groups that exist in the database but are not submitted this time will be deleted.</p> 
     * @return RuleGroups <p>All shipping rule groups under this category. The request is the complete set: Rule groups that exist in the database but are not submitted this time will be deleted.</p>
     */
    public LogAnalysisDeliveryRuleGroup [] getRuleGroups() {
        return this.RuleGroups;
    }

    /**
     * Set <p>All shipping rule groups under this category. The request is the complete set: Rule groups that exist in the database but are not submitted this time will be deleted.</p>
     * @param RuleGroups <p>All shipping rule groups under this category. The request is the complete set: Rule groups that exist in the database but are not submitted this time will be deleted.</p>
     */
    public void setRuleGroups(LogAnalysisDeliveryRuleGroup [] RuleGroups) {
        this.RuleGroups = RuleGroups;
    }

    public LogAnalysisDeliveryCategory() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisDeliveryCategory(LogAnalysisDeliveryCategory source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.LogCategory != null) {
            this.LogCategory = new String(source.LogCategory);
        }
        if (source.Switch != null) {
            this.Switch = new Long(source.Switch);
        }
        if (source.DeliveryStatus != null) {
            this.DeliveryStatus = new Long(source.DeliveryStatus);
        }
        if (source.RuleGroups != null) {
            this.RuleGroups = new LogAnalysisDeliveryRuleGroup[source.RuleGroups.length];
            for (int i = 0; i < source.RuleGroups.length; i++) {
                this.RuleGroups[i] = new LogAnalysisDeliveryRuleGroup(source.RuleGroups[i]);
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
        this.setParamSimple(map, prefix + "DeliveryStatus", this.DeliveryStatus);
        this.setParamArrayObj(map, prefix + "RuleGroups.", this.RuleGroups);

    }
}

