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

public class BackupLog extends AbstractModel {

    /**
    * <p>Index</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>Index start time</p>
    */
    @SerializedName("IndexStartTime")
    @Expose
    private Long IndexStartTime;

    /**
    * <p>Index end time</p>
    */
    @SerializedName("IndexEndTime")
    @Expose
    private Long IndexEndTime;

    /**
    * <p>Compressed size after backup. Unit: M</p>
    */
    @SerializedName("BackupSize")
    @Expose
    private Long BackupSize;

    /**
    * <p>Log status: 0 - backup not completed, 1 - backup file, 2 - recovering, 3 - restored, 4 - deleted</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>Number of minutes remaining for recovery, minutes, frontend switch is required</p>
    */
    @SerializedName("RestoreProcessRemindTime")
    @Expose
    private Long RestoreProcessRemindTime;

    /**
    * <p>Time retained for restore logs</p>
    */
    @SerializedName("RestoreRemindTime")
    @Expose
    private Long RestoreRemindTime;

    /**
    * <p>Index size for recovery</p>
    */
    @SerializedName("RestoreIndexSize")
    @Expose
    private Long RestoreIndexSize;

    /**
    * <p>Restore log execution end time</p>
    */
    @SerializedName("RestoreEndTime")
    @Expose
    private Long RestoreEndTime;

    /**
    * <p>appId of the backup</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * <p>Asset ID to which the backup belongs</p>
    */
    @SerializedName("AssetId")
    @Expose
    private Long AssetId;

    /**
    * <p>Account nickname.</p>
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * <p>uin of the account associated with the asset</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Instance name.</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>Instance type</p><p>Enumeration values:</p><ul><li>cdb: cdb</li><li>mariadb: mariadb</li></ul>
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
     * Get <p>Index</p> 
     * @return Id <p>Index</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>Index</p>
     * @param Id <p>Index</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Index start time</p> 
     * @return IndexStartTime <p>Index start time</p>
     */
    public Long getIndexStartTime() {
        return this.IndexStartTime;
    }

    /**
     * Set <p>Index start time</p>
     * @param IndexStartTime <p>Index start time</p>
     */
    public void setIndexStartTime(Long IndexStartTime) {
        this.IndexStartTime = IndexStartTime;
    }

    /**
     * Get <p>Index end time</p> 
     * @return IndexEndTime <p>Index end time</p>
     */
    public Long getIndexEndTime() {
        return this.IndexEndTime;
    }

    /**
     * Set <p>Index end time</p>
     * @param IndexEndTime <p>Index end time</p>
     */
    public void setIndexEndTime(Long IndexEndTime) {
        this.IndexEndTime = IndexEndTime;
    }

    /**
     * Get <p>Compressed size after backup. Unit: M</p> 
     * @return BackupSize <p>Compressed size after backup. Unit: M</p>
     */
    public Long getBackupSize() {
        return this.BackupSize;
    }

    /**
     * Set <p>Compressed size after backup. Unit: M</p>
     * @param BackupSize <p>Compressed size after backup. Unit: M</p>
     */
    public void setBackupSize(Long BackupSize) {
        this.BackupSize = BackupSize;
    }

    /**
     * Get <p>Log status: 0 - backup not completed, 1 - backup file, 2 - recovering, 3 - restored, 4 - deleted</p> 
     * @return Status <p>Log status: 0 - backup not completed, 1 - backup file, 2 - recovering, 3 - restored, 4 - deleted</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Log status: 0 - backup not completed, 1 - backup file, 2 - recovering, 3 - restored, 4 - deleted</p>
     * @param Status <p>Log status: 0 - backup not completed, 1 - backup file, 2 - recovering, 3 - restored, 4 - deleted</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Number of minutes remaining for recovery, minutes, frontend switch is required</p> 
     * @return RestoreProcessRemindTime <p>Number of minutes remaining for recovery, minutes, frontend switch is required</p>
     */
    public Long getRestoreProcessRemindTime() {
        return this.RestoreProcessRemindTime;
    }

    /**
     * Set <p>Number of minutes remaining for recovery, minutes, frontend switch is required</p>
     * @param RestoreProcessRemindTime <p>Number of minutes remaining for recovery, minutes, frontend switch is required</p>
     */
    public void setRestoreProcessRemindTime(Long RestoreProcessRemindTime) {
        this.RestoreProcessRemindTime = RestoreProcessRemindTime;
    }

    /**
     * Get <p>Time retained for restore logs</p> 
     * @return RestoreRemindTime <p>Time retained for restore logs</p>
     */
    public Long getRestoreRemindTime() {
        return this.RestoreRemindTime;
    }

