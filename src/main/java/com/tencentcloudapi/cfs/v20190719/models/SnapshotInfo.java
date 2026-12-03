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

public class SnapshotInfo extends AbstractModel {

    /**
    * <p>Snapshot creation time.</p>
    */
    @SerializedName("CreationTime")
    @Expose
    private String CreationTime;

    /**
    * <p>Snapshot name.</p>
    */
    @SerializedName("SnapshotName")
    @Expose
    private String SnapshotName;

    /**
    * <p>Snapshot ID.</p>
    */
    @SerializedName("SnapshotId")
    @Expose
    private String SnapshotId;

    /**
    * <p>Snapshot status. creating: Creating; available: Running; deleting: Deleting; rollbacking-new: Creating a new file system; create-failed: Failed to create.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Region name.</p>
    */
    @SerializedName("RegionName")
    @Expose
    private String RegionName;

    /**
    * <p>File system ID</p>
    */
    @SerializedName("FileSystemId")
    @Expose
    private String FileSystemId;

    /**
    * <p>Snapshot size</p><p>Unit: MiB</p>
    */
    @SerializedName("Size")
    @Expose
    private Long Size;

    /**
    * <p>Retention period in days</p>
    */
    @SerializedName("AliveDay")
    @Expose
    private Long AliveDay;

    /**
    * <p>Snapshot progress in percentage. 1 indicates 1%. Value range: 1-100.</p>
    */
    @SerializedName("Percent")
    @Expose
    private Long Percent;

    /**
    * <p>Account ID</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * <p>Snapshot deletion time.</p>
    */
    @SerializedName("DeleteTime")
    @Expose
    private String DeleteTime;

    /**
    * <p>File system name</p>
    */
    @SerializedName("FsName")
    @Expose
    private String FsName;

    /**
    * <p>Snapshot tag</p>
    */
    @SerializedName("Tags")
    @Expose
    private TagInfo [] Tags;

    /**
    * <p>Snapshot type. General: General series snapshot; Turbo: Turbo series snapshot.</p>
    */
    @SerializedName("SnapshotType")
    @Expose
    private String SnapshotType;

    /**
    * <p>Actual snapshot time, which reflects the data of the file system at a specific point in time.</p>
    */
    @SerializedName("SnapshotTime")
    @Expose
    private String SnapshotTime;

    /**
    * <p>Snapshot completion time.</p>
    */
    @SerializedName("FinishTime")
    @Expose
    private String FinishTime;

    /**
     * Get <p>Snapshot creation time.</p> 
     * @return CreationTime <p>Snapshot creation time.</p>
     */
    public String getCreationTime() {
        return this.CreationTime;
    }

    /**
     * Set <p>Snapshot creation time.</p>
     * @param CreationTime <p>Snapshot creation time.</p>
     */
    public void setCreationTime(String CreationTime) {
        this.CreationTime = CreationTime;
    }

    /**
     * Get <p>Snapshot name.</p> 
     * @return SnapshotName <p>Snapshot name.</p>
     */
    public String getSnapshotName() {
        return this.SnapshotName;
    }

    /**
     * Set <p>Snapshot name.</p>
     * @param SnapshotName <p>Snapshot name.</p>
     */
    public void setSnapshotName(String SnapshotName) {
        this.SnapshotName = SnapshotName;
    }

    /**
     * Get <p>Snapshot ID.</p> 
     * @return SnapshotId <p>Snapshot ID.</p>
     */
    public String getSnapshotId() {
        return this.SnapshotId;
    }

    /**
     * Set <p>Snapshot ID.</p>
     * @param SnapshotId <p>Snapshot ID.</p>
     */
    public void setSnapshotId(String SnapshotId) {
        this.SnapshotId = SnapshotId;
    }

