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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class FeatureTableDetail extends AbstractModel {

    /**
    * List of primary key fields of the feature table.
    */
    @SerializedName("PrimaryKeys")
    @Expose
    private String [] PrimaryKeys;

    /**
    * Name of the timestamp field of the feature table.
    */
    @SerializedName("TimestampField")
    @Expose
    private String TimestampField;

    /**
    * Name of the source table (offline table) corresponding to the online feature table.
    */
    @SerializedName("SourceTableName")
    @Expose
    private String SourceTableName;

    /**
    * ID of the workflow associated with the online feature table.
    */
    @SerializedName("WorkflowId")
    @Expose
    private String WorkflowId;

    /**
    * Name of the online feature table generated from the offline feature table.
    */
    @SerializedName("OnlineTableName")
    @Expose
    private String OnlineTableName;

    /**
    * <p>Type of the online feature table generated from the offline feature table. Valid values: TENCENT_POSTGRESQL | REDIS. Default value: TENCENT_POSTGRESQL.</p>
    */
    @SerializedName("OnlineTableType")
    @Expose
    private String OnlineTableType;

    /**
    * <p>ConnectionId of the online feature table generated from the offline feature table.</p>
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
     * Get List of primary key fields of the feature table. 
     * @return PrimaryKeys List of primary key fields of the feature table.
     */
    public String [] getPrimaryKeys() {
        return this.PrimaryKeys;
    }

    /**
     * Set List of primary key fields of the feature table.
     * @param PrimaryKeys List of primary key fields of the feature table.
     */
    public void setPrimaryKeys(String [] PrimaryKeys) {
        this.PrimaryKeys = PrimaryKeys;
    }

    /**
     * Get Name of the timestamp field of the feature table. 
     * @return TimestampField Name of the timestamp field of the feature table.
     */
    public String getTimestampField() {
        return this.TimestampField;
    }

    /**
     * Set Name of the timestamp field of the feature table.
     * @param TimestampField Name of the timestamp field of the feature table.
     */
    public void setTimestampField(String TimestampField) {
        this.TimestampField = TimestampField;
    }

    /**
     * Get Name of the source table (offline table) corresponding to the online feature table. 
     * @return SourceTableName Name of the source table (offline table) corresponding to the online feature table.
     */
    public String getSourceTableName() {
        return this.SourceTableName;
    }

    /**
     * Set Name of the source table (offline table) corresponding to the online feature table.
     * @param SourceTableName Name of the source table (offline table) corresponding to the online feature table.
     */
    public void setSourceTableName(String SourceTableName) {
        this.SourceTableName = SourceTableName;
    }

    /**
     * Get ID of the workflow associated with the online feature table. 
     * @return WorkflowId ID of the workflow associated with the online feature table.
     */
    public String getWorkflowId() {
        return this.WorkflowId;
    }

    /**
     * Set ID of the workflow associated with the online feature table.
     * @param WorkflowId ID of the workflow associated with the online feature table.
     */
    public void setWorkflowId(String WorkflowId) {
        this.WorkflowId = WorkflowId;
    }

    /**
     * Get Name of the online feature table generated from the offline feature table. 
     * @return OnlineTableName Name of the online feature table generated from the offline feature table.
     */
    public String getOnlineTableName() {
        return this.OnlineTableName;
    }

    /**
     * Set Name of the online feature table generated from the offline feature table.
     * @param OnlineTableName Name of the online feature table generated from the offline feature table.
     */
    public void setOnlineTableName(String OnlineTableName) {
        this.OnlineTableName = OnlineTableName;
    }

    /**
     * Get <p>Type of the online feature table generated from the offline feature table. Valid values: TENCENT_POSTGRESQL | REDIS. Default value: TENCENT_POSTGRESQL.</p> 
     * @return OnlineTableType <p>Type of the online feature table generated from the offline feature table. Valid values: TENCENT_POSTGRESQL | REDIS. Default value: TENCENT_POSTGRESQL.</p>
     */
    public String getOnlineTableType() {
        return this.OnlineTableType;
    }

    /**
     * Set <p>Type of the online feature table generated from the offline feature table. Valid values: TENCENT_POSTGRESQL | REDIS. Default value: TENCENT_POSTGRESQL.</p>
     * @param OnlineTableType <p>Type of the online feature table generated from the offline feature table. Valid values: TENCENT_POSTGRESQL | REDIS. Default value: TENCENT_POSTGRESQL.</p>
     */
    public void setOnlineTableType(String OnlineTableType) {
        this.OnlineTableType = OnlineTableType;
    }

    /**
     * Get <p>ConnectionId of the online feature table generated from the offline feature table.</p> 
     * @return ConnectionId <p>ConnectionId of the online feature table generated from the offline feature table.</p>
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set <p>ConnectionId of the online feature table generated from the offline feature table.</p>
     * @param ConnectionId <p>ConnectionId of the online feature table generated from the offline feature table.</p>
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    public FeatureTableDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FeatureTableDetail(FeatureTableDetail source) {
        if (source.PrimaryKeys != null) {
            this.PrimaryKeys = new String[source.PrimaryKeys.length];
            for (int i = 0; i < source.PrimaryKeys.length; i++) {
                this.PrimaryKeys[i] = new String(source.PrimaryKeys[i]);
            }
        }
        if (source.TimestampField != null) {
            this.TimestampField = new String(source.TimestampField);
        }
        if (source.SourceTableName != null) {
            this.SourceTableName = new String(source.SourceTableName);
        }
        if (source.WorkflowId != null) {
            this.WorkflowId = new String(source.WorkflowId);
        }
        if (source.OnlineTableName != null) {
            this.OnlineTableName = new String(source.OnlineTableName);
        }
        if (source.OnlineTableType != null) {
            this.OnlineTableType = new String(source.OnlineTableType);
        }
        if (source.ConnectionId != null) {
            this.ConnectionId = new String(source.ConnectionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "PrimaryKeys.", this.PrimaryKeys);
        this.setParamSimple(map, prefix + "TimestampField", this.TimestampField);
        this.setParamSimple(map, prefix + "SourceTableName", this.SourceTableName);
        this.setParamSimple(map, prefix + "WorkflowId", this.WorkflowId);
        this.setParamSimple(map, prefix + "OnlineTableName", this.OnlineTableName);
        this.setParamSimple(map, prefix + "OnlineTableType", this.OnlineTableType);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);

    }
}

