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

public class SandboxHostStat extends AbstractModel {

    /**
    * <p>Sandbox module name</p><p>Valid values:</p><ul><li>ACL: Access control</li><li>DLP: Data leakage prevention</li><li>LLM_AUDIT: LLM audit</li></ul>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Enforcement status of the rules of this module on this host</p><p>Valid values:</p><ul><li>ON: Enabled rules cover this host.</li><li>OFF: No enabled rules cover this host.</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Number of host rules that cover this host (not deleted, including disabled ones)</p>
    */
    @SerializedName("RuleCount")
    @Expose
    private Long RuleCount;

    /**
    * <p>Number of unresolved alerts on this host</p>
    */
    @SerializedName("AlertCount")
    @Expose
    private Long AlertCount;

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
     * Get <p>Enforcement status of the rules of this module on this host</p><p>Valid values:</p><ul><li>ON: Enabled rules cover this host.</li><li>OFF: No enabled rules cover this host.</li></ul> 
     * @return Status <p>Enforcement status of the rules of this module on this host</p><p>Valid values:</p><ul><li>ON: Enabled rules cover this host.</li><li>OFF: No enabled rules cover this host.</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Enforcement status of the rules of this module on this host</p><p>Valid values:</p><ul><li>ON: Enabled rules cover this host.</li><li>OFF: No enabled rules cover this host.</li></ul>
     * @param Status <p>Enforcement status of the rules of this module on this host</p><p>Valid values:</p><ul><li>ON: Enabled rules cover this host.</li><li>OFF: No enabled rules cover this host.</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Number of host rules that cover this host (not deleted, including disabled ones)</p> 
     * @return RuleCount <p>Number of host rules that cover this host (not deleted, including disabled ones)</p>
     */
    public Long getRuleCount() {
        return this.RuleCount;
    }

    /**
     * Set <p>Number of host rules that cover this host (not deleted, including disabled ones)</p>
     * @param RuleCount <p>Number of host rules that cover this host (not deleted, including disabled ones)</p>
     */
    public void setRuleCount(Long RuleCount) {
        this.RuleCount = RuleCount;
    }

    /**
     * Get <p>Number of unresolved alerts on this host</p> 
     * @return AlertCount <p>Number of unresolved alerts on this host</p>
     */
    public Long getAlertCount() {
        return this.AlertCount;
    }

    /**
     * Set <p>Number of unresolved alerts on this host</p>
     * @param AlertCount <p>Number of unresolved alerts on this host</p>
     */
    public void setAlertCount(Long AlertCount) {
        this.AlertCount = AlertCount;
    }

    public SandboxHostStat() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SandboxHostStat(SandboxHostStat source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.RuleCount != null) {
            this.RuleCount = new Long(source.RuleCount);
        }
        if (source.AlertCount != null) {
            this.AlertCount = new Long(source.AlertCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "RuleCount", this.RuleCount);
        this.setParamSimple(map, prefix + "AlertCount", this.AlertCount);

    }
}

