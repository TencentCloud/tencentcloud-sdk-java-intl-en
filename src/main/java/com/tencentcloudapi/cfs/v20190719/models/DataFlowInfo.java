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

public class DataFlowInfo extends AbstractModel {

    /**
    * <p>Data flow management ID</p>
    */
    @SerializedName("DataFlowId")
    @Expose
    private String DataFlowId;

    /**
    * <p>Data flow name</p>
    */
    @SerializedName("DataFlowName")
    @Expose
    private String DataFlowName;

    /**
    * <p>Source data type</p>
    */
    @SerializedName("SourceStorageType")
    @Expose
    private String SourceStorageType;

    /**
    * <p>Source storage address</p>
    */
    @SerializedName("SourceStorageAddress")
    @Expose
    private String SourceStorageAddress;

    /**
    * <p>Source path</p>
    */
    @SerializedName("SourcePath")
    @Expose
    private String SourcePath;

    /**
    * <p>Target path in the file system specified when setting data flow. It must start with /cfs/ and represents a logical path inside the file storage instance, not a local mount point path.<br>Example:</p><ul><li>If the CFS root directory / is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/test1/test2.</li><li>If the CFS subdirectory /subdir is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/subdir/test1/test2.</li></ul>
    */
    @SerializedName("TargetPath")
    @Expose
    private String TargetPath;

    /**
    * <p>available: effective<br>pending: configuring<br>unavailable: ineffective<br>deleting: deleting</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreationTime")
    @Expose
    private String CreationTime;

    /**
    * <p>File system ID</p>
    */
    @SerializedName("FileSystemId")
    @Expose
    private String FileSystemId;

    /**
    * <p>0: Disable automatic update.</p><p>1: Enable automatic update.</p>
    */
    @SerializedName("AutoRefresh")
    @Expose
    private Long AutoRefresh;

    /**
    * <p>Topic parameter used by KafkaConsumer for consumption</p>
    */
    @SerializedName("UserKafkaTopic")
    @Expose
    private String UserKafkaTopic;

    /**
    * <p>Service address</p>
    */
    @SerializedName("ServerAddr")
    @Expose
    private String ServerAddr;

    /**
    * <p>Kafka consumer username</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>Status of automatic refresh. available: effective<br>pending: configuring<br>unavailable: ineffective</p>
    */
    @SerializedName("AutoRefreshStatus")
    @Expose
    private String AutoRefreshStatus;

    /**
    * <p>Time when automatic refresh is enabled</p>
    */
    @SerializedName("AutoRefreshTime")
    @Expose
    private String AutoRefreshTime;

    /**
     * Get <p>Data flow management ID</p> 
     * @return DataFlowId <p>Data flow management ID</p>
     */
    public String getDataFlowId() {
        return this.DataFlowId;
    }

    /**
     * Set <p>Data flow management ID</p>
     * @param DataFlowId <p>Data flow management ID</p>
     */
    public void setDataFlowId(String DataFlowId) {
        this.DataFlowId = DataFlowId;
    }

    /**
     * Get <p>Data flow name</p> 
     * @return DataFlowName <p>Data flow name</p>
     */
    public String getDataFlowName() {
        return this.DataFlowName;
    }

    /**
     * Set <p>Data flow name</p>
     * @param DataFlowName <p>Data flow name</p>
     */
    public void setDataFlowName(String DataFlowName) {
        this.DataFlowName = DataFlowName;
    }

    /**
     * Get <p>Source data type</p> 
     * @return SourceStorageType <p>Source data type</p>
     */
    public String getSourceStorageType() {
        return this.SourceStorageType;
    }

    /**
     * Set <p>Source data type</p>
     * @param SourceStorageType <p>Source data type</p>
     */
    public void setSourceStorageType(String SourceStorageType) {
        this.SourceStorageType = SourceStorageType;
    }

    /**
     * Get <p>Source storage address</p> 
     * @return SourceStorageAddress <p>Source storage address</p>
     */
    public String getSourceStorageAddress() {
        return this.SourceStorageAddress;
    }

    /**
     * Set <p>Source storage address</p>
     * @param SourceStorageAddress <p>Source storage address</p>
     */
    public void setSourceStorageAddress(String SourceStorageAddress) {
        this.SourceStorageAddress = SourceStorageAddress;
    }

