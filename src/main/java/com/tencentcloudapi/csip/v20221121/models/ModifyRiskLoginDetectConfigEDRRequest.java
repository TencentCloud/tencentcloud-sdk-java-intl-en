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

public class ModifyRiskLoginDetectConfigEDRRequest extends AbstractModel {

    /**
    * <p>Overseas IP login switch: 0 - off, 1 - on</p>
    */
    @SerializedName("OverseasIPEnable")
    @Expose
    private Long OverseasIPEnable;

    /**
    * <p>Overseas IP logon alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
    */
    @SerializedName("OverseasIPLevel")
    @Expose
    private Long OverseasIPLevel;

    /**
    * <p>IP non-regular login location switch: 0 - off, 1 - on</p>
    */
    @SerializedName("UnusualAreaEnable")
    @Expose
    private Long UnusualAreaEnable;

    /**
    * <p>Alarm level for IP login from an unusual location: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
    */
    @SerializedName("UnusualAreaLevel")
    @Expose
    private Long UnusualAreaLevel;

    /**
    * <p>Non-working hours login switch: 0-off 1-on</p>
    */
    @SerializedName("OffWorkTimeEnable")
    @Expose
    private Long OffWorkTimeEnable;

    /**
    * <p>Non-working hours login alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
    */
    @SerializedName("OffWorkTimeLevel")
    @Expose
    private Long OffWorkTimeLevel;

    /**
    * <p>Valid working hours start time, in HH:MM format, for example, 08:00</p>
    */
    @SerializedName("WorkTimeStart")
    @Expose
    private String WorkTimeStart;

    /**
    * <p>Valid working hours end time, format HH:MM, for example 18:00</p>
    */
    @SerializedName("WorkTimeEnd")
    @Expose
    private String WorkTimeEnd;

    /**
    * <p>Login baseline automatic learning switch: 0-off 1-on</p>
    */
    @SerializedName("AutoLearnEnable")
    @Expose
    private Long AutoLearnEnable;

    /**
    * <p>Effective asset scope: 0 - specified hosts (Quuids or TagIds hit) 1 - all hosts; when Scope=0, Quuids and TagIds cannot be empty at the same time</p>
    */
    @SerializedName("Scope")
    @Expose
    private Long Scope;

    /**
    * <p>Group account member id.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Effective week, separate with commas 1-7 (1=Monday). The name must be unique or blank; leave empty means all</p>
    */
    @SerializedName("WorkDays")
    @Expose
    private String WorkDays;

    /**
    * <p>Selected host UUID list (valid when Scope=0)</p>
    */
    @SerializedName("Quuids")
    @Expose
    private String [] Quuids;

    /**
    * <p>Removal Host QUUID list, highest priority, takes effect for ALL scopes</p>
    */
    @SerializedName("ExcludeQuuids")
    @Expose
    private String [] ExcludeQuuids;

    /**
    * <p>Security center tag ID list (OR with Quuids when Scope=0)</p>
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
     * Get <p>Overseas IP login switch: 0 - off, 1 - on</p> 
     * @return OverseasIPEnable <p>Overseas IP login switch: 0 - off, 1 - on</p>
     */
    public Long getOverseasIPEnable() {
        return this.OverseasIPEnable;
    }

    /**
     * Set <p>Overseas IP login switch: 0 - off, 1 - on</p>
     * @param OverseasIPEnable <p>Overseas IP login switch: 0 - off, 1 - on</p>
     */
    public void setOverseasIPEnable(Long OverseasIPEnable) {
        this.OverseasIPEnable = OverseasIPEnable;
    }

    /**
     * Get <p>Overseas IP logon alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul> 
     * @return OverseasIPLevel <p>Overseas IP logon alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     */
    public Long getOverseasIPLevel() {
        return this.OverseasIPLevel;
    }

    /**
     * Set <p>Overseas IP logon alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     * @param OverseasIPLevel <p>Overseas IP logon alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     */
    public void setOverseasIPLevel(Long OverseasIPLevel) {
        this.OverseasIPLevel = OverseasIPLevel;
    }

    /**
     * Get <p>IP non-regular login location switch: 0 - off, 1 - on</p> 
     * @return UnusualAreaEnable <p>IP non-regular login location switch: 0 - off, 1 - on</p>
     */
    public Long getUnusualAreaEnable() {
        return this.UnusualAreaEnable;
    }

    /**
     * Set <p>IP non-regular login location switch: 0 - off, 1 - on</p>
     * @param UnusualAreaEnable <p>IP non-regular login location switch: 0 - off, 1 - on</p>
     */
    public void setUnusualAreaEnable(Long UnusualAreaEnable) {
        this.UnusualAreaEnable = UnusualAreaEnable;
    }

    /**
     * Get <p>Alarm level for IP login from an unusual location: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul> 
     * @return UnusualAreaLevel <p>Alarm level for IP login from an unusual location: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     */
    public Long getUnusualAreaLevel() {
        return this.UnusualAreaLevel;
    }

