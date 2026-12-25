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

public class ModifyBruteAttackConfigEDRRequest extends AbstractModel {

    /**
    * <p>Custom rule (determining rule) gear selection, 1-5 rules; each TimeRange takes values 1, 5, 10, 15, 20, 30, 60 and cannot be duplicated, LoginFailTimes is more than 0; full coverage by 5 gears, unused gears are set to 0</p>
    */
    @SerializedName("Rules")
    @Expose
    private BruteAttackConfigRuleEDRInput [] Rules;

    /**
    * <p>Custom rule blocking switch: 0-off, 1-on</p>
    */
    @SerializedName("BanByRule")
    @Expose
    private Long BanByRule;

    /**
    * <p>Built-in block IP blocking switch: 0-off 1-on</p>
    */
    @SerializedName("BanBlackIp")
    @Expose
    private Long BanBlackIp;

    /**
    * <p>Built-in vulnerability IP blocking switch: 0-off 1-on</p>
    */
    @SerializedName("BanVulIp")
    @Expose
    private Long BanVulIp;

    /**
    * <p>Default block duration, in seconds, minimum 300</p>
    */
    @SerializedName("BanTtl")
    @Expose
    private Long BanTtl;

    /**
    * <p>Asset scope where the custom rule takes effect: 0 - specified hosts; 1 - all hosts. When it is 0, CustomQuuids and CustomTagIds cannot be empty at the same time.</p>
    */
    @SerializedName("CustomScope")
    @Expose
    private Long CustomScope;

    /**
    * <p>Built-in rule effective asset scope: 0-specified hosts 1-all hosts; when set to 0, SystemQuuids and SystemTagIds cannot be empty at the same time</p>
    */
    @SerializedName("SystemScope")
    @Expose
    private Long SystemScope;

    /**
    * <p>Whether to enable intelligent allowlisting</p><p>Enumeration values:</p><ul><li>0: Off</li><li>1: On</li></ul>
    */
    @SerializedName("OpenSmartMode")
    @Expose
    private Long OpenSmartMode;

    /**
    * <p>Group account member id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Custom rule - selected host QUUID list (valid when CustomScope=0)</p>
    */
    @SerializedName("CustomQuuids")
    @Expose
    private String [] CustomQuuids;

    /**
    * <p>Custom rule - remove Host QUUID list, highest priority, effective for all CustomScope</p>
    */
    @SerializedName("CustomExcludeQuuids")
    @Expose
    private String [] CustomExcludeQuuids;

    /**
    * <p>Custom rule - Security center tag ID list (when CustomScope=0, it is in OR relationship with CustomQuuids)</p>
    */
    @SerializedName("CustomTagIds")
    @Expose
    private String [] CustomTagIds;

    /**
    * <p>Built-in rule - selected host QUUID list (valid when SystemScope=0)</p>
    */
    @SerializedName("SystemQuuids")
    @Expose
    private String [] SystemQuuids;

    /**
    * <p>Built-in rule - remove Host QUUID list, highest priority, takes effect for ALL SystemScope</p>
    */
    @SerializedName("SystemExcludeQuuids")
    @Expose
    private String [] SystemExcludeQuuids;

    /**
    * <p>Built-in rule - Security center tag ID list (when SystemScope=0, it is OR with SystemQuuids)</p>
    */
    @SerializedName("SystemTagIds")
    @Expose
    private String [] SystemTagIds;

