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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWForwardDesensitizeConfig extends AbstractModel {

    /**
    * <p>Master switch for forwarding data masking configuration.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>Built-in rule types: Phone, IdCard, BankCard, Email, IP, and Name.</p>
    */
    @SerializedName("PredefinedRuleTypes")
    @Expose
    private String [] PredefinedRuleTypes;

    /**
    * <p>Custom rules. A maximum of 20 rules is allowed.</p>
    */
    @SerializedName("CustomRules")
    @Expose
    private AIGWCustomDesensitizeRule [] CustomRules;

    /**
    * <p>Placeholder format for built-in rules. The maximum length is 32 characters. If this parameter is left empty, the default value is [{type}].</p>
    */
    @SerializedName("PlaceholderFormat")
    @Expose
    private String PlaceholderFormat;

    /**
    * <p>Handling of data masking failures: Reject (reject the request) or Skip (skip data masking and forward the request).</p>
    */
    @SerializedName("OnFailure")
    @Expose
    private String OnFailure;

    /**
     * Get <p>Master switch for forwarding data masking configuration.</p> 
     * @return Enabled <p>Master switch for forwarding data masking configuration.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Master switch for forwarding data masking configuration.</p>
     * @param Enabled <p>Master switch for forwarding data masking configuration.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>Built-in rule types: Phone, IdCard, BankCard, Email, IP, and Name.</p> 
     * @return PredefinedRuleTypes <p>Built-in rule types: Phone, IdCard, BankCard, Email, IP, and Name.</p>
     */
    public String [] getPredefinedRuleTypes() {
        return this.PredefinedRuleTypes;
    }

    /**
     * Set <p>Built-in rule types: Phone, IdCard, BankCard, Email, IP, and Name.</p>
     * @param PredefinedRuleTypes <p>Built-in rule types: Phone, IdCard, BankCard, Email, IP, and Name.</p>
     */
    public void setPredefinedRuleTypes(String [] PredefinedRuleTypes) {
        this.PredefinedRuleTypes = PredefinedRuleTypes;
    }

    /**
     * Get <p>Custom rules. A maximum of 20 rules is allowed.</p> 
     * @return CustomRules <p>Custom rules. A maximum of 20 rules is allowed.</p>
     */
    public AIGWCustomDesensitizeRule [] getCustomRules() {
        return this.CustomRules;
    }

    /**
     * Set <p>Custom rules. A maximum of 20 rules is allowed.</p>
     * @param CustomRules <p>Custom rules. A maximum of 20 rules is allowed.</p>
     */
    public void setCustomRules(AIGWCustomDesensitizeRule [] CustomRules) {
        this.CustomRules = CustomRules;
    }

    /**
     * Get <p>Placeholder format for built-in rules. The maximum length is 32 characters. If this parameter is left empty, the default value is [{type}].</p> 
     * @return PlaceholderFormat <p>Placeholder format for built-in rules. The maximum length is 32 characters. If this parameter is left empty, the default value is [{type}].</p>
     */
    public String getPlaceholderFormat() {
        return this.PlaceholderFormat;
    }

    /**
     * Set <p>Placeholder format for built-in rules. The maximum length is 32 characters. If this parameter is left empty, the default value is [{type}].</p>
     * @param PlaceholderFormat <p>Placeholder format for built-in rules. The maximum length is 32 characters. If this parameter is left empty, the default value is [{type}].</p>
     */
    public void setPlaceholderFormat(String PlaceholderFormat) {
        this.PlaceholderFormat = PlaceholderFormat;
    }

    /**
     * Get <p>Handling of data masking failures: Reject (reject the request) or Skip (skip data masking and forward the request).</p> 
     * @return OnFailure <p>Handling of data masking failures: Reject (reject the request) or Skip (skip data masking and forward the request).</p>
     */
    public String getOnFailure() {
        return this.OnFailure;
    }

    /**
     * Set <p>Handling of data masking failures: Reject (reject the request) or Skip (skip data masking and forward the request).</p>
     * @param OnFailure <p>Handling of data masking failures: Reject (reject the request) or Skip (skip data masking and forward the request).</p>
     */
    public void setOnFailure(String OnFailure) {
        this.OnFailure = OnFailure;
    }

    public AIGWForwardDesensitizeConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWForwardDesensitizeConfig(AIGWForwardDesensitizeConfig source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.PredefinedRuleTypes != null) {
            this.PredefinedRuleTypes = new String[source.PredefinedRuleTypes.length];
            for (int i = 0; i < source.PredefinedRuleTypes.length; i++) {
                this.PredefinedRuleTypes[i] = new String(source.PredefinedRuleTypes[i]);
            }
        }
        if (source.CustomRules != null) {
            this.CustomRules = new AIGWCustomDesensitizeRule[source.CustomRules.length];
            for (int i = 0; i < source.CustomRules.length; i++) {
                this.CustomRules[i] = new AIGWCustomDesensitizeRule(source.CustomRules[i]);
            }
        }
        if (source.PlaceholderFormat != null) {
            this.PlaceholderFormat = new String(source.PlaceholderFormat);
        }
        if (source.OnFailure != null) {
            this.OnFailure = new String(source.OnFailure);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamArraySimple(map, prefix + "PredefinedRuleTypes.", this.PredefinedRuleTypes);
        this.setParamArrayObj(map, prefix + "CustomRules.", this.CustomRules);
        this.setParamSimple(map, prefix + "PlaceholderFormat", this.PlaceholderFormat);
        this.setParamSimple(map, prefix + "OnFailure", this.OnFailure);

    }
}

