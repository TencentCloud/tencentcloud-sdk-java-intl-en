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

public class ProjectDatabase extends AbstractModel {

    /**
    * <p>Binding record ID, starting with pgbind-.</p>
    */
    @SerializedName("BindingId")
    @Expose
    private String BindingId;

    /**
    * <p>Database ID</p>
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
    * <p>Database status</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Indicates whether the database is set to read-only because the storage limit is exceeded.</p>
    */
    @SerializedName("StorageOverLimit")
    @Expose
    private Boolean StorageOverLimit;

    /**
    * <p>Environment variable prefix</p>
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>Data API address. This parameter is not returned if it does not exist.</p>
    */
    @SerializedName("DataApiUrl")
    @Expose
    private String DataApiUrl;

    /**
     * Get <p>Binding record ID, starting with pgbind-.</p> 
     * @return BindingId <p>Binding record ID, starting with pgbind-.</p>
     */
    public String getBindingId() {
        return this.BindingId;
    }

    /**
     * Set <p>Binding record ID, starting with pgbind-.</p>
     * @param BindingId <p>Binding record ID, starting with pgbind-.</p>
     */
    public void setBindingId(String BindingId) {
        this.BindingId = BindingId;
    }

    /**
     * Get <p>Database ID</p> 
     * @return DatabaseId <p>Database ID</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>Database ID</p>
     * @param DatabaseId <p>Database ID</p>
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
     * Get <p>Database status</p> 
     * @return Status <p>Database status</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Database status</p>
     * @param Status <p>Database status</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Indicates whether the database is set to read-only because the storage limit is exceeded.</p> 
     * @return StorageOverLimit <p>Indicates whether the database is set to read-only because the storage limit is exceeded.</p>
     */
    public Boolean getStorageOverLimit() {
        return this.StorageOverLimit;
    }

    /**
     * Set <p>Indicates whether the database is set to read-only because the storage limit is exceeded.</p>
     * @param StorageOverLimit <p>Indicates whether the database is set to read-only because the storage limit is exceeded.</p>
     */
    public void setStorageOverLimit(Boolean StorageOverLimit) {
        this.StorageOverLimit = StorageOverLimit;
    }

    /**
     * Get <p>Environment variable prefix</p> 
     * @return Alias <p>Environment variable prefix</p>
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>Environment variable prefix</p>
     * @param Alias <p>Environment variable prefix</p>
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    /**
     * Get <p>Data API address. This parameter is not returned if it does not exist.</p> 
     * @return DataApiUrl <p>Data API address. This parameter is not returned if it does not exist.</p>
     */
    public String getDataApiUrl() {
        return this.DataApiUrl;
    }

    /**
     * Set <p>Data API address. This parameter is not returned if it does not exist.</p>
     * @param DataApiUrl <p>Data API address. This parameter is not returned if it does not exist.</p>
     */
    public void setDataApiUrl(String DataApiUrl) {
        this.DataApiUrl = DataApiUrl;
    }

    public ProjectDatabase() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProjectDatabase(ProjectDatabase source) {
        if (source.BindingId != null) {
            this.BindingId = new String(source.BindingId);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StorageOverLimit != null) {
            this.StorageOverLimit = new Boolean(source.StorageOverLimit);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.DataApiUrl != null) {
            this.DataApiUrl = new String(source.DataApiUrl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BindingId", this.BindingId);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StorageOverLimit", this.StorageOverLimit);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "DataApiUrl", this.DataApiUrl);

    }
}

