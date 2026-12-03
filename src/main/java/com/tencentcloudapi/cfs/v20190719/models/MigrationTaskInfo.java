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

public class MigrationTaskInfo extends AbstractModel {

    /**
    * <p>Migration task name.</p>
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * <p>Migration task ID.</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>Migration mode flag. Default value: 0. 0: Bucket migration; 1: Inventory migration.</p>
    */
    @SerializedName("MigrationType")
    @Expose
    private Long MigrationType;

    /**
    * <p>Migration mode. Default value: 0. 0: Full migration.</p>
    */
    @SerializedName("MigrationMode")
    @Expose
    private Long MigrationMode;

    /**
    * <p>Data source bucket name.</p>
    */
    @SerializedName("BucketName")
    @Expose
    private String BucketName;

    /**
    * <p>Region of the data source bucket.</p>
    */
    @SerializedName("BucketRegion")
    @Expose
    private String BucketRegion;

    /**
    * <p>Data source bucket address.</p>
    */
    @SerializedName("BucketAddress")
    @Expose
    private String BucketAddress;

    /**
    * <p>Inventory address.</p>
    */
    @SerializedName("ListAddress")
    @Expose
    private String ListAddress;

    /**
    * <p>File system instance name</p>
    */
    @SerializedName("FsName")
    @Expose
    private String FsName;

    /**
    * <p>File system instance Id</p>
    */
    @SerializedName("FileSystemId")
    @Expose
    private String FileSystemId;

    /**
    * <p>Directory path in the file system. It does not involve the actual mounted subdirectory or root directory, and does not need to be prefixed with /cfs/.</p>
    */
    @SerializedName("FsPath")
    @Expose
    private String FsPath;

    /**
    * <p>Overwrite policy for files with the same name during migration. Default value: 0. 0: The file with the latest modification time takes precedence; 1: Full overwrite; 2: No overwrite.</p>
    */
    @SerializedName("CoverType")
    @Expose
    private Long CoverType;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private Long CreateTime;

    /**
    * <p>Completion/termination time.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>Migration status. 0: Completed; 1: Creating; 2: Running; 3: Terminating; 4: Terminated; 5: Failed to create; 6: Failed to run; 7: Ending; 8: Deleting; 9: Pending.</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>Number of files</p>
    */
    @SerializedName("FileTotalCount")
    @Expose
    private Long FileTotalCount;

    /**
    * <p>Number of migrated files</p>
    */
    @SerializedName("FileMigratedCount")
    @Expose
    private Long FileMigratedCount;

    /**
    * <p>Number of files that failed to migrate</p>
    */
    @SerializedName("FileFailedCount")
    @Expose
    private Long FileFailedCount;

    /**
    * <p>File size, in bytes</p>
    */
    @SerializedName("FileTotalSize")
    @Expose
    private Long FileTotalSize;

    /**
    * <p>Capacity of migrated files, in bytes</p>
    */
    @SerializedName("FileMigratedSize")
    @Expose
    private Long FileMigratedSize;

    /**
    * <p>Capacity of files that failed to migrate, in bytes</p>
    */
    @SerializedName("FileFailedSize")
    @Expose
    private Long FileFailedSize;

    /**
    * <p>Full inventory.</p>
    */
    @SerializedName("FileTotalList")
    @Expose
    private String FileTotalList;

    /**
    * <p>List of completed files.</p>
    */
    @SerializedName("FileCompletedList")
    @Expose
    private String FileCompletedList;

    /**
    * <p>List of failed files.</p>
    */
    @SerializedName("FileFailedList")
    @Expose
    private String FileFailedList;

    /**
    * <p>Source bucket path</p>
    */
    @SerializedName("BucketPath")
    @Expose
    private String BucketPath;

    /**
    * <p>Migration direction. 0: From COS to a file system; 1: From a file system to COS. Default value: 0.</p>
    */
    @SerializedName("Direction")
    @Expose
    private Long Direction;

    /**
    * <p>Data source service provider.</p><p>Valid values:</p><ul><li>COS: Tencent Cloud COS</li><li>OSS: Alibaba Cloud OSS</li><li>OBS: Huawei Cloud OBS</li><li>BOS: Baidu Cloud BOS</li><li>TOS: Volcano Engine TOS</li></ul>
    */
    @SerializedName("SrcService")
    @Expose
    private String SrcService;

