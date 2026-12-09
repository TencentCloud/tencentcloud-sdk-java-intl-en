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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Database extends AbstractModel {

    /**
    * <p>ID of the platform-managed PostgreSQL database, in the format of "makers-" plus 8 lowercase letters or digits.</p>
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>Database name</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Display name</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>Plan derived from the site. Valid values: plan-free, plan-makers-pro, and plan-makers-business. The maximum number of databases is calculated based on this plan.</p>
    */
    @SerializedName("Plan")
    @Expose
    private String Plan;

    /**
    * <p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore. This is the database region, not the common parameter Region.</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>Site to which the database belongs</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Database status. Valid values: CREATING, READY, MIGRATING, DELETING, DELETED, and FAILED.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Failure code. Empty when the operation succeeds.</p>
    */
    @SerializedName("FailureCode")
    @Expose
    private String FailureCode;

    /**
    * <p>Whether the database is set to read-only when the storage quota is reached. If the query fails, this parameter is set to false.</p>
    */
    @SerializedName("StorageOverLimit")
    @Expose
    private Boolean StorageOverLimit;

    /**
    * <p>Data API hostname. This parameter is not returned if the region is unknown.</p>
    */
    @SerializedName("DataApiHost")
    @Expose
    private String DataApiHost;

    /**
    * <p>Data API URL, in the format of https://{DataApiHost}/rest/v1. This parameter is not returned if the region is unknown.</p>
    */
    @SerializedName("DataApiUrl")
    @Expose
    private String DataApiUrl;

    /**
    * <p>Public Data API key, starting with pk_. This parameter is not returned if it is not available in the ledger. The sk_ key is issued only in RevealDatabaseCredential.</p>
    */
    @SerializedName("PublishableKey")
    @Expose
    private String PublishableKey;

    /**
    * <p>Creation time in ISO 8601 format.</p>
    */
    @SerializedName("CreatedOn")
    @Expose
    private String CreatedOn;

    /**
    * <p>Last modified time in ISO 8601 format.</p>
    */
    @SerializedName("ModifiedOn")
    @Expose
    private String ModifiedOn;

    /**
     * Get <p>ID of the platform-managed PostgreSQL database, in the format of "makers-" plus 8 lowercase letters or digits.</p> 
     * @return DatabaseId <p>ID of the platform-managed PostgreSQL database, in the format of "makers-" plus 8 lowercase letters or digits.</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>ID of the platform-managed PostgreSQL database, in the format of "makers-" plus 8 lowercase letters or digits.</p>
     * @param DatabaseId <p>ID of the platform-managed PostgreSQL database, in the format of "makers-" plus 8 lowercase letters or digits.</p>
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>Database name</p> 
     * @return Name <p>Database name</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Database name</p>
     * @param Name <p>Database name</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Display name</p> 
     * @return DisplayName <p>Display name</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>Display name</p>
     * @param DisplayName <p>Display name</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>Plan derived from the site. Valid values: plan-free, plan-makers-pro, and plan-makers-business. The maximum number of databases is calculated based on this plan.</p> 
     * @return Plan <p>Plan derived from the site. Valid values: plan-free, plan-makers-pro, and plan-makers-business. The maximum number of databases is calculated based on this plan.</p>
     */
    public String getPlan() {
        return this.Plan;
    }

    /**
     * Set <p>Plan derived from the site. Valid values: plan-free, plan-makers-pro, and plan-makers-business. The maximum number of databases is calculated based on this plan.</p>
     * @param Plan <p>Plan derived from the site. Valid values: plan-free, plan-makers-pro, and plan-makers-business. The maximum number of databases is calculated based on this plan.</p>
     */
    public void setPlan(String Plan) {
        this.Plan = Plan;
    }

    /**
     * Get <p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore. This is the database region, not the common parameter Region.</p> 
     * @return Region <p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore. This is the database region, not the common parameter Region.</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore. This is the database region, not the common parameter Region.</p>
     * @param Region <p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore. This is the database region, not the common parameter Region.</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>Site to which the database belongs</p> 
     * @return ZoneId <p>Site to which the database belongs</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Site to which the database belongs</p>
     * @param ZoneId <p>Site to which the database belongs</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Database status. Valid values: CREATING, READY, MIGRATING, DELETING, DELETED, and FAILED.</p> 
     * @return Status <p>Database status. Valid values: CREATING, READY, MIGRATING, DELETING, DELETED, and FAILED.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Database status. Valid values: CREATING, READY, MIGRATING, DELETING, DELETED, and FAILED.</p>
     * @param Status <p>Database status. Valid values: CREATING, READY, MIGRATING, DELETING, DELETED, and FAILED.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Failure code. Empty when the operation succeeds.</p> 
     * @return FailureCode <p>Failure code. Empty when the operation succeeds.</p>
     */
    public String getFailureCode() {
        return this.FailureCode;
    }

    /**
     * Set <p>Failure code. Empty when the operation succeeds.</p>
     * @param FailureCode <p>Failure code. Empty when the operation succeeds.</p>
     */
    public void setFailureCode(String FailureCode) {
        this.FailureCode = FailureCode;
    }

    /**
     * Get <p>Whether the database is set to read-only when the storage quota is reached. If the query fails, this parameter is set to false.</p> 
     * @return StorageOverLimit <p>Whether the database is set to read-only when the storage quota is reached. If the query fails, this parameter is set to false.</p>
     */
    public Boolean getStorageOverLimit() {
        return this.StorageOverLimit;
    }

    /**
     * Set <p>Whether the database is set to read-only when the storage quota is reached. If the query fails, this parameter is set to false.</p>
     * @param StorageOverLimit <p>Whether the database is set to read-only when the storage quota is reached. If the query fails, this parameter is set to false.</p>
     */
    public void setStorageOverLimit(Boolean StorageOverLimit) {
        this.StorageOverLimit = StorageOverLimit;
    }

    /**
     * Get <p>Data API hostname. This parameter is not returned if the region is unknown.</p> 
     * @return DataApiHost <p>Data API hostname. This parameter is not returned if the region is unknown.</p>
     */
    public String getDataApiHost() {
        return this.DataApiHost;
    }

    /**
     * Set <p>Data API hostname. This parameter is not returned if the region is unknown.</p>
     * @param DataApiHost <p>Data API hostname. This parameter is not returned if the region is unknown.</p>
     */
    public void setDataApiHost(String DataApiHost) {
        this.DataApiHost = DataApiHost;
    }

    /**
     * Get <p>Data API URL, in the format of https://{DataApiHost}/rest/v1. This parameter is not returned if the region is unknown.</p> 
     * @return DataApiUrl <p>Data API URL, in the format of https://{DataApiHost}/rest/v1. This parameter is not returned if the region is unknown.</p>
     */
    public String getDataApiUrl() {
        return this.DataApiUrl;
    }

    /**
     * Set <p>Data API URL, in the format of https://{DataApiHost}/rest/v1. This parameter is not returned if the region is unknown.</p>
     * @param DataApiUrl <p>Data API URL, in the format of https://{DataApiHost}/rest/v1. This parameter is not returned if the region is unknown.</p>
     */
    public void setDataApiUrl(String DataApiUrl) {
        this.DataApiUrl = DataApiUrl;
    }

    /**
     * Get <p>Public Data API key, starting with pk_. This parameter is not returned if it is not available in the ledger. The sk_ key is issued only in RevealDatabaseCredential.</p> 
     * @return PublishableKey <p>Public Data API key, starting with pk_. This parameter is not returned if it is not available in the ledger. The sk_ key is issued only in RevealDatabaseCredential.</p>
     */
    public String getPublishableKey() {
        return this.PublishableKey;
    }

    /**
     * Set <p>Public Data API key, starting with pk_. This parameter is not returned if it is not available in the ledger. The sk_ key is issued only in RevealDatabaseCredential.</p>
     * @param PublishableKey <p>Public Data API key, starting with pk_. This parameter is not returned if it is not available in the ledger. The sk_ key is issued only in RevealDatabaseCredential.</p>
     */
    public void setPublishableKey(String PublishableKey) {
        this.PublishableKey = PublishableKey;
    }

    /**
     * Get <p>Creation time in ISO 8601 format.</p> 
     * @return CreatedOn <p>Creation time in ISO 8601 format.</p>
     */
    public String getCreatedOn() {
        return this.CreatedOn;
    }

    /**
     * Set <p>Creation time in ISO 8601 format.</p>
     * @param CreatedOn <p>Creation time in ISO 8601 format.</p>
     */
    public void setCreatedOn(String CreatedOn) {
        this.CreatedOn = CreatedOn;
    }

    /**
     * Get <p>Last modified time in ISO 8601 format.</p> 
     * @return ModifiedOn <p>Last modified time in ISO 8601 format.</p>
     */
    public String getModifiedOn() {
        return this.ModifiedOn;
    }

    /**
     * Set <p>Last modified time in ISO 8601 format.</p>
     * @param ModifiedOn <p>Last modified time in ISO 8601 format.</p>
     */
    public void setModifiedOn(String ModifiedOn) {
        this.ModifiedOn = ModifiedOn;
    }

    public Database() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Database(Database source) {
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Plan != null) {
            this.Plan = new String(source.Plan);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.FailureCode != null) {
            this.FailureCode = new String(source.FailureCode);
        }
        if (source.StorageOverLimit != null) {
            this.StorageOverLimit = new Boolean(source.StorageOverLimit);
        }
        if (source.DataApiHost != null) {
            this.DataApiHost = new String(source.DataApiHost);
        }
        if (source.DataApiUrl != null) {
            this.DataApiUrl = new String(source.DataApiUrl);
        }
        if (source.PublishableKey != null) {
            this.PublishableKey = new String(source.PublishableKey);
        }
        if (source.CreatedOn != null) {
            this.CreatedOn = new String(source.CreatedOn);
        }
        if (source.ModifiedOn != null) {
            this.ModifiedOn = new String(source.ModifiedOn);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Plan", this.Plan);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "FailureCode", this.FailureCode);
        this.setParamSimple(map, prefix + "StorageOverLimit", this.StorageOverLimit);
        this.setParamSimple(map, prefix + "DataApiHost", this.DataApiHost);
        this.setParamSimple(map, prefix + "DataApiUrl", this.DataApiUrl);
        this.setParamSimple(map, prefix + "PublishableKey", this.PublishableKey);
        this.setParamSimple(map, prefix + "CreatedOn", this.CreatedOn);
        this.setParamSimple(map, prefix + "ModifiedOn", this.ModifiedOn);

    }
}

