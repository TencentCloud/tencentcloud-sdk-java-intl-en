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

public class AutoSnapshotPolicyInfo extends AbstractModel {

    /**
    * Snapshot policy ID
    */
    @SerializedName("AutoSnapshotPolicyId")
    @Expose
    private String AutoSnapshotPolicyId;

    /**
    * Snapshot policy name
    */
    @SerializedName("PolicyName")
    @Expose
    private String PolicyName;

    /**
    * Snapshot policy creation time
    */
    @SerializedName("CreationTime")
    @Expose
    private String CreationTime;

    /**
    * Number of Associated File Systems
    */
    @SerializedName("FileSystemNums")
    @Expose
    private Long FileSystemNums;

    /**
    * Day of the week for scheduled snapshot backups. This parameter is mutually exclusive with DayOfMonth and IntervalDays.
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
    * Whether the scheduled snapshot feature is activated. 1 indicates activated; 0 indicates not activated.
    */
    @SerializedName("IsActivated")
    @Expose
    private Long IsActivated;

    /**
    * Next snapshot trigger time
    */
    @SerializedName("NextActiveTime")
    @Expose
    private String NextActiveTime;

    /**
    * Snapshot policy status. available indicates that the snapshot policy is in a normal state. This is the only status.
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * Account ID.
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * Retention period.
    */
    @SerializedName("AliveDays")
    @Expose
    private Long AliveDays;

    /**
    * Region.
    */
    @SerializedName("RegionName")
    @Expose
    private String RegionName;

    /**
    * File System Information
    */
    @SerializedName("FileSystems")
    @Expose
    private FileSystemByPolicy [] FileSystems;

    /**
    * Day of the month for scheduled snapshot backups. This parameter is mutually exclusive with DayOfWeek and IntervalDays.
    */
    @SerializedName("DayOfMonth")
    @Expose
    private String DayOfMonth;

    /**
    * Interval in days for scheduled snapshots. The parameter range is 1-365 days. This parameter is mutually exclusive with DayOfMonth and DayOfWeek.
    */
    @SerializedName("IntervalDays")
    @Expose
    private Long IntervalDays;

    /**
    * Retention period of cross-region snapshot replication, in days.
    */
    @SerializedName("CrossRegionsAliveDays")
    @Expose
    private Long CrossRegionsAliveDays;

    /**
    * Snapshot policy tag
    */
    @SerializedName("Tags")
    @Expose
    private TagInfo [] Tags;

    /**
     * Get Snapshot policy ID 
     * @return AutoSnapshotPolicyId Snapshot policy ID
     */
    public String getAutoSnapshotPolicyId() {
        return this.AutoSnapshotPolicyId;
    }

    /**
     * Set Snapshot policy ID
     * @param AutoSnapshotPolicyId Snapshot policy ID
     */
    public void setAutoSnapshotPolicyId(String AutoSnapshotPolicyId) {
        this.AutoSnapshotPolicyId = AutoSnapshotPolicyId;
    }

    /**
     * Get Snapshot policy name 
     * @return PolicyName Snapshot policy name
     */
    public String getPolicyName() {
        return this.PolicyName;
    }

    /**
     * Set Snapshot policy name
     * @param PolicyName Snapshot policy name
     */
    public void setPolicyName(String PolicyName) {
        this.PolicyName = PolicyName;
    }

    /**
     * Get Snapshot policy creation time 
     * @return CreationTime Snapshot policy creation time
     */
    public String getCreationTime() {
        return this.CreationTime;
    }

    /**
     * Set Snapshot policy creation time
     * @param CreationTime Snapshot policy creation time
     */
    public void setCreationTime(String CreationTime) {
        this.CreationTime = CreationTime;
    }

    /**
     * Get Number of Associated File Systems 
     * @return FileSystemNums Number of Associated File Systems
     */
    public Long getFileSystemNums() {
        return this.FileSystemNums;
    }

    /**
     * Set Number of Associated File Systems
     * @param FileSystemNums Number of Associated File Systems
     */
    public void setFileSystemNums(Long FileSystemNums) {
        this.FileSystemNums = FileSystemNums;
    }