    /**
     * Get <p>Migration task name.</p> 
     * @return TaskName <p>Migration task name.</p>
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set <p>Migration task name.</p>
     * @param TaskName <p>Migration task name.</p>
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get <p>Migration task ID.</p> 
     * @return TaskId <p>Migration task ID.</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>Migration task ID.</p>
     * @param TaskId <p>Migration task ID.</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>Migration mode flag. Default value: 0. 0: Bucket migration; 1: Inventory migration.</p> 
     * @return MigrationType <p>Migration mode flag. Default value: 0. 0: Bucket migration; 1: Inventory migration.</p>
     */
    public Long getMigrationType() {
        return this.MigrationType;
    }

    /**
     * Set <p>Migration mode flag. Default value: 0. 0: Bucket migration; 1: Inventory migration.</p>
     * @param MigrationType <p>Migration mode flag. Default value: 0. 0: Bucket migration; 1: Inventory migration.</p>
     */
    public void setMigrationType(Long MigrationType) {
        this.MigrationType = MigrationType;
    }

    /**
     * Get <p>Migration mode. Default value: 0. 0: Full migration.</p> 
     * @return MigrationMode <p>Migration mode. Default value: 0. 0: Full migration.</p>
     */
    public Long getMigrationMode() {
        return this.MigrationMode;
    }

    /**
     * Set <p>Migration mode. Default value: 0. 0: Full migration.</p>
     * @param MigrationMode <p>Migration mode. Default value: 0. 0: Full migration.</p>
     */
    public void setMigrationMode(Long MigrationMode) {
        this.MigrationMode = MigrationMode;
    }

    /**
     * Get <p>Data source bucket name.</p> 
     * @return BucketName <p>Data source bucket name.</p>
     */
    public String getBucketName() {
        return this.BucketName;
    }

    /**
     * Set <p>Data source bucket name.</p>
     * @param BucketName <p>Data source bucket name.</p>
     */
    public void setBucketName(String BucketName) {
        this.BucketName = BucketName;
    }

    /**
     * Get <p>Region of the data source bucket.</p> 
     * @return BucketRegion <p>Region of the data source bucket.</p>
     */
    public String getBucketRegion() {
        return this.BucketRegion;
    }

    /**
     * Set <p>Region of the data source bucket.</p>
     * @param BucketRegion <p>Region of the data source bucket.</p>
     */
    public void setBucketRegion(String BucketRegion) {
        this.BucketRegion = BucketRegion;
    }

    /**
     * Get <p>Data source bucket address.</p> 
     * @return BucketAddress <p>Data source bucket address.</p>
     */
    public String getBucketAddress() {
        return this.BucketAddress;
    }

    /**
     * Set <p>Data source bucket address.</p>
     * @param BucketAddress <p>Data source bucket address.</p>
     */
    public void setBucketAddress(String BucketAddress) {
        this.BucketAddress = BucketAddress;
    }

    /**
     * Get <p>Inventory address.</p> 
     * @return ListAddress <p>Inventory address.</p>
     */
    public String getListAddress() {
        return this.ListAddress;
    }

    /**
     * Set <p>Inventory address.</p>
     * @param ListAddress <p>Inventory address.</p>
     */
    public void setListAddress(String ListAddress) {
        this.ListAddress = ListAddress;
    }

    /**
     * Get <p>File system instance name</p> 
     * @return FsName <p>File system instance name</p>
     */
    public String getFsName() {
        return this.FsName;
    }

    /**
     * Set <p>File system instance name</p>
     * @param FsName <p>File system instance name</p>
     */
    public void setFsName(String FsName) {
        this.FsName = FsName;
    }

    /**
     * Get <p>File system instance Id</p> 
     * @return FileSystemId <p>File system instance Id</p>
     */
    public String getFileSystemId() {
        return this.FileSystemId;
    }

    /**
     * Set <p>File system instance Id</p>
     * @param FileSystemId <p>File system instance Id</p>
     */
    public void setFileSystemId(String FileSystemId) {
        this.FileSystemId = FileSystemId;
    }

    /**
     * Get <p>Directory path in the file system. It does not involve the actual mounted subdirectory or root directory, and does not need to be prefixed with /cfs/.</p> 
     * @return FsPath <p>Directory path in the file system. It does not involve the actual mounted subdirectory or root directory, and does not need to be prefixed with /cfs/.</p>
     */
    public String getFsPath() {
        return this.FsPath;
    }

