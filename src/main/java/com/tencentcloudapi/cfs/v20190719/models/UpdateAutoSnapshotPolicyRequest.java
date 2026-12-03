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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateAutoSnapshotPolicyRequest extends AbstractModel {

    /**
    * ID of the snapshot policy to unbind, which can be obtained through [DescribeAutoSnapshotPolicies](https://www.tencentcloud.com/document/api/582/80208?from_cn_redirect=1).
    */
    @SerializedName("AutoSnapshotPolicyId")
    @Expose
    private String AutoSnapshotPolicyId;

    /**
    * Snapshot policy name, up to 64 characters.
    */
    @SerializedName("PolicyName")
    @Expose
    private String PolicyName;

    /**
    * Scheduled snapshot backup by day of the week. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays.
    */
    @SerializedName("DayOfWeek")
    @Expose
    private String DayOfWeek;

    /**
    * Hour for scheduled snapshot backups
    */
    @SerializedName("Hour")
    @Expose
    private String Hour;

    /**
    * Snapshot retention period in days.
    */
    @SerializedName("AliveDays")
    @Expose
    private Long AliveDays;

    /**
    * Whether the scheduled snapshot feature is activated. 1 indicates activated; 0 indicates not activated.
    */
    @SerializedName("IsActivated")
    @Expose
    private Long IsActivated;

    /**
    * Day of the month for scheduled snapshot creation. Choose one among this parameter, DayOfWeek, and IntervalDays.
    */
    @SerializedName("DayOfMonth")
    @Expose
    private String DayOfMonth;

    /**
    * Interval in days for scheduled snapshots. Choose one among this parameter, DayOfWeek, and DayOfMonth.
    */
    @SerializedName("IntervalDays")
    @Expose
    private Long IntervalDays;

    /**
     * Get ID of the snapshot policy to unbind, which can be obtained through [DescribeAutoSnapshotPolicies](https://www.tencentcloud.com/document/api/582/80208?from_cn_redirect=1). 
     * @return AutoSnapshotPolicyId ID of the snapshot policy to unbind, which can be obtained through [DescribeAutoSnapshotPolicies](https://www.tencentcloud.com/document/api/582/80208?from_cn_redirect=1).
     */
    public String getAutoSnapshotPolicyId() {
        return this.AutoSnapshotPolicyId;
    }

    /**
     * Set ID of the snapshot policy to unbind, which can be obtained through [DescribeAutoSnapshotPolicies](https://www.tencentcloud.com/document/api/582/80208?from_cn_redirect=1).
     * @param AutoSnapshotPolicyId ID of the snapshot policy to unbind, which can be obtained through [DescribeAutoSnapshotPolicies](https://www.tencentcloud.com/document/api/582/80208?from_cn_redirect=1).
     */
    public void setAutoSnapshotPolicyId(String AutoSnapshotPolicyId) {
        this.AutoSnapshotPolicyId = AutoSnapshotPolicyId;
    }

    /**
     * Get Snapshot policy name, up to 64 characters. 
     * @return PolicyName Snapshot policy name, up to 64 characters.
     */
    public String getPolicyName() {
        return this.PolicyName;
    }

    /**
     * Set Snapshot policy name, up to 64 characters.
     * @param PolicyName Snapshot policy name, up to 64 characters.
     */
    public void setPolicyName(String PolicyName) {
        this.PolicyName = PolicyName;
    }

    /**
     * Get Scheduled snapshot backup by day of the week. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays. 
     * @return DayOfWeek Scheduled snapshot backup by day of the week. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays.
     */
    public String getDayOfWeek() {
        return this.DayOfWeek;
    }

    /**
     * Set Scheduled snapshot backup by day of the week. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays.
     * @param DayOfWeek Scheduled snapshot backup by day of the week. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays.
     */
    public void setDayOfWeek(String DayOfWeek) {
        this.DayOfWeek = DayOfWeek;
    }

    /**
     * Get Hour for scheduled snapshot backups 
     * @return Hour Hour for scheduled snapshot backups
     */
    public String getHour() {
        return this.Hour;
    }

    /**
     * Set Hour for scheduled snapshot backups
     * @param Hour Hour for scheduled snapshot backups
     */
    public void setHour(String Hour) {
        this.Hour = Hour;
    }

    /**
     * Get Snapshot retention period in days. 
     * @return AliveDays Snapshot retention period in days.
     */
    public Long getAliveDays() {
        return this.AliveDays;
    }

    /**
     * Set Snapshot retention period in days.
     * @param AliveDays Snapshot retention period in days.
     */
    public void setAliveDays(Long AliveDays) {
        this.AliveDays = AliveDays;
    }

    /**
     * Get Whether the scheduled snapshot feature is activated. 1 indicates activated; 0 indicates not activated. 
     * @return IsActivated Whether the scheduled snapshot feature is activated. 1 indicates activated; 0 indicates not activated.
     */
    public Long getIsActivated() {
        return this.IsActivated;
    }

    /**
     * Set Whether the scheduled snapshot feature is activated. 1 indicates activated; 0 indicates not activated.
     * @param IsActivated Whether the scheduled snapshot feature is activated. 1 indicates activated; 0 indicates not activated.
     */
    public void setIsActivated(Long IsActivated) {
        this.IsActivated = IsActivated;
    }

    /**
     * Get Day of the month for scheduled snapshot creation. Choose one among this parameter, DayOfWeek, and IntervalDays. 
     * @return DayOfMonth Day of the month for scheduled snapshot creation. Choose one among this parameter, DayOfWeek, and IntervalDays.
     */
    public String getDayOfMonth() {
        return this.DayOfMonth;
    }

    /**
     * Set Day of the month for scheduled snapshot creation. Choose one among this parameter, DayOfWeek, and IntervalDays.
     * @param DayOfMonth Day of the month for scheduled snapshot creation. Choose one among this parameter, DayOfWeek, and IntervalDays.
     */
    public void setDayOfMonth(String DayOfMonth) {
        this.DayOfMonth = DayOfMonth;
    }

    /**
     * Get Interval in days for scheduled snapshots. Choose one among this parameter, DayOfWeek, and DayOfMonth. 
     * @return IntervalDays Interval in days for scheduled snapshots. Choose one among this parameter, DayOfWeek, and DayOfMonth.
     */
    public Long getIntervalDays() {
        return this.IntervalDays;
    }

    /**
     * Set Interval in days for scheduled snapshots. Choose one among this parameter, DayOfWeek, and DayOfMonth.
     * @param IntervalDays Interval in days for scheduled snapshots. Choose one among this parameter, DayOfWeek, and DayOfMonth.
     */
    public void setIntervalDays(Long IntervalDays) {
        this.IntervalDays = IntervalDays;
    }

    public UpdateAutoSnapshotPolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateAutoSnapshotPolicyRequest(UpdateAutoSnapshotPolicyRequest source) {
        if (source.AutoSnapshotPolicyId != null) {
            this.AutoSnapshotPolicyId = new String(source.AutoSnapshotPolicyId);
        }
        if (source.PolicyName != null) {
            this.PolicyName = new String(source.PolicyName);
        }
        if (source.DayOfWeek != null) {
            this.DayOfWeek = new String(source.DayOfWeek);
        }
        if (source.Hour != null) {
            this.Hour = new String(source.Hour);
        }
        if (source.AliveDays != null) {
            this.AliveDays = new Long(source.AliveDays);
        }
        if (source.IsActivated != null) {
            this.IsActivated = new Long(source.IsActivated);
        }
        if (source.DayOfMonth != null) {
            this.DayOfMonth = new String(source.DayOfMonth);
        }
        if (source.IntervalDays != null) {
            this.IntervalDays = new Long(source.IntervalDays);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AutoSnapshotPolicyId", this.AutoSnapshotPolicyId);
        this.setParamSimple(map, prefix + "PolicyName", this.PolicyName);
        this.setParamSimple(map, prefix + "DayOfWeek", this.DayOfWeek);
        this.setParamSimple(map, prefix + "Hour", this.Hour);
        this.setParamSimple(map, prefix + "AliveDays", this.AliveDays);
        this.setParamSimple(map, prefix + "IsActivated", this.IsActivated);
        this.setParamSimple(map, prefix + "DayOfMonth", this.DayOfMonth);
        this.setParamSimple(map, prefix + "IntervalDays", this.IntervalDays);

    }
}