    /**
     * Get Day of the week for scheduled snapshot backups. This parameter is mutually exclusive with DayOfMonth and IntervalDays. 
     * @return DayOfWeek Day of the week for scheduled snapshot backups. This parameter is mutually exclusive with DayOfMonth and IntervalDays.
     */
    public String getDayOfWeek() {
        return this.DayOfWeek;
    }

    /**
     * Set Day of the week for scheduled snapshot backups. This parameter is mutually exclusive with DayOfMonth and IntervalDays.
     * @param DayOfWeek Day of the week for scheduled snapshot backups. This parameter is mutually exclusive with DayOfMonth and IntervalDays.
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
     * Get Next snapshot trigger time 
     * @return NextActiveTime Next snapshot trigger time
     */
    public String getNextActiveTime() {
        return this.NextActiveTime;
    }

    /**
     * Set Next snapshot trigger time
     * @param NextActiveTime Next snapshot trigger time
     */
    public void setNextActiveTime(String NextActiveTime) {
        this.NextActiveTime = NextActiveTime;
    }

    /**
     * Get Snapshot policy status. available indicates that the snapshot policy is in a normal state. This is the only status. 
     * @return Status Snapshot policy status. available indicates that the snapshot policy is in a normal state. This is the only status.
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set Snapshot policy status. available indicates that the snapshot policy is in a normal state. This is the only status.
     * @param Status Snapshot policy status. available indicates that the snapshot policy is in a normal state. This is the only status.
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get Account ID. 
     * @return AppId Account ID.
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set Account ID.
     * @param AppId Account ID.
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get Retention period. 
     * @return AliveDays Retention period.
     */
    public Long getAliveDays() {
        return this.AliveDays;
    }

    /**
     * Set Retention period.
     * @param AliveDays Retention period.
     */
    public void setAliveDays(Long AliveDays) {
        this.AliveDays = AliveDays;
    }

    /**
     * Get Region. 
     * @return RegionName Region.
     */
    public String getRegionName() {
        return this.RegionName;
    }

    /**
     * Set Region.
     * @param RegionName Region.
     */
    public void setRegionName(String RegionName) {
        this.RegionName = RegionName;
    }

    /**
     * Get File System Information 
     * @return FileSystems File System Information
     */
    public FileSystemByPolicy [] getFileSystems() {
        return this.FileSystems;
    }

    /**
     * Set File System Information
     * @param FileSystems File System Information
     */
    public void setFileSystems(FileSystemByPolicy [] FileSystems) {
        this.FileSystems = FileSystems;
    }

    /**
     * Get Day of the month for scheduled snapshot backups. This parameter is mutually exclusive with DayOfWeek and IntervalDays. 
     * @return DayOfMonth Day of the month for scheduled snapshot backups. This parameter is mutually exclusive with DayOfWeek and IntervalDays.
     */
    public String getDayOfMonth() {
        return this.DayOfMonth;
    }

    /**
     * Set Day of the month for scheduled snapshot backups. This parameter is mutually exclusive with DayOfWeek and IntervalDays.
     * @param DayOfMonth Day of the month for scheduled snapshot backups. This parameter is mutually exclusive with DayOfWeek and IntervalDays.
     */
    public void setDayOfMonth(String DayOfMonth) {
        this.DayOfMonth = DayOfMonth;
    }

    /**
     * Get Interval in days for scheduled snapshots. The parameter range is 1-365 days. This parameter is mutually exclusive with DayOfMonth and DayOfWeek. 
     * @return IntervalDays Interval in days for scheduled snapshots. The parameter range is 1-365 days. This parameter is mutually exclusive with DayOfMonth and DayOfWeek.
     */
    public Long getIntervalDays() {
        return this.IntervalDays;
    }

    /**
     * Set Interval in days for scheduled snapshots. The parameter range is 1-365 days. This parameter is mutually exclusive with DayOfMonth and DayOfWeek.
     * @param IntervalDays Interval in days for scheduled snapshots. The parameter range is 1-365 days. This parameter is mutually exclusive with DayOfMonth and DayOfWeek.
     */
    public void setIntervalDays(Long IntervalDays) {
        this.IntervalDays = IntervalDays;
    }