    /**
     * Get <p>Custom rule (determining rule) gear selection, 1-5 rules; each TimeRange takes values 1, 5, 10, 15, 20, 30, 60 and cannot be duplicated, LoginFailTimes is more than 0; full coverage by 5 gears, unused gears are set to 0</p> 
     * @return Rules <p>Custom rule (determining rule) gear selection, 1-5 rules; each TimeRange takes values 1, 5, 10, 15, 20, 30, 60 and cannot be duplicated, LoginFailTimes is more than 0; full coverage by 5 gears, unused gears are set to 0</p>
     */
    public BruteAttackConfigRuleEDRInput [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>Custom rule (determining rule) gear selection, 1-5 rules; each TimeRange takes values 1, 5, 10, 15, 20, 30, 60 and cannot be duplicated, LoginFailTimes is more than 0; full coverage by 5 gears, unused gears are set to 0</p>
     * @param Rules <p>Custom rule (determining rule) gear selection, 1-5 rules; each TimeRange takes values 1, 5, 10, 15, 20, 30, 60 and cannot be duplicated, LoginFailTimes is more than 0; full coverage by 5 gears, unused gears are set to 0</p>
     */
    public void setRules(BruteAttackConfigRuleEDRInput [] Rules) {
        this.Rules = Rules;
    }

    /**
     * Get <p>Custom rule blocking switch: 0-off, 1-on</p> 
     * @return BanByRule <p>Custom rule blocking switch: 0-off, 1-on</p>
     */
    public Long getBanByRule() {
        return this.BanByRule;
    }

    /**
     * Set <p>Custom rule blocking switch: 0-off, 1-on</p>
     * @param BanByRule <p>Custom rule blocking switch: 0-off, 1-on</p>
     */
    public void setBanByRule(Long BanByRule) {
        this.BanByRule = BanByRule;
    }

    /**
     * Get <p>Built-in block IP blocking switch: 0-off 1-on</p> 
     * @return BanBlackIp <p>Built-in block IP blocking switch: 0-off 1-on</p>
     */
    public Long getBanBlackIp() {
        return this.BanBlackIp;
    }

    /**
     * Set <p>Built-in block IP blocking switch: 0-off 1-on</p>
     * @param BanBlackIp <p>Built-in block IP blocking switch: 0-off 1-on</p>
     */
    public void setBanBlackIp(Long BanBlackIp) {
        this.BanBlackIp = BanBlackIp;
    }

    /**
     * Get <p>Built-in vulnerability IP blocking switch: 0-off 1-on</p> 
     * @return BanVulIp <p>Built-in vulnerability IP blocking switch: 0-off 1-on</p>
     */
    public Long getBanVulIp() {
        return this.BanVulIp;
    }

    /**
     * Set <p>Built-in vulnerability IP blocking switch: 0-off 1-on</p>
     * @param BanVulIp <p>Built-in vulnerability IP blocking switch: 0-off 1-on</p>
     */
    public void setBanVulIp(Long BanVulIp) {
        this.BanVulIp = BanVulIp;
    }

    /**
     * Get <p>Default block duration, in seconds, minimum 300</p> 
     * @return BanTtl <p>Default block duration, in seconds, minimum 300</p>
     */
    public Long getBanTtl() {
        return this.BanTtl;
    }

    /**
     * Set <p>Default block duration, in seconds, minimum 300</p>
     * @param BanTtl <p>Default block duration, in seconds, minimum 300</p>
     */
    public void setBanTtl(Long BanTtl) {
        this.BanTtl = BanTtl;
    }

    /**
     * Get <p>Asset scope where the custom rule takes effect: 0 - specified hosts; 1 - all hosts. When it is 0, CustomQuuids and CustomTagIds cannot be empty at the same time.</p> 
     * @return CustomScope <p>Asset scope where the custom rule takes effect: 0 - specified hosts; 1 - all hosts. When it is 0, CustomQuuids and CustomTagIds cannot be empty at the same time.</p>
     */
    public Long getCustomScope() {
        return this.CustomScope;
    }

    /**
     * Set <p>Asset scope where the custom rule takes effect: 0 - specified hosts; 1 - all hosts. When it is 0, CustomQuuids and CustomTagIds cannot be empty at the same time.</p>
     * @param CustomScope <p>Asset scope where the custom rule takes effect: 0 - specified hosts; 1 - all hosts. When it is 0, CustomQuuids and CustomTagIds cannot be empty at the same time.</p>
     */
    public void setCustomScope(Long CustomScope) {
        this.CustomScope = CustomScope;
    }

    /**
     * Get <p>Built-in rule effective asset scope: 0-specified hosts 1-all hosts; when set to 0, SystemQuuids and SystemTagIds cannot be empty at the same time</p> 
     * @return SystemScope <p>Built-in rule effective asset scope: 0-specified hosts 1-all hosts; when set to 0, SystemQuuids and SystemTagIds cannot be empty at the same time</p>
     */
    public Long getSystemScope() {
        return this.SystemScope;
    }

    /**
     * Set <p>Built-in rule effective asset scope: 0-specified hosts 1-all hosts; when set to 0, SystemQuuids and SystemTagIds cannot be empty at the same time</p>
     * @param SystemScope <p>Built-in rule effective asset scope: 0-specified hosts 1-all hosts; when set to 0, SystemQuuids and SystemTagIds cannot be empty at the same time</p>
     */
    public void setSystemScope(Long SystemScope) {
        this.SystemScope = SystemScope;
    }

    /**
     * Get <p>Whether to enable intelligent allowlisting</p><p>Enumeration values:</p><ul><li>0: Off</li><li>1: On</li></ul> 
     * @return OpenSmartMode <p>Whether to enable intelligent allowlisting</p><p>Enumeration values:</p><ul><li>0: Off</li><li>1: On</li></ul>
     */
    public Long getOpenSmartMode() {
        return this.OpenSmartMode;
    }

    /**
     * Set <p>Whether to enable intelligent allowlisting</p><p>Enumeration values:</p><ul><li>0: Off</li><li>1: On</li></ul>
     * @param OpenSmartMode <p>Whether to enable intelligent allowlisting</p><p>Enumeration values:</p><ul><li>0: Off</li><li>1: On</li></ul>
     */
    public void setOpenSmartMode(Long OpenSmartMode) {
        this.OpenSmartMode = OpenSmartMode;
    }

    /**
     * Get <p>Group account member id</p> 
     * @return MemberId <p>Group account member id</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Group account member id</p>
     * @param MemberId <p>Group account member id</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Custom rule - selected host QUUID list (valid when CustomScope=0)</p> 
     * @return CustomQuuids <p>Custom rule - selected host QUUID list (valid when CustomScope=0)</p>
     */
    public String [] getCustomQuuids() {
        return this.CustomQuuids;
    }

    /**
     * Set <p>Custom rule - selected host QUUID list (valid when CustomScope=0)</p>
     * @param CustomQuuids <p>Custom rule - selected host QUUID list (valid when CustomScope=0)</p>
     */
    public void setCustomQuuids(String [] CustomQuuids) {
        this.CustomQuuids = CustomQuuids;
    }

    /**
     * Get <p>Custom rule - remove Host QUUID list, highest priority, effective for all CustomScope</p> 
     * @return CustomExcludeQuuids <p>Custom rule - remove Host QUUID list, highest priority, effective for all CustomScope</p>
     */
    public String [] getCustomExcludeQuuids() {
        return this.CustomExcludeQuuids;
    }

    /**
     * Set <p>Custom rule - remove Host QUUID list, highest priority, effective for all CustomScope</p>
     * @param CustomExcludeQuuids <p>Custom rule - remove Host QUUID list, highest priority, effective for all CustomScope</p>
     */
    public void setCustomExcludeQuuids(String [] CustomExcludeQuuids) {
        this.CustomExcludeQuuids = CustomExcludeQuuids;
    }

    /**
     * Get <p>Custom rule - Security center tag ID list (when CustomScope=0, it is in OR relationship with CustomQuuids)</p> 
     * @return CustomTagIds <p>Custom rule - Security center tag ID list (when CustomScope=0, it is in OR relationship with CustomQuuids)</p>
     */
    public String [] getCustomTagIds() {
        return this.CustomTagIds;
    }

    /**
     * Set <p>Custom rule - Security center tag ID list (when CustomScope=0, it is in OR relationship with CustomQuuids)</p>
     * @param CustomTagIds <p>Custom rule - Security center tag ID list (when CustomScope=0, it is in OR relationship with CustomQuuids)</p>
     */
    public void setCustomTagIds(String [] CustomTagIds) {
        this.CustomTagIds = CustomTagIds;
    }

    /**
     * Get <p>Built-in rule - selected host QUUID list (valid when SystemScope=0)</p> 
     * @return SystemQuuids <p>Built-in rule - selected host QUUID list (valid when SystemScope=0)</p>
     */
    public String [] getSystemQuuids() {
        return this.SystemQuuids;
    }

    /**
     * Set <p>Built-in rule - selected host QUUID list (valid when SystemScope=0)</p>
     * @param SystemQuuids <p>Built-in rule - selected host QUUID list (valid when SystemScope=0)</p>
     */
    public void setSystemQuuids(String [] SystemQuuids) {
        this.SystemQuuids = SystemQuuids;
    }

    /**
     * Get <p>Built-in rule - remove Host QUUID list, highest priority, takes effect for ALL SystemScope</p> 
     * @return SystemExcludeQuuids <p>Built-in rule - remove Host QUUID list, highest priority, takes effect for ALL SystemScope</p>
     */
    public String [] getSystemExcludeQuuids() {
        return this.SystemExcludeQuuids;
    }

    /**
     * Set <p>Built-in rule - remove Host QUUID list, highest priority, takes effect for ALL SystemScope</p>
     * @param SystemExcludeQuuids <p>Built-in rule - remove Host QUUID list, highest priority, takes effect for ALL SystemScope</p>
     */
    public void setSystemExcludeQuuids(String [] SystemExcludeQuuids) {
        this.SystemExcludeQuuids = SystemExcludeQuuids;
    }

    /**
     * Get <p>Built-in rule - Security center tag ID list (when SystemScope=0, it is OR with SystemQuuids)</p> 
     * @return SystemTagIds <p>Built-in rule - Security center tag ID list (when SystemScope=0, it is OR with SystemQuuids)</p>
     */
    public String [] getSystemTagIds() {
        return this.SystemTagIds;
    }

    /**
     * Set <p>Built-in rule - Security center tag ID list (when SystemScope=0, it is OR with SystemQuuids)</p>
     * @param SystemTagIds <p>Built-in rule - Security center tag ID list (when SystemScope=0, it is OR with SystemQuuids)</p>
     */
    public void setSystemTagIds(String [] SystemTagIds) {
        this.SystemTagIds = SystemTagIds;
    }

    public ModifyBruteAttackConfigEDRRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyBruteAttackConfigEDRRequest(ModifyBruteAttackConfigEDRRequest source) {
        if (source.Rules != null) {
            this.Rules = new BruteAttackConfigRuleEDRInput[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new BruteAttackConfigRuleEDRInput(source.Rules[i]);
            }
        }
        if (source.BanByRule != null) {
            this.BanByRule = new Long(source.BanByRule);
        }
        if (source.BanBlackIp != null) {
            this.BanBlackIp = new Long(source.BanBlackIp);
        }
        if (source.BanVulIp != null) {
            this.BanVulIp = new Long(source.BanVulIp);
        }
        if (source.BanTtl != null) {
            this.BanTtl = new Long(source.BanTtl);
        }
        if (source.CustomScope != null) {
            this.CustomScope = new Long(source.CustomScope);
        }
        if (source.SystemScope != null) {
            this.SystemScope = new Long(source.SystemScope);
        }
        if (source.OpenSmartMode != null) {
            this.OpenSmartMode = new Long(source.OpenSmartMode);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.CustomQuuids != null) {
            this.CustomQuuids = new String[source.CustomQuuids.length];
            for (int i = 0; i < source.CustomQuuids.length; i++) {
                this.CustomQuuids[i] = new String(source.CustomQuuids[i]);
            }
        }
        if (source.CustomExcludeQuuids != null) {
            this.CustomExcludeQuuids = new String[source.CustomExcludeQuuids.length];
            for (int i = 0; i < source.CustomExcludeQuuids.length; i++) {
                this.CustomExcludeQuuids[i] = new String(source.CustomExcludeQuuids[i]);
            }
        }
        if (source.CustomTagIds != null) {
            this.CustomTagIds = new String[source.CustomTagIds.length];
            for (int i = 0; i < source.CustomTagIds.length; i++) {
                this.CustomTagIds[i] = new String(source.CustomTagIds[i]);
            }
        }
        if (source.SystemQuuids != null) {
            this.SystemQuuids = new String[source.SystemQuuids.length];
            for (int i = 0; i < source.SystemQuuids.length; i++) {
                this.SystemQuuids[i] = new String(source.SystemQuuids[i]);
            }
        }
        if (source.SystemExcludeQuuids != null) {
            this.SystemExcludeQuuids = new String[source.SystemExcludeQuuids.length];
            for (int i = 0; i < source.SystemExcludeQuuids.length; i++) {
                this.SystemExcludeQuuids[i] = new String(source.SystemExcludeQuuids[i]);
            }
        }
        if (source.SystemTagIds != null) {
            this.SystemTagIds = new String[source.SystemTagIds.length];
            for (int i = 0; i < source.SystemTagIds.length; i++) {
                this.SystemTagIds[i] = new String(source.SystemTagIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);
        this.setParamSimple(map, prefix + "BanByRule", this.BanByRule);
        this.setParamSimple(map, prefix + "BanBlackIp", this.BanBlackIp);
        this.setParamSimple(map, prefix + "BanVulIp", this.BanVulIp);
        this.setParamSimple(map, prefix + "BanTtl", this.BanTtl);
        this.setParamSimple(map, prefix + "CustomScope", this.CustomScope);
        this.setParamSimple(map, prefix + "SystemScope", this.SystemScope);
        this.setParamSimple(map, prefix + "OpenSmartMode", this.OpenSmartMode);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArraySimple(map, prefix + "CustomQuuids.", this.CustomQuuids);
        this.setParamArraySimple(map, prefix + "CustomExcludeQuuids.", this.CustomExcludeQuuids);
        this.setParamArraySimple(map, prefix + "CustomTagIds.", this.CustomTagIds);
        this.setParamArraySimple(map, prefix + "SystemQuuids.", this.SystemQuuids);
        this.setParamArraySimple(map, prefix + "SystemExcludeQuuids.", this.SystemExcludeQuuids);
        this.setParamArraySimple(map, prefix + "SystemTagIds.", this.SystemTagIds);

    }
}