    /**
     * Get <p>Snapshot status. creating: Creating; available: Running; deleting: Deleting; rollbacking-new: Creating a new file system; create-failed: Failed to create.</p> 
     * @return Status <p>Snapshot status. creating: Creating; available: Running; deleting: Deleting; rollbacking-new: Creating a new file system; create-failed: Failed to create.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Snapshot status. creating: Creating; available: Running; deleting: Deleting; rollbacking-new: Creating a new file system; create-failed: Failed to create.</p>
     * @param Status <p>Snapshot status. creating: Creating; available: Running; deleting: Deleting; rollbacking-new: Creating a new file system; create-failed: Failed to create.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Region name.</p> 
     * @return RegionName <p>Region name.</p>
     */
    public String getRegionName() {
        return this.RegionName;
    }

    /**
     * Set <p>Region name.</p>
     * @param RegionName <p>Region name.</p>
     */
    public void setRegionName(String RegionName) {
        this.RegionName = RegionName;
    }

    /**
     * Get <p>File system ID</p> 
     * @return FileSystemId <p>File system ID</p>
     */
    public String getFileSystemId() {
        return this.FileSystemId;
    }

    /**
     * Set <p>File system ID</p>
     * @param FileSystemId <p>File system ID</p>
     */
    public void setFileSystemId(String FileSystemId) {
        this.FileSystemId = FileSystemId;
    }

    /**
     * Get <p>Snapshot size</p><p>Unit: MiB</p> 
     * @return Size <p>Snapshot size</p><p>Unit: MiB</p>
     */
    public Long getSize() {
        return this.Size;
    }

    /**
     * Set <p>Snapshot size</p><p>Unit: MiB</p>
     * @param Size <p>Snapshot size</p><p>Unit: MiB</p>
     */
    public void setSize(Long Size) {
        this.Size = Size;
    }

    /**
     * Get <p>Retention period in days</p> 
     * @return AliveDay <p>Retention period in days</p>
     */
    public Long getAliveDay() {
        return this.AliveDay;
    }

    /**
     * Set <p>Retention period in days</p>
     * @param AliveDay <p>Retention period in days</p>
     */
    public void setAliveDay(Long AliveDay) {
        this.AliveDay = AliveDay;
    }

    /**
     * Get <p>Snapshot progress in percentage. 1 indicates 1%. Value range: 1-100.</p> 
     * @return Percent <p>Snapshot progress in percentage. 1 indicates 1%. Value range: 1-100.</p>
     */
    public Long getPercent() {
        return this.Percent;
    }

    /**
     * Set <p>Snapshot progress in percentage. 1 indicates 1%. Value range: 1-100.</p>
     * @param Percent <p>Snapshot progress in percentage. 1 indicates 1%. Value range: 1-100.</p>
     */
    public void setPercent(Long Percent) {
        this.Percent = Percent;
    }

    /**
     * Get <p>Account ID</p> 
     * @return AppId <p>Account ID</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>Account ID</p>
     * @param AppId <p>Account ID</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>Snapshot deletion time.</p> 
     * @return DeleteTime <p>Snapshot deletion time.</p>
     */
    public String getDeleteTime() {
        return this.DeleteTime;
    }

    /**
     * Set <p>Snapshot deletion time.</p>
     * @param DeleteTime <p>Snapshot deletion time.</p>
     */
    public void setDeleteTime(String DeleteTime) {
        this.DeleteTime = DeleteTime;
    }

    /**
     * Get <p>File system name</p> 
     * @return FsName <p>File system name</p>
     */
    public String getFsName() {
        return this.FsName;
    }

    /**
     * Set <p>File system name</p>
     * @param FsName <p>File system name</p>
     */
    public void setFsName(String FsName) {
        this.FsName = FsName;
    }

