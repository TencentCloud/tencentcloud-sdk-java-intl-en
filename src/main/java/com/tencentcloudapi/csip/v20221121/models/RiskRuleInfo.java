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

public class RiskRuleInfo extends AbstractModel {

    /**
    * <p>Risk check item ID</p>
    */
    @SerializedName("RuleID")
    @Expose
    private String RuleID;

    /**
    * <p>Cloud vendor name</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>Instance type</p>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>Risk name</p>
    */
    @SerializedName("RiskTitle")
    @Expose
    private String RiskTitle;

    /**
    * <p>Check type.</p><p>Valid values:</p><ul><li>network_security: Network security</li><li>data_security: Data security</li><li>account_security: Account security</li><li>basic_security: Basic security</li><li>security_audit: Security audit</li><li>config_security: Configuration security</li><li>auth_control: Authentication control</li><li>permission_control: Permission control</li></ul>
    */
    @SerializedName("CheckType")
    @Expose
    private String CheckType;

    /**
    * <p>Risk level.</p><p>Valid values:</p><ul><li>critical: Critical</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul>
    */
    @SerializedName("RiskLevel")
    @Expose
    private String RiskLevel;

    /**
    * <p>Risk impact</p>
    */
    @SerializedName("RiskInfluence")
    @Expose
    private String RiskInfluence;

    /**
    * <p>Link to the risk remediation guide report</p>
    */
    @SerializedName("RiskFixAdvance")
    @Expose
    private String RiskFixAdvance;

    /**
    * <p>Boundary control.</p><p>Valid values:</p><ul><li>emergency: Emergency risk governance</li><li>expose: Boundary control</li><li>asset_weakness: Cloud asset hardening</li><li>safety_protection: Security protection improvement</li><li>optimize: Deep optimization</li></ul>
    */
    @SerializedName("DispositionType")
    @Expose
    private String DispositionType;

    /**
     * Get <p>Risk check item ID</p> 
     * @return RuleID <p>Risk check item ID</p>
     */
    public String getRuleID() {
        return this.RuleID;
    }

    /**
     * Set <p>Risk check item ID</p>
     * @param RuleID <p>Risk check item ID</p>
     */
    public void setRuleID(String RuleID) {
        this.RuleID = RuleID;
    }

    /**
     * Get <p>Cloud vendor name</p> 
     * @return Provider <p>Cloud vendor name</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>Cloud vendor name</p>
     * @param Provider <p>Cloud vendor name</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>Instance type</p> 
     * @return InstanceType <p>Instance type</p>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>Instance type</p>
     * @param InstanceType <p>Instance type</p>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>Risk name</p> 
     * @return RiskTitle <p>Risk name</p>
     */
    public String getRiskTitle() {
        return this.RiskTitle;
    }

    /**
     * Set <p>Risk name</p>
     * @param RiskTitle <p>Risk name</p>
     */
    public void setRiskTitle(String RiskTitle) {
        this.RiskTitle = RiskTitle;
    }

    /**
     * Get <p>Check type.</p><p>Valid values:</p><ul><li>network_security: Network security</li><li>data_security: Data security</li><li>account_security: Account security</li><li>basic_security: Basic security</li><li>security_audit: Security audit</li><li>config_security: Configuration security</li><li>auth_control: Authentication control</li><li>permission_control: Permission control</li></ul> 
     * @return CheckType <p>Check type.</p><p>Valid values:</p><ul><li>network_security: Network security</li><li>data_security: Data security</li><li>account_security: Account security</li><li>basic_security: Basic security</li><li>security_audit: Security audit</li><li>config_security: Configuration security</li><li>auth_control: Authentication control</li><li>permission_control: Permission control</li></ul>
     */
    public String getCheckType() {
        return this.CheckType;
    }

    /**
     * Set <p>Check type.</p><p>Valid values:</p><ul><li>network_security: Network security</li><li>data_security: Data security</li><li>account_security: Account security</li><li>basic_security: Basic security</li><li>security_audit: Security audit</li><li>config_security: Configuration security</li><li>auth_control: Authentication control</li><li>permission_control: Permission control</li></ul>
     * @param CheckType <p>Check type.</p><p>Valid values:</p><ul><li>network_security: Network security</li><li>data_security: Data security</li><li>account_security: Account security</li><li>basic_security: Basic security</li><li>security_audit: Security audit</li><li>config_security: Configuration security</li><li>auth_control: Authentication control</li><li>permission_control: Permission control</li></ul>
     */
    public void setCheckType(String CheckType) {
        this.CheckType = CheckType;
    }