    /**
     * Set <p>Directory path in the file system. It does not involve the actual mounted subdirectory or root directory, and does not need to be prefixed with /cfs/.</p>
     * @param FsPath <p>Directory path in the file system. It does not involve the actual mounted subdirectory or root directory, and does not need to be prefixed with /cfs/.</p>
     */
    public void setFsPath(String FsPath) {
        this.FsPath = FsPath;
    }

    /**
     * Get <p>Overwrite policy for files with the same name during migration. Default value: 0. 0: The file with the latest modification time takes precedence; 1: Full overwrite; 2: No overwrite.</p> 
     * @return CoverType <p>Overwrite policy for files with the same name during migration. Default value: 0. 0: The file with the latest modification time takes precedence; 1: Full overwrite; 2: No overwrite.</p>
     */
    public Long getCoverType() {
        return this.CoverType;
    }

    /**
     * Set <p>Overwrite policy for files with the same name during migration. Default value: 0. 0: The file with the latest modification time takes precedence; 1: Full overwrite; 2: No overwrite.</p>
     * @param CoverType <p>Overwrite policy for files with the same name during migration. Default value: 0. 0: The file with the latest modification time takes precedence; 1: Full overwrite; 2: No overwrite.</p>
     */
    public void setCoverType(Long CoverType) {
        this.CoverType = CoverType;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public Long getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(Long CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Completion/termination time.</p> 
     * @return EndTime <p>Completion/termination time.</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Completion/termination time.</p>
     * @param EndTime <p>Completion/termination time.</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Migration status. 0: Completed; 1: Creating; 2: Running; 3: Terminating; 4: Terminated; 5: Failed to create; 6: Failed to run; 7: Ending; 8: Deleting; 9: Pending.</p> 
     * @return Status <p>Migration status. 0: Completed; 1: Creating; 2: Running; 3: Terminating; 4: Terminated; 5: Failed to create; 6: Failed to run; 7: Ending; 8: Deleting; 9: Pending.</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Migration status. 0: Completed; 1: Creating; 2: Running; 3: Terminating; 4: Terminated; 5: Failed to create; 6: Failed to run; 7: Ending; 8: Deleting; 9: Pending.</p>
     * @param Status <p>Migration status. 0: Completed; 1: Creating; 2: Running; 3: Terminating; 4: Terminated; 5: Failed to create; 6: Failed to run; 7: Ending; 8: Deleting; 9: Pending.</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Number of files</p> 
     * @return FileTotalCount <p>Number of files</p>
     */
    public Long getFileTotalCount() {
        return this.FileTotalCount;
    }

    /**
     * Set <p>Number of files</p>
     * @param FileTotalCount <p>Number of files</p>
     */
    public void setFileTotalCount(Long FileTotalCount) {
        this.FileTotalCount = FileTotalCount;
    }

    /**
     * Get <p>Number of migrated files</p> 
     * @return FileMigratedCount <p>Number of migrated files</p>
     */
    public Long getFileMigratedCount() {
        return this.FileMigratedCount;
    }

    /**
     * Set <p>Number of migrated files</p>
     * @param FileMigratedCount <p>Number of migrated files</p>
     */
    public void setFileMigratedCount(Long FileMigratedCount) {
        this.FileMigratedCount = FileMigratedCount;
    }

    /**
     * Get <p>Number of files that failed to migrate</p> 
     * @return FileFailedCount <p>Number of files that failed to migrate</p>
     */
    public Long getFileFailedCount() {
        return this.FileFailedCount;
    }

    /**
     * Set <p>Number of files that failed to migrate</p>
     * @param FileFailedCount <p>Number of files that failed to migrate</p>
     */
    public void setFileFailedCount(Long FileFailedCount) {
        this.FileFailedCount = FileFailedCount;
    }

    /**
     * Get <p>File size, in bytes</p> 
     * @return FileTotalSize <p>File size, in bytes</p>
     */
    public Long getFileTotalSize() {
        return this.FileTotalSize;
    }

    /**
     * Set <p>File size, in bytes</p>
     * @param FileTotalSize <p>File size, in bytes</p>
     */
    public void setFileTotalSize(Long FileTotalSize) {
        this.FileTotalSize = FileTotalSize;
    }

    /**
     * Get <p>Capacity of migrated files, in bytes</p> 
     * @return FileMigratedSize <p>Capacity of migrated files, in bytes</p>
     */
    public Long getFileMigratedSize() {
        return this.FileMigratedSize;
    }

    /**
     * Set <p>Capacity of migrated files, in bytes</p>
     * @param FileMigratedSize <p>Capacity of migrated files, in bytes</p>
     */
    public void setFileMigratedSize(Long FileMigratedSize) {
        this.FileMigratedSize = FileMigratedSize;
    }

    /**
     * Get <p>Capacity of files that failed to migrate, in bytes</p> 
     * @return FileFailedSize <p>Capacity of files that failed to migrate, in bytes</p>
     */
    public Long getFileFailedSize() {
        return this.FileFailedSize;
    }

    /**
     * Set <p>Capacity of files that failed to migrate, in bytes</p>
     * @param FileFailedSize <p>Capacity of files that failed to migrate, in bytes</p>
     */
    public void setFileFailedSize(Long FileFailedSize) {
        this.FileFailedSize = FileFailedSize;
    }

    /**
     * Get <p>Full inventory.</p> 
     * @return FileTotalList <p>Full inventory.</p>
     */
    public String getFileTotalList() {
        return this.FileTotalList;
    }

    /**
     * Set <p>Full inventory.</p>
     * @param FileTotalList <p>Full inventory.</p>
     */
    public void setFileTotalList(String FileTotalList) {
        this.FileTotalList = FileTotalList;
    }

    /**
     * Get <p>List of completed files.</p> 
     * @return FileCompletedList <p>List of completed files.</p>
     */
    public String getFileCompletedList() {
        return this.FileCompletedList;
    }

    /**
     * Set <p>List of completed files.</p>
     * @param FileCompletedList <p>List of completed files.</p>
     */
    public void setFileCompletedList(String FileCompletedList) {
        this.FileCompletedList = FileCompletedList;
    }

    /**
     * Get <p>List of failed files.</p> 
     * @return FileFailedList <p>List of failed files.</p>
     */
    public String getFileFailedList() {
        return this.FileFailedList;
    }

    /**
     * Set <p>List of failed files.</p>
     * @param FileFailedList <p>List of failed files.</p>
     */
    public void setFileFailedList(String FileFailedList) {
        this.FileFailedList = FileFailedList;
    }

    /**
     * Get <p>Source bucket path</p> 
     * @return BucketPath <p>Source bucket path</p>
     */
    public String getBucketPath() {
        return this.BucketPath;
    }

    /**
     * Set <p>Source bucket path</p>
     * @param BucketPath <p>Source bucket path</p>
     */
    public void setBucketPath(String BucketPath) {
        this.BucketPath = BucketPath;
    }

    /**
     * Get <p>Migration direction. 0: From COS to a file system; 1: From a file system to COS. Default value: 0.</p> 
     * @return Direction <p>Migration direction. 0: From COS to a file system; 1: From a file system to COS. Default value: 0.</p>
     */
    public Long getDirection() {
        return this.Direction;
    }

    /**
     * Set <p>Migration direction. 0: From COS to a file system; 1: From a file system to COS. Default value: 0.</p>
     * @param Direction <p>Migration direction. 0: From COS to a file system; 1: From a file system to COS. Default value: 0.</p>
     */
    public void setDirection(Long Direction) {
        this.Direction = Direction;
    }

    /**
     * Get <p>Data source service provider.</p><p>Valid values:</p><ul><li>COS: Tencent Cloud COS</li><li>OSS: Alibaba Cloud OSS</li><li>OBS: Huawei Cloud OBS</li><li>BOS: Baidu Cloud BOS</li><li>TOS: Volcano Engine TOS</li></ul> 
     * @return SrcService <p>Data source service provider.</p><p>Valid values:</p><ul><li>COS: Tencent Cloud COS</li><li>OSS: Alibaba Cloud OSS</li><li>OBS: Huawei Cloud OBS</li><li>BOS: Baidu Cloud BOS</li><li>TOS: Volcano Engine TOS</li></ul>
     */
    public String getSrcService() {
        return this.SrcService;
    }

    /**
     * Set <p>Data source service provider.</p><p>Valid values:</p><ul><li>COS: Tencent Cloud COS</li><li>OSS: Alibaba Cloud OSS</li><li>OBS: Huawei Cloud OBS</li><li>BOS: Baidu Cloud BOS</li><li>TOS: Volcano Engine TOS</li></ul>
     * @param SrcService <p>Data source service provider.</p><p>Valid values:</p><ul><li>COS: Tencent Cloud COS</li><li>OSS: Alibaba Cloud OSS</li><li>OBS: Huawei Cloud OBS</li><li>BOS: Baidu Cloud BOS</li><li>TOS: Volcano Engine TOS</li></ul>
     */
    public void setSrcService(String SrcService) {
        this.SrcService = SrcService;
    }

    public MigrationTaskInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MigrationTaskInfo(MigrationTaskInfo source) {
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.MigrationType != null) {
            this.MigrationType = new Long(source.MigrationType);
        }
        if (source.MigrationMode != null) {
            this.MigrationMode = new Long(source.MigrationMode);
        }
        if (source.BucketName != null) {
            this.BucketName = new String(source.BucketName);
        }
        if (source.BucketRegion != null) {
            this.BucketRegion = new String(source.BucketRegion);
        }
        if (source.BucketAddress != null) {
            this.BucketAddress = new String(source.BucketAddress);
        }
        if (source.ListAddress != null) {
            this.ListAddress = new String(source.ListAddress);
        }
        if (source.FsName != null) {
            this.FsName = new String(source.FsName);
        }
        if (source.FileSystemId != null) {
            this.FileSystemId = new String(source.FileSystemId);
        }
        if (source.FsPath != null) {
            this.FsPath = new String(source.FsPath);
        }
        if (source.CoverType != null) {
            this.CoverType = new Long(source.CoverType);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new Long(source.CreateTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.FileTotalCount != null) {
            this.FileTotalCount = new Long(source.FileTotalCount);
        }
        if (source.FileMigratedCount != null) {
            this.FileMigratedCount = new Long(source.FileMigratedCount);
        }
        if (source.FileFailedCount != null) {
            this.FileFailedCount = new Long(source.FileFailedCount);
        }
        if (source.FileTotalSize != null) {
            this.FileTotalSize = new Long(source.FileTotalSize);
        }
        if (source.FileMigratedSize != null) {
            this.FileMigratedSize = new Long(source.FileMigratedSize);
        }
        if (source.FileFailedSize != null) {
            this.FileFailedSize = new Long(source.FileFailedSize);
        }
        if (source.FileTotalList != null) {
            this.FileTotalList = new String(source.FileTotalList);
        }
        if (source.FileCompletedList != null) {
            this.FileCompletedList = new String(source.FileCompletedList);
        }
        if (source.FileFailedList != null) {
            this.FileFailedList = new String(source.FileFailedList);
        }
        if (source.BucketPath != null) {
            this.BucketPath = new String(source.BucketPath);
        }
        if (source.Direction != null) {
            this.Direction = new Long(source.Direction);
        }
        if (source.SrcService != null) {
            this.SrcService = new String(source.SrcService);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "MigrationType", this.MigrationType);
        this.setParamSimple(map, prefix + "MigrationMode", this.MigrationMode);
        this.setParamSimple(map, prefix + "BucketName", this.BucketName);
        this.setParamSimple(map, prefix + "BucketRegion", this.BucketRegion);
        this.setParamSimple(map, prefix + "BucketAddress", this.BucketAddress);
        this.setParamSimple(map, prefix + "ListAddress", this.ListAddress);
        this.setParamSimple(map, prefix + "FsName", this.FsName);
        this.setParamSimple(map, prefix + "FileSystemId", this.FileSystemId);
        this.setParamSimple(map, prefix + "FsPath", this.FsPath);
        this.setParamSimple(map, prefix + "CoverType", this.CoverType);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "FileTotalCount", this.FileTotalCount);
        this.setParamSimple(map, prefix + "FileMigratedCount", this.FileMigratedCount);
        this.setParamSimple(map, prefix + "FileFailedCount", this.FileFailedCount);
        this.setParamSimple(map, prefix + "FileTotalSize", this.FileTotalSize);
        this.setParamSimple(map, prefix + "FileMigratedSize", this.FileMigratedSize);
        this.setParamSimple(map, prefix + "FileFailedSize", this.FileFailedSize);
        this.setParamSimple(map, prefix + "FileTotalList", this.FileTotalList);
        this.setParamSimple(map, prefix + "FileCompletedList", this.FileCompletedList);
        this.setParamSimple(map, prefix + "FileFailedList", this.FileFailedList);
        this.setParamSimple(map, prefix + "BucketPath", this.BucketPath);
        this.setParamSimple(map, prefix + "Direction", this.Direction);
        this.setParamSimple(map, prefix + "SrcService", this.SrcService);

    }
}