    /**
     * Get <p>Snapshot tag</p> 
     * @return Tags <p>Snapshot tag</p>
     */
    public TagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Snapshot tag</p>
     * @param Tags <p>Snapshot tag</p>
     */
    public void setTags(TagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Snapshot type. General: General series snapshot; Turbo: Turbo series snapshot.</p> 
     * @return SnapshotType <p>Snapshot type. General: General series snapshot; Turbo: Turbo series snapshot.</p>
     */
    public String getSnapshotType() {
        return this.SnapshotType;
    }

    /**
     * Set <p>Snapshot type. General: General series snapshot; Turbo: Turbo series snapshot.</p>
     * @param SnapshotType <p>Snapshot type. General: General series snapshot; Turbo: Turbo series snapshot.</p>
     */
    public void setSnapshotType(String SnapshotType) {
        this.SnapshotType = SnapshotType;
    }

    /**
     * Get <p>Actual snapshot time, which reflects the data of the file system at a specific point in time.</p> 
     * @return SnapshotTime <p>Actual snapshot time, which reflects the data of the file system at a specific point in time.</p>
     */
    public String getSnapshotTime() {
        return this.SnapshotTime;
    }

    /**
     * Set <p>Actual snapshot time, which reflects the data of the file system at a specific point in time.</p>
     * @param SnapshotTime <p>Actual snapshot time, which reflects the data of the file system at a specific point in time.</p>
     */
    public void setSnapshotTime(String SnapshotTime) {
        this.SnapshotTime = SnapshotTime;
    }

    /**
     * Get <p>Snapshot completion time.</p> 
     * @return FinishTime <p>Snapshot completion time.</p>
     */
    public String getFinishTime() {
        return this.FinishTime;
    }

    /**
     * Set <p>Snapshot completion time.</p>
     * @param FinishTime <p>Snapshot completion time.</p>
     */
    public void setFinishTime(String FinishTime) {
        this.FinishTime = FinishTime;
    }

    public SnapshotInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SnapshotInfo(SnapshotInfo source) {
        if (source.CreationTime != null) {
            this.CreationTime = new String(source.CreationTime);
        }
        if (source.SnapshotName != null) {
            this.SnapshotName = new String(source.SnapshotName);
        }
        if (source.SnapshotId != null) {
            this.SnapshotId = new String(source.SnapshotId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.RegionName != null) {
            this.RegionName = new String(source.RegionName);
        }
        if (source.FileSystemId != null) {
            this.FileSystemId = new String(source.FileSystemId);
        }
        if (source.Size != null) {
            this.Size = new Long(source.Size);
        }
        if (source.AliveDay != null) {
            this.AliveDay = new Long(source.AliveDay);
        }
        if (source.Percent != null) {
            this.Percent = new Long(source.Percent);
        }
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.DeleteTime != null) {
            this.DeleteTime = new String(source.DeleteTime);
        }
        if (source.FsName != null) {
            this.FsName = new String(source.FsName);
        }
        if (source.Tags != null) {
            this.Tags = new TagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagInfo(source.Tags[i]);
            }
        }
        if (source.SnapshotType != null) {
            this.SnapshotType = new String(source.SnapshotType);
        }
        if (source.SnapshotTime != null) {
            this.SnapshotTime = new String(source.SnapshotTime);
        }
        if (source.FinishTime != null) {
            this.FinishTime = new String(source.FinishTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CreationTime", this.CreationTime);
        this.setParamSimple(map, prefix + "SnapshotName", this.SnapshotName);
        this.setParamSimple(map, prefix + "SnapshotId", this.SnapshotId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "RegionName", this.RegionName);
        this.setParamSimple(map, prefix + "FileSystemId", this.FileSystemId);
        this.setParamSimple(map, prefix + "Size", this.Size);
        this.setParamSimple(map, prefix + "AliveDay", this.AliveDay);
        this.setParamSimple(map, prefix + "Percent", this.Percent);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "DeleteTime", this.DeleteTime);
        this.setParamSimple(map, prefix + "FsName", this.FsName);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "SnapshotType", this.SnapshotType);
        this.setParamSimple(map, prefix + "SnapshotTime", this.SnapshotTime);
        this.setParamSimple(map, prefix + "FinishTime", this.FinishTime);

    }
}