    /**
     * Get <p>Risk level.</p><p>Valid values:</p><ul><li>critical: Critical</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul> 
     * @return RiskLevel <p>Risk level.</p><p>Valid values:</p><ul><li>critical: Critical</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul>
     */
    public String getRiskLevel() {
        return this.RiskLevel;
    }

    /**
     * Set <p>Risk level.</p><p>Valid values:</p><ul><li>critical: Critical</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul>
     * @param RiskLevel <p>Risk level.</p><p>Valid values:</p><ul><li>critical: Critical</li><li>high: High</li><li>medium: Medium</li><li>low: Low</li></ul>
     */
    public void setRiskLevel(String RiskLevel) {
        this.RiskLevel = RiskLevel;
    }

    /**
     * Get <p>Risk impact</p> 
     * @return RiskInfluence <p>Risk impact</p>
     */
    public String getRiskInfluence() {
        return this.RiskInfluence;
    }

    /**
     * Set <p>Risk impact</p>
     * @param RiskInfluence <p>Risk impact</p>
     */
    public void setRiskInfluence(String RiskInfluence) {
        this.RiskInfluence = RiskInfluence;
    }

    /**
     * Get <p>Link to the risk remediation guide report</p> 
     * @return RiskFixAdvance <p>Link to the risk remediation guide report</p>
     */
    public String getRiskFixAdvance() {
        return this.RiskFixAdvance;
    }

    /**
     * Set <p>Link to the risk remediation guide report</p>
     * @param RiskFixAdvance <p>Link to the risk remediation guide report</p>
     */
    public void setRiskFixAdvance(String RiskFixAdvance) {
        this.RiskFixAdvance = RiskFixAdvance;
    }

    /**
     * Get <p>Boundary control.</p><p>Valid values:</p><ul><li>emergency: Emergency risk governance</li><li>expose: Boundary control</li><li>asset_weakness: Cloud asset hardening</li><li>safety_protection: Security protection improvement</li><li>optimize: Deep optimization</li></ul> 
     * @return DispositionType <p>Boundary control.</p><p>Valid values:</p><ul><li>emergency: Emergency risk governance</li><li>expose: Boundary control</li><li>asset_weakness: Cloud asset hardening</li><li>safety_protection: Security protection improvement</li><li>optimize: Deep optimization</li></ul>
     */
    public String getDispositionType() {
        return this.DispositionType;
    }

    /**
     * Set <p>Boundary control.</p><p>Valid values:</p><ul><li>emergency: Emergency risk governance</li><li>expose: Boundary control</li><li>asset_weakness: Cloud asset hardening</li><li>safety_protection: Security protection improvement</li><li>optimize: Deep optimization</li></ul>
     * @param DispositionType <p>Boundary control.</p><p>Valid values:</p><ul><li>emergency: Emergency risk governance</li><li>expose: Boundary control</li><li>asset_weakness: Cloud asset hardening</li><li>safety_protection: Security protection improvement</li><li>optimize: Deep optimization</li></ul>
     */
    public void setDispositionType(String DispositionType) {
        this.DispositionType = DispositionType;
    }

    public RiskRuleInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskRuleInfo(RiskRuleInfo source) {
        if (source.RuleID != null) {
            this.RuleID = new String(source.RuleID);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.RiskTitle != null) {
            this.RiskTitle = new String(source.RiskTitle);
        }
        if (source.CheckType != null) {
            this.CheckType = new String(source.CheckType);
        }
        if (source.RiskLevel != null) {
            this.RiskLevel = new String(source.RiskLevel);
        }
        if (source.RiskInfluence != null) {
            this.RiskInfluence = new String(source.RiskInfluence);
        }
        if (source.RiskFixAdvance != null) {
            this.RiskFixAdvance = new String(source.RiskFixAdvance);
        }
        if (source.DispositionType != null) {
            this.DispositionType = new String(source.DispositionType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RuleID", this.RuleID);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "RiskTitle", this.RiskTitle);
        this.setParamSimple(map, prefix + "CheckType", this.CheckType);
        this.setParamSimple(map, prefix + "RiskLevel", this.RiskLevel);
        this.setParamSimple(map, prefix + "RiskInfluence", this.RiskInfluence);
        this.setParamSimple(map, prefix + "RiskFixAdvance", this.RiskFixAdvance);
        this.setParamSimple(map, prefix + "DispositionType", this.DispositionType);

    }
}

