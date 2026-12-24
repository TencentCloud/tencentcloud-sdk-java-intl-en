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

public class CreateVulFixTaskRequest extends AbstractModel {

    /**
    * <p>List of fix items. Each item specifies a vulnerability or KB patch and the hosts to fix.<br>Input parameter limit: Up to 100 items, with a total of no more than 5,000 instances.</p>
    */
    @SerializedName("FixItems")
    @Expose
    private VulFixItem [] FixItems;

    /**
    * <p>Member id of the organization account.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Maximum fix time.<br>Unit: second.<br>Default value: 3600.</p>
    */
    @SerializedName("Timeout")
    @Expose
    private Long Timeout;

    /**
    * <p>Whether to create a disk snapshot before the fix.<br>Default value: false.</p>
    */
    @SerializedName("CreateSnapshot")
    @Expose
    private Boolean CreateSnapshot;

    /**
    * <p>Snapshot name. This parameter is valid only when CreateSnapshot is true. Input parameter limit: Up to 60 characters. If the name exceeds this limit, it will be automatically truncated.</p>
    */
    @SerializedName("SnapshotName")
    @Expose
    private String SnapshotName;

    /**
    * <p>Number of days to retain the snapshot. This parameter is valid only when CreateSnapshot is true.</p>
    */
    @SerializedName("SaveDays")
    @Expose
    private Long SaveDays;

    /**
    * <p>ID of the instance for which no snapshot is created.</p>
    */
    @SerializedName("SkipSnapshotInstanceIds")
    @Expose
    private String [] SkipSnapshotInstanceIds;

    /**
     * Get <p>List of fix items. Each item specifies a vulnerability or KB patch and the hosts to fix.<br>Input parameter limit: Up to 100 items, with a total of no more than 5,000 instances.</p> 
     * @return FixItems <p>List of fix items. Each item specifies a vulnerability or KB patch and the hosts to fix.<br>Input parameter limit: Up to 100 items, with a total of no more than 5,000 instances.</p>
     */
    public VulFixItem [] getFixItems() {
        return this.FixItems;
    }

    /**
     * Set <p>List of fix items. Each item specifies a vulnerability or KB patch and the hosts to fix.<br>Input parameter limit: Up to 100 items, with a total of no more than 5,000 instances.</p>
     * @param FixItems <p>List of fix items. Each item specifies a vulnerability or KB patch and the hosts to fix.<br>Input parameter limit: Up to 100 items, with a total of no more than 5,000 instances.</p>
     */
    public void setFixItems(VulFixItem [] FixItems) {
        this.FixItems = FixItems;
    }

    /**
     * Get <p>Member id of the organization account.</p> 
     * @return MemberId <p>Member id of the organization account.</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the organization account.</p>
     * @param MemberId <p>Member id of the organization account.</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Maximum fix time.<br>Unit: second.<br>Default value: 3600.</p> 
     * @return Timeout <p>Maximum fix time.<br>Unit: second.<br>Default value: 3600.</p>
     */
    public Long getTimeout() {
        return this.Timeout;
    }

    /**
     * Set <p>Maximum fix time.<br>Unit: second.<br>Default value: 3600.</p>
     * @param Timeout <p>Maximum fix time.<br>Unit: second.<br>Default value: 3600.</p>
     */
    public void setTimeout(Long Timeout) {
        this.Timeout = Timeout;
    }

    /**
     * Get <p>Whether to create a disk snapshot before the fix.<br>Default value: false.</p> 
     * @return CreateSnapshot <p>Whether to create a disk snapshot before the fix.<br>Default value: false.</p>
     */
    public Boolean getCreateSnapshot() {
        return this.CreateSnapshot;
    }

    /**
     * Set <p>Whether to create a disk snapshot before the fix.<br>Default value: false.</p>
     * @param CreateSnapshot <p>Whether to create a disk snapshot before the fix.<br>Default value: false.</p>
     */
    public void setCreateSnapshot(Boolean CreateSnapshot) {
        this.CreateSnapshot = CreateSnapshot;
    }