    /**
     * Set <p>Alarm level for IP login from an unusual location: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     * @param UnusualAreaLevel <p>Alarm level for IP login from an unusual location: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     */
    public void setUnusualAreaLevel(Long UnusualAreaLevel) {
        this.UnusualAreaLevel = UnusualAreaLevel;
    }

    /**
     * Get <p>Non-working hours login switch: 0-off 1-on</p> 
     * @return OffWorkTimeEnable <p>Non-working hours login switch: 0-off 1-on</p>
     */
    public Long getOffWorkTimeEnable() {
        return this.OffWorkTimeEnable;
    }

    /**
     * Set <p>Non-working hours login switch: 0-off 1-on</p>
     * @param OffWorkTimeEnable <p>Non-working hours login switch: 0-off 1-on</p>
     */
    public void setOffWorkTimeEnable(Long OffWorkTimeEnable) {
        this.OffWorkTimeEnable = OffWorkTimeEnable;
    }

    /**
     * Get <p>Non-working hours login alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul> 
     * @return OffWorkTimeLevel <p>Non-working hours login alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     */
    public Long getOffWorkTimeLevel() {
        return this.OffWorkTimeLevel;
    }

    /**
     * Set <p>Non-working hours login alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     * @param OffWorkTimeLevel <p>Non-working hours login alarm level: 0 high risk, 1 notification, 2 medium risk, 3 low risk </p><p>Enumeration values:</p><ul><li>0: High risk</li><li>1: Notification</li><li>2: Medium risk</li><li>3: Low risk</li></ul>
     */
    public void setOffWorkTimeLevel(Long OffWorkTimeLevel) {
        this.OffWorkTimeLevel = OffWorkTimeLevel;
    }

    /**
     * Get <p>Valid working hours start time, in HH:MM format, for example, 08:00</p> 
     * @return WorkTimeStart <p>Valid working hours start time, in HH:MM format, for example, 08:00</p>
     */
    public String getWorkTimeStart() {
        return this.WorkTimeStart;
    }

    /**
     * Set <p>Valid working hours start time, in HH:MM format, for example, 08:00</p>
     * @param WorkTimeStart <p>Valid working hours start time, in HH:MM format, for example, 08:00</p>
     */
    public void setWorkTimeStart(String WorkTimeStart) {
        this.WorkTimeStart = WorkTimeStart;
    }

    /**
     * Get <p>Valid working hours end time, format HH:MM, for example 18:00</p> 
     * @return WorkTimeEnd <p>Valid working hours end time, format HH:MM, for example 18:00</p>
     */
    public String getWorkTimeEnd() {
        return this.WorkTimeEnd;
    }

    /**
     * Set <p>Valid working hours end time, format HH:MM, for example 18:00</p>
     * @param WorkTimeEnd <p>Valid working hours end time, format HH:MM, for example 18:00</p>
     */
    public void setWorkTimeEnd(String WorkTimeEnd) {
        this.WorkTimeEnd = WorkTimeEnd;
    }

    /**
     * Get <p>Login baseline automatic learning switch: 0-off 1-on</p> 
     * @return AutoLearnEnable <p>Login baseline automatic learning switch: 0-off 1-on</p>
     */
    public Long getAutoLearnEnable() {
        return this.AutoLearnEnable;
    }

    /**
     * Set <p>Login baseline automatic learning switch: 0-off 1-on</p>
     * @param AutoLearnEnable <p>Login baseline automatic learning switch: 0-off 1-on</p>
     */
    public void setAutoLearnEnable(Long AutoLearnEnable) {
        this.AutoLearnEnable = AutoLearnEnable;
    }

