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

public class SandboxStat extends AbstractModel {

    /**
    * <p>Sandbox module name</p><p>Valid values:</p><ul><li>ACL: Access control</li><li>DLP: Data leakage prevention</li><li>LLM_AUDIT: LLM audit</li></ul>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Number of enabled rules</p>
    */
    @SerializedName("RuleEnabledCount")
    @Expose
    private Long RuleEnabledCount;

    /**
    * <p>Total number of rules, that is, the number of custom rules that are not deleted</p>
    */
    @SerializedName("RuleCount")
    @Expose
    private Long RuleCount;

    /**
    * <p>Number of effective assets, that is, the number of hosts covered by at least one enabled host rule of this module</p>
    */
    @SerializedName("AssetEnabledCount")
    @Expose
    private Long AssetEnabledCount;

    /**
    * <p>Total number of assets, that is, the number of AI Agent hosts</p>
    */
    @SerializedName("AssetCount")
    @Expose
    private Long AssetCount;

    /**
    * <p>Number of unresolved alerts</p>
    */
    @SerializedName("AlertCount")
    @Expose
    private Long AlertCount;

    /**
    * <p>Number of new alerts today, counted by the time when alerts are first generated</p>
    */
    @SerializedName("AlertNewCount")
    @Expose
    private Long AlertNewCount;

    /**
     * Get <p>Sandbox module name</p><p>Valid values:</p><ul><li>ACL: Access control</li><li>DLP: Data leakage prevention</li><li>LLM_AUDIT: LLM audit</li></ul> 
     * @return Name <p>Sandbox module name</p><p>Valid values:</p><ul><li>ACL: Access control</li><li>DLP: Data leakage prevention</li><li>LLM_AUDIT: LLM audit</li></ul>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Sandbox module name</p><p>Valid values:</p><ul><li>ACL: Access control</li><li>DLP: Data leakage prevention</li><li>LLM_AUDIT: LLM audit</li></ul>
     * @param Name <p>Sandbox module name</p><p>Valid values:</p><ul><li>ACL: Access control</li><li>DLP: Data leakage prevention</li><li>LLM_AUDIT: LLM audit</li></ul>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Number of enabled rules</p> 
     * @return RuleEnabledCount <p>Number of enabled rules</p>
     */
    public Long getRuleEnabledCount() {
        return this.RuleEnabledCount;
    }

    /**
     * Set <p>Number of enabled rules</p>
     * @param RuleEnabledCount <p>Number of enabled rules</p>
     */
    public void setRuleEnabledCount(Long RuleEnabledCount) {
        this.RuleEnabledCount = RuleEnabledCount;
    }

    /**
     * Get <p>Total number of rules, that is, the number of custom rules that are not deleted</p> 
     * @return RuleCount <p>Total number of rules, that is, the number of custom rules that are not deleted</p>
     */
    public Long getRuleCount() {
        return this.RuleCount;
    }

    /**
     * Set <p>Total number of rules, that is, the number of custom rules that are not deleted</p>
     * @param RuleCount <p>Total number of rules, that is, the number of custom rules that are not deleted</p>
     */
    public void setRuleCount(Long RuleCount) {
        this.RuleCount = RuleCount;
    }

    /**
     * Get <p>Number of effective assets, that is, the number of hosts covered by at least one enabled host rule of this module</p> 
     * @return AssetEnabledCount <p>Number of effective assets, that is, the number of hosts covered by at least one enabled host rule of this module</p>
     */
    public Long getAssetEnabledCount() {
        return this.AssetEnabledCount;
    }

    /**
     * Set <p>Number of effective assets, that is, the number of hosts covered by at least one enabled host rule of this module</p>
     * @param AssetEnabledCount <p>Number of effective assets, that is, the number of hosts covered by at least one enabled host rule of this module</p>
     */
    public void setAssetEnabledCount(Long AssetEnabledCount) {
        this.AssetEnabledCount = AssetEnabledCount;
    }

    /**
     * Get <p>Total number of assets, that is, the number of AI Agent hosts</p> 
     * @return AssetCount <p>Total number of assets, that is, the number of AI Agent hosts</p>
     */
    public Long getAssetCount() {
        return this.AssetCount;
    }

    /**
     * Set <p>Total number of assets, that is, the number of AI Agent hosts</p>
     * @param AssetCount <p>Total number of assets, that is, the number of AI Agent hosts</p>
     */
    public void setAssetCount(Long AssetCount) {
        this.AssetCount = AssetCount;
    }

    /**
     * Get <p>Number of unresolved alerts</p> 
     * @return AlertCount <p>Number of unresolved alerts</p>
     */
    public Long getAlertCount() {
        return this.AlertCount;
    }

    /**
     * Set <p>Number of unresolved alerts</p>
     * @param AlertCount <p>Number of unresolved alerts</p>
     */
    public void setAlertCount(Long AlertCount) {
        this.AlertCount = AlertCount;
    }

    /**
     * Get <p>Number of new alerts today, counted by the time when alerts are first generated</p> 
     * @return AlertNewCount <p>Number of new alerts today, counted by the time when alerts are first generated</p>
     */
    public Long getAlertNewCount() {
        return this.AlertNewCount;
    }

    /**
     * Set <p>Number of new alerts today, counted by the time when alerts are first generated</p>
     * @param AlertNewCount <p>Number of new alerts today, counted by the time when alerts are first generated</p>
     */
    public void setAlertNewCount(Long AlertNewCount) {
        this.AlertNewCount = AlertNewCount;
    }

    public SandboxStat() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SandboxStat(SandboxStat source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.RuleEnabledCount != null) {
            this.RuleEnabledCount = new Long(source.RuleEnabledCount);
        }
        if (source.RuleCount != null) {
            this.RuleCount = new Long(source.RuleCount);
        }
        if (source.AssetEnabledCount != null) {
            this.AssetEnabledCount = new Long(source.AssetEnabledCount);
        }
        if (source.AssetCount != null) {
            this.AssetCount = new Long(source.AssetCount);
        }
        if (source.AlertCount != null) {
            this.AlertCount = new Long(source.AlertCount);
        }
        if (source.AlertNewCount != null) {
            this.AlertNewCount = new Long(source.AlertNewCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "RuleEnabledCount", this.RuleEnabledCount);
        this.setParamSimple(map, prefix + "RuleCount", this.RuleCount);
        this.setParamSimple(map, prefix + "AssetEnabledCount", this.AssetEnabledCount);
        this.setParamSimple(map, prefix + "AssetCount", this.AssetCount);
        this.setParamSimple(map, prefix + "AlertCount", this.AlertCount);
        this.setParamSimple(map, prefix + "AlertNewCount", this.AlertNewCount);

    }
}