    /**
     * Get <p>Source path</p> 
     * @return SourcePath <p>Source path</p>
     */
    public String getSourcePath() {
        return this.SourcePath;
    }

    /**
     * Set <p>Source path</p>
     * @param SourcePath <p>Source path</p>
     */
    public void setSourcePath(String SourcePath) {
        this.SourcePath = SourcePath;
    }

    /**
     * Get <p>Target path in the file system specified when setting data flow. It must start with /cfs/ and represents a logical path inside the file storage instance, not a local mount point path.<br>Example:</p><ul><li>If the CFS root directory / is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/test1/test2.</li><li>If the CFS subdirectory /subdir is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/subdir/test1/test2.</li></ul> 
     * @return TargetPath <p>Target path in the file system specified when setting data flow. It must start with /cfs/ and represents a logical path inside the file storage instance, not a local mount point path.<br>Example:</p><ul><li>If the CFS root directory / is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/test1/test2.</li><li>If the CFS subdirectory /subdir is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/subdir/test1/test2.</li></ul>
     */
    public String getTargetPath() {
        return this.TargetPath;
    }

    /**
     * Set <p>Target path in the file system specified when setting data flow. It must start with /cfs/ and represents a logical path inside the file storage instance, not a local mount point path.<br>Example:</p><ul><li>If the CFS root directory / is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/test1/test2.</li><li>If the CFS subdirectory /subdir is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/subdir/test1/test2.</li></ul>
     * @param TargetPath <p>Target path in the file system specified when setting data flow. It must start with /cfs/ and represents a logical path inside the file storage instance, not a local mount point path.<br>Example:</p><ul><li>If the CFS root directory / is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/test1/test2.</li><li>If the CFS subdirectory /subdir is mounted, and you need to map the source directory on object storage to test1/test2 under the mount path, the value of this parameter is /cfs/subdir/test1/test2.</li></ul>
     */
    public void setTargetPath(String TargetPath) {
        this.TargetPath = TargetPath;
    }

