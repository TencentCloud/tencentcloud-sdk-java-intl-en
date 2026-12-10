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

public class AssetItem extends AbstractModel {

    /**
    * <p>Asset type (required, case-insensitive, and the server automatically converts it to uppercase). Source: Items[].AssetType returned by SearchAsset</p><p>Valid values:</p><ul><li>CATALOG: catalog</li><li>SCHEMA: schema</li><li>VOLUME: volume</li><li>TABLE: table</li><li>VIEW: view</li><li>FUNCTION: function</li><li>MODEL: model</li><li>MODEL_VERSION: model version</li><li>NOTEBOOK_FILE: notebook</li><li>DASHBOARD: dashboard</li><li>CHAT_BI: ChatBI space</li><li>FILE: file</li><li>FOLDER: folder</li><li>GIT_FOLDER: Git folder</li><li>SQL_FILE: SQL file</li><li>WORKFLOW: workflow</li><li>SCIENCE_EXPERIENCE: experiment</li><li>SCIENCE_ML_SERVER: model service</li><li>JOB: offline data ingestion task</li><li>STREAM_TASK: real-time data ingestion task</li><li>AGENT: agent</li><li>METRIC: metric</li><li>SEMANTIC_MODEL: semantic model</li></ul>
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
    * Global asset ID (required). Source: Items[].AssetGuid returned by SearchAsset.
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
     * Get <p>Asset type (required, case-insensitive, and the server automatically converts it to uppercase). Source: Items[].AssetType returned by SearchAsset</p><p>Valid values:</p><ul><li>CATALOG: catalog</li><li>SCHEMA: schema</li><li>VOLUME: volume</li><li>TABLE: table</li><li>VIEW: view</li><li>FUNCTION: function</li><li>MODEL: model</li><li>MODEL_VERSION: model version</li><li>NOTEBOOK_FILE: notebook</li><li>DASHBOARD: dashboard</li><li>CHAT_BI: ChatBI space</li><li>FILE: file</li><li>FOLDER: folder</li><li>GIT_FOLDER: Git folder</li><li>SQL_FILE: SQL file</li><li>WORKFLOW: workflow</li><li>SCIENCE_EXPERIENCE: experiment</li><li>SCIENCE_ML_SERVER: model service</li><li>JOB: offline data ingestion task</li><li>STREAM_TASK: real-time data ingestion task</li><li>AGENT: agent</li><li>METRIC: metric</li><li>SEMANTIC_MODEL: semantic model</li></ul> 
     * @return AssetType <p>Asset type (required, case-insensitive, and the server automatically converts it to uppercase). Source: Items[].AssetType returned by SearchAsset</p><p>Valid values:</p><ul><li>CATALOG: catalog</li><li>SCHEMA: schema</li><li>VOLUME: volume</li><li>TABLE: table</li><li>VIEW: view</li><li>FUNCTION: function</li><li>MODEL: model</li><li>MODEL_VERSION: model version</li><li>NOTEBOOK_FILE: notebook</li><li>DASHBOARD: dashboard</li><li>CHAT_BI: ChatBI space</li><li>FILE: file</li><li>FOLDER: folder</li><li>GIT_FOLDER: Git folder</li><li>SQL_FILE: SQL file</li><li>WORKFLOW: workflow</li><li>SCIENCE_EXPERIENCE: experiment</li><li>SCIENCE_ML_SERVER: model service</li><li>JOB: offline data ingestion task</li><li>STREAM_TASK: real-time data ingestion task</li><li>AGENT: agent</li><li>METRIC: metric</li><li>SEMANTIC_MODEL: semantic model</li></ul>
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set <p>Asset type (required, case-insensitive, and the server automatically converts it to uppercase). Source: Items[].AssetType returned by SearchAsset</p><p>Valid values:</p><ul><li>CATALOG: catalog</li><li>SCHEMA: schema</li><li>VOLUME: volume</li><li>TABLE: table</li><li>VIEW: view</li><li>FUNCTION: function</li><li>MODEL: model</li><li>MODEL_VERSION: model version</li><li>NOTEBOOK_FILE: notebook</li><li>DASHBOARD: dashboard</li><li>CHAT_BI: ChatBI space</li><li>FILE: file</li><li>FOLDER: folder</li><li>GIT_FOLDER: Git folder</li><li>SQL_FILE: SQL file</li><li>WORKFLOW: workflow</li><li>SCIENCE_EXPERIENCE: experiment</li><li>SCIENCE_ML_SERVER: model service</li><li>JOB: offline data ingestion task</li><li>STREAM_TASK: real-time data ingestion task</li><li>AGENT: agent</li><li>METRIC: metric</li><li>SEMANTIC_MODEL: semantic model</li></ul>
     * @param AssetType <p>Asset type (required, case-insensitive, and the server automatically converts it to uppercase). Source: Items[].AssetType returned by SearchAsset</p><p>Valid values:</p><ul><li>CATALOG: catalog</li><li>SCHEMA: schema</li><li>VOLUME: volume</li><li>TABLE: table</li><li>VIEW: view</li><li>FUNCTION: function</li><li>MODEL: model</li><li>MODEL_VERSION: model version</li><li>NOTEBOOK_FILE: notebook</li><li>DASHBOARD: dashboard</li><li>CHAT_BI: ChatBI space</li><li>FILE: file</li><li>FOLDER: folder</li><li>GIT_FOLDER: Git folder</li><li>SQL_FILE: SQL file</li><li>WORKFLOW: workflow</li><li>SCIENCE_EXPERIENCE: experiment</li><li>SCIENCE_ML_SERVER: model service</li><li>JOB: offline data ingestion task</li><li>STREAM_TASK: real-time data ingestion task</li><li>AGENT: agent</li><li>METRIC: metric</li><li>SEMANTIC_MODEL: semantic model</li></ul>
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
    }

    /**
     * Get Global asset ID (required). Source: Items[].AssetGuid returned by SearchAsset. 
     * @return AssetGuid Global asset ID (required). Source: Items[].AssetGuid returned by SearchAsset.
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set Global asset ID (required). Source: Items[].AssetGuid returned by SearchAsset.
     * @param AssetGuid Global asset ID (required). Source: Items[].AssetGuid returned by SearchAsset.
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    public AssetItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AssetItem(AssetItem source) {
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AssetType", this.AssetType);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);

    }
}