    /**
     * Get Retention period of cross-region snapshot replication, in days. 
     * @return CrossRegionsAliveDays Retention period of cross-region snapshot replication, in days.
     */
    public Long getCrossRegionsAliveDays() {
        return this.CrossRegionsAliveDays;
    }

    /**
     * Set Retention period of cross-region snapshot replication, in days.
     * @param CrossRegionsAliveDays Retention period of cross-region snapshot replication, in days.
     */
    public void setCrossRegionsAliveDays(Long CrossRegionsAliveDays) {
        this.CrossRegionsAliveDays = CrossRegionsAliveDays;
    }

    /**
     * Get Snapshot policy tag 
     * @return Tags Snapshot policy tag
     */
    public TagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set Snapshot policy tag
     * @param Tags Snapshot policy tag
     */
    public void setTags(TagInfo [] Tags) {
        this.Tags = Tags;
    }

    public AutoSnapshotPolicyInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AutoSnapshotPolicyInfo(AutoSnapshotPolicyInfo source) {
        if (source.AutoSnapshotPolicyId != null) {
            this.AutoSnapshotPolicyId = new String(source.AutoSnapshotPolicyId);
        }
        if (source.PolicyName != null) {
            this.PolicyName = new String(source.PolicyName);
        }
        if (source.CreationTime != null) {
            this.CreationTime = new String(source.CreationTime);
        }
        if (source.FileSystemNums != null) {
            this.FileSystemNums = new Long(source.FileSystemNums);
        }
        if (source.DayOfWeek != null) {
            this.DayOfWeek = new String(source.DayOfWeek);
        }
        if (source.Hour != null) {
            this.Hour = new String(source.Hour);
        }
        if (source.IsActivated != null) {
            this.IsActivated = new Long(source.IsActivated);
        }
        if (source.NextActiveTime != null) {
            this.NextActiveTime = new String(source.NextActiveTime);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.AliveDays != null) {
            this.AliveDays = new Long(source.AliveDays);
        }
        if (source.RegionName != null) {
            this.RegionName = new String(source.RegionName);
        }
        if (source.FileSystems != null) {
            this.FileSystems = new FileSystemByPolicy[source.FileSystems.length];
            for (int i = 0; i < source.FileSystems.length; i++) {
                this.FileSystems[i] = new FileSystemByPolicy(source.FileSystems[i]);
            }
        }
        if (source.DayOfMonth != null) {
            this.DayOfMonth = new String(source.DayOfMonth);
        }
        if (source.IntervalDays != null) {
            this.IntervalDays = new Long(source.IntervalDays);
        }
        if (source.CrossRegionsAliveDays != null) {
            this.CrossRegionsAliveDays = new Long(source.CrossRegionsAliveDays);
        }
        if (source.Tags != null) {
            this.Tags = new TagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagInfo(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AutoSnapshotPolicyId", this.AutoSnapshotPolicyId);
        this.setParamSimple(map, prefix + "PolicyName", this.PolicyName);
        this.setParamSimple(map, prefix + "CreationTime", this.CreationTime);
        this.setParamSimple(map, prefix + "FileSystemNums", this.FileSystemNums);
        this.setParamSimple(map, prefix + "DayOfWeek", this.DayOfWeek);
        this.setParamSimple(map, prefix + "Hour", this.Hour);
        this.setParamSimple(map, prefix + "IsActivated", this.IsActivated);
        this.setParamSimple(map, prefix + "NextActiveTime", this.NextActiveTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "AliveDays", this.AliveDays);
        this.setParamSimple(map, prefix + "RegionName", this.RegionName);
        this.setParamArrayObj(map, prefix + "FileSystems.", this.FileSystems);
        this.setParamSimple(map, prefix + "DayOfMonth", this.DayOfMonth);
        this.setParamSimple(map, prefix + "IntervalDays", this.IntervalDays);
        this.setParamSimple(map, prefix + "CrossRegionsAliveDays", this.CrossRegionsAliveDays);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