    /**
     * Get <p>available: effective<br>pending: configuring<br>unavailable: ineffective<br>deleting: deleting</p> 
     * @return Status <p>available: effective<br>pending: configuring<br>unavailable: ineffective<br>deleting: deleting</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>available: effective<br>pending: configuring<br>unavailable: ineffective<br>deleting: deleting</p>
     * @param Status <p>available: effective<br>pending: configuring<br>unavailable: ineffective<br>deleting: deleting</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreationTime <p>Creation time.</p>
     */
    public String getCreationTime() {
        return this.CreationTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreationTime <p>Creation time.</p>
     */
    public void setCreationTime(String CreationTime) {
        this.CreationTime = CreationTime;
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
     * Get <p>0: Disable automatic update.</p><p>1: Enable automatic update.</p> 
     * @return AutoRefresh <p>0: Disable automatic update.</p><p>1: Enable automatic update.</p>
     */
    public Long getAutoRefresh() {
        return this.AutoRefresh;
    }

    /**
     * Set <p>0: Disable automatic update.</p><p>1: Enable automatic update.</p>
     * @param AutoRefresh <p>0: Disable automatic update.</p><p>1: Enable automatic update.</p>
     */
    public void setAutoRefresh(Long AutoRefresh) {
        this.AutoRefresh = AutoRefresh;
    }

    /**
     * Get <p>Topic parameter used by KafkaConsumer for consumption</p> 
     * @return UserKafkaTopic <p>Topic parameter used by KafkaConsumer for consumption</p>
     */
    public String getUserKafkaTopic() {
        return this.UserKafkaTopic;
    }

    /**
     * Set <p>Topic parameter used by KafkaConsumer for consumption</p>
     * @param UserKafkaTopic <p>Topic parameter used by KafkaConsumer for consumption</p>
     */
    public void setUserKafkaTopic(String UserKafkaTopic) {
        this.UserKafkaTopic = UserKafkaTopic;
    }

    /**
     * Get <p>Service address</p> 
     * @return ServerAddr <p>Service address</p>
     */
    public String getServerAddr() {
        return this.ServerAddr;
    }

    /**
     * Set <p>Service address</p>
     * @param ServerAddr <p>Service address</p>
     */
    public void setServerAddr(String ServerAddr) {
        this.ServerAddr = ServerAddr;
    }

    /**
     * Get <p>Kafka consumer username</p> 
     * @return UserName <p>Kafka consumer username</p>
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>Kafka consumer username</p>
     * @param UserName <p>Kafka consumer username</p>
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>Status of automatic refresh. available: effective<br>pending: configuring<br>unavailable: ineffective</p> 
     * @return AutoRefreshStatus <p>Status of automatic refresh. available: effective<br>pending: configuring<br>unavailable: ineffective</p>
     */
    public String getAutoRefreshStatus() {
        return this.AutoRefreshStatus;
    }

    /**
     * Set <p>Status of automatic refresh. available: effective<br>pending: configuring<br>unavailable: ineffective</p>
     * @param AutoRefreshStatus <p>Status of automatic refresh. available: effective<br>pending: configuring<br>unavailable: ineffective</p>
     */
    public void setAutoRefreshStatus(String AutoRefreshStatus) {
        this.AutoRefreshStatus = AutoRefreshStatus;
    }

    /**
     * Get <p>Time when automatic refresh is enabled</p> 
     * @return AutoRefreshTime <p>Time when automatic refresh is enabled</p>
     */
    public String getAutoRefreshTime() {
        return this.AutoRefreshTime;
    }

    /**
     * Set <p>Time when automatic refresh is enabled</p>
     * @param AutoRefreshTime <p>Time when automatic refresh is enabled</p>
     */
    public void setAutoRefreshTime(String AutoRefreshTime) {
        this.AutoRefreshTime = AutoRefreshTime;
    }

    public DataFlowInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DataFlowInfo(DataFlowInfo source) {
        if (source.DataFlowId != null) {
            this.DataFlowId = new String(source.DataFlowId);
        }
        if (source.DataFlowName != null) {
            this.DataFlowName = new String(source.DataFlowName);
        }
        if (source.SourceStorageType != null) {
            this.SourceStorageType = new String(source.SourceStorageType);
        }
        if (source.SourceStorageAddress != null) {
            this.SourceStorageAddress = new String(source.SourceStorageAddress);
        }
        if (source.SourcePath != null) {
            this.SourcePath = new String(source.SourcePath);
        }
        if (source.TargetPath != null) {
            this.TargetPath = new String(source.TargetPath);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.CreationTime != null) {
            this.CreationTime = new String(source.CreationTime);
        }
        if (source.FileSystemId != null) {
            this.FileSystemId = new String(source.FileSystemId);
        }
        if (source.AutoRefresh != null) {
            this.AutoRefresh = new Long(source.AutoRefresh);
        }
        if (source.UserKafkaTopic != null) {
            this.UserKafkaTopic = new String(source.UserKafkaTopic);
        }
        if (source.ServerAddr != null) {
            this.ServerAddr = new String(source.ServerAddr);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.AutoRefreshStatus != null) {
            this.AutoRefreshStatus = new String(source.AutoRefreshStatus);
        }
        if (source.AutoRefreshTime != null) {
            this.AutoRefreshTime = new String(source.AutoRefreshTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DataFlowId", this.DataFlowId);
        this.setParamSimple(map, prefix + "DataFlowName", this.DataFlowName);
        this.setParamSimple(map, prefix + "SourceStorageType", this.SourceStorageType);
        this.setParamSimple(map, prefix + "SourceStorageAddress", this.SourceStorageAddress);
        this.setParamSimple(map, prefix + "SourcePath", this.SourcePath);
        this.setParamSimple(map, prefix + "TargetPath", this.TargetPath);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "CreationTime", this.CreationTime);
        this.setParamSimple(map, prefix + "FileSystemId", this.FileSystemId);
        this.setParamSimple(map, prefix + "AutoRefresh", this.AutoRefresh);
        this.setParamSimple(map, prefix + "UserKafkaTopic", this.UserKafkaTopic);
        this.setParamSimple(map, prefix + "ServerAddr", this.ServerAddr);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "AutoRefreshStatus", this.AutoRefreshStatus);
        this.setParamSimple(map, prefix + "AutoRefreshTime", this.AutoRefreshTime);

    }
}