    /**
     * Get <p>Effective asset scope: 0 - specified hosts (Quuids or TagIds hit) 1 - all hosts; when Scope=0, Quuids and TagIds cannot be empty at the same time</p> 
     * @return Scope <p>Effective asset scope: 0 - specified hosts (Quuids or TagIds hit) 1 - all hosts; when Scope=0, Quuids and TagIds cannot be empty at the same time</p>
     */
    public Long getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Effective asset scope: 0 - specified hosts (Quuids or TagIds hit) 1 - all hosts; when Scope=0, Quuids and TagIds cannot be empty at the same time</p>
     * @param Scope <p>Effective asset scope: 0 - specified hosts (Quuids or TagIds hit) 1 - all hosts; when Scope=0, Quuids and TagIds cannot be empty at the same time</p>
     */
    public void setScope(Long Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>Group account member id.</p> 
     * @return MemberId <p>Group account member id.</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Group account member id.</p>
     * @param MemberId <p>Group account member id.</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Effective week, separate with commas 1-7 (1=Monday). The name must be unique or blank; leave empty means all</p> 
     * @return WorkDays <p>Effective week, separate with commas 1-7 (1=Monday). The name must be unique or blank; leave empty means all</p>
     */
    public String getWorkDays() {
        return this.WorkDays;
    }

    /**
     * Set <p>Effective week, separate with commas 1-7 (1=Monday). The name must be unique or blank; leave empty means all</p>
     * @param WorkDays <p>Effective week, separate with commas 1-7 (1=Monday). The name must be unique or blank; leave empty means all</p>
     */
    public void setWorkDays(String WorkDays) {
        this.WorkDays = WorkDays;
    }

    /**
     * Get <p>Selected host UUID list (valid when Scope=0)</p> 
     * @return Quuids <p>Selected host UUID list (valid when Scope=0)</p>
     */
    public String [] getQuuids() {
        return this.Quuids;
    }

    /**
     * Set <p>Selected host UUID list (valid when Scope=0)</p>
     * @param Quuids <p>Selected host UUID list (valid when Scope=0)</p>
     */
    public void setQuuids(String [] Quuids) {
        this.Quuids = Quuids;
    }

    /**
     * Get <p>Removal Host QUUID list, highest priority, takes effect for ALL scopes</p> 
     * @return ExcludeQuuids <p>Removal Host QUUID list, highest priority, takes effect for ALL scopes</p>
     */
    public String [] getExcludeQuuids() {
        return this.ExcludeQuuids;
    }

    /**
     * Set <p>Removal Host QUUID list, highest priority, takes effect for ALL scopes</p>
     * @param ExcludeQuuids <p>Removal Host QUUID list, highest priority, takes effect for ALL scopes</p>
     */
    public void setExcludeQuuids(String [] ExcludeQuuids) {
        this.ExcludeQuuids = ExcludeQuuids;
    }

    /**
     * Get <p>Security center tag ID list (OR with Quuids when Scope=0)</p> 
     * @return TagIds <p>Security center tag ID list (OR with Quuids when Scope=0)</p>
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set <p>Security center tag ID list (OR with Quuids when Scope=0)</p>
     * @param TagIds <p>Security center tag ID list (OR with Quuids when Scope=0)</p>
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    public ModifyRiskLoginDetectConfigEDRRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyRiskLoginDetectConfigEDRRequest(ModifyRiskLoginDetectConfigEDRRequest source) {
        if (source.OverseasIPEnable != null) {
            this.OverseasIPEnable = new Long(source.OverseasIPEnable);
        }
        if (source.OverseasIPLevel != null) {
            this.OverseasIPLevel = new Long(source.OverseasIPLevel);
        }
        if (source.UnusualAreaEnable != null) {
            this.UnusualAreaEnable = new Long(source.UnusualAreaEnable);
        }
        if (source.UnusualAreaLevel != null) {
            this.UnusualAreaLevel = new Long(source.UnusualAreaLevel);
        }
        if (source.OffWorkTimeEnable != null) {
            this.OffWorkTimeEnable = new Long(source.OffWorkTimeEnable);
        }
        if (source.OffWorkTimeLevel != null) {
            this.OffWorkTimeLevel = new Long(source.OffWorkTimeLevel);
        }
        if (source.WorkTimeStart != null) {
            this.WorkTimeStart = new String(source.WorkTimeStart);
        }
        if (source.WorkTimeEnd != null) {
            this.WorkTimeEnd = new String(source.WorkTimeEnd);
        }
        if (source.AutoLearnEnable != null) {
            this.AutoLearnEnable = new Long(source.AutoLearnEnable);
        }
        if (source.Scope != null) {
            this.Scope = new Long(source.Scope);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.WorkDays != null) {
            this.WorkDays = new String(source.WorkDays);
        }
        if (source.Quuids != null) {
            this.Quuids = new String[source.Quuids.length];
            for (int i = 0; i < source.Quuids.length; i++) {
                this.Quuids[i] = new String(source.Quuids[i]);
            }
        }
        if (source.ExcludeQuuids != null) {
            this.ExcludeQuuids = new String[source.ExcludeQuuids.length];
            for (int i = 0; i < source.ExcludeQuuids.length; i++) {
                this.ExcludeQuuids[i] = new String(source.ExcludeQuuids[i]);
            }
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "OverseasIPEnable", this.OverseasIPEnable);
        this.setParamSimple(map, prefix + "OverseasIPLevel", this.OverseasIPLevel);
        this.setParamSimple(map, prefix + "UnusualAreaEnable", this.UnusualAreaEnable);
        this.setParamSimple(map, prefix + "UnusualAreaLevel", this.UnusualAreaLevel);
        this.setParamSimple(map, prefix + "OffWorkTimeEnable", this.OffWorkTimeEnable);
        this.setParamSimple(map, prefix + "OffWorkTimeLevel", this.OffWorkTimeLevel);
        this.setParamSimple(map, prefix + "WorkTimeStart", this.WorkTimeStart);
        this.setParamSimple(map, prefix + "WorkTimeEnd", this.WorkTimeEnd);
        this.setParamSimple(map, prefix + "AutoLearnEnable", this.AutoLearnEnable);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "WorkDays", this.WorkDays);
        this.setParamArraySimple(map, prefix + "Quuids.", this.Quuids);
        this.setParamArraySimple(map, prefix + "ExcludeQuuids.", this.ExcludeQuuids);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);

    }
}

