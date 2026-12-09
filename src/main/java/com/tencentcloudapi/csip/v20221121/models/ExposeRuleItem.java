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

public class ExposeRuleItem extends AbstractModel {

    /**
    * <p>Rule type.</p><p>Valid values:</p><ul><li>backendhost_high_baseline_risk: The backend host has weak passwords or unauthorized access.</li><li>all_port_open: All ports are open to the public.</li><li>use_high_risk_port: High-risk port numbers are used.</li><li>port_range_open: A range of ports is open to the public.</li><li>waf_access_no_acl: Waf is connected but no origin-pull ACL is configured.</li><li>use_unstandard_port: Non-standard port numbers are used.</li><li>unknown_asset: Shadow assets are detected.</li><li>unaccess_asset: The asset is currently inaccessible.</li></ul>
    */
    @SerializedName("RuleType")
    @Expose
    private String RuleType;

    /**
    * <p>Risk level.</p><p>Valid values:</p><ul><li>emergency: Emergency</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul>
    */
    @SerializedName("Severity")
    @Expose
    private String Severity;

    /**
    * <p>rule name</p>
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * <p>Fix suggestion.</p>
    */
    @SerializedName("FixAdvice")
    @Expose
    private String FixAdvice;

    /**
     * Get <p>Rule type.</p><p>Valid values:</p><ul><li>backendhost_high_baseline_risk: The backend host has weak passwords or unauthorized access.</li><li>all_port_open: All ports are open to the public.</li><li>use_high_risk_port: High-risk port numbers are used.</li><li>port_range_open: A range of ports is open to the public.</li><li>waf_access_no_acl: Waf is connected but no origin-pull ACL is configured.</li><li>use_unstandard_port: Non-standard port numbers are used.</li><li>unknown_asset: Shadow assets are detected.</li><li>unaccess_asset: The asset is currently inaccessible.</li></ul> 
     * @return RuleType <p>Rule type.</p><p>Valid values:</p><ul><li>backendhost_high_baseline_risk: The backend host has weak passwords or unauthorized access.</li><li>all_port_open: All ports are open to the public.</li><li>use_high_risk_port: High-risk port numbers are used.</li><li>port_range_open: A range of ports is open to the public.</li><li>waf_access_no_acl: Waf is connected but no origin-pull ACL is configured.</li><li>use_unstandard_port: Non-standard port numbers are used.</li><li>unknown_asset: Shadow assets are detected.</li><li>unaccess_asset: The asset is currently inaccessible.</li></ul>
     */
    public String getRuleType() {
        return this.RuleType;
    }

    /**
     * Set <p>Rule type.</p><p>Valid values:</p><ul><li>backendhost_high_baseline_risk: The backend host has weak passwords or unauthorized access.</li><li>all_port_open: All ports are open to the public.</li><li>use_high_risk_port: High-risk port numbers are used.</li><li>port_range_open: A range of ports is open to the public.</li><li>waf_access_no_acl: Waf is connected but no origin-pull ACL is configured.</li><li>use_unstandard_port: Non-standard port numbers are used.</li><li>unknown_asset: Shadow assets are detected.</li><li>unaccess_asset: The asset is currently inaccessible.</li></ul>
     * @param RuleType <p>Rule type.</p><p>Valid values:</p><ul><li>backendhost_high_baseline_risk: The backend host has weak passwords or unauthorized access.</li><li>all_port_open: All ports are open to the public.</li><li>use_high_risk_port: High-risk port numbers are used.</li><li>port_range_open: A range of ports is open to the public.</li><li>waf_access_no_acl: Waf is connected but no origin-pull ACL is configured.</li><li>use_unstandard_port: Non-standard port numbers are used.</li><li>unknown_asset: Shadow assets are detected.</li><li>unaccess_asset: The asset is currently inaccessible.</li></ul>
     */
    public void setRuleType(String RuleType) {
        this.RuleType = RuleType;
    }

    /**
     * Get <p>Risk level.</p><p>Valid values:</p><ul><li>emergency: Emergency</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul> 
     * @return Severity <p>Risk level.</p><p>Valid values:</p><ul><li>emergency: Emergency</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul>
     */
    public String getSeverity() {
        return this.Severity;
    }

    /**
     * Set <p>Risk level.</p><p>Valid values:</p><ul><li>emergency: Emergency</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul>
     * @param Severity <p>Risk level.</p><p>Valid values:</p><ul><li>emergency: Emergency</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul>
     */
    public void setSeverity(String Severity) {
        this.Severity = Severity;
    }

    /**
     * Get <p>rule name</p> 
     * @return Title <p>rule name</p>
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set <p>rule name</p>
     * @param Title <p>rule name</p>
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get <p>Fix suggestion.</p> 
     * @return FixAdvice <p>Fix suggestion.</p>
     */
    public String getFixAdvice() {
        return this.FixAdvice;
    }

    /**
     * Set <p>Fix suggestion.</p>
     * @param FixAdvice <p>Fix suggestion.</p>
     */
    public void setFixAdvice(String FixAdvice) {
        this.FixAdvice = FixAdvice;
    }

    public ExposeRuleItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExposeRuleItem(ExposeRuleItem source) {
        if (source.RuleType != null) {
            this.RuleType = new String(source.RuleType);
        }
        if (source.Severity != null) {
            this.Severity = new String(source.Severity);
        }
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.FixAdvice != null) {
            this.FixAdvice = new String(source.FixAdvice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RuleType", this.RuleType);
        this.setParamSimple(map, prefix + "Severity", this.Severity);
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamSimple(map, prefix + "FixAdvice", this.FixAdvice);

    }
}