    /**
     * Get <p>Snapshot name. This parameter is valid only when CreateSnapshot is true. Input parameter limit: Up to 60 characters. If the name exceeds this limit, it will be automatically truncated.</p> 
     * @return SnapshotName <p>Snapshot name. This parameter is valid only when CreateSnapshot is true. Input parameter limit: Up to 60 characters. If the name exceeds this limit, it will be automatically truncated.</p>
     */
    public String getSnapshotName() {
        return this.SnapshotName;
    }

    /**
     * Set <p>Snapshot name. This parameter is valid only when CreateSnapshot is true. Input parameter limit: Up to 60 characters. If the name exceeds this limit, it will be automatically truncated.</p>
     * @param SnapshotName <p>Snapshot name. This parameter is valid only when CreateSnapshot is true. Input parameter limit: Up to 60 characters. If the name exceeds this limit, it will be automatically truncated.</p>
     */
    public void setSnapshotName(String SnapshotName) {
        this.SnapshotName = SnapshotName;
    }

    /**
     * Get <p>Number of days to retain the snapshot. This parameter is valid only when CreateSnapshot is true.</p> 
     * @return SaveDays <p>Number of days to retain the snapshot. This parameter is valid only when CreateSnapshot is true.</p>
     */
    public Long getSaveDays() {
        return this.SaveDays;
    }

    /**
     * Set <p>Number of days to retain the snapshot. This parameter is valid only when CreateSnapshot is true.</p>
     * @param SaveDays <p>Number of days to retain the snapshot. This parameter is valid only when CreateSnapshot is true.</p>
     */
    public void setSaveDays(Long SaveDays) {
        this.SaveDays = SaveDays;
    }

    /**
     * Get <p>ID of the instance for which no snapshot is created.</p> 
     * @return SkipSnapshotInstanceIds <p>ID of the instance for which no snapshot is created.</p>
     */
    public String [] getSkipSnapshotInstanceIds() {
        return this.SkipSnapshotInstanceIds;
    }

    /**
     * Set <p>ID of the instance for which no snapshot is created.</p>
     * @param SkipSnapshotInstanceIds <p>ID of the instance for which no snapshot is created.</p>
     */
    public void setSkipSnapshotInstanceIds(String [] SkipSnapshotInstanceIds) {
        this.SkipSnapshotInstanceIds = SkipSnapshotInstanceIds;
    }

    public CreateVulFixTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateVulFixTaskRequest(CreateVulFixTaskRequest source) {
        if (source.FixItems != null) {
            this.FixItems = new VulFixItem[source.FixItems.length];
            for (int i = 0; i < source.FixItems.length; i++) {
                this.FixItems[i] = new VulFixItem(source.FixItems[i]);
            }
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.Timeout != null) {
            this.Timeout = new Long(source.Timeout);
        }
        if (source.CreateSnapshot != null) {
            this.CreateSnapshot = new Boolean(source.CreateSnapshot);
        }
        if (source.SnapshotName != null) {
            this.SnapshotName = new String(source.SnapshotName);
        }
        if (source.SaveDays != null) {
            this.SaveDays = new Long(source.SaveDays);
        }
        if (source.SkipSnapshotInstanceIds != null) {
            this.SkipSnapshotInstanceIds = new String[source.SkipSnapshotInstanceIds.length];
            for (int i = 0; i < source.SkipSnapshotInstanceIds.length; i++) {
                this.SkipSnapshotInstanceIds[i] = new String(source.SkipSnapshotInstanceIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "FixItems.", this.FixItems);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "Timeout", this.Timeout);
        this.setParamSimple(map, prefix + "CreateSnapshot", this.CreateSnapshot);
        this.setParamSimple(map, prefix + "SnapshotName", this.SnapshotName);
        this.setParamSimple(map, prefix + "SaveDays", this.SaveDays);
        this.setParamArraySimple(map, prefix + "SkipSnapshotInstanceIds.", this.SkipSnapshotInstanceIds);

    }
}