    /**
     * Set <p>Time retained for restore logs</p>
     * @param RestoreRemindTime <p>Time retained for restore logs</p>
     */
    public void setRestoreRemindTime(Long RestoreRemindTime) {
        this.RestoreRemindTime = RestoreRemindTime;
    }

    /**
     * Get <p>Index size for recovery</p> 
     * @return RestoreIndexSize <p>Index size for recovery</p>
     */
    public Long getRestoreIndexSize() {
        return this.RestoreIndexSize;
    }

    /**
     * Set <p>Index size for recovery</p>
     * @param RestoreIndexSize <p>Index size for recovery</p>
     */
    public void setRestoreIndexSize(Long RestoreIndexSize) {
        this.RestoreIndexSize = RestoreIndexSize;
    }

    /**
     * Get <p>Restore log execution end time</p> 
     * @return RestoreEndTime <p>Restore log execution end time</p>
     */
    public Long getRestoreEndTime() {
        return this.RestoreEndTime;
    }

    /**
     * Set <p>Restore log execution end time</p>
     * @param RestoreEndTime <p>Restore log execution end time</p>
     */
    public void setRestoreEndTime(Long RestoreEndTime) {
        this.RestoreEndTime = RestoreEndTime;
    }

    /**
     * Get <p>appId of the backup</p> 
     * @return AppId <p>appId of the backup</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>appId of the backup</p>
     * @param AppId <p>appId of the backup</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>Asset ID to which the backup belongs</p> 
     * @return AssetId <p>Asset ID to which the backup belongs</p>
     */
    public Long getAssetId() {
        return this.AssetId;
    }

    /**
     * Set <p>Asset ID to which the backup belongs</p>
     * @param AssetId <p>Asset ID to which the backup belongs</p>
     */
    public void setAssetId(Long AssetId) {
        this.AssetId = AssetId;
    }

    /**
     * Get <p>Account nickname.</p> 
     * @return NickName <p>Account nickname.</p>
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set <p>Account nickname.</p>
     * @param NickName <p>Account nickname.</p>
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get <p>uin of the account associated with the asset</p> 
     * @return Uin <p>uin of the account associated with the asset</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>uin of the account associated with the asset</p>
     * @param Uin <p>uin of the account associated with the asset</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>Instance ID.</p> 
     * @return InstanceId <p>Instance ID.</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>Instance ID.</p>
     * @param InstanceId <p>Instance ID.</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>Instance name.</p> 
     * @return InstanceName <p>Instance name.</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>Instance name.</p>
     * @param InstanceName <p>Instance name.</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>Instance type</p><p>Enumeration values:</p><ul><li>cdb: cdb</li><li>mariadb: mariadb</li></ul> 
     * @return AssetType <p>Instance type</p><p>Enumeration values:</p><ul><li>cdb: cdb</li><li>mariadb: mariadb</li></ul>
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set <p>Instance type</p><p>Enumeration values:</p><ul><li>cdb: cdb</li><li>mariadb: mariadb</li></ul>
     * @param AssetType <p>Instance type</p><p>Enumeration values:</p><ul><li>cdb: cdb</li><li>mariadb: mariadb</li></ul>
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
    }

    public BackupLog() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BackupLog(BackupLog source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.IndexStartTime != null) {
            this.IndexStartTime = new Long(source.IndexStartTime);
        }
        if (source.IndexEndTime != null) {
            this.IndexEndTime = new Long(source.IndexEndTime);
        }
        if (source.BackupSize != null) {
            this.BackupSize = new Long(source.BackupSize);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.RestoreProcessRemindTime != null) {
            this.RestoreProcessRemindTime = new Long(source.RestoreProcessRemindTime);
        }
        if (source.RestoreRemindTime != null) {
            this.RestoreRemindTime = new Long(source.RestoreRemindTime);
        }
        if (source.RestoreIndexSize != null) {
            this.RestoreIndexSize = new Long(source.RestoreIndexSize);
        }
        if (source.RestoreEndTime != null) {
            this.RestoreEndTime = new Long(source.RestoreEndTime);
        }
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.AssetId != null) {
            this.AssetId = new Long(source.AssetId);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "IndexStartTime", this.IndexStartTime);
        this.setParamSimple(map, prefix + "IndexEndTime", this.IndexEndTime);
        this.setParamSimple(map, prefix + "BackupSize", this.BackupSize);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "RestoreProcessRemindTime", this.RestoreProcessRemindTime);
        this.setParamSimple(map, prefix + "RestoreRemindTime", this.RestoreRemindTime);
        this.setParamSimple(map, prefix + "RestoreIndexSize", this.RestoreIndexSize);
        this.setParamSimple(map, prefix + "RestoreEndTime", this.RestoreEndTime);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "AssetId", this.AssetId);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "AssetType", this.AssetType);

    }
}

